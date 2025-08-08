package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.bean.Validacoes;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;

import novabase.itij.autoonline.web.CertificadosController;
import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.certificado.Certificado;
import autoonline.exception.AutoOnlineException;
import autoonline.pedido.Operacoes;

public class PedidoPrintCommand{

	private static Logger logger = Logger.getLogger(PedidoPrintCommand.class);
			
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Certificados/registoComprovativo.jsp";
		boolean bErro = false;
		
		//CertificadosController.removeSessionsDetalhe(request, response);
		HttpSession session = request.getSession();		
		
		Certificado certificado = (session.getAttribute("certificado") == null) ? null : (Certificado)session.getAttribute("certificado");
		String numPedido = (request.getParameter("numPedido") == null) ? "" : (String)request.getParameter("numPedido");	
		
//		Operacoes op = new Operacoes();
//		if(certificado!=null && !op.validaPermissao(numPedido, certificado)){
//			bErro = true;
//			CertificadosController.removeSessionsDetalhe(request, response);
//			request.setAttribute("mensagemErro", "error.message90");
//		}
		
		List<VoPedidosRegisto> pedidos = null;
		try{
			pedidos = getPedidosList(numPedido);
		}catch(Exception e){
			logger.error(e.getMessage(),e);
			bErro = true;
		}
		
		if(bErro || pedidos == null || pedidos.size()==0 || pedidos.get(0).getNumPedido().equals("")) {
			return ErrorPageCommand.execute(request,response);
		} else {
			setRequestData(request, certificado, pedidos);
		}

		// Testar tipos de pedidos para documentos especiais
		if("pedidoprint".equals(request.getParameter("action"))) {
			request.setAttribute("pedidoDetalhe", pedidos.get(0));
			String tipoPedido = pedidos.get(0).getTipoPedido();
			if(tipoPedido.equals(Constants.TIPO_TRANSITORIO)) {			//printCartaNotificacao
				if(request.getParameter("carta")!=null && "N".equals((String)request.getParameter("carta"))){ //printCartaNotificacao
					VoIntervenientes repComprador = (VoIntervenientes) request.getAttribute("intervRepA");
					VoIntervenientes comprador = (VoIntervenientes) request.getAttribute("intervSujA");
					VoIntervenientes repVendedor = (VoIntervenientes) request.getAttribute("intervRepP");
					VoIntervenientes vendedor = (VoIntervenientes) request.getAttribute("intervSujP");
					
					if((repComprador!= null && repComprador.getIdCertificado()!=null) || comprador.getIdCertificado()!=null){
						request.setAttribute("requerente", comprador);
						request.setAttribute("notificado", vendedor);
					}else if((repVendedor!= null && repVendedor.getIdCertificado()!=null) || vendedor.getIdCertificado()!=null){
						request.setAttribute("requerente", vendedor);
						request.setAttribute("notificado", comprador);
					}
					request.setAttribute("favorecido", comprador);
					page = "/Conservatorias/printCartaNotificacao.jsp";
				} else{
					page = "/Conservatorias/print.jsp";
				}
			
			} else if(tipoPedido.equals(Constants.TIPO_APREENSAO)) {	//printApreensao
				page = "/Conservatorias/printApreensaoLote.jsp";
			} else if(tipoPedido.equals(Constants.TIPO_PENHORA)) {		//printPenhora e printCartaPenhora
				if(request.getParameter("carta")!=null && "P".equals((String)request.getParameter("carta"))){
					page = "/Conservatorias/printCartaPenhora.jsp";
				}
			}
		}
		
