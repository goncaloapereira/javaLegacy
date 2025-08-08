package novabase.itij.autoonline.web;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.web.cmd.PedidoDetalheCommand;
import novabase.itij.autoonline.web.cmd.PedidosConsultaAllCommand;

/**
 * Servlet implementation class for Servlet: FrontOfficeController
 *
 */
 public class ContribuintesController extends BaseController {
   
	 /**
	 * 
	 */
	private static final long serialVersionUID = 5151675046592857809L;
	
    /* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public ContribuintesController() {
		super();
	}   	
	
	/* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void execute(String action, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setCharacterEncoding("UTF-8"); 
		request.setCharacterEncoding("UTF-8");
		
		String page = "/Contribuintes/ServicosOnline.jsp";
		HttpSession session = request.getSession();
		
		if(action == null) {
			dispacth(page, request, response);
			return;
		}
		
		if(action.equals("pedidosconsulta")) {
			dispacth(PedidosConsultaAllCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("backpedidosconsulta")) {
			dispacth(PedidosConsultaAllCommand.executeBack(request, response), request, response);
			return;
		} else if(action.equals("pedidodetalhe")) {
			dispacth(PedidoDetalheCommand.execute(request, response), request, response);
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
		} else if(action.equals("displaytable")) {
			dispacth("/Contribuintes/pedidosConsulta.jsp", request, response);
			return;
		} else if(action.equals("homepage")) {
			ContribuintesController.removeSessions(request, response);
			response.sendRedirect(getServletContext().getContextPath());
			return;
		} else if(action.equals("servicosonline")) {
			ContribuintesController.removeSessions(request, response);
			dispacth("/Contribuintes/ServicosOnline.jsp", request, response);
			return;
		} else if(action.equals("contactos")) {
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/contactos.jsp");
			return;
		} else if(action.equals("faq")) {
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/faq.jsp");
			return;
		} else if(action.equals("acessibilidade")) {
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/acessibilidade.jsp");
			return;		
		} else if(action.equals("logout")) {
			session.invalidate();
			response.sendRedirect(getServletContext().getContextPath());
			return;
		}
		
		dispacth(page, request, response);
		return;
	}  	
	
	public static void removeSessions(HttpServletRequest request, HttpServletResponse response){
		
		HttpSession session = request.getSession();
		
		session.removeAttribute("listaTotal");
		ContribuintesController.removeSessionsDetalhe(request, response);
	}
	
	public static void removeSessionsDetalhe(HttpServletRequest request, HttpServletResponse response){
		
		HttpSession session = request.getSession();
		
		session.removeAttribute("pedidoDetalhe");
		session.removeAttribute("pedido");
		session.removeAttribute("proprietario");
		session.removeAttribute("representante");		
	}
}