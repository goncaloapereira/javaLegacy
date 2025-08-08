package novabase.itij.autoonline.download;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.data.Distribuicao;

/**
 * Servlet implementation class for Servlet: DownloadDistribuicao
 *
 */
 public class DownloadDistribuicao extends javax.servlet.http.HttpServlet implements javax.servlet.Servlet {
   static final long serialVersionUID = 1L;
   
    /* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public DownloadDistribuicao() {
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
	@SuppressWarnings("unchecked")
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		ArrayList<Distribuicao> distribuicao = (ArrayList<Distribuicao>) session.getAttribute("distribuicao");
		OutputStream servletOutputStream = response.getOutputStream();
		response.setContentType("application/download");
		response.setHeader("Content-Disposition","attachment; filename=\"Distribuicao de Pedidos.xls");
		new OutputDistribuicao().createExcelFile(servletOutputStream, distribuicao);
		servletOutputStream.close();				
		
	}   	  	    
}