		return page;
	}


	private static void setRequestData(HttpServletRequest request,
			Certificado certificado, List<VoPedidosRegisto> pedidos) {
		VoPedidosRegisto pedido = pedidos.get(0);
		VoPedidosRegisto pedido2;
		if(pedidos.size()==2) {
			pedido2 = pedidos.get(1);
		} else {
			pedido2 = new VoPedidosRegisto();
		}
		request.setAttribute("pedido", pedido);
		request.setAttribute("pedido2", pedido2);
		List<VoIntervenientes> intervenientes = pedido.getPedidoToIntervenientes();
		Validacoes validacoes = new Validacoes();
		
		VoRefMbPedido refMb = pedido.getPedidoToRefMb();
		if(refMb == null) {
			refMb = new VoRefMbPedido();
		}	
		request.setAttribute("refMb", refMb);
		
		for(VoIntervenientes i: intervenientes) {
			
			if(i.getQualidade().equals(Constants.INTERV_SUJACTIVO) || i.getQualidade().equals(Constants.INTERV_COMPRADOR)) {
				request.setAttribute("intervSujA", i);	
				validacoes.setSujA(true);
				
			} else if(i.getQualidade().equals(Constants.INTERV_SUJPASSIVO) || i.getQualidade().equals(Constants.INTERV_VENDEDOR)) {
				request.setAttribute("intervSujP", i);
				validacoes.setSujP(true);
				
			} else if(i.getQualidade().equals(Constants.INTERV_SUJLOCATARIO)) {
				request.setAttribute("intervSujL", i);
				validacoes.setSujL(true);
				
			} else if(i.getQualidade().equals(Constants.INTERV_SUJUTILIZADOR) || i.getQualidade().equals(Constants.INTERV_UTILIZADOR)) {
				request.setAttribute("intervSujU", i);
				validacoes.setSujU(true);
				
			} else if(i.getQualidade().equals(Constants.INTERV_SUJREPACTIVO) || i.getQualidade().equals(Constants.INTERV_REPCOMPRADOR)) {
				request.setAttribute("intervRepA", i);
				
				validacoes.setRepA(true);
				if(i.getIdCertificado()!=null && certificado!=null && certificado.getDbID().equals(i.getIdCertificado().toString())){
					validacoes.setRepAcert(true);
				}
			} else if(i.getQualidade().equals(Constants.INTERV_SUJREPPASSIVO) || i.getQualidade().equals(Constants.INTERV_REPVENDEDOR)) {
				request.setAttribute("intervRepP", i);
				
				validacoes.setRepP(true);
				if(i.getIdCertificado()!=null && certificado!=null && certificado.getDbID().equals(i.getIdCertificado().toString())){
					validacoes.setRepPcert(true);
				}
			} else if(i.getQualidade().equals(Constants.INTERV_SUJREPLOCATARIO)) {
				request.setAttribute("intervRepL", i);
				
				validacoes.setRepL(true);
				if(i.getIdCertificado()!=null && certificado!=null && certificado.getDbID().equals(i.getIdCertificado().toString())){
					validacoes.setRepLcert(true);
				}
			} else if(i.getQualidade().equals("S")) {
				request.setAttribute("requerente", i);
				
			} else if(i.getQualidade().equals("A")) {
				request.setAttribute("intervSujA", i);
				validacoes.setSujA(true);
				
			} else if(i.getQualidade().equals("P")) {
				request.setAttribute("intervSujP", i);
				validacoes.setSujP(true);
			}				
		}
		
		//validacoes para o comprovativo
		if(pedido2.getTipoPedido()==null){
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
				
			} else if(Constants.TIPO_PENHORA.equals(pedido.getTipoPedido())){
				validacoes.setPenhora(true);
				
			}else if(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL.equals(pedido.getTipoPedido())){
                                                          validacoes.setCertificadoMatriculaEspecial(true);

				if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
					validacoes.setRepADisabled(true);
				}
				validacoes.setSujUDisabled(true);
                        }else if(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL.equals(pedido.getTipoPedido())){
                                validacoes.setTransferenciaPropriedadeEspecial(true);
                        }else if(Constants.TIPO_COMPRAVENDA_ALDESPECIAL.equals(pedido.getTipoPedido())){
                                validacoes.setTransferenciaPropriedadeALD(true);
                        }
			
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
			
			} else if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_LOCACAO.equals(pedido2.getTipoPedido()))
					|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_LOCACAO.equals(pedido.getTipoPedido()))){
				validacoes.setCompravenda(true);
				validacoes.setLocacao(true);
				if(certificado!=null && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
					validacoes.setRepPDisabled(true);
				}
			
			} else if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_EXTINCAORESERVA.equals(pedido2.getTipoPedido()))
					|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_EXTINCAORESERVA.equals(pedido.getTipoPedido()))){
				validacoes.setCompravenda(true);
				validacoes.setExtincaoReserva(true);
				if(certificado!=null && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
					validacoes.setRepADisabled(true);
				}
			
			} else if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_EXTINCAOLOCACAO.equals(pedido2.getTipoPedido()))
					|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_EXTINCAOLOCACAO.equals(pedido.getTipoPedido()))){
				validacoes.setCompravenda(true);
				validacoes.setExtincaoLocacao(true);
				if(certificado!=null && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
					validacoes.setRepADisabled(true);
				}
			
			} else if((Constants.TIPO_ALTERACAONOME.equals(pedido.getTipoPedido()) && Constants.TIPO_ALTERACAOMORADA.equals(pedido2.getTipoPedido()))
					|| (Constants.TIPO_ALTERACAONOME.equals(pedido2.getTipoPedido()) && Constants.TIPO_ALTERACAOMORADA.equals(pedido.getTipoPedido()))){
				validacoes.setAlteracaoNomeMorada(true);
				validacoes.setAlteracaoMorada(true);
				validacoes.setAlteracaoNome(true);
				if(certificado!=null && !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
					validacoes.setRepADisabled(true);
				}
				validacoes.setSujUDisabled(true);

			} else if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_HIPOTECAVOLUNTARIA.equals(pedido2.getTipoPedido()))
					|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_HIPOTECAVOLUNTARIA.equals(pedido.getTipoPedido()))){
				validacoes.setCompravenda(true);
				validacoes.setHipotecaVoluntaria(true);
			
			} else if((Constants.TIPO_COMPRAVENDA.equals(pedido.getTipoPedido()) && Constants.TIPO_CANCELAMENTOHIPOTECA.equals(pedido2.getTipoPedido()))
					|| (Constants.TIPO_COMPRAVENDA.equals(pedido2.getTipoPedido()) && Constants.TIPO_CANCELAMENTOHIPOTECA.equals(pedido.getTipoPedido()))){
				validacoes.setCompravenda(true);
				validacoes.setCancelamentoHipoteca(true);
			
			}			
		
		}		
		
		request.setAttribute("validacoes", validacoes);
	}
	
	
	private static List<VoPedidosRegisto> getPedidosList(String numPedido) throws Exception {
		List<VoPedidosRegisto> pedidos = new ArrayList<VoPedidosRegisto>();
		Operacoes op = new Operacoes();
		pedidos = op.obtemDetalhePedidos(numPedido, "", "", "");
		
		if(pedidos.size()==0){
			throw new AutoOnlineException("Não foi possível encontrar pedidos com o número " + numPedido);
		}
		VoPedidosRegisto pedido = pedidos.get(0);
		if(pedidos.size()==2){
		
			// se existem 2 pedidos, o pedidoActo1 é o de 'compra e venda'
			// necessario para o detalhe do backoffice...
			if (!pedido.getTipoPedido().equals(Constants.TIPO_COMPRAVENDA)){
				VoPedidosRegisto pedido2 = pedidos.remove(0);
				pedidos.add(pedido2);
			}
		}
			
		return pedidos;
	}
}
