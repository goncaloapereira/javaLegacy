package novabase.itij.autoonline.web;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.web.cmd.NifCommand;


/**
 * Servlet implementation class for Servlet: DgitaController
 *
 */
 public class DgitaController extends HttpServlet {
   
	private static final long serialVersionUID = 1130711057536776869L;
	
	/* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public DgitaController() {
		super();
	}
	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		
		if(session.getAttribute("mensagem") != null)
				request.setAttribute("mensagem", session.getAttribute("mensagem"));
		
		response.sendRedirect(getServletContext().getContextPath() + NifCommand.execute(request, response));
		return;	
	}
	  	    
}