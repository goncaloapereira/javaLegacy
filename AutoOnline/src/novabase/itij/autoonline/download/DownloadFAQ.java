package novabase.itij.autoonline.download;

import java.io.IOException;
import java.io.OutputStream;

import javax.activation.DataHandler;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import novabase.itij.autoonline.business.BusinessConteudo;
import novabase.itij.autoonline.business.BusinessFileNet;
import novabase.itij.autoonline.data.Conteudo;
import autoonline.exception.AutoOnlineException;


/**
 * Servlet implementation class for Servlet: DownloadFile
 *
 */
 public class DownloadFAQ extends javax.servlet.http.HttpServlet implements javax.servlet.Servlet {
   static final long serialVersionUID = 1L;
   
    /* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public DownloadFAQ() {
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
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{	
		String idioma = (String) request.getParameter("idioma");
		String tipoDocumento = (String) request.getParameter("tipoDoc");
		
		Conteudo conteudoFAQ = null;
		BusinessConteudo bc = new BusinessConteudo();
		
		try
		{
			conteudoFAQ = bc.obtemConteudoFAQ(idioma, tipoDocumento);
		}
		catch (AutoOnlineException e)
		{

		}
		
		if(conteudoFAQ != null)
		{
			String idFilenet = conteudoFAQ.getIdFilenet();
			//download do documento a partir do Filenet
			if(idFilenet != null)
			{
				try
				{
					BusinessFileNet bfn = new BusinessFileNet();
					Object[] obj = bfn.downloadFile(idFilenet);
					
					DataHandler dh = (DataHandler)obj[1];
					OutputStream servletOutputStream = response.getOutputStream();
					response.setContentType("application/download");
					response.setHeader("Content-Disposition","attachment; filename=\""+(String)obj[0]+"\"");
					dh.writeTo(servletOutputStream);
					servletOutputStream.flush();
					servletOutputStream.close();
				}
				catch (Exception e)
				{
					
				}
			}		
		}
	}   	  	    
}