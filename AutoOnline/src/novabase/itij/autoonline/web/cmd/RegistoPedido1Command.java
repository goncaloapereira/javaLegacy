package novabase.itij.autoonline.web.cmd;

import java.security.GeneralSecurityException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.axis2.AxisFault;
import org.apache.log4j.Logger;
import org.directwebremoting.WebContext;
import org.directwebremoting.WebContextFactory;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.certificado.Certificado;
import autoonline.codigos.Codigos;
import autoonline.desencrypter.DesEncrypter;
import autoonline.exception.AutoOnlineException;
import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.Validacoes;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.dwr.Matricula;
import novabase.itij.autoonline.dwr.Remote;
import novabase.itij.autoonline.ws.WsServiceFactory;
import novabase.itij.autoonline.ws.valmatricula.ArgRAValMatriculaObtImposto;
import novabase.itij.autoonline.ws.valmatricula.AuditoriaType;
import novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken;
import novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto;
import novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse;
import novabase.itij.autoonline.ws.valmatricula.WsRAValMatriculaObtImposto_Service;

public class RegistoPedido1Command {
    
    	private static Logger logger = Logger.getLogger(RegistoPedido1Command.class);
        
        private static AppProperties props = new AppProperties();  
	
	private static boolean bErro = false;
			
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
            
                String page = "/Certificados/registoPedido1.jsp";
		bErro = false;
				
		HttpSession session = request.getSession();		
		
