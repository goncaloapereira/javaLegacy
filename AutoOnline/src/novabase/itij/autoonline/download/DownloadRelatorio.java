package novabase.itij.autoonline.download;

import java.io.IOException;
import java.io.OutputStream;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.bean.Relatorio;

/**
 * Servlet implementation class for Servlet: DownloadRelatorio
 *
 */
 public class DownloadRelatorio extends javax.servlet.http.HttpServlet implements javax.servlet.Servlet {
   static final long serialVersionUID = 1L;
   
    /* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public DownloadRelatorio() {
		super();
	}   	
	
	/* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}  	
	
	/* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String tipo ="";
		if(request.getParameter("tipo")!=null){
			tipo = (String)request.getParameter("tipo");
		}
		
		HttpSession session = request.getSession();
		Relatorio relatorio = (Relatorio)session.getAttribute("relatorio_"+tipo);
		OutputStream servletOutputStream = response.getOutputStream();
		response.setContentType("application/download");
		response.setHeader("Content-Disposition","attachment; filename=\"relatorio_"+tipo+".xls");
		new Report().createReport(servletOutputStream,relatorio,tipo);
		servletOutputStream.close();				
		
	}   	  	    
}