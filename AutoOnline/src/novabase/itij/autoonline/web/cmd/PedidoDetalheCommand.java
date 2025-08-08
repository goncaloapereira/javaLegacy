package novabase.itij.autoonline.web.cmd;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import novabase.itij.autoonline.bean.NifUser;
import novabase.itij.autoonline.bean.Validacoes;
import novabase.itij.autoonline.business.BusinessValidation;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoEmissaoFactura;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;
import novabase.itij.autoonline.web.CertificadosController;
import novabase.itij.autoonline.web.ConservatoriasController;
import novabase.itij.autoonline.web.ContribuintesController;
import application.properties.Constants;
import autoonline.certificado.Certificado;
import autoonline.pedido.Operacoes;

@SuppressWarnings("deprecation")
public class PedidoDetalheCommand {

	private static Logger logger = Logger.getLogger(PedidoDetalheCommand.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		boolean bErro = false;
		String area = ""; 
			
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		String numPedido=(request.getParameter("numPedido")==null)?"":(String)request.getParameter("numPedido");
		if(numPedido.equals("")){	//vem do NovoPedidoApCommand
			numPedido = (request.getAttribute("numPedido")==null)?"":(String)request.getAttribute("numPedido");
		}
		String dataActual=(request.getParameter("dataActual")==null)?"":(String)request.getParameter("dataActual");
		
		String codConservatoria = (session.getAttribute("entidade")==null)?"":(String)session.getAttribute("entidade");
		Certificado certificado = (session.getAttribute("certificado")==null)?null:(Certificado)session.getAttribute("certificado");
		NifUser nifUser = (NifUser) session.getAttribute("NifUser");
		
		if(certificado!=null){
			area = "/Certificados";
			CertificadosController.removeSessionsDetalhe(request, response);
		} else if(nifUser!=null){
			area = "/Contribuintes";
			ContribuintesController.removeSessionsDetalhe(request, response);
		} else {
			area = "/Conservatorias";
			ConservatoriasController.removeSessionsDetalhe(request, response);
		}
		
		String page = area + "/pedidosDetalhe.jsp";
				
		
		Operacoes op = new Operacoes();
		VoPedidosRegisto pedido = null;
		//VoPedidosRegisto pedidoActo2 = null;
		
		try{			
			
			List<VoPedidosRegisto> pedidos = op.obtemDetalhePedidos(numPedido, null, codConservatoria, perfil);
			pedido = pedidos.get(0);
			
			// para validar em javascript a data de apresentacao
			SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
			Date dataActualDate = new Date();
			dataActual = formater.format(dataActualDate);
			
		}catch(Exception e){
			logger.error(e.getMessage(), e);
			bErro = true;
		}
		
		if(bErro || pedido.getNumPedido().equals("")) {
			return ErrorPageCommand.execute(request,response);
		} else {
			session.setAttribute("pedidoDetalhe", pedido);
			
			//validacao de dados incoerentes
			BusinessValidation bv = new BusinessValidation();
			List<VoPedidosRegisto> pedidos = new ArrayList<VoPedidosRegisto>();
			pedidos.add(pedido);
			String mensagemErro = bv.validaConsistenciaPedido(pedidos);
					
			List<VoIntervenientes> intervenientes = pedido.getPedidoToIntervenientes();
			
			if(pedido.getTipoPedido().equals(Constants.TIPO_CERTIDAOONLINE)) {
				
				page = area + "/pedidosDetalheCertidaoOnline.jsp";
				
				if(intervenientes!=null && intervenientes.size() > 0){
					VoIntervenientes i = (VoIntervenientes) pedido.getPedidoToIntervenientes().get(0);
					session.setAttribute("requerente", i);
				}				
				request.setAttribute("mensagemErro", mensagemErro);
				
			} else if(pedido.getTipoPedido().equals(Constants.TIPO_APREENSAO)) {
				
				page = area + "/pedidosDetalheApreensao.jsp";
				
				VoIntervenientes proprietario = new VoIntervenientes();
				VoIntervenientes representante = new VoIntervenientes();
				if (intervenientes != null && intervenientes.size() > 0)
				{
					if(("PA").equals(((VoIntervenientes)intervenientes.get(0)).getQualidade())){	
						proprietario = (VoIntervenientes)intervenientes.get(0);
						if(intervenientes.size() > 1) {
							representante = (VoIntervenientes)intervenientes.get(1);
						}
					}else{
						proprietario = (VoIntervenientes)intervenientes.get(1);
						representante = (VoIntervenientes)intervenientes.get(0);
					}
				}
				
				request.setAttribute("mensagemErro", mensagemErro);
				session.setAttribute("pedido", pedido);
				session.setAttribute("proprietario", proprietario);
				session.setAttribute("representante", representante);
				
			} else if(pedido.getTipoPedido().equals(Constants.TIPO_PENHORA)) {
				
				page = area + "/pedidosDetalhePenhora.jsp";
				
				VoEmissaoFactura factura = pedido.getPedidoToEmissaoFactura();
				if(factura == null) {
					factura = new VoEmissaoFactura();
				}				
				session.setAttribute("factura", factura);
				
				Iterator<VoIntervenientes> it = intervenientes.iterator();
				while(it.hasNext()) {
					VoIntervenientes i = it.next();
					
					if(i.getQualidade().equals("S")) {
						session.setAttribute("requerente", i);
					} else if(i.getQualidade().equals("A")) {
						session.setAttribute("intervSujA", i);
					} else if(i.getQualidade().equals("P")) {
						session.setAttribute("intervSujP", i);
					}
				}
				
				Validacoes validacoes = new Validacoes();
				validacoes.setSujA(true);
				validacoes.setSujP(true);
				validacoes.setSujL(false);
				validacoes.setSujU(false);
				validacoes.setRepA(false);
				validacoes.setRepAcert(false);
				validacoes.setRepP(false);
				validacoes.setRepPcert(false);
				validacoes.setRepL(false);
				validacoes.setRepLcert(false);
				validacoes.setPenhora(true);
				session.setAttribute("validacoes", validacoes);
				
				VoRefMbPedido refMb = pedido.getPedidoToRefMb();
				session.setAttribute("refMb", refMb);
				
				session.setAttribute("pedido", pedido);
				
			} else {				
				page = area + "/pedidosDetalheTransitorio.jsp";
				
				VoRefMbPedido refMb = pedido.getPedidoToRefMb();
				if(refMb == null) {
					refMb = new VoRefMbPedido();
				}				
				
				Iterator<VoIntervenientes> it = intervenientes.iterator();
				
				while(it.hasNext()) {
					VoIntervenientes i = it.next();
				
					if(i.getQualidade().equals(Constants.INTERV_SUJACTIVO) || i.getQualidade().equals(Constants.INTERV_COMPRADOR)) {
						session.setAttribute("intervSujA", i);						
					} else if(i.getQualidade().equals(Constants.INTERV_SUJPASSIVO) || i.getQualidade().equals(Constants.INTERV_VENDEDOR)) {
						session.setAttribute("intervSujP", i);
					} else if(i.getQualidade().equals(Constants.INTERV_SUJLOCATARIO)) {
						session.setAttribute("intervSujL", i);
					} else if(i.getQualidade().equals(Constants.INTERV_SUJUTILIZADOR) || i.getQualidade().equals(Constants.INTERV_UTILIZADOR)) {
						session.setAttribute("intervSujU", i);
					} else if(i.getQualidade().equals(Constants.INTERV_SUJREPACTIVO) || i.getQualidade().equals(Constants.INTERV_REPCOMPRADOR)) {
						session.setAttribute("intervRepA", i);
					} else if(i.getQualidade().equals(Constants.INTERV_SUJREPPASSIVO) || i.getQualidade().equals(Constants.INTERV_REPVENDEDOR)) {
						session.setAttribute("intervRepP", i);
					} else if(i.getQualidade().equals(Constants.INTERV_SUJREPLOCATARIO)) {
						session.setAttribute("intervRepL", i);
					}
					
					if(!i.getQualidade().equals(Constants.INTERV_SUJUTILIZADOR) || !i.getQualidade().equals(Constants.INTERV_UTILIZADOR)) {
						//consegue ver pedido para aprovacao
						if(certificado!=null && i.getIdCertificado()!=null && certificado.getDbID().equals(((Integer)i.getIdCertificado()).toString())){
							request.setAttribute("origempedido", "C");
						}
					}					
				}
				
				if(certificado!=null && certificado.getDocumentoUtilizador().equals(pedido.getDocConfirmacao()) && certificado.getTipo().equals(pedido.getTipoConfirmacao())){
					//vendedor tem de aprovar pedido
					request.setAttribute("aprovacaovendedor", "S");
				}
				
				session.setAttribute("refMb", refMb);
				request.setAttribute("mensagemErro", mensagemErro);
			}			
			
			session.setAttribute("listaDocumentos", getDocumentos(pedido, certificado));
			request.setAttribute("dataActual", dataActual);
		}
		
		return page;
	}
		
	private static String getDocumentos(VoPedidosRegisto pedido, Certificado certificado){
		
		String controller="ConservatoriasController";
		if(certificado!=null){
			controller = "CertificadosController";
		}
		
		String resultado = "";
		for(int i=0; pedido.getPedidoToDocumentos() != null && i < pedido.getPedidoToDocumentos().size(); i++){
			if("Novo".equals(((VoDocumentos) pedido.getPedidoToDocumentos().get(i)).getEstado())){
				resultado += "<tr>" +
							"<td><a href=\""+controller+"?action=download&tipo=file&id="+i+"&VO=1\">"+ ((VoDocumentos) pedido.getPedidoToDocumentos().get(i)).getNome()+"</a></td>" +
							"</tr>";
			}
		}

		return resultado;
	}
}
