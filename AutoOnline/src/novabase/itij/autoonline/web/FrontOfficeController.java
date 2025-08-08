package novabase.itij.autoonline.web;

import java.io.IOException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.web.cmd.DownloadCommand;
import novabase.itij.autoonline.web.cmd.NifCommand;
import novabase.itij.autoonline.web.cmd.PedidoCertidaoCommand;
import novabase.itij.autoonline.web.cmd.RollOutCommand;

/**
 * Servlet implementation class for Servlet: FrontOfficeController
 *
 */
 public class FrontOfficeController extends BaseController {
   
	 /**
	 * 
	 */
	private static final long serialVersionUID = -1285105754249013930L;
	//private static Logger logger = Logger.getLogger(FrontOfficeController.class);
   
    /* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public FrontOfficeController() {
		super();
	}   	
	
	/* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
        @Override
	protected void execute(String action, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setCharacterEncoding("UTF-8"); 
		request.setCharacterEncoding("UTF-8");
		
		String page = "/homepage.jsp";
		HttpSession session = request.getSession();
		
		if(action == null) {
			dispacth(page, request, response);
			return;
		}
		
		if(session.getAttribute("language")==null){
			session.setAttribute("language","pt_PT");
		}
		
		if(action.equals("pedidocertidao")) {
			dispacth("/pedidoCertidaoOnline1.jsp", request, response);
			return;
		} else if(action.equals("dopedidocertidao")) {
			dispacth(PedidoCertidaoCommand.execute(request, response), request, response);
			return;                 
		}  else if(action.equals("nif")) {
			//dispacth(NifCommand.execute(request, response), request, response);			
			response.sendRedirect(getServletContext().getContextPath() + NifCommand.execute(request, response));			
			return;
		} else if(action.equals("downloadcertidao")) {
			dispacth("/consultaCertidaoOnline1.jsp", request, response);
			return;
		} else if(action.equals("dodownloadcertidao")) {
			session.setAttribute("tipo", "certidao");
			dispacth(DownloadCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("contactos")) {
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/contactos.jsp");
			return;
		} else if(action.equals("faq")) {
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/faq.jsp");
			return;
		} else if(action.equals("manual")) {
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/manual.jsp");
			return;
		} else if(action.equals("acessibilidade")) {
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/acessibilidade.jsp");
			return;		
		} else if(action.equals("lista_pedidos")) {
			String urlPart = (request.getParameter("num")==null)?"":"?num="+(String)request.getParameter("num")+"#"+(String)request.getParameter("num");
			response.sendRedirect(getServletContext().getContextPath()+"/conteudos/listaPedidos.jsp"+urlPart);
			return;
		} else if(action.equals("changeLanguage")) {
			session.setAttribute("language", request.getParameter("language"));
		} else if(action.equals("download")) {
			dispacth(DownloadCommand.execute(request, response), request, response);
			return;
		} else if(action.equals("validaMatricula")) {
			//para fazer shift entre o AO c/IMS e o novo AO c/ PR
			if(request.getAttribute("requestTimestamp") == null) {
				String timestamp = Long.toString(new Date().getTime());
				request.setAttribute("requestTimestamp", timestamp);
				session.setAttribute("sessionTimestamp", timestamp);
			}
			page = "/RollOutMatricula.jsp";
		} else if (action.equals("rollOut")) {
			response.sendRedirect(RollOutCommand.execute(request, response)); 
			return;
		}
		
		dispacth(page, request, response);
		return;
	}  	
	
}