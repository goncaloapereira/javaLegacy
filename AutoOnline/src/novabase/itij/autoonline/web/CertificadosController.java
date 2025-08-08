package novabase.itij.autoonline.web;

import java.io.IOException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.web.cmd.DownloadCommand;
import novabase.itij.autoonline.web.cmd.NotificacaoConsultaCertCommand;
import novabase.itij.autoonline.web.cmd.NotificacaoDetalheFrontofficeCommand;
import novabase.itij.autoonline.web.cmd.NovoPedidoRTCommand;
import novabase.itij.autoonline.web.cmd.NovoRegistoInicialCommand;
import novabase.itij.autoonline.web.cmd.PedidoDetalheCommand;
import novabase.itij.autoonline.web.cmd.PedidoDetalheResumidoCommand;
import novabase.itij.autoonline.web.cmd.PedidoPrintCommand;
import novabase.itij.autoonline.web.cmd.PedidosConsultaAllCommand;
import novabase.itij.autoonline.web.cmd.PedidosConsultaCertCommand;
import novabase.itij.autoonline.web.cmd.ReferenciaMultibancoCertCommand;
import novabase.itij.autoonline.web.cmd.RegistoPedido1Command;
import novabase.itij.autoonline.web.cmd.RegistoPedido2Command;
import novabase.itij.autoonline.web.cmd.RegistoPedido3Command;
import novabase.itij.autoonline.web.cmd.RegistoPedido4Command;
import novabase.itij.autoonline.web.cmd.RegistoPedido5Command;
import novabase.itij.autoonline.web.cmd.RemoveDocumentoCommand;
import novabase.itij.autoonline.web.cmd.RollOutCommand;
import novabase.itij.autoonline.web.cmd.ValidateCDCommand;

