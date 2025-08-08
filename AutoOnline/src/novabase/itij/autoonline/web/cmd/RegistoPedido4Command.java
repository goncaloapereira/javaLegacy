package novabase.itij.autoonline.web.cmd;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.Features;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.Validacoes;
import novabase.itij.autoonline.business.BusinessPesquisas;
import novabase.itij.autoonline.data.Feriados;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoPedidosRegisto;

import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.certificado.Certificado;
import java.text.ParseException;
import novabase.itij.autoonline.enums.VehicleType;
import novabase.itij.autoonline.utils.AppUtils.DateTime.DatePattern;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;

public class RegistoPedido4Command {
	
	private final static Logger logger = Logger.getLogger(RegistoPedido4Command.class);
	private final static AppProperties props = new AppProperties();

	@SuppressWarnings("unchecked")
	public static String execute(HttpServletRequest request, HttpServletResponse response)  {
		
		HttpSession session = request.getSession();
                
                            // Código para suportar transição de regras automaticamente
		Map<String, Double> emolParams;
		Date oldRulesDatelimit;
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			oldRulesDatelimit = sdf.parse(props.getPropertyValue("AO_LIMIT_OLD"));
			emolParams = Utils.getParamsEmolumento();
		} catch (Exception e) {
			logger.error("Erro no parse das propriedades dos emolumentos.", e);
                        request.setAttribute("mensagemErro", "error.message40");
                        return ErrorPageCommand.execute(request,response);
		}
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
                        request.setAttribute("razao", "timestamp");
                        return ErrorPageCommand.execute(request,response);
		}
		
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		VoPedidosRegisto pedido2 = (session.getAttribute("pedido2")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido2");
		ArrayList<VoDocumentos> docs = (session.getAttribute("docs")==null)?new ArrayList<VoDocumentos>():(ArrayList<VoDocumentos>)session.getAttribute("docs");					
		
		Validacoes validacoes = (session.getAttribute("validacoes")==null)?new Validacoes():(Validacoes)session.getAttribute("validacoes");   
                
                             String mensagemErro = "";               
                             String acto = "";
		String actoDesc = "";
		String acto2 = "";
		String acto2Desc = "";
				 
		if(pedido2 == null? 
				pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado() :
				(pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado()) && 
				(pedido2.getEstado()==null || Constants.CORRECTIVO!=pedido2.getEstado())){
		
			String rev = Constants.REVENDEDOR_NENHUM;		
			if((Constants.TIPO_CERT_REVENDEDOR).equals(certificado.getTipo())){
				rev = Constants.REVENDEDOR_AMBOS;
				if(!validacoes.isRepA() || !validacoes.isRepAcert()){
					rev = Constants.REVENDEDOR_VENDEDOR;
				}
				if(!validacoes.isRepP() || !validacoes.isRepPcert()){
					rev = Constants.REVENDEDOR_COMPRADOR;
				}
			}
			
			//Actos para invocar webservice
			if(validacoes.isCompravenda()){
				acto = Constants.ACTO_COMPRAVENDA;
				actoDesc = Constants.TIPO_COMPRAVENDA_DESC;                               
                                                         
				if(validacoes.isReserva()){
					// TODO: No futuro alterar webservice para suportar bonus neste acto e descomentar a 
					// linha seguinte
					// acto2 = Constants.ACTO_RESERVA;
					acto2 = Constants.ACTO_COMPRAVENDA;
					acto2Desc = Constants.TIPO_RESERVA_DESC;
				}
				if(validacoes.isLocacao()){
					acto2 = Constants.ACTO_LOCACAO;
					acto2Desc = Constants.TIPO_LOCACAO_DESC;
				}
				if(validacoes.isExtincaoReserva()){
					// TODO: No futuro alterar webservice para suportar bonus neste acto e descomentar a 
					// linha seguinte
					// acto2 = Constants.ACTO_EXTINCAORESERVA;
					if ((new Date()).before(oldRulesDatelimit)) {
						acto2 = Constants.ACTO_EXTINCAORESERVA;
					} else {
						acto2 = Constants.ACTO_COMPRAVENDA;
					}
					acto2Desc = Constants.TIPO_EXTINCAORESERVA_DESC;
				}
				if(validacoes.isExtincaoLocacao()){
					acto2 = Constants.ACTO_EXTINCAOLOCACAO;
					acto2Desc = Constants.TIPO_EXTINCAOLOCACAO_DESC;
				}
				if(validacoes.isHipotecaVoluntaria()){
					acto2 = Constants.ACTO_HIPOTECA;
					acto2Desc = Constants.TIPO_HIPOTECAVOLUNTARIA_DESC;
				}
				if(validacoes.isCancelamentoHipoteca()){
					acto2 = Constants.ACTO_CANCELAMENTOHIPOTECA;
					acto2Desc = Constants.TIPO_CANCELAMENTOHIPOTECA_DESC;
				}
			
			} else if(validacoes.isLocacao()){
				acto = Constants.ACTO_LOCACAO;
				actoDesc = Constants.TIPO_LOCACAO_DESC;
			
			} else if(validacoes.isExtincaoReserva()){
				acto = Constants.ACTO_EXTINCAORESERVA;
				actoDesc = Constants.TIPO_EXTINCAORESERVA_DESC;
			
			} else if(validacoes.isExtincaoLocacao()){
				acto = Constants.ACTO_EXTINCAOLOCACAO;
				actoDesc = Constants.TIPO_EXTINCAOLOCACAO_DESC;
			
			} else if(validacoes.isAlteracaoNomeMorada()){
				if(validacoes.isAlteracaoMorada()){
					acto = Constants.ACTO_ALTERACAOMORADA;
					actoDesc = Constants.TIPO_ALTERACAOMORADA_DESC;
					if(validacoes.isAlteracaoNome()){
						acto2 = Constants.ACTO_ALTERACAONOME;
						acto2Desc = Constants.TIPO_ALTERACAONOME_DESC;
					}
				} else {
					acto = Constants.ACTO_ALTERACAONOME;
					actoDesc = Constants.TIPO_ALTERACAONOME_MORADA_DESC;
				}
				
			} else if(validacoes.isTransmissaoLocatario() || validacoes.isTransmissaoLocador()){
				acto = Constants.ACTO_TRANSMISSAOLOCACAO;
				actoDesc = Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC;
				if(validacoes.isTransmissaoLocador()){
					actoDesc = Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC;
				}
			
			} else if(validacoes.isAlteracaoLocacao()){
				acto = Constants.ACTO_ALTERACAOLOCACAO;
				actoDesc = Constants.TIPO_ALTERACAOLOCACAO_DESC;
			} else if(validacoes.isHipotecaLegal() || validacoes.isHipotecaJudicial() || validacoes.isHipotecaVoluntaria()){
				acto = Constants.ACTO_HIPOTECA;
				if(validacoes.isHipotecaLegal())
					actoDesc = Constants.TIPO_HIPOTECALEGAL_DESC;
				if(validacoes.isHipotecaJudicial())
					actoDesc = Constants.TIPO_HIPOTECAJUDICIAL_DESC;
				if(validacoes.isHipotecaVoluntaria())
					actoDesc = Constants.TIPO_HIPOTECAVOLUNTARIA_DESC;
			
			} else if(validacoes.isCancelamentoHipoteca()){
				acto = Constants.ACTO_CANCELAMENTOHIPOTECA;
				actoDesc = Constants.TIPO_CANCELAMENTOHIPOTECA_DESC;
			
			} else if(validacoes.isTransmissaoDoacao()){
				acto = Constants.ACTO_COMPRAVENDA;
				actoDesc = Constants.TIPO_TRANSMISSAODOACAO_DESC;
				rev = Constants.REVENDEDOR_NENHUM;
			
			} else if(validacoes.isTransmissaoPartilhaHeranca()){
				acto = Constants.ACTO_TRANSMISSAOPARTILHAHERANCA;
				actoDesc = Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC;
			
			} else if(validacoes.isTransmissaoPartilhaDivorcio()){
				acto = Constants.ACTO_COMPRAVENDA;
				actoDesc = Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC;
			
			} else if(validacoes.isSegundaViaMatricula()){
				acto = Constants.ACTO_SEGUNDAVIAMATRICULA;
				actoDesc = Constants.TIPO_SEGUNDAVIAMATRICULA_DESC;
				rev = Constants.REVENDEDOR_NENHUM;
			
			} else if(validacoes.isRegistoAccao()){
				acto = Constants.ACTO_REGISTOACCAO;
				actoDesc = Constants.TIPO_REGISTOACCAO_DESC;
			
			} else if(validacoes.isCancelamentoRegistoAccao()){
				acto = Constants.ACTO_CANCELAMENTOREGISTOACCAO;
				actoDesc = Constants.TIPO_CANCELAMENTOREGISTOACCAO_DESC;
			
			} else if(validacoes.isDecisaoJudicial()){
				acto = Constants.ACTO_REGISTOACCAO;
				actoDesc = Constants.TIPO_DECISAOJUDICIAL_DESC;
			
			} else if(validacoes.isCancelamentoPenhora()){
				acto = Constants.ACTO_CANCELAMENTOPENHORA;
				actoDesc = Constants.TIPO_CANCELAMENTOPENHORA_DESC;
			
			} else if(validacoes.isTransmissaoFusao()){
				acto = Constants.ACTO_COMPRAVENDA;
				actoDesc = Constants.TIPO_TRANSMISSAOFUSAO_DESC;
                                
                        } else if(validacoes.isTransferenciaPropriedadeEspecial()){ 
                                acto = Constants.ACTO_TRANSFERENCIAPROPRIEDADEESPECIAL;
                                actoDesc = Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL_DESC;
                                                        
			} else if(validacoes.isCertificadoMatriculaEspecial()){
                                acto = Constants.ACTO_CERTIFICADOMATRICULAESPECIAL;
                                actoDesc = Constants.TIPO_CERTIFICADOMATRICULAESPECIAL_DESC;
                                rev = Constants.REVENDEDOR_NENHUM;     
                                
                        } else if (validacoes.isTransferenciaPropriedadeALD()){
                                acto = Constants.ACTO_COMPRAVENDAALDESPECIAL;
                                actoDesc = Constants.TIPO_COMPRAVENDA_ALDESPECIAL_DESC;
                                rev = Constants.REVENDEDOR_NENHUM;     
                        } 
			
			//primeiro Acto			
			if(!acto.equals("")){
				
				//Reduçao de preços nos Actos dos Revendedores				
				if((Constants.REVENDEDOR_AMBOS.equals(rev) || Constants.REVENDEDOR_VENDEDOR.equals(rev))
						&& (validacoes.isCompravenda() || validacoes.isTransmissaoFusao())){
				
					//acto Compra e Venda e revendedor é sujeito passivo
					int num_dias = Integer.parseInt(props.getPropertyValue("AO_DIAS_PERDABENEFICIO"));
					if(validacoes.isLocacao()){
						num_dias = Integer.parseInt(props.getPropertyValue("AO_DIAS_PERDABENEFICIO_LOCACAO"));
					}
					if(validacoes.isHipotecaVoluntaria()){
						num_dias = Integer.parseInt(props.getPropertyValue("AO_DIAS_PERDABENEFICIO_COMPRAVENDA_HIPOTECAVOLUNTARIA"));
					}
					
					if(isPerdaBeneficio(pedido.getDataNegocio(), num_dias)){
						rev = Constants.REVENDEDOR_NENHUM;
					}
				}
                                
                                Date dataNegocio=null,dataPedido=null;                                                                    
                                
                                if (validacoes.isTransferenciaPropriedadeEspecial()){                                                       
                                        try{
                                                                    
                                            String c = Constants.REVENDEDOR_NENHUM;
                                                             
                                             dataNegocio = DateUtils.parseDate(props.getPropertyValue("AO_DATA_NEGOCIO_RPE_BONUS"),new String[]{DatePattern.DATE.toString()});
                                             dataPedido = DateUtils.parseDate(props.getPropertyValue("AO_DATA_PEDIDO_RPE_BONUS"),  new String[]{DatePattern.DATE.toString()});                                                              
                                                             
                                            if (DateUtils.truncate(new Date(),Calendar.DATE).compareTo(dataPedido) <= 0 &&
                                                    pedido.getDataNegocio().compareTo(dataNegocio) <= 0){
                                                        c = Constants.REVENDEDOR_VENDEDOR;
                                            }                                                                      
                                                                                    
                                            mensagemErro = Utils.validaMatriculaObtemImposto(pedido, acto, c, false);                                                              
                                                             
                                        }catch(ParseException parseEx){
                                            mensagemErro = "error.message50";
                                        }
                                        
                                }else if(validacoes.isTransferenciaPropriedadeALD()){                                    
                                        try {
                                    
                                            dataNegocio = DateUtils.parseDate(props.getPropertyValue("AO_DATA_NEGOCIO_RLE"),new String[]{DatePattern.DATE.toString()});
                                            dataPedido = DateUtils.parseDate(props.getPropertyValue("AO_DATA_PEDIDO_RLE"),  new String[]{DatePattern.DATE.toString()});
                                            
                                            //Se (dataPedido <= AO_DATA_PEDIDO_RLE) e (dataFacto <= AO_DATA_NEGOCIO_RLE)   
                                            if (!(DateUtils.truncate(new Date(),Calendar.DATE).compareTo(dataPedido) <= 0 &&
                                                    pedido.getDataNegocio().compareTo(dataNegocio) <= 0)){
                                             
                                                acto = Constants.ACTO_COMPRAVENDA;                                                
                                                
                                                //se for revendedor
                                                if(Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo()) &&
                                                        !isPerdaBeneficio(pedido.getDataNegocio(), Integer.parseInt(props.getPropertyValue("AO_DIAS_PERDABENEFICIO")))){
                                                    rev = Constants.REVENDEDOR_VENDEDOR;
                                                }                                          
                                               
                                            }
                                            
                                            mensagemErro = Utils.validaMatriculaObtemImposto(pedido, acto, rev, false);        
                                    
                                        } catch (ParseException ex) {
                                            mensagemErro = "error.message50";
                                        }                                       
                                                               
                                } else{
                                        mensagemErro = Utils.validaMatriculaObtemImposto(pedido, acto, rev, false);
                                }
                                
                                // artigos development
                                VehicleType.set(acto, acto2, rev, pedido);                    
                       
                                if(mensagemErro.equals("")){
                                    
					double emolumento = Double.parseDouble(pedido.getValor().toString());
					double impostoSelo = Double.parseDouble(pedido.getValorImpostoSelo().toString());
					double multa = 0;
					double valorTotal = 0;
					double urgencia = 0;
					double temp = 0;
					String isencao = pedido.getIsencaoPagamento();
					boolean descontoOnlineAplicavel = true;
					
					// Pedido de 2a via nao e acto de registo pelo que nao tem desconto.
					if(validacoes.isSegundaViaMatricula()) {
						descontoOnlineAplicavel = false;
					}

					Date data = null;
					if(pedido.getDataNegocio()!=null){
						data = pedido.getDataNegocio();
					} else if(pedido.getDataContrato()!=null){
						data = pedido.getDataContrato();
					}
					if(data != null){                                         
                                                
                                                Date today = new Date();
						long days = (today.getTime()-data.getTime())/1000/60/60/24;
                                                
                                                boolean applyFine = false;                                              
                                                                                                
                                                if(days > Integer.parseInt(props.getPropertyValue("AO_DIAS_AGRAVAMENTO"))){
                                                    if(validacoes.isTransferenciaPropriedadeALD() &&
                                                            !(DateUtils.truncate(new Date(),Calendar.DATE).compareTo(dataPedido) <= 0 && pedido.getDataNegocio().compareTo(dataNegocio) <= 0)){                                                            
                                                                applyFine = true;
                                                    }else if(!validacoes.isTransferenciaPropriedadeEspecial() && !validacoes.isTransferenciaPropriedadeALD()){
                                                                applyFine = true;
                                                    }
                                                }                                                
                                                
                                                if(applyFine){
                                                     multa = Utils.roundToDecimals(emolumento * emolParams.get("AO_MULTA"), 2);
                                                }                                             
                                                                                         
                                        }
					
					double reducao = 0.0;
					
					if("N".equals(isencao)){
						pedido.setIsencaoPagamento("N");
						if(descontoOnlineAplicavel) {
							if (Features.agravamentoSemReducao()) {
								reducao = - Utils.roundToDecimals((emolumento) * emolParams.get("AO_REDUCAO"), 2);
							} else {								
								reducao = - Utils.roundToDecimals((emolumento + multa) * emolParams.get("AO_REDUCAO"), 2);
							}
						}
					}else{
						pedido.setIsencaoPagamento("S");
					}
									
					temp = emolumento + reducao + multa + urgencia;
					if(temp < 0){
						temp = 0;
					}
					
					valorTotal = Utils.roundToDecimals((impostoSelo + temp),1);
					
					pedido.setValorTotal(valorTotal);
					pedido.setValorAgravamento(multa);
					pedido.setValorReducao(reducao);
					pedido.setValorUrgencia(urgencia);
				
				} else {
					pedido.setValor(null);
					pedido.setValorImpostoSelo(null);
					pedido.setValorTotal(null);
					pedido.setValorAgravamento(null);
					pedido.setValorReducao(null);
					pedido.setValorUrgencia(null);
				}
			}
			
			//segundo Acto			
			if(!acto2.equals("") && mensagemErro.equals("")){
				pedido2.setMatricula(pedido.getMatricula());
				pedido2.setDataNegocio(pedido.getDataNegocio());
				pedido2.setDataContrato(pedido.getDataContrato());
				
				if(validacoes.isAlteracaoNome()){
					pedido2.setValorImpostoSelo(0D);
					pedido2.setValorTotal(pedido2.getValorImpostoSelo());
				
				} else {
					
					mensagemErro = Utils.validaMatriculaObtemImposto(pedido2, acto2, rev, false);
                                        
                                        // artigos development
                                        //VehicleType.set(acto, acto2, rev, pedido2); 
					
					if(mensagemErro.equals("")){
						double emolumento = Double.parseDouble(pedido2.getValor().toString());
						double impostoSelo = Double.parseDouble(pedido2.getValorImpostoSelo().toString());
						// TODO: No futuro alterar webservice para suportar bonus neste acto e  
						// remover o bloco seguinte
						if(validacoes.isReserva() || ((new Date()).after(oldRulesDatelimit) && validacoes.isExtincaoReserva())){
							emolumento = Utils.roundToDecimals(emolumento * emolParams.get("AO_REDUCAO_RESERVA"), 2);
							impostoSelo = 0.0;
							pedido2.setValor(emolumento);
							pedido2.setValorImpostoSelo(impostoSelo);
						}
						double multa = 0;
						double valorTotal = 0;
						double urgencia = 0;
						double temp = 0;
						String isencao = pedido2.getIsencaoPagamento();
						
						if(!(acto2.equals(Constants.ACTO_COMPRAVENDA) && validacoes.isExtincaoReserva()) // o mesmo que !acto2.equals(Constants.ACTO_EXTINCAORESERVA)
								&& !acto2.equals(Constants.ACTO_EXTINCAORESERVA)
								&& !acto2.equals(Constants.ACTO_EXTINCAOLOCACAO) 
								&& !acto2.equals(Constants.ACTO_HIPOTECA) && !acto2.equals(Constants.ACTO_CANCELAMENTOHIPOTECA)){
							
							Date data = null;
							if(pedido2.getDataNegocio()!=null){
								data = pedido2.getDataNegocio();
							}
							if(pedido2.getDataContrato()!=null){
								data = pedido2.getDataContrato();
							}
							if(data!=null){
								Date today = new Date();
								long days = (today.getTime()-data.getTime())/1000/60/60/24;
								
								if(days > Integer.parseInt(props.getPropertyValue("AO_DIAS_AGRAVAMENTO"))){
									multa = Utils.roundToDecimals(emolumento * emolParams.get("AO_MULTA"),2);
								}
							}
						}
						
						double reducao = 0.0;
						
						if("N".equals(isencao)){
							pedido2.setIsencaoPagamento("N");
							if (Features.agravamentoSemReducao()) {
								reducao = - Utils.roundToDecimals((emolumento) * emolParams.get("AO_REDUCAO"), 2);
							} else {
								reducao = - Utils.roundToDecimals((emolumento + multa) * emolParams.get("AO_REDUCAO"), 2);
							}
						}else{
							pedido2.setIsencaoPagamento("S");
						}
										
						temp = emolumento + reducao + multa + urgencia;
						if(temp < 0){
							temp = 0;
						}
						
						valorTotal = Utils.roundToDecimals((impostoSelo + temp),1);
						
						pedido2.setValorTotal(valorTotal);
						pedido2.setValorAgravamento(multa);
						pedido2.setValorReducao(reducao);
						pedido2.setValorUrgencia(urgencia);			
					
					}  else {
						pedido2.setValor(null);
						pedido2.setValorImpostoSelo(null);
						pedido2.setValorTotal(null);
						pedido2.setValorAgravamento(null);
						pedido2.setValorReducao(null);
						pedido2.setValorUrgencia(null);
					}
				}
			}			
			
		}
		
		if(!"".equals(mensagemErro)){
			request.setAttribute("mensagemErro", "error.message40");
			return "/Certificados/registoPedido3.jsp";
		}
		
		
                             // declaratations   
                             if (request.getParameterMap().containsKey("checkDeclararations")){
                                    mensagemErro = checkDeclarations(request, validacoes, pedido, certificado, docs);
                                    if (StringUtils.isEmpty(mensagemErro)){                 
                                            request.setAttribute("checkedDeclarations", true);
                                            return RegistoPedido5Command.execute(request, response);
                                    }                                   
                                    request.setAttribute("mensagemErro",mensagemErro);                                         
                             }                             
                             
                             session.setAttribute("pedido",pedido);
                             session.setAttribute("pedido2",pedido2);		
                             request.setAttribute("listaDocumentos",getDocumentos(docs));
                             request.setAttribute("actoDesc",actoDesc);
                             request.setAttribute("acto2Desc",acto2Desc);
                             request.setAttribute("mensagemErro",mensagemErro);
	
                            return "/Certificados/registoPedido4.jsp";		
	}
	
	public static String getDocumentos(ArrayList<VoDocumentos> docs){
		String resultado = "";
		if(docs.size()>0){
			for(int i=0;docs!=null && i<docs.size();i++){
				VoDocumentos doc = new VoDocumentos();
				doc = (VoDocumentos)docs.get(i);
				resultado += "<tr>" +
							"<td><a href='CertificadosController?action=download&tipo=file&id="+i+"&VO=1'>"+doc.getNome()+"</a></td>" + 
							"</tr>";
			}
		}
		return resultado;
	}
	
	private static boolean isPerdaBeneficio(Date dataNegocio, int num_dias){
		
		Calendar cal = Calendar.getInstance();
		cal.setTime(dataNegocio);
		
		if(num_dias == Integer.parseInt(props.getPropertyValue("AO_DIAS_PERDABENEFICIO_LOCACAO")) ||
		   num_dias == Integer.parseInt(props.getPropertyValue("AO_DIAS_PERDABENEFICIO_COMPRAVENDA_HIPOTECAVOLUNTARIA"))){
			//contam feriados e fins de semana
			cal.add(Calendar.DATE, num_dias+1);
			
		} else {
			BusinessPesquisas bp = new BusinessPesquisas();
			List<Feriados> listaFeriados= bp.obtemFeriadosNacionais();
			
			int contador = 0;
			while(contador < (num_dias + 1)){
				cal.add(Calendar.DATE, 1);
				
				int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);			
				if(dayOfWeek!=Calendar.SATURDAY && dayOfWeek!=Calendar.SUNDAY
						&& !Utils.isFeriado(cal.getTime(), listaFeriados)) {
					contador++;
				}			
			}
		}
		
		if(new Date().after(cal.getTime())){
			return true;
		}
				
		return false;
	}
        
               private static String checkDeclarations(HttpServletRequest request,Validacoes validacoes,VoPedidosRegisto pedido, Certificado certificado, List<VoDocumentos> docs){                  
                    if (validacoes.isTransferenciaPropriedadeEspecial()){  
                            pedido.setCelebracaoContrato(request.getParameter("hasContrato") != null);
                            pedido.setNoTrasmissaoPropriedade(request.getParameter("noDocs") != null);
                            pedido.setRequerenteIdoneidade(request.getParameter("requerenteIdoneidade") != null);
                            if (!Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())
                                    ? (docs.isEmpty() ? !(pedido.isCelebracaoContrato() && pedido.isNoTrasmissaoPropriedade() && pedido.isRequerenteIdoneidade()) : !(pedido.isRequerenteIdoneidade() && pedido.isCelebracaoContrato()))
                                    : (!(pedido.isRequerenteIdoneidade() && pedido.isCelebracaoContrato()))){
                                            return "error.message87";
                            }                           
                    }else if(validacoes.isCertificadoMatriculaEspecial()){
                            pedido.setVeiculoOwner(request.getParameter("veiculoOwner") != null);
                            pedido.setRequerenteIdoneidade(request.getParameter("declaranteIdoneidade") != null);   
                            if (!(pedido.isVeiculoOwner() && pedido.isRequerenteIdoneidade())){
                                        return "error.message87";
                            }
                    /*}else if(validacoes.isTransferenciaPropriedadeALD()){
                            pedido.setCelebracaoContrato(request.getParameter("hasContrato") != null);                            
                            if(!pedido.isCelebracaoContrato()){
                                        return "error.message87";
                            }*/
                    }
                    return "";
              }     
}
