package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.Features;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.NifUser;
import novabase.itij.autoonline.bean.Validacoes;
import novabase.itij.autoonline.business.BusinessCertificadoMatricula;
import novabase.itij.autoonline.business.BusinessValidation;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;
import novabase.itij.autoonline.data.VoSuprimentos;
import novabase.itij.autoonline.web.CertificadosController;
import novabase.itij.autoonline.web.ConservatoriasController;

import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.certificado.Certificado;
import autoonline.exception.AutoOnlineException;
import autoonline.pedido.Operacoes;
import edu.emory.mathcs.backport.java.util.Collections;
import novabase.itij.autoonline.data.VoSuprimentos.VoSuprimentosList;

@SuppressWarnings("deprecation")
public class PedidoDetalheResumidoCommand {

	private static Logger logger = Logger.getLogger(PedidoDetalheResumidoCommand.class);
	private static AppProperties props = new AppProperties();
			
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Certificados/pedidosDetalheResumido.jsp";
		boolean bErro = false;
		String controlador = "";
		
		HttpSession session = request.getSession();
		
		// cria o timestamp
		String timestamp = Long.toString(new Date().getTime());
		request.setAttribute("requestTimestamp", timestamp);
		session.setAttribute("sessionTimestamp", timestamp);
		
		Certificado certificado = (session.getAttribute("certificado")==null)?null:(Certificado)session.getAttribute("certificado");
		NifUser nifUser = (NifUser) session.getAttribute("NifUser");
		String codConservatoria = (session.getAttribute("entidade")==null)?"":(String)session.getAttribute("entidade");
		if ((request.getAttribute("gestaoArquivo")!= null) && (((String)request.getAttribute("gestaoArquivo")).equals("true"))){
			codConservatoria = "";
		}
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
				
		if(nifUser!=null){
			return PedidoDetalheCommand.execute(request, response);
		} else if(certificado!=null){
			CertificadosController.removeSessionsDetalhe(request, response);
			controlador = "CertificadosController";
		} else {
			ConservatoriasController.removeSessionsDetalhe(request, response);
			controlador = "ConservatoriasController";
		} 			
		
		String numPedido=(request.getParameter("numPedido")==null)?"":(String)request.getParameter("numPedido");
		if(numPedido.equals("")){	//vem do registoPedido5Command
			numPedido = (request.getAttribute("numPedido")==null)?"":(String)request.getAttribute("numPedido");
		}
		
		//valida permissoes para os certificados
		if(certificado!=null && !validaPermissao(numPedido, certificado, bErro)){
			CertificadosController.removeSessions(request, response);
			return "/Certificados/ServicosOnline.jsp";		
		}		
		