		String mensagemErro="";
		ArrayList<String> errors = new ArrayList<String>();
		boolean next = false;		
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		VoPedidosRegisto pedido2 = (session.getAttribute("pedido2")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido2");
		VoIntervenientes intervRepA = (session.getAttribute("intervRepA")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervRepA");
		VoIntervenientes intervRepP = (session.getAttribute("intervRepP")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervRepP");
		VoIntervenientes intervRepL = (session.getAttribute("intervRepL")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervRepL");
		
		// cria ou vai buscar o timestamp
		String timestamp = "";
		if (request.getParameter("requestTimestamp") == null) {
	        if (pedido.getMatricula() != null && request.getParameter("continuar") == null) {
	            request.setAttribute("razao", "timestamp");
	            return ErrorPageCommand.execute(request,response);
	        }
	        timestamp = Long.toString(new Date().getTime());
	        request.setAttribute("requestTimestamp", timestamp);
	        session.setAttribute("sessionTimestamp", request.getAttribute("requestTimestamp"));
	    }else{
	        if ("editacorrectivo".equals(request.getParameter("action")) &&
	        		(session.getAttribute("pedido") == null || request.getParameter("numPedido") == null ||
	        		 !request.getParameter("numPedido").equals(pedido.getNumPedido()))) {
	        	request.setAttribute("razao", "timestamp");
	            return ErrorPageCommand.execute(request,response);
	        }
	        timestamp = (String) request.getParameter("requestTimestamp");
	    }

		// testa se o timestamp em sessão coincide com o timestamp passado por request
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		Validacoes validacoes = (session.getAttribute("validacoes")==null)?new Validacoes():(Validacoes)session.getAttribute("validacoes");
		if(pedido.getTipoPedido()==null){
			pedido.setTipoPedido((String)request.getParameter("tipopedido"));
			session.setAttribute("descricaoPedido", pedido.getTipoPedidoAprTrd((String)session.getAttribute("language")));
			preencheCamposPedido(validacoes, pedido.getTipoPedido(), certificado.getTipo());
		}		
		
		String continuar = (request.getParameter("continuar")==null)?"":(String)request.getParameter("continuar");
		if(continuar.equals("2")){
			
			if(pedido2 == null? 
					pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado() :
					(pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado()) && 
					(pedido2.getEstado()==null || Constants.CORRECTIVO!=pedido2.getEstado())){
				
				preencheRequests(pedido, intervRepA, intervRepP, intervRepL, validacoes, request, response);
				if(bErro){
					return ErrorPageCommand.execute(request,response);
				}
				
				preencheCamposDisabled(pedido, intervRepA, intervRepP, intervRepL, validacoes, certificado, request);
				
				errors = validacaoFinal(pedido, intervRepA, intervRepP, intervRepL, validacoes, certificado);
			
			} else if(Constants.CORRECTIVO==pedido.getEstado() || 
					(pedido2 != null && Constants.CORRECTIVO==pedido2.getEstado())){
				
				preencheRequestsCorrectivo(pedido, validacoes, request, response);
				retiraUtilizadorCorrectivo(validacoes, pedido.getTipoPedido());
				errors = camposObrigatoriosPedidoCorrectivo(pedido, validacoes);
			}
			
			if(errors.size()==0){
				next = true;
				
			} else {
				mensagemErro = errors.get(errors.size()-1);					
			}
		}	
		
		//opcao revendedor autorizado na combobox
		boolean semRevendedorA = false;
		boolean semRevendedorP = false;
		if(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR.equals(pedido.getTipoPedido())){
			semRevendedorA = true;
		}
		if(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA.equals(pedido.getTipoPedido()) || Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO.equals(pedido.getTipoPedido()) || Constants.TIPO_LOCACAO.equals(pedido.getTipoPedido()) 
				|| Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO.equals(pedido.getTipoPedido()) || Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR.equals(pedido.getTipoPedido())){
			semRevendedorP = true;
		}
                
		String matricula = "";
		if(request.getParameter("mat") != null && request.getParameter("mat") != ""){
			try {
				matricula = Remote.desencriptaString(request.getParameter("mat").replaceAll(" ", "+"));
				pedido.setMatricula(matricula);
				
				
				
				
//				Utils.validaMatricula(matricula, timestamp, pedido);

				try{
		            Matricula mat = validaMatriculaObtemImpostoOld(matricula, Constants.ACTO_COMPRAVENDA, Constants.REVENDEDOR_NENHUM, false);
	                pedido.setMarca(mat.getMarca().trim());
	                pedido.setNumQuadro(mat.getNumQuadro().trim());
				}catch(Exception ex){
//					logger.error("Erro a obter dados da marca e número quadro: " + matricula, ex);
				}
				
			} 
//			catch (AutoOnlineException ex) {
//				logger.error("Erro a obter dados da matricula: " + matricula,ex);
//			} 
			catch (GeneralSecurityException ex) {
				logger.error("Erro ao desencriptar a matricula: " + matricula,ex);
			}
		}
				
		String optionsA = getOptions("DO",intervRepA.getOutroDocId()==null?"":intervRepA.getOutroDocId().toString(),"",true, semRevendedorA);
		String optionsP = getOptions("DO",intervRepP.getOutroDocId()==null?"":intervRepP.getOutroDocId().toString(),"",true, semRevendedorP);
		String optionsL = getOptions("DO",intervRepL.getOutroDocId()==null?"":intervRepL.getOutroDocId().toString(),"",true, false);	
				
				
		session.setAttribute("pedido", pedido);
		session.setAttribute("intervRepA",intervRepA);
		session.setAttribute("intervRepP",intervRepP);
		session.setAttribute("intervRepL",intervRepL);
		session.setAttribute("validacoes",validacoes);
		request.setAttribute("mensagemErro", mensagemErro);
		request.setAttribute("errors", errors);
		request.setAttribute("optionsA",optionsA);
		request.setAttribute("optionsP",optionsP);
		request.setAttribute("optionsL",optionsL);		
				
		if(next){ 
			return RegistoPedido2Command.execute(request, response);
		} else {		
			return page;
		}
	}

    


    @Deprecated
    public static Matricula validaMatriculaObtemImpostoOld(String matricula, String codigoActo, String revendedor, boolean transitorio) throws AutoOnlineException {

        boolean erroTratado = false;
        try {

//            WebContext ctx = WebContextFactory.get();
//            HttpSession session = ctx.getHttpServletRequest().getSession();
//            if (timestamp == null || (!timestamp.equals((String) session.getAttribute("sessionTimestamp")) && !timestamp.equals("gestaoArquivo") && !timestamp.equals("gestaoNotificacoes"))) {
//                erroTratado = true;
//                throw new AutoOnlineException("error.message11");
//            }

            AppProperties app = new AppProperties();
            ArgRAValMatriculaObtImposto argumentos = new ArgRAValMatriculaObtImposto();
            novabase.itij.autoonline.ws.valmatricula.Matricula ma = new novabase.itij.autoonline.ws.valmatricula.Matricula();
            try {
                ma.setMatricula(matricula.trim().toUpperCase());
            } catch (RuntimeException e) {
                logger.error("A matrícula tem um formato inválido. Matrícula: " + matricula);
                throw new RuntimeException();
            }
            argumentos.setCodigoActo(codigoActo);
            argumentos.setMatricula(ma);
            argumentos.setRegimeTransitorio(transitorio);
            argumentos.setRevendedorAutorizado(revendedor);

            AuditoriaType auditoria = new AuditoriaType();
            auditoria.setAplicacao(Constants.AUD_APLICACAO);
            auditoria.setIdProcesso(Constants.AUD_IDPROCESSO_VALMATRICULA);
            auditoria.setNome("ValMatriculaObtImposto");
            auditoria.setUtilizador("Remote.java");
            auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
            auditoria.setServico("ValMatriculaObtImposto");

            RAValMatriculaObtImposto valMatriculaObtImposto = new RAValMatriculaObtImposto();
            valMatriculaObtImposto.setArgumentos(argumentos);
            valMatriculaObtImposto.setAuditoria(auditoria);

            ITIJUsernameToken userPass = new ITIJUsernameToken();
            userPass.setPassword(new DesEncrypter().decrypt(app.getPropertyValue("AO_PASS_VALMATRICULA")));
            userPass.setUsername(app.getPropertyValue("AO_USER_VALMATRICULA"));

            WsRAValMatriculaObtImposto_Service service = WsServiceFactory.getWsValMatriculaObtImposto();
            RAValMatriculaObtImpostoResponse response = service.RAValMatriculaObtImposto(valMatriculaObtImposto, userPass);

            novabase.itij.autoonline.ws.valmatricula.DadosPesquisa output = response.getDadosPesquisa();

            String situacao = (output.getSituacaoRegisto() == null) ? "" : output.getSituacaoRegisto().trim();

            if (situacao.equals("")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message39");
            } else if (situacao.equals("N")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message8");
            } else if (situacao.equals("C")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message9");
            } else //if (situacao.equals("P")) {
                //erroTratado = true;
                //throw new AutoOnlineException("error.message40");
            //} else 
            	if (situacao.equals("S")){ // || situacao.equals("M")) {
                Matricula m = new Matricula();
                m.setMatricula(output.getMatricula().getMatricula().trim());
                m.setMarca(output.getMarca().trim());
                m.setNumQuadro(output.getQuadro().trim());
                return m;
            } else {
                erroTratado = true;
                throw new AutoOnlineException("error.message10");
            }
        } catch (AxisFault e) {

            String message = Utils.parseAxisFault(e, "faultstring");

            if (message == null) {
                erroTratado = true;
                if (Utils.isKnownException(e)) {
                    logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Matricula: " + matricula + "\n" + e.getMessage());
                } else {
                    logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Matricula: " + matricula, e);
                }
                throw new AutoOnlineException("error.message11");
            } else {
                erroTratado = true;
                logger.error("Web Service AO: Serviço temporariamente indisponível. Matricula: " + matricula + "; Erro: " + message);
                throw new AutoOnlineException("error.message39");
            }

        } catch (RuntimeException e) {
            throw new AutoOnlineException("error.message39");

        } catch (Exception e) {
            if (!erroTratado) {
                logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido.", e);
                throw new AutoOnlineException("error.message11");
            } else {
                throw (AutoOnlineException) e;
            }
        }
    }
    
    
	
	private static void preencheCamposPedido(Validacoes validacoes, String tipoPedido, String tipoCertificado){
		if(Constants.TIPO_COMPRAVENDA.equals(tipoPedido)){
			validacoes.setCompravenda(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
                            
                } else if(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL.equals(tipoPedido)){                                           
                        validacoes.setTransferenciaPropriedadeEspecial(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
                        validacoes.setSujUDisabled(true); 
                        
                } else if(Constants.TIPO_COMPRAVENDA_ALDESPECIAL.equals(tipoPedido)){
                        validacoes.setTransferenciaPropriedadeALD(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
                        validacoes.setSujUDisabled(true);                    
                        
                } else if(Constants.TIPO_COMPRAVENDA_RESERVA.equals(tipoPedido)){
			validacoes.setCompravenda(true);
			validacoes.setReserva(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
			if(tipoCertificado.equals(Constants.TIPO_CERT_REVENDEDOR)){
				validacoes.setRepPDisabled(true);
			}
		
		} else if(Constants.TIPO_LOCACAO.equals(tipoPedido)){
			validacoes.setLocacao(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
			if(tipoCertificado.equals(Constants.TIPO_CERT_REVENDEDOR)){
				validacoes.setRepADisabled(true);
			}
			
		} else if(Constants.TIPO_COMPRAVENDA_LOCACAO.equals(tipoPedido)){
			validacoes.setCompravenda(true);
			validacoes.setLocacao(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(true);
			if(tipoCertificado.equals(Constants.TIPO_CERT_REVENDEDOR)){
				validacoes.setRepPDisabled(true);
			}
		
		} else if(Constants.TIPO_EXTINCAORESERVA.equals(tipoPedido)){
			validacoes.setExtincaoReserva(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}			
		
		} else if(Constants.TIPO_EXTINCAOLOCACAO.equals(tipoPedido)){
			validacoes.setExtincaoLocacao(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
		
		} else if(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA.equals(tipoPedido)){
			validacoes.setCompravenda(true);
			validacoes.setExtincaoReserva(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
			if(tipoCertificado.equals(Constants.TIPO_CERT_REVENDEDOR)){
				validacoes.setRepADisabled(true);
			}
		
		} else if(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO.equals(tipoPedido)){
			validacoes.setCompravenda(true);
			validacoes.setExtincaoLocacao(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
			if(tipoCertificado.equals(Constants.TIPO_CERT_REVENDEDOR)){
				validacoes.setRepADisabled(true);
			}
		
		} else if(Constants.TIPO_ALTERACAONOME_MORADA.equals(tipoPedido)){
			validacoes.setAlteracaoNomeMorada(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
			validacoes.setSujUDisabled(true);
		
		} else if(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO.equals(tipoPedido)){
			validacoes.setTransmissaoLocatario(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
			if(tipoCertificado.equals(Constants.TIPO_CERT_REVENDEDOR)){
				validacoes.setRepADisabled(true);
			}
		
		} else if(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR.equals(tipoPedido)){
			validacoes.setTransmissaoLocador(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(true);
			if(tipoCertificado.equals(Constants.TIPO_CERT_REVENDEDOR)){
				validacoes.setRepLDisabled(true);
			}
		
		} else if(Constants.TIPO_ALTERACAOLOCACAO.equals(tipoPedido)){
			validacoes.setAlteracaoLocacao(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
			validacoes.setSujUDisabled(true);
		
		} else if(Constants.TIPO_CANCELAMENTOMATRICULA.equals(tipoPedido)){
			validacoes.setCancelamentoMatricula(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
			validacoes.setSujUDisabled(true);
		} else if(Constants.TIPO_HIPOTECALEGAL.equals(tipoPedido) ||
				  Constants.TIPO_HIPOTECAJUDICIAL.equals(tipoPedido) ||
				  Constants.TIPO_HIPOTECAVOLUNTARIA.equals(tipoPedido)){
			
			if(Constants.TIPO_HIPOTECALEGAL.equals(tipoPedido)){
				validacoes.setHipotecaLegal(true);
			}
			if(Constants.TIPO_HIPOTECAJUDICIAL.equals(tipoPedido)){
				validacoes.setHipotecaJudicial(true);
			}
			if(Constants.TIPO_HIPOTECAVOLUNTARIA.equals(tipoPedido)){
				validacoes.setHipotecaVoluntaria(true);
			}
			
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
			validacoes.setSujUDisabled(true);			
		
		} else if(Constants.TIPO_CANCELAMENTOHIPOTECA.equals(tipoPedido)){
			validacoes.setCancelamentoHipoteca(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			validacoes.setSujUDisabled(true);
			// Colocar as situações nas quais os representantes estão Disabled
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
		} else if(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA.equals(tipoPedido)){
			validacoes.setCompravenda(true);
			validacoes.setHipotecaVoluntaria(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(true);
		
		} else if(Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA.equals(tipoPedido)){
			validacoes.setCompravenda(true);
			validacoes.setCancelamentoHipoteca(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
		
		} else if(Constants.TIPO_TRANSMISSAODOACAO.equals(tipoPedido)){
			validacoes.setTransmissaoDoacao(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
		
		} else if(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA.equals(tipoPedido) || Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO.equals(tipoPedido)){
			
			if(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA.equals(tipoPedido)){
				validacoes.setTransmissaoPartilhaHeranca(true);
			}
			if(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO.equals(tipoPedido)){
				validacoes.setTransmissaoPartilhaDivorcio(true);
			}
			
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);
			if(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA.equals(tipoPedido) && !tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
		
		} else if(Constants.TIPO_SEGUNDAVIAMATRICULA.equals(tipoPedido)){
			validacoes.setSegundaViaMatricula(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			validacoes.setSujUDisabled(true);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
                             }else if(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL.equals(tipoPedido)){
			validacoes.setCertificadoMatriculaEspecial(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			validacoes.setSujUDisabled(true);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
		} else if(Constants.TIPO_REGISTOACCAO.equals(tipoPedido)){
			validacoes.setRegistoAccao(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			validacoes.setSujUDisabled(true);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
			
		} else if(Constants.TIPO_CANCELAMENTOREGISTOACCAO.equals(tipoPedido)){
			validacoes.setCancelamentoRegistoAccao(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			validacoes.setSujUDisabled(true);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
			
		} else if(Constants.TIPO_DECISAOJUDICIAL.equals(tipoPedido)){
			validacoes.setDecisaoJudicial(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			validacoes.setSujUDisabled(true);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
			
		} else if(Constants.TIPO_CANCELAMENTOPENHORA.equals(tipoPedido)){
			validacoes.setCancelamentoPenhora(true);
			validacoes.setSujA(true);
			validacoes.setSujP(false);
			validacoes.setSujL(false);
			validacoes.setSujUDisabled(true);
			if(!tipoCertificado.equals(Constants.TIPO_CERT_CIDADAO)){
				validacoes.setRepADisabled(true);
			}
			
		} else if(Constants.TIPO_TRANSMISSAOFUSAO.equals(tipoPedido)){
			validacoes.setTransmissaoFusao(true);
			validacoes.setSujA(true);
			validacoes.setSujP(true);
			validacoes.setSujL(false);			
		}
	}
	
	private static void preencheRequests(VoPedidosRegisto pedido, VoIntervenientes intervRepA, VoIntervenientes intervRepP, VoIntervenientes intervRepL, Validacoes validacoes, HttpServletRequest request, HttpServletResponse response){
		
		//preenche dados do pedido
		pedido.setMatricula(Apr.emptyToNull(request.getParameter("matricula").toUpperCase()));
		pedido.setDataNegocio(request.getParameter("datanegocio"));
		pedido.setDataContrato(request.getParameter("datacontrato"));
		if(request.getParameter("quantia_reserva")!=null && !("").equals(request.getParameter("quantia_reserva"))){
			pedido.setQuantiaReserva(Double.parseDouble(request.getParameter("quantia_reserva").replace(",",".")));
		} else {
			pedido.setQuantiaReserva(null);
		}
		if(request.getParameter("clausulapenal_reserva")!=null && !("").equals(request.getParameter("clausulapenal_reserva"))){
			pedido.setClausulapenalReserva(Double.parseDouble(request.getParameter("clausulapenal_reserva").replace(",",".")));
		} else {
			pedido.setClausulapenalReserva(null);
		}
		if(request.getParameter("checkRentacar")!=null){
			pedido.setRentacar("S");
		} else {
			pedido.setRentacar("N");
		}
		pedido.setDataInicioLocacao(request.getParameter("datainicio_locacao"));
		pedido.setDataFimLocacao(request.getParameter("datafim_locacao"));
		if(request.getParameter("numordem_extincao")!=null && !("").equals(request.getParameter("numordem_extincao"))){
			pedido.setNumApresentacaoRegisto(Integer.valueOf(request.getParameter("numordem_extincao")));
		} else if(validacoes.isExtincaoLocacao() || validacoes.isExtincaoReserva() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){
			pedido.setNumApresentacaoRegisto(null);
		}
		if(validacoes.isExtincaoLocacao() || validacoes.isExtincaoReserva() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){
			pedido.setDataApresentacaoRegisto(request.getParameter("dataapresentacao_extincao"));
		}
		if(request.getParameter("checkAlteracaoMorada")!=null){
			validacoes.setAlteracaoMorada(true);
		} else {
			validacoes.setAlteracaoMorada(false);
		}
		if(request.getParameter("checkAlteracaoNome")!=null){
			validacoes.setAlteracaoNome(true);
		} else {
			validacoes.setAlteracaoNome(false);
		}
		pedido.setNomeAnterior(Apr.emptyToNull(request.getParameter("nome_anterior")));
		if(request.getParameter("numordem_outro")!=null && !("").equals(request.getParameter("numordem_outro"))){
			pedido.setNumApresentacaoRegisto(Integer.valueOf(request.getParameter("numordem_outro")));
		} else if(validacoes.isTransmissaoLocatario() || validacoes.isAlteracaoLocacao()){
			pedido.setNumApresentacaoRegisto(null);
		}
		if(validacoes.isTransmissaoLocatario() || validacoes.isAlteracaoLocacao()){
			pedido.setDataApresentacaoRegisto(request.getParameter("dataapresentacao_outro"));
		}
		if(request.getParameter("quantiaHPA")!=null && !("").equals(request.getParameter("quantiaHPA"))){
			pedido.setQuantiaHpa(Double.parseDouble(request.getParameter("quantiaHPA").replace(",",".")));
		} else {
			pedido.setQuantiaHpa(null);
		}
		if(validacoes.isHipotecaJudicial() || validacoes.isHipotecaLegal() || validacoes.isHipotecaVoluntaria()){
			pedido.setDescritivoTribunal(request.getParameter("tribunalHPA"));
		} else if (validacoes.isRegistoAccao() || validacoes.isDecisaoJudicial()){
			pedido.setDescritivoTribunal(request.getParameter("tribunalAA"));
		}
		pedido.setMotivoSegundaVia(request.getParameter("checkMotivoSegundaVia"));
                             if (Constants.TIPO_CERTIFICADOMATRICULAESPECIAL.equals(pedido.getTipoPedido())){
                                 pedido.setMotivoSegundaVia("E");
                             }
		pedido.setDataAA(request.getParameter("dataAA"));
		
		//preenche Representante do Sujeito Activo
		intervRepA.setNome(Apr.emptyToNull(request.getParameter("nome_repA")));
		intervRepA.setNumDocId(Apr.emptyToNull(request.getParameter("numid_repA")));
		intervRepA.setDocId((request.getParameter("tipoid_repA")==null)?-1:Integer.valueOf(request.getParameter("tipoid_repA")));
		if(request.getParameter("outroid_repA")!=null && !request.getParameter("outroid_repA").equals("")){
			intervRepA.setOutroDocId(Integer.valueOf(request.getParameter("outroid_repA")));
		} else {
			intervRepA.setOutroDocId(null);
		}
		if(request.getParameter("DataEmissao_repA")!=null && !request.getParameter("DataEmissao_repA").equals("")){
			intervRepA.setDataEmissao(request.getParameter("DataEmissao_repA"));
		}
		intervRepA.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_repA")));
		intervRepA.setEmail(Apr.emptyToNull(request.getParameter("email_repA")));
		intervRepA.setTelefone(Apr.emptyToNull(request.getParameter("telemovel_repA")));
		
		
		//preenche Representante do Sujeito Passivo		
		intervRepP.setNome(Apr.emptyToNull(request.getParameter("nome_repP")));
		intervRepP.setNumDocId(Apr.emptyToNull(request.getParameter("numid_repP")));
		intervRepP.setDocId((request.getParameter("tipoid_repP")==null)?-1:Integer.valueOf(request.getParameter("tipoid_repP")));
		if(request.getParameter("outroid_repP")!=null && !request.getParameter("outroid_repP").equals("")){
			intervRepP.setOutroDocId(Integer.valueOf(request.getParameter("outroid_repP")));
		} else {
			intervRepP.setOutroDocId(null);
		}
		if(request.getParameter("DataEmissao_repP")!=null && !request.getParameter("DataEmissao_repP").equals("")){
			intervRepP.setDataEmissao(request.getParameter("DataEmissao_repP"));
		}
		intervRepP.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_repP")));
		intervRepP.setEmail(Apr.emptyToNull(request.getParameter("email_repP")));
		intervRepP.setTelefone(Apr.emptyToNull(request.getParameter("telemovel_repP")));
		
		
		//preenche Representante do Locatario		
		intervRepL.setNome(Apr.emptyToNull(request.getParameter("nome_repL")));
		intervRepL.setNumDocId(Apr.emptyToNull(request.getParameter("numid_repL")));
		intervRepL.setDocId((request.getParameter("tipoid_repL")==null)?-1:Integer.valueOf(request.getParameter("tipoid_repL")));
		if(request.getParameter("outroid_repL")!=null && !request.getParameter("outroid_repL").equals("")){
			intervRepL.setOutroDocId(Integer.valueOf(request.getParameter("outroid_repL")));
		}else {
			intervRepL.setOutroDocId(null);
		}
		if(request.getParameter("DataEmissao_repL")!=null && !request.getParameter("DataEmissao_repL").equals("")){
			intervRepL.setDataEmissao(request.getParameter("DataEmissao_repL"));
		}
		intervRepL.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_repL")));
		intervRepL.setEmail(Apr.emptyToNull(request.getParameter("email_repL")));
		intervRepL.setTelefone(Apr.emptyToNull(request.getParameter("telemovel_repL")));
		
	}
	
	private static void preencheCamposDisabled(VoPedidosRegisto pedido, VoIntervenientes intervRepA, VoIntervenientes intervRepP, VoIntervenientes intervRepL, Validacoes validacoes, Certificado certificado, HttpServletRequest request){
		
		//preenche Representante do Sujeito Activo
		validacoes.setRepA(false);
		if(request.getParameter("checkRepSujA")!=null || validacoes.isRepADisabled()){
			validacoes.setRepA(true);
			
			validacoes.setRepAcert(false);
			if(request.getParameter("checkConfirmoSujA")!=null || validacoes.isRepADisabled()){
				validacoes.setRepAcert(true);
				
				intervRepA.setNome(certificado.getNomeUtilizador());
				intervRepA.setNumDocId(certificado.getDocumentoUtilizador());
				if(("R").equals(certificado.getTipo())){
					intervRepA.setDocId(Constants.DOC_OUTRO);
					intervRepA.setOutroDocId(Constants.DOC_OUTRO_IDREVENDEDOR);
				} else {
					intervRepA.setDocId(Constants.DOC_CEDULA_PROF);
				}				
			}		
		
		} else {
			intervRepA = new VoIntervenientes();
		}
		
		//preenche Representante do Sujeito Passivo
		validacoes.setRepP(false);
		if(request.getParameter("checkRepSujP")!=null || validacoes.isRepPDisabled()){
			validacoes.setRepP(true);
			
			validacoes.setRepPcert(false);
			if(request.getParameter("checkConfirmoSujP")!=null || validacoes.isRepPDisabled()){
				validacoes.setRepPcert(true);
				
				intervRepP.setNome(certificado.getNomeUtilizador());
				intervRepP.setNumDocId(certificado.getDocumentoUtilizador());
				if(("R").equals(certificado.getTipo())){
					intervRepP.setDocId(Constants.DOC_OUTRO);
					intervRepP.setOutroDocId(Constants.DOC_OUTRO_IDREVENDEDOR);
				} else {
					intervRepP.setDocId(Constants.DOC_CEDULA_PROF);
				}
				
			}
		
		} else {
			intervRepP = new VoIntervenientes();
		}
		
		//preenche Representante do Locatario
		validacoes.setRepL(false);
		if(request.getParameter("checkRepL")!=null || validacoes.isRepLDisabled()){
			validacoes.setRepL(true);
			
			validacoes.setRepLcert(false);
			if(request.getParameter("checkConfirmoSujL")!=null || validacoes.isRepLDisabled()){
				validacoes.setRepLcert(true);
				
				intervRepL.setNome(certificado.getNomeUtilizador());
				intervRepL.setNumDocId(certificado.getDocumentoUtilizador());
				if(("R").equals(certificado.getTipo())){
					intervRepL.setDocId(Constants.DOC_OUTRO);
					intervRepL.setOutroDocId(Constants.DOC_OUTRO_IDREVENDEDOR);
				} else {
					intervRepL.setDocId(Constants.DOC_CEDULA_PROF);
				}				
			}
		
		} else {
			intervRepL = new VoIntervenientes();
		}
		
	}
	
	private static ArrayList<String> validacaoFinal(VoPedidosRegisto pedido, VoIntervenientes intervRepA, VoIntervenientes intervRepP, VoIntervenientes intervRepL, Validacoes validacoes, Certificado certificado){
		
		String mensagemErro = "";
		ArrayList<String> errors = new ArrayList<String>();
				
		//valida todos os campos
		mensagemErro = Utils.validaMatriculaObtemImposto(pedido, Constants.ACTO_COMPRAVENDA, Constants.REVENDEDOR_NENHUM, false);
		if(!mensagemErro.equals("")){
			errors.add(mensagemErro);
			return errors;
		}	
		
		//valida se o veículo tem condições especiais
		if(pedido.getValor() == 0 && pedido.getValorImpostoSelo() == 0){
			errors.add("error.message51");
			return errors;
		}
		
		//campos obrigatorios do Pedido
		errors = camposObrigatoriosPedido(pedido, validacoes);
		if(errors.size()>0){
			errors.add("error.message1");
			return errors;
		}
				
		//campos obrigatorios dos representantes
		if(validacoes.isRepA()){
			errors = camposObrigatoriosRepresentantes(intervRepA);
			if(errors.size()>0){
				errors.add("error.message2");
				return errors;				
			}
		}
		if(validacoes.isRepP()){
			errors = camposObrigatoriosRepresentantes(intervRepP);
                        
			if(errors.size()>0){
				errors.add("error.message3");
				return errors;				
			}
		}
		if(validacoes.isRepL()){
			errors = camposObrigatoriosRepresentantes(intervRepL);
			if(errors.size()>0){
				errors.add("error.message4");
				return errors;			
			}
		}
		
		if(!(Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())) && !((validacoes.isRepA() && validacoes.isRepAcert()) 
				|| (validacoes.isRepP() && validacoes.isRepPcert()) || (validacoes.isRepL() && validacoes.isRepLcert()))){
			errors.add("error.message5");
			return errors;
		}
		
		if(Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){ 
			if(validacoes.isRepA() && validacoes.isRepAcert() && validacoes.isRepP() && validacoes.isRepPcert()){
				errors.add("error.message6");
				return errors;
			}
			if(validacoes.isRepA() && validacoes.isRepP() && intervRepA.getNumDocId().equals(intervRepP.getNumDocId())){
				errors.add("error.message7");
				return errors;
			}
			
			// Fase IV - Pedidos do tipo RHV, só o Revendedor pode ser simultaneamente Sujeito Passivo e Credor
			if(validacoes.isHipotecaVoluntaria() && validacoes.isRepA() && validacoes.isRepAcert() && validacoes.isRepL() && validacoes.isRepLcert()){
				errors.add("error.message43");
				return errors;
			}
			if(validacoes.isHipotecaVoluntaria() && validacoes.isRepP() && validacoes.isRepL() && intervRepP.getNumDocId().equals(intervRepL.getNumDocId())){
				errors.add("error.message7");
				return errors;
			}
			
			// Fase IV - O Revendedor não pode efectuar os seguintes pedidos: TPH, TPD
			if(validacoes.isTransmissaoPartilhaHeranca() || validacoes.isTransmissaoPartilhaDivorcio()){
				errors.add("error.message44");
				return errors;
			}
		}	
		
		return errors;
	}
	
	private static String getOptions(String codeType, String currCode, String currValue, Boolean emptyOption, boolean semRevendedor){
		String resultado = "";
		String selected = "";
		Codigos codigos = new Codigos();

		try{
			ResultSet rs = codigos.obtemCodigos(codeType, semRevendedor);
			if(emptyOption) resultado = "<option value=''>--escolha--</option>";
			while(rs.next()) {
				selected=(rs.getString(1).equals(currCode) || rs.getString(2).equals(currValue))?"selected":"";
				resultado = resultado + "<option " + selected + " value='" + rs.getString(1) + "'>" + rs.getString(2) + "</option>";
			}
			rs.close();
			codigos.closeConnection();
		}catch(Exception e){
			logger.error(e.getMessage(), e);
			bErro = true;
		};
		return resultado;
	}
	
	private static ArrayList<String> camposObrigatoriosPedido(VoPedidosRegisto pedido, Validacoes validacoes){
		
		ArrayList<String> campos = new ArrayList<String>();
		
		if(validacoes.isCompravenda()){
			if(pedido.getDataNegocio()==null){
				campos.add("error.field1");
			} else if(pedido.getDataNegocio().after(new Date())){
				campos.add("error.field23");
			}
			
			if(validacoes.isReserva()){
				if(pedido.getQuantiaReserva()==null){
					campos.add("error.field2");
				} else if(pedido.getQuantiaReserva().doubleValue()<=0.0){					
					campos.add("error.field3");
				}
			}
		}
                if (validacoes.isTransferenciaPropriedadeEspecial()){
                        if(pedido.getDataNegocio()==null){
                            campos.add("error.field1");
                        }else if(pedido.getDataNegocio().after(new Date())){
                            campos.add("error.field23");
			} else if(Utils.getDaysAfter(pedido.getDataNegocio()) < Integer.parseInt(props.getPropertyValue("AO_DIAS_AGRAVAMENTO"))){
                            campos.add("error.field27");
			}
                }
                if (validacoes.isTransferenciaPropriedadeALD()){
                    if (pedido.getDataNegocio() == null) {
                        campos.add("error.field1");
                    } else if (pedido.getDataNegocio().after(new Date())) {
                        campos.add("error.field23");
                    }
                }
		if(validacoes.isLocacao()){
			if(pedido.getDataContrato()==null){
				campos.add("error.field4");
			} else  if(pedido.getDataContrato().after(new Date())){
				campos.add("error.field23");
			}			
			if(pedido.getDataInicioLocacao()==null){
				campos.add("error.field5");
			} else if(pedido.getDataContrato()!=null && pedido.getDataContrato().after(pedido.getDataInicioLocacao())){
				campos.add("error.field25");
			}
			if(pedido.getDataFimLocacao()==null){
				campos.add("error.field6");
			} else if(pedido.getDataInicioLocacao()!=null && pedido.getDataInicioLocacao().after(pedido.getDataFimLocacao())){
				campos.add("error.field24");
			}
		}
		if(validacoes.isAlteracaoNomeMorada()){
			if(pedido.getDataNegocio()==null){
				campos.add("error.field1");
			} else if(pedido.getDataNegocio().after(new Date())){
				campos.add("error.field23");
			}

			if(!validacoes.isAlteracaoMorada() && !validacoes.isAlteracaoNome()){
				campos.add("error.field7");
			}
			if(validacoes.isAlteracaoNome() && pedido.getNomeAnterior()==null){
				campos.add("error.field8");
			}
		}
		if(validacoes.isTransmissaoLocador() || validacoes.isTransmissaoLocatario() || validacoes.isAlteracaoLocacao()){
			if(pedido.getDataNegocio()==null){
				campos.add("error.field1");
			} else if(pedido.getDataNegocio().after(new Date())){
				campos.add("error.field23");
			}
		}
		if(validacoes.isHipotecaLegal() || validacoes.isHipotecaVoluntaria()){
			if(pedido.getQuantiaHpa()==null){
				campos.add("error.field2");
			} else if(pedido.getQuantiaHpa().doubleValue()<=0.0){					
				campos.add("error.field3");
			}
		}
		if(validacoes.isHipotecaJudicial()){
			if(pedido.getQuantiaHpa()==null){
				campos.add("error.field2");
			} else if(pedido.getQuantiaHpa().doubleValue()<=0.0){					
				campos.add("error.field3");
			}
			if(pedido.getDescritivoTribunal()==null || "".equals(pedido.getDescritivoTribunal())){
				campos.add("error.field18");
			}
		}
		if(validacoes.isTransmissaoDoacao() || validacoes.isTransmissaoPartilhaHeranca() || validacoes.isTransmissaoPartilhaDivorcio() || validacoes.isTransmissaoFusao()){
			if(pedido.getDataNegocio()==null){
				campos.add("error.field1");
			} else if(pedido.getDataNegocio().after(new Date())){
				campos.add("error.field23");
			}
		}
		if(validacoes.isSegundaViaMatricula()){
			if(pedido.getMotivoSegundaVia()==null){
				campos.add("error.field19");
			}
		}
		if(validacoes.isRegistoAccao()){
			if(pedido.getDataAa()==null){
				campos.add("error.field20");
			}
			if(pedido.getDescritivoTribunal()==null || "".equals(pedido.getDescritivoTribunal())){
				campos.add("error.field18");
			}
		}
		if(validacoes.isCancelamentoRegistoAccao()){
			if(pedido.getNumApresentacaoRegisto()==null || pedido.getNumApresentacaoRegisto()<=0){
				campos.add("error.field21");
			}
			if(pedido.getDataApresentacaoRegisto()==null){
				campos.add("error.field22");
			}
		}
		if(validacoes.isDecisaoJudicial()){
			if(pedido.getDataAa()==null){
				campos.add("error.field20");
			}
		}
		return campos;
	}
		
	private static ArrayList<String> camposObrigatoriosRepresentantes(VoIntervenientes representante){
		ArrayList<String> campos = new ArrayList<String>();
		if(representante.getNome()==null){
			campos.add("error.field9");
		}
		if(representante.getNumDocId()==null){
			campos.add("error.field10");
		}
		if(representante.getDocId()==-1 || (representante.getDocId()==Constants.DOC_OUTRO && representante.getOutroDocId()==null)){
			campos.add("error.field11");
		}
		if(representante.getEmail()==null){
			campos.add("error.field12");
		}
		return campos;		
	}
	
	private static void preencheRequestsCorrectivo(VoPedidosRegisto pedido, Validacoes validacoes, HttpServletRequest request, HttpServletResponse response){
		
		//campos que podem ser alterados no estado correctivo
		if(validacoes.isCompravenda() || validacoes.isTransmissaoFusao()){
			if(request.getParameter("checkRentacar")!=null){
				pedido.setRentacar("S");
			} else {
				pedido.setRentacar("N");
			}	
		}
		if(validacoes.isCompravenda() && validacoes.isReserva()){
			if(request.getParameter("quantia_reserva")!=null && !("").equals(request.getParameter("quantia_reserva"))){
				pedido.setQuantiaReserva(Double.parseDouble(request.getParameter("quantia_reserva").replace(",",".")));
			} else {
				pedido.setQuantiaReserva(null);
			}
			if(request.getParameter("clausulapenal_reserva")!=null && !("").equals(request.getParameter("clausulapenal_reserva"))){
				pedido.setClausulapenalReserva(Double.parseDouble(request.getParameter("clausulapenal_reserva").replace(",",".")));
			} else {
				pedido.setClausulapenalReserva(null);
			}
		}
		if(validacoes.isLocacao()){
			pedido.setDataInicioLocacao(request.getParameter("datainicio_locacao"));
			pedido.setDataFimLocacao(request.getParameter("datafim_locacao"));
		}
		if(validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){
			if(request.getParameter("numordem_extincao")!=null && !("").equals(request.getParameter("numordem_extincao"))){
				pedido.setNumApresentacaoRegisto(Integer.valueOf(request.getParameter("numordem_extincao")));
			} else {
				pedido.setNumApresentacaoRegisto(null);
			}
			pedido.setDataApresentacaoRegisto(request.getParameter("dataapresentacao_extincao"));
		}	
		if(validacoes.isAlteracaoNomeMorada()){
			pedido.setNomeAnterior(Apr.emptyToNull(request.getParameter("nome_anterior")));
		}	
		if(validacoes.isTransmissaoLocatario() || validacoes.isAlteracaoLocacao()){
			if(request.getParameter("numordem_outro")!=null && !("").equals(request.getParameter("numordem_outro"))){
				pedido.setNumApresentacaoRegisto(Integer.valueOf(request.getParameter("numordem_outro")));
			} else {
				pedido.setNumApresentacaoRegisto(null);
			}
			pedido.setDataApresentacaoRegisto(request.getParameter("dataapresentacao_outro"));
		}
		if(validacoes.isHipotecaLegal() || validacoes.isHipotecaJudicial() || validacoes.isHipotecaVoluntaria()){
			if(request.getParameter("quantiaHPA")!=null && !("").equals(request.getParameter("quantiaHPA"))){
				pedido.setQuantiaHpa(Double.parseDouble(request.getParameter("quantiaHPA").replace(",",".")));
			} else {
				pedido.setQuantiaHpa(null);
			}
			if (!validacoes.isHipotecaVoluntaria()){
				pedido.setDescritivoTribunal(request.getParameter("tribunalHPA"));
			}
		}
		if(validacoes.isRegistoAccao() || validacoes.isDecisaoJudicial()){
			pedido.setDescritivoTribunal(request.getParameter("tribunalAA"));
			pedido.setDataAA(request.getParameter("dataAA"));
		}
	}
	
	private static ArrayList<String> camposObrigatoriosPedidoCorrectivo(VoPedidosRegisto pedido, Validacoes validacoes){
		
		ArrayList<String> errors = new ArrayList<String>();
		
		if(validacoes.isCompravenda() && validacoes.isReserva()){
			if(pedido.getQuantiaReserva()==null){
				errors.add("error.field2");
			} else if(pedido.getQuantiaReserva().doubleValue()<=0.0){					
				errors.add("error.field3");
			}
		}
		if(validacoes.isLocacao()){
			if(pedido.getDataInicioLocacao()==null){
				errors.add("error.field5");
			}
			if(pedido.getDataFimLocacao()==null){
				errors.add("error.field6");
			} else if(pedido.getDataInicioLocacao()!=null && pedido.getDataInicioLocacao().after(pedido.getDataFimLocacao())){
				errors.add("error.field24");
			}
		}
		if(validacoes.isAlteracaoNomeMorada()){
			if(validacoes.isAlteracaoNome() && pedido.getNomeAnterior()==null){
				errors.add("error.field8");
			}
		}
		if(validacoes.isHipotecaLegal() || validacoes.isHipotecaVoluntaria()){
			if(pedido.getQuantiaHpa()==null){
				errors.add("error.field2");
			} else if(pedido.getQuantiaHpa().doubleValue()<=0.0){					
				errors.add("error.field3");
			}
		}
		if(validacoes.isHipotecaJudicial()){
			if(pedido.getQuantiaHpa()==null){
				errors.add("error.field2");
			} else if(pedido.getQuantiaHpa().doubleValue()<=0.0){					
				errors.add("error.field3");
			}
			if(pedido.getDescritivoTribunal()==null || "".equals(pedido.getDescritivoTribunal())){
				errors.add("error.field18");
			}
		}
		if(validacoes.isRegistoAccao()){
			if(pedido.getDataAa()==null){
				errors.add("error.field20");
			}
			if(pedido.getDescritivoTribunal()==null || "".equals(pedido.getDescritivoTribunal())){
				errors.add("error.field18");
			}
		}
		if(validacoes.isCancelamentoRegistoAccao()){
			if(pedido.getNumApresentacaoRegisto()==null || pedido.getNumApresentacaoRegisto()<=0){
				errors.add("error.field21");
			}
			if(pedido.getDataApresentacaoRegisto()==null){
				errors.add("error.field22");
			}
		}
		if(validacoes.isDecisaoJudicial()){
			if(pedido.getDataAa()==null){
				errors.add("error.field20");
			}
		}
		if(errors.size()>0){
			errors.add("error.message1");
		}
		
		return errors;
	}

	private static void retiraUtilizadorCorrectivo(Validacoes validacoes, String tipoPedido)
	{	
		//validacoes.setSujUDisabled(true);
		if(Constants.TIPO_ALTERACAONOME.equals(tipoPedido) ||
				Constants.TIPO_ALTERACAOMORADA.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);
		
		} else if(Constants.TIPO_ALTERACAOLOCACAO.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);
		
		} else if(Constants.TIPO_CANCELAMENTOMATRICULA.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);
			
		} else if(Constants.TIPO_HIPOTECALEGAL.equals(tipoPedido) ||
				  Constants.TIPO_HIPOTECAJUDICIAL.equals(tipoPedido) ||
				  Constants.TIPO_HIPOTECAVOLUNTARIA.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);			
		
		} else if(Constants.TIPO_CANCELAMENTOHIPOTECA.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);

		} else if(Constants.TIPO_SEGUNDAVIAMATRICULA.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);
                        
                } else if(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);
			
		} else if(Constants.TIPO_REGISTOACCAO.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);
			
		} else if(Constants.TIPO_CANCELAMENTOREGISTOACCAO.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);
			
		} else if(Constants.TIPO_DECISAOJUDICIAL.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);
			
		} else if(Constants.TIPO_CANCELAMENTOPENHORA.equals(tipoPedido)){
			validacoes.setSujUDisabled(true);
                        
		} else if(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL.equals(tipoPedido)){
                        validacoes.setSujUDisabled(true);     
                
                } else if(Constants.TIPO_COMPRAVENDA_ALDESPECIAL.equals(tipoPedido)){
                        validacoes.setSujUDisabled(true);
                }
	}
}