/**
 * Servlet implementation class for Servlet: CertificadosController
 */
 public class CertificadosController extends BaseController {
   
	private static final long serialVersionUID = 5349966520262292021L;
   
    /* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public CertificadosController() {
		super();
	}   	
	
	/*
	 * (non-Javadoc)
	 * @see novabase.itij.autoonline.web.BaseController#action(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	protected void execute(String action, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setCharacterEncoding("UTF-8"); 
		request.setCharacterEncoding("UTF-8");
		
		String page = "/Certificados/validateCD.jsp";
		HttpSession session = request.getSession(true);

//		if(action == null || action.equals("validaCDTest")) {
//			dispacth(ValidateTestCDCommand.execute(request, response), request, response);
//			return;
//		}	
		
		if(action == null || action.equals("validaCD")) {
			dispacth(ValidateCDCommand.execute(request, response), request, response);
			return;
		}	
		
		if(session == null || session.isNew() || session.getAttribute("certificado") == null) {

//			request.setAttribute("sessaoExpirada", "Foi redireccionado para esta página porque a sua sessão expirou.");
//			logger.error("Sessão expirada. Utilizador redireccionado.");
			
//			if(!ValidateCDCommand.isCertificateValid(request, response)) {
				dispacth(ValidateCDCommand.execute(request, response), request, response);
				return;
//			}
			
		}
		
		
		if(action.equals("pedidosconsulta")) {
			dispacth(PedidosConsultaAllCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("pedidosconsultacert")) {
			dispacth(PedidosConsultaCertCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("backpedidosconsulta")) {
			dispacth(PedidosConsultaCertCommand.executeBack(request, response), request, response);
			return;
		} else if(action.equals("pedidodetalhe")) {
			dispacth(PedidoDetalheCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("download")) {
			dispacth(DownloadCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("pedidoprint") || action.equals("verregistocomprovativo")) {
			dispacth(PedidoPrintCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("novoregisto1")) {
			dispacth(RegistoPedido1Command.execute(request, response), request, response);
			return;
		} else if(action.equals("novoregisto2")) {
			dispacth(RegistoPedido2Command.execute(request, response), request, response);
			return;
		} else if(action.equals("novoregisto3")) {
			dispacth(RegistoPedido3Command.execute(request, response), request, response);
			return;
		} else if(action.equals("novoregisto4")) {
			dispacth(RegistoPedido4Command.execute(request, response), request, response);
			return;
		} else if(action.equals("novoregisto5")) {
			dispacth(RegistoPedido5Command.execute(request, response), request, response);
			return;			
		} else if(action.equals("registocomprovativo")) {
			dispacth(PedidoDetalheResumidoCommand.execute(request, response), request, response);
			return;
//		} else if(action.equals("verregistocomprovativo")) {
//	        String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
//	        if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
//                request.setAttribute("razao", "timestamp");
//                //System.out.println("erro no timestamp");
//                dispacth(ErrorPageCommand.execute(request,response), request, response);
//	        }else{
//    			dispacth(PedidoRegistoComprovativoCommand.execute(request, response), request, response);
//	        }
//	        return;
		} else if(action.equals("confirmaaprovacao")) {
			dispacth(PedidoDetalheResumidoCommand.executeaprovacao(request, response), request, response);
			return;
		} else if(action.equals("editacorrectivo")) {
			dispacth(RegistoPedido1Command.execute(request, response), request, response);
			return;
		} else if(action.equals("editacorrectivoRT")) {
	        session.setAttribute("pedido", session.getAttribute("pedidoDetalhe"));
	        dispacth(NovoPedidoRTCommand.execute(request, response), request, response);
	        return;
		} else if(action.equals("novopedidoRT1")) {
			dispacth(NovoPedidoRTCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("novopedidoRT2")) {
			dispacth(NovoPedidoRTCommand.execute2(request, response), request, response);
			return;
		} else if(action.equals("novopedidoRT3")) {
			dispacth(NovoPedidoRTCommand.execute3(request, response), request, response);
			return;
		} else if(action.equals("novopedidoRT4")) {
			dispacth(NovoPedidoRTCommand.execute4(request, response), request, response);
			return;
		} else if(action.equals("novopedidoRT5")) {
			dispacth(NovoPedidoRTCommand.execute5(request, response), request, response);
			return;
		} else if(action.equals("backnovopedidoRT")) {
			dispacth(NovoPedidoRTCommand.executeBack(request, response), request, response);
			return;
		/*
                } else if(action.equals("novopedidoAp")) {
			dispacth(NovoPedidoApCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("novopedidoAp4")) {
			dispacth(NovoPedidoApCommand.execute4(request, response), request, response);
			return;                       
		} else if(action.equals("recusapedidoAp")) {
			dispacth(NovoPedidoApCommand.executeRecusa(request, response), request, response);
			return;
                */        
		} else if(action.equals("registoinicial1")) {
			dispacth(NovoRegistoInicialCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("registoinicial2")) {
			dispacth(NovoRegistoInicialCommand.execute2(request, response), request, response);
			return;
		} else if(action.equals("uploadDoc")) {
			response.sendRedirect(NovoRegistoInicialCommand.execute3(request, response));	
			return;
		} else if(action.equals("registoinicial3")) {
			dispacth("/Certificados/registoInicial3.jsp", request, response);
			return;
		} else if(action.equals("registoinicial4")) {
			dispacth(NovoRegistoInicialCommand.execute4(request, response), request, response);
			return;
		} else if(action.equals("removeregistoinicial")) {
			dispacth(NovoRegistoInicialCommand.executeRemove(request, response), request, response);
			return;
		} else if(action.equals("removedoc")) {
			dispacth(RemoveDocumentoCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("contactos")) {
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/contactos.jsp");
			return;
		} else if(action.equals("faq")) {
			String urlPart = (request.getParameter("num")==null)?"":"?num="+(String)request.getParameter("num")+"#"+(String)request.getParameter("num");
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/faq.jsp"+urlPart);
			return;
		} else if(action.equals("acessibilidade")) {
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/acessibilidade.jsp");
			return;		
		} else if(action.equals("displaytable")) {
			dispacth("/Certificados/pedidosConsulta.jsp", request, response);
			return;
		}	else if(action.equals("displayInicial2")) {
			dispacth(NovoRegistoInicialCommand.execute2(request, response), request, response);
			return;
		} else if(action.equals("displayInicial3")) {
			dispacth(NovoRegistoInicialCommand.execute2(request, response), request, response);
			return;
		} else if(action.equals("displaytableaprova")) {
			dispacth("/Certificados/pedidosConsultaAprova.jsp", request, response);
			return;
		} else if(action.equals("displaytablecorrectivo")) {
			dispacth("/Certificados/pedidosConsultaCorrectivo.jsp", request, response);
			return;
                }else if(action.equals("displaytablecomplemento")){
                        dispacth("/Certificados/pedidosConsultaComplemento.jsp", request, response);
                        return;
		} else if(action.equals("homepage")) {
			CertificadosController.removeSessions(request, response);
			response.sendRedirect(getServletContext().getContextPath());
			return;
		} else if(action.equals("servicosonline")) {
			CertificadosController.removeSessions(request, response);
			String urlPart = (request.getParameter("num")==null)?"":"?num="+(String)request.getParameter("num");
			dispacth("/Certificados/ServicosOnline.jsp"+urlPart, request, response);
			return;
		} else if(action.equals("logout")) {
			session.invalidate();
			dispacth("/Certificados/logout.jsp", request, response);
			return;
		} else if(action.equals("referenciamultibancocert")) {
			String today = Apr.date(new Date());
            request.setAttribute("data", today);
			dispacth(ReferenciaMultibancoCertCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("displaytablereferenciamultibanco")) {
			dispacth("/Certificados/referenciasMultibanco.jsp", request, response);
			return;
		} else if(action.equals("notificacaoconsultacert")) {
			dispacth(NotificacaoConsultaCertCommand.execute(request, response), request, response);
			return;                    
                }else if(action.equals("backnotificacaoconsulta")){
                        dispacth(NotificacaoDetalheFrontofficeCommand.executeBack(request, response), request, response);
                        return;
                }else if(action.equals("displaytablenotificacao")){
                        dispacth("/Certificados/pedidosConsultaNotificacoes.jsp", request, response);
                        return;
                }else if (action.equals("notificacaodetalhe")){
                        dispacth(NotificacaoDetalheFrontofficeCommand.execute(request, response), request, response); 
                        return;
                }else if(action.equals("validaMatricula")){//para fazer shift entre o AO c/IMS e o novo AO c/ PR
                    if(request.getAttribute("requestTimestamp") == null){
                        String timestamp = Long.toString(new Date().getTime());
                        request.setAttribute("requestTimestamp", timestamp);
                        session.setAttribute("sessionTimestamp", timestamp);
                    }
                    String error = "";
                    if(request.getParameter("erro") != null) {
                        error = request.getParameter("erro").substring(1, request.getParameter("erro").length() - 1);
                    }
                    request.setAttribute("erro", error);
                    page = "/RollOutMatricula.jsp";
                }else if (action.equals("rollOut")){
                        response.sendRedirect(RollOutCommand.execute(request, response)); 
                        return;
                }
		
		dispacth(page, request, response);
		return;
	}  	
	
	public static void removeSessions(HttpServletRequest request, HttpServletResponse response){
		
		HttpSession session = request.getSession();
		
		session.removeAttribute("pesquisa");
		session.removeAttribute("back");
		session.removeAttribute("listaTotal");
		session.removeAttribute("listaTotalAprova");
		session.removeAttribute("listaTotalCorrectivo");
		session.removeAttribute("listaConsultaRefMB");
                             session.removeAttribute("listaTotalNotificacao");
                             session.removeAttribute("notificacao");
		
		CertificadosController.removeSessionsDetalhe(request, response);
	}
	
	public static void removeSessionsDetalhe(HttpServletRequest request, HttpServletResponse response){
		
		HttpSession session = request.getSession();
		
		session.removeAttribute("pedidoDetalhe");
		session.removeAttribute("pedido");
		session.removeAttribute("pedido2");
		session.removeAttribute("comprador");
		session.removeAttribute("vendedor");
		session.removeAttribute("repComprador");
		session.removeAttribute("repVendedor");
		session.removeAttribute("utilizador");
		session.removeAttribute("docs");
		session.removeAttribute("refMb");
		session.removeAttribute("requerente");
		session.removeAttribute("proprietario");
		session.removeAttribute("representante");
		session.removeAttribute("notificado");
		session.removeAttribute("favorecido");
		session.removeAttribute("factura");
		session.removeAttribute("sujActivo");
		session.removeAttribute("sujPassivo");
		session.removeAttribute("listaDocumentos");
		session.removeAttribute("representante_comprador");
		session.removeAttribute("validacoes");
		session.removeAttribute("intervSujA");
		session.removeAttribute("intervSujP");
		session.removeAttribute("intervSujL");
		session.removeAttribute("intervSujU");
		session.removeAttribute("intervRepA");
		session.removeAttribute("intervRepP");
		session.removeAttribute("intervRepL");
		session.removeAttribute("listaPedidos");
	}
}