		List<VoPedidosRegisto> pedidos = new ArrayList<VoPedidosRegisto>();
		VoPedidosRegisto pedido = null;
		VoPedidosRegisto pedido2 = null;
		Operacoes op = new Operacoes();
		try{
			pedidos = op.obtemDetalhePedidos(numPedido, "", codConservatoria, perfil);
			
			// Significa que utilizadores de conservatória andam a tentar ver pedidos que não devem
			if(pedidos == null || pedidos.size() == 0) {
				if(!"".equals(codConservatoria)) {
					
					logger.error("O utilizador tentou aceder a um pedido ao qual não tem permissões Utilizador: " + session.getAttribute("login") + " e num_pedido: " + numPedido);
					return PedidosConsultaAllCommand.executeBack(request, response);
				}
			}
			// Significa que utilizadores de IMTT andam a tentar ver pedidos que não devem
			if(Constants.PERFIL_IMTT.equals(perfil) && !Constants.TIPO_APREENSAO.equals(pedidos.get(0).getTipoPedido())){	
				logger.error("O utilizador tentou aceder a um pedido ao qual não tem permissões Utilizador: " + session.getAttribute("login") + " e num_pedido: " + numPedido);
				
				return PedidosConsultaAllCommand.executeBack(request, response);
			}
			
			pedido = pedidos.get(0);
			if(pedidos.size()==2){
				pedido2 = pedidos.get(1);
			
				// se existem 2 pedidos, o pedidoActo1 é o de 'compra e venda'
				// necessario para o detalhe do backoffice...
				if (pedido.getTipoPedido().equals(Constants.TIPO_COMPRAVENDA)){
					pedido2 = pedidos.get(1);
				}
				else{
					pedido = pedidos.get(1);
					pedido2 = pedidos.get(0);
				}
			}
			
		}catch(Exception e){
			logger.error(e.getMessage(),e);
			bErro = true;
		}			
		if(bErro || pedido.getNumPedido().equals("")) {
			return ErrorPageCommand.execute(request,response);
		
		} else {
			// Para o detalhe do Arquivo, é necessária a mesma info dos restantes pedidos
			if (request.getAttribute("gestaoArquivo")==null){
				//pedido transitorio, certidao, penhora e apreensao - redirecciona para detalhe diferente
				if(Constants.TIPO_TRANSITORIO.equals(pedido.getTipoPedido()) || Constants.TIPO_APREENSAO.equals(pedido.getTipoPedido()) || Constants.TIPO_CERTIDAOONLINE.equals(pedido.getTipoPedido()) || Constants.TIPO_PENHORA.equals(pedido.getTipoPedido())){
					return PedidoDetalheCommand.execute(request, response);			
				}
			}
			
			session.setAttribute("pedido", pedido);
			session.setAttribute("pedido2", pedido2);
			List<VoIntervenientes> intervenientes = pedido.getPedidoToIntervenientes();
			Validacoes validacoes = new Validacoes();
			
			VoRefMbPedido refMb = pedido.getPedidoToRefMb(); 
			if(refMb == null) {
				refMb = new VoRefMbPedido();
			}	
			session.setAttribute("refMb", refMb);
			
			Iterator<VoIntervenientes> it = intervenientes.iterator();
			
			while(it.hasNext()) {
				VoIntervenientes i = it.next();
				
				if(i.getQualidade().equals(Constants.INTERV_SUJACTIVO) || i.getQualidade().equals(Constants.INTERV_COMPRADOR)) {
					session.setAttribute("intervSujA", i);	
					validacoes.setSujA(true);
					
				} else if(i.getQualidade().equals(Constants.INTERV_SUJPASSIVO) || i.getQualidade().equals(Constants.INTERV_VENDEDOR)) {
					session.setAttribute("intervSujP", i);
					validacoes.setSujP(true);
					
				} else if(i.getQualidade().equals(Constants.INTERV_SUJLOCATARIO)) {
					session.setAttribute("intervSujL", i);
					validacoes.setSujL(true);
					
				} else if(i.getQualidade().equals(Constants.INTERV_SUJUTILIZADOR) || i.getQualidade().equals(Constants.INTERV_UTILIZADOR)) {
					session.setAttribute("intervSujU", i);
					validacoes.setSujU(true);
					
				} else if(i.getQualidade().equals(Constants.INTERV_SUJREPACTIVO) || i.getQualidade().equals(Constants.INTERV_REPCOMPRADOR)) {
					session.setAttribute("intervRepA", i);
					
					validacoes.setRepA(true);
					if(i.getIdCertificado()!=null && certificado!=null && certificado.getDbID().equals(i.getIdCertificado().toString())){
						validacoes.setRepAcert(true);
					}
				} else if(i.getQualidade().equals(Constants.INTERV_SUJREPPASSIVO) || i.getQualidade().equals(Constants.INTERV_REPVENDEDOR)) {
					session.setAttribute("intervRepP", i);
					
					validacoes.setRepP(true);
					if(i.getIdCertificado()!=null && certificado!=null && certificado.getDbID().equals(i.getIdCertificado().toString())){
						validacoes.setRepPcert(true);
					}
				} else if(i.getQualidade().equals(Constants.INTERV_SUJREPLOCATARIO)) {
					session.setAttribute("intervRepL", i);
					
					validacoes.setRepL(true);
					if(i.getIdCertificado()!=null && certificado!=null && certificado.getDbID().equals(i.getIdCertificado().toString())){
						validacoes.setRepLcert(true);
					}
				}				
			}
			
			String listaDocumentos = "";
			for(int i=0; pedido.getPedidoToDocumentos() != null && i < pedido.getPedidoToDocumentos().size(); i++){
				if("Novo".equals(((VoDocumentos) pedido.getPedidoToDocumentos().get(i)).getEstado())){
					listaDocumentos += "<tr>" +
										"<td><a href=\""+controlador+"?action=download&tipo=file&id="+i+"&numPedido=" + pedido.getNumPedido() + "&VO=1\">"+ 
										((VoDocumentos) pedido.getPedidoToDocumentos().get(i)).getNome()+"</a></td>" +
										"</tr>";
				}
			}
			request.setAttribute("listaDocumentos", listaDocumentos);
			if(pedido.getPedidoToDocumentos()!=null && pedido.getPedidoToDocumentos().size()>0){
				ArrayList<VoDocumentos> docs = new ArrayList<VoDocumentos>();
				Iterator<VoDocumentos> it2 = pedido.getPedidoToDocumentos().iterator();
				while(it2.hasNext()) {
					VoDocumentos i = it2.next();					
					docs.add(i);
				}
				session.setAttribute("docs", docs);
			}
			
			String listaSuprimentos="",listaComplementos = "";
			final VoSuprimentosList suprimentosPedidos = new VoSuprimentosList();
			if(pedido.getPedidoToSuprimentos() != null) {
				suprimentosPedidos.addAll(pedido.getPedidoToSuprimentos());
                        }
			if(pedido2 != null && pedido2.getPedidoToSuprimentos() != null) {
				suprimentosPedidos.addAll(pedido2.getPedidoToSuprimentos());
			}
			Collections.sort(suprimentosPedidos, new Comparator<VoSuprimentos>() {
				@Override
				public int compare(VoSuprimentos sup1, VoSuprimentos sup2) {
					return sup2.getCriadoEm().compareTo(sup1.getCriadoEm());
				}
			});
                        
                        for (final VoPedidosRegisto suprimento : suprimentosPedidos.getSuprimentos()){
                            listaSuprimentos += "<tr>" +
							"<td>" + suprimento.getNumPedido() + "</td>" +
							"<td>" + Apr.date(suprimento.getDataPedido()) + "</td>" +
							"<td>" + suprimento.getComentarios() + "</td>" +
							"<td>" + suprimento.getEstadoAprTrd((String)session.getAttribute("language")) + "</td>" +
							"<td style=\"text-align:center\"><a href=\"CertificadosController?action=verregistocomprovativo&requestTimestamp=" + 
							timestamp + "&numPedido=" + suprimento.getNumPedido() + "&tipo=sup" +
							"\" target=\"_blank\">" + Apr.getI18nText("pedido.comprovativo", request) + 
							"</a></td>" +
						"</tr>";                            
                        }
                        
                        for (final VoPedidosRegisto complemento : suprimentosPedidos.getComplementos()){
                            listaComplementos += "<tr>" +
							"<td>" + complemento.getNumPedido() + "</td>" +
							"<td>" + Apr.date(complemento.getDataPedido()) + "</td>" +
							"<td>" + Apr.value(Apr.substringComment(complemento)) + "</td>" +
							"<td>" + complemento.getEstadoAprTrd((String)session.getAttribute("language")) + "</td>" +
							"<td style=\"text-align:center\"><a href=\"CertificadosController?action=verregistocomprovativo&requestTimestamp=" + 
							timestamp + "&numPedido=" + complemento.getNumPedido() + "&tipo=cmp" +
							"\" target=\"_blank\">" + Apr.getI18nText("pedido.comprovativo", request) + 
							"</a></td>" +
						"</tr>";                            
                        }
			
                     
                        request.setAttribute("listaSuprimentos", listaSuprimentos);
                        request.setAttribute("listaComplementos", listaComplementos);
                        

                        final boolean isDocRaw = certificado == null 
                                ? false 
                                : (Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo()) 
                                ? (pedido.getDocConfirmacao() != null ? pedido.getDocConfirmacao().equals(certificado.getDocumentoUtilizadorRaw().substring(0,8)) : false)                                
                                : false);
			
			if(("V").equals(pedido.getConfirmacaoOnline()) && certificado!=null && certificado.getTipo().equals(pedido.getTipoConfirmacao()) 
                                && (certificado.getDocumentoUtilizador().equals(pedido.getDocConfirmacao()) || isDocRaw)
                                ){
				request.setAttribute("docconfirmacao", "S");
			}
                        
                        //validacoes para o comprovativo
			if(pedido2==null){
				if(Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido())){
					validacoes.setCompravenda(true);
				
				} else if(Constants.TIPO_LOCACAO.equals(pedido.getTipoPedido())){
					validacoes.setLocacao(true);
					if(certificado!=null && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
						validacoes.setRepPDisabled(true);
					}
					
				} else if(Constants.TIPO_EXTINCAORESERVA.equals(pedido.getTipoPedido())){
					validacoes.setExtincaoReserva(true);
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}			
				
				} else if(Constants.TIPO_EXTINCAOLOCACAO.equals(pedido.getTipoPedido())){
					validacoes.setExtincaoLocacao(true);
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
				
				} else if(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO.equals(pedido.getTipoPedido())){
					validacoes.setTransmissaoLocatario(true);
					if(certificado!=null && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					validacoes.setSujUDisabled(true);
				
				} else if(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR.equals(pedido.getTipoPedido())){
					validacoes.setTransmissaoLocador(true);
					if(certificado!=null && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					validacoes.setSujUDisabled(true);
				
				} else if(Constants.TIPO_ALTERACAOLOCACAO.equals(pedido.getTipoPedido())){
					validacoes.setAlteracaoLocacao(true);
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					validacoes.setSujUDisabled(true);
				
				} else if(Constants.TIPO_ALTERACAOMORADA.equals(pedido.getTipoPedido())){
					validacoes.setAlteracaoNomeMorada(true);
					validacoes.setAlteracaoMorada(true);
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					validacoes.setSujUDisabled(true);
				
				} else if(Constants.TIPO_ALTERACAONOME.equals(pedido.getTipoPedido())){
					validacoes.setAlteracaoNomeMorada(true);
					validacoes.setAlteracaoNome(true);
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					validacoes.setSujUDisabled(true);
				
				} else if(Constants.TIPO_CANCELAMENTOMATRICULA.equals(pedido.getTipoPedido())){
					validacoes.setCancelamentoMatricula(true);
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					validacoes.setSujUDisabled(true);				
					
				} else if(Constants.TIPO_HIPOTECALEGAL.equals(pedido.getTipoPedido()) ||
						  Constants.TIPO_HIPOTECAJUDICIAL.equals(pedido.getTipoPedido()) ||
						  Constants.TIPO_HIPOTECAVOLUNTARIA.equals(pedido.getTipoPedido())){
					
					if (Constants.TIPO_HIPOTECALEGAL.equals(pedido.getTipoPedido()))
						validacoes.setHipotecaLegal(true);
					if (Constants.TIPO_HIPOTECAJUDICIAL.equals(pedido.getTipoPedido()))
						validacoes.setHipotecaJudicial(true);
					if (Constants.TIPO_HIPOTECAVOLUNTARIA.equals(pedido.getTipoPedido()))
						validacoes.setHipotecaVoluntaria(true);
					
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
			
				} else if(Constants.TIPO_CANCELAMENTOHIPOTECA.equals(pedido.getTipoPedido())){
					validacoes.setCancelamentoHipoteca(true);
					
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
			
				} else if(Constants.TIPO_TRANSMISSAODOACAO.equals(pedido.getTipoPedido())){
					validacoes.setTransmissaoDoacao(true);
		
				} else if(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA.equals(pedido.getTipoPedido())){
					validacoes.setTransmissaoPartilhaHeranca(true);
					
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
			
				} else if(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO.equals(pedido.getTipoPedido())){
					validacoes.setTransmissaoPartilhaDivorcio(true);
					
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					
				} else if(Constants.TIPO_SEGUNDAVIAMATRICULA.equals(pedido.getTipoPedido())){
					validacoes.setSegundaViaMatricula(true);

					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					validacoes.setSujUDisabled(true);
					
				} else if(Constants.TIPO_REGISTOACCAO.equals(pedido.getTipoPedido())){
					validacoes.setRegistoAccao(true);
					
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					
				} else if(Constants.TIPO_CANCELAMENTOREGISTOACCAO.equals(pedido.getTipoPedido())){
					validacoes.setCancelamentoRegistoAccao(true);
					
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
			
				} else if(Constants.TIPO_DECISAOJUDICIAL.equals(pedido.getTipoPedido())){
					validacoes.setDecisaoJudicial(true);
					
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}			
				
				} else if(Constants.TIPO_CANCELAMENTOPENHORA.equals(pedido.getTipoPedido())){
					validacoes.setCancelamentoPenhora(true);
					
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
			
				} else if(Constants.TIPO_TRANSMISSAOFUSAO.equals(pedido.getTipoPedido())){
					validacoes.setTransmissaoFusao(true);
					
                                }else if(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL.equals(pedido.getTipoPedido())){
                                        validacoes.setTransferenciaPropriedadeEspecial(true);
                                            
                                }else if(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL.equals(pedido.getTipoPedido())){
                                        validacoes.setCertificadoMatriculaEspecial(true);
                                                                        
                                        if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
                                                validacoes.setRepADisabled(true);
                                        }
                                        validacoes.setSujUDisabled(true);                                                                        
                                }else if(Constants.TIPO_COMPRAVENDA_ALDESPECIAL.equals(pedido.getTipoPedido())){
                                                
                                        validacoes.setTransferenciaPropriedadeALD(true);
                                }
				
				session.setAttribute("descricaoPedido", pedido.getTipoPedidoApr());
				
			} else {
				
				if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_RESERVA.equals(pedido2.getTipoPedido()))
						|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_RESERVA.equals(pedido.getTipoPedido()))){
					validacoes.setCompravenda(true);
					validacoes.setReserva(true);
					if(certificado!=null && Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					if(certificado!=null && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
						validacoes.setRepPDisabled(true);
					}
					session.setAttribute("descricaoPedido", Constants.TIPO_COMPRAVENDA_RESERVA_DESC);
				
				} else if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_LOCACAO.equals(pedido2.getTipoPedido()))
						|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_LOCACAO.equals(pedido.getTipoPedido()))){
					validacoes.setCompravenda(true);
					validacoes.setLocacao(true);
					if(certificado!=null && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
						validacoes.setRepPDisabled(true);
					}
					session.setAttribute("descricaoPedido", Constants.TIPO_COMPRAVENDA_LOCACAO_DESC);
				
				} else if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_EXTINCAORESERVA.equals(pedido2.getTipoPedido()))
						|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_EXTINCAORESERVA.equals(pedido.getTipoPedido()))){
					validacoes.setCompravenda(true);
					validacoes.setExtincaoReserva(true);
					if(certificado!=null && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					session.setAttribute("descricaoPedido", Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA_DESC);
				
				} else if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_EXTINCAOLOCACAO.equals(pedido2.getTipoPedido()))
						|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_EXTINCAOLOCACAO.equals(pedido.getTipoPedido()))){
					validacoes.setCompravenda(true);
					validacoes.setExtincaoLocacao(true);
					if(certificado!=null && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					session.setAttribute("descricaoPedido", Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO_DESC);
				
				} else if((Constants.TIPO_ALTERACAONOME.equals(pedido.getTipoPedido()) && Constants.TIPO_ALTERACAOMORADA.equals(pedido2.getTipoPedido()))
						|| (Constants.TIPO_ALTERACAONOME.equals(pedido2.getTipoPedido()) && Constants.TIPO_ALTERACAOMORADA.equals(pedido.getTipoPedido()))){
					validacoes.setAlteracaoNomeMorada(true);
					validacoes.setAlteracaoMorada(true);
					validacoes.setAlteracaoNome(true);
					if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
						validacoes.setRepADisabled(true);
					}
					validacoes.setSujUDisabled(true);
					session.setAttribute("descricaoPedido", Constants.TIPO_ALTERACAONOME_MORADA_DESC);
				} else if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_HIPOTECAVOLUNTARIA.equals(pedido2.getTipoPedido()))
						|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_HIPOTECAVOLUNTARIA.equals(pedido.getTipoPedido()))){
					validacoes.setCompravenda(true);
					validacoes.setHipotecaVoluntaria(true);

					session.setAttribute("descricaoPedido", Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA_DESC);
				
				} else if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_CANCELAMENTOHIPOTECA.equals(pedido2.getTipoPedido()))
						|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_CANCELAMENTOHIPOTECA.equals(pedido.getTipoPedido()))){
					validacoes.setCompravenda(true);
					validacoes.setCancelamentoHipoteca(true);

					session.setAttribute("descricaoPedido", Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA_DESC);
				
				}			
			
			}		
			
			session.setAttribute("validacoes", validacoes);
			
			BusinessValidation bv = new BusinessValidation();
			String mensagemErro = bv.validaConsistenciaPedido(pedidos);
			if (mensagemErro != null && !mensagemErro.isEmpty())
			{
				request.setAttribute("mensagemErro", mensagemErro);
			}
			
			BusinessCertificadoMatricula bcm = new BusinessCertificadoMatricula();
			String dataEmissao = "";
			try{
				if (bcm.mostrarEstadoOrdemEmissao(pedido, (VoIntervenientes) session.getAttribute("intervRepA")))
				{
					dataEmissao = bcm.obterEstadoOrdemEmissao(pedido);
					if (dataEmissao.isEmpty())
					{
						if (certificado != null)
							request.setAttribute("estadoEmissao", "cm.message2");
						else
							request.setAttribute("estadoEmissao", "Ainda não foi proferida a ordem de emissão do Certificado de Matricula.");
				
					}
					else
					{
						if (certificado != null)
						{
							request.setAttribute("estadoEmissao", "cm.message1");
							request.setAttribute("dataEmissao", dataEmissao);
						}
						else
							request.setAttribute("estadoEmissao", "O Certificado de Matricula foi enviado para impressão na INCM em " + dataEmissao);
					}
				}
			}catch(AutoOnlineException e) {
				if (certificado != null)
					request.setAttribute("estadoEmissao", "error.message76");
				else
					request.setAttribute("estadoEmissao", "error.message76");
			}
		}
		
		if(controlador.equals("ConservatoriasController")){
			return "/Conservatorias/pedidosDetalhe.jsp";
		}
		return page;
	}
	
	public static String executeaprovacao(HttpServletRequest request, HttpServletResponse response) {
	
		
		boolean bErro = false;
		
		HttpSession session = request.getSession();
		Certificado certificado = (session.getAttribute("certificado")==null)?null:(Certificado)session.getAttribute("certificado");
		
		//comparar se existe outro pedido em sessao
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		String numPedido = (request.getParameter("numpedido")==null)?"":(String)request.getParameter("numpedido");
				
		List<VoPedidosRegisto> pedidos = new ArrayList<VoPedidosRegisto>();
		VoPedidosRegisto pedido = new VoPedidosRegisto();
		VoPedidosRegisto pedido2 = new VoPedidosRegisto();
		Operacoes op = new Operacoes(certificado.getDbID());
		try{
			pedidos = op.obtemDetalhePedidos(numPedido, "", "", "");
			pedido = pedidos.get(0);
			//calcula valor da agravamento depois da aprovacao
			preencheAgravamento(pedido);			
			
			if(pedidos.size()==2){
				pedido2 = pedidos.get(1);
				preencheAgravamento(pedido2);
			}
			
		}catch(Exception e){
			logger.error(e.getMessage(),e);
			bErro = true;
		}			
		if(bErro || pedido.getNumPedido().equals("")) {
			return ErrorPageCommand.execute(request,response);
		
		} else {		
			//adesao ao Tribunal Arbitral do Centro de Arbitragem do Sector Automóvel
			if(pedido.getPedidoToCentroArbitral()!=null){
				if(request.getParameter("checkTribunal")!=null){				
					pedido.getPedidoToCentroArbitral().setSujPassivo("S");
				}
			}		
			
			Operacoes opConfirma = new Operacoes(certificado.getDbID());
			try{
				opConfirma.confirmaPedido(pedido, pedido2);
				
			}catch(Exception e){
				logger.error(e.getMessage(),e);
				return ErrorPageCommand.execute(request,response);
			}				
		}
		
		request.setAttribute("tipo", "aprova");
		return PedidosConsultaCertCommand.execute(request, response);
	}
	
	private static boolean validaPermissao(String numPedido, Certificado certificado, boolean bErro) {
		Operacoes op = new Operacoes();
		try{
			return op.validaPermissao(numPedido, certificado);
			
		}catch(Exception e){
			logger.error(e.getMessage(),e);
			bErro = true;
		}		
		return false;
	}
	
	private static void preencheAgravamento(VoPedidosRegisto pedido) throws AutoOnlineException {
		
		Date data = null;
		double emolumento = pedido.getValor();
		double impostoSelo = pedido.getValorImpostoSelo();
		double multa = 0;
		double valorTotal = 0;
		double urgencia = 0;
		double temp = 0;	
		
		Map<String, Double> emolParams = Utils.getParamsEmolumento();
		
		if(!pedido.getTipoPedido().equals(Constants.TIPO_EXTINCAORESERVA) && !pedido.getTipoPedido().equals(Constants.TIPO_EXTINCAOLOCACAO))
		{			
			if(pedido.getTipoPedido().equals(Constants.TIPO_COMPRAVENDA) || pedido.getTipoPedido().equals(Constants.TIPO_RESERVA) || pedido.getTipoPedido().equals(Constants.TIPO_TRANSMISSAODOACAO)){
				data = pedido.getDataNegocio();
			
			} else if(pedido.getTipoPedido().equals(Constants.TIPO_LOCACAO)){
				data = pedido.getDataContrato();
				
			}
			
			if(data!=null)
			{
				Date today = new Date();
				long days = (today.getTime()-data.getTime())/1000/60/60/24;
				
				if(days>Integer.parseInt(props.getPropertyValue("AO_DIAS_AGRAVAMENTO"))){
					multa = Utils.roundToDecimals(emolumento * emolParams.get("AO_MULTA"),2);
				}
			}
			
			double reducao = 0.0;
			
			if(pedido.getIsencaoPagamento() == null || "N".equals(pedido.getIsencaoPagamento())) {
				if (Features.agravamentoSemReducao()) {
					reducao = - Utils.roundToDecimals((emolumento) * emolParams.get("AO_REDUCAO"), 2);
				} else {
					reducao = - Utils.roundToDecimals((emolumento + multa) * emolParams.get("AO_REDUCAO"), 2);
				}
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
		}		
	}
}
