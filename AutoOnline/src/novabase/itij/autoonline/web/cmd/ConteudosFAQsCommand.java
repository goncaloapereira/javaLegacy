package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.business.BusinessConteudo;
import novabase.itij.autoonline.business.BusinessFileNet;
import novabase.itij.autoonline.data.Conteudo;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.log4j.Logger;

import autoonline.exception.AutoOnlineException;

public class ConteudosFAQsCommand {
	
	private static Logger logger = Logger.getLogger(ConteudosFAQsCommand.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response)
	{				
		String page = "/Conservatorias/conteudosFAQs.jsp";
		
		BusinessConteudo bc = new BusinessConteudo();
		ArrayList<Conteudo> listaConteudoFAQ = null;
		
		try {
			listaConteudoFAQ = bc.obtemListaConteudoFAQ();
		} catch (AutoOnlineException e) {
			logger.error(e.getMessage(),e);
			page = "/Conservatorias/error_page.jsp";
		}
		
		String listaDocumentos = getDocumentos(listaConteudoFAQ);
		request.setAttribute("listaDocumentos",listaDocumentos);
		
		return page;
	}

	public static String executeUpdate(HttpServletRequest request, HttpServletResponse response)
	{				
		HttpSession session = request.getSession();
		String page = "/Conservatorias/conteudosFAQs.jsp";
		String login = (String)session.getAttribute("login");
		
		String idFilenetFAQ = (request.getParameter("idFilenetFAQ") == null) ? "" : (String) request.getParameter("idFilenetFAQ");
		String nomeDocumentoFAQ = (request.getParameter("nomeDocumentoFAQ") == null) ? "" : (String) request.getParameter("nomeDocumentoFAQ");
		String idioma = (request.getParameter("idioma") == null) ? "" : (String) request.getParameter("idioma");
		String tipoDocumento = (request.getParameter("tipo") == null) ? "" : (String) request.getParameter("tipo");
		
		Conteudo conteudoFAQ = null;
		BusinessConteudo bc = new BusinessConteudo();
		
		try
		{
			conteudoFAQ = bc.obtemConteudoFAQ(idioma, tipoDocumento);

			if (conteudoFAQ == null)
			{
				bc.criaConteudoFAQ(idFilenetFAQ, nomeDocumentoFAQ, idioma, tipoDocumento, login);
			}
			else
			{
				bc.actualizaConteudoFAQ(conteudoFAQ, idFilenetFAQ, nomeDocumentoFAQ, login);
			}
		}
		catch (AutoOnlineException e)
		{
			logger.error(e.getMessage(),e);
			return "/Conservatorias/error_page.jsp";
		}
		
		page = execute(request, response);
		
		return page;
	}
	
	@SuppressWarnings("unchecked")
	public static String executeUpload(HttpServletRequest request, HttpServletResponse response)
	{	
		String page = "/Conservatorias/conteudosFAQs.jsp";
				
		ServletFileUpload servletFileUpload = new ServletFileUpload(new DiskFileItemFactory());

		List fileItemsList = null;
		try {
			fileItemsList = servletFileUpload.parseRequest(request);
		} catch (Exception e) {
			request.setAttribute("idFilenetFAQ", "ERRO");
			logger.error(e.getMessage());
		}
		
		Iterator<FileItem> it = fileItemsList.iterator();
		while (it.hasNext())
		{
			FileItem fileItem = (FileItem)it.next();
			/* The file item contains an uploaded file */
	    	String nomeDocumento="";
	    	String extensao="";

	    	String fileName = fileItem.getName();
	    	fileName = fileName.replace('\\', '/');
	    	String [] splFileName = fileName.split("/"); 
	    	
	    	if(splFileName.length>0)
	    	{
	    		nomeDocumento=splFileName[splFileName.length-1];
	    		String [] splFileName2=nomeDocumento.replace(".","/").split("/");
	    		if(splFileName2.length>1)
	    		{
	    			extensao = splFileName2[splFileName2.length-1];
	    			nomeDocumento = (nomeDocumento.substring(0,nomeDocumento.length()-extensao.length()-1)).replace("'", "´");
	    		}
	    	}		    	    	
	    	
    		try
    		{
    			BusinessFileNet bfl = new BusinessFileNet();
    			
	    		String idFilenet = bfl.uploadFile(fileItem.getInputStream(), fileItem.getContentType(),	nomeDocumento+"."+extensao);
	    		
	    		if(idFilenet != null)
	    		{
	    			request.setAttribute("idFilenetFAQ", idFilenet);
	    			request.setAttribute("nomeDocumentoFAQ", nomeDocumento+"."+extensao);
	    		}
	    		else
	    		{
	    			request.setAttribute("idFilenetFAQ", "ERRO");
	    			logger.error("Foi devolvido null para o idFilenet.");
	    		}
    		}
    		catch(Exception e)
    		{
    			request.setAttribute("idFilenetFAQ", "ERRO");
    			logger.error(e.getMessage(),e);
    		}		    
	  	}
		
		page = execute(request, response);
		
		return page;
	}
	
	private static String getDocumentos(ArrayList<Conteudo> listaConteudoFAQ)
	{
		Conteudo conteudoFAQ = new Conteudo();
        StringBuilder resultado = new StringBuilder();
        String publicado = "";
        
        if(listaConteudoFAQ != null && listaConteudoFAQ.size() > 0)
        {
            for(int i=0;  i < listaConteudoFAQ.size(); i++)
            {	
            	//<tr><th>Ficheiro</th><th>Idioma</th><th>Tipo Documento</th><th>Data</th><th>Utilizador</th><th>Publicado</th></tr>
            	conteudoFAQ = (Conteudo)listaConteudoFAQ.get(i);
            	
                if(conteudoFAQ.getTipoDocumento().equals("PDF"))
                	publicado = "Sim";
                else 
                	publicado = "Não";
                
                resultado.append("<tr class=\"text_center\"><td><a href=\"ConservatoriasController?action=download&tipo=faq&idioma=" + conteudoFAQ.getIdioma() + "&tipoDoc=" + conteudoFAQ.getTipoDocumento() + "\">" + conteudoFAQ.getNomeDocumento() + "</a></td>");
                resultado.append("<td>" + conteudoFAQ.getIdioma() + "</td>");
                resultado.append("<td>" + conteudoFAQ.getTipoDocumento() + "</td>");
                resultado.append("<td>" + Apr.datetime(conteudoFAQ.getAlteradoEm()) + "</td>");
                resultado.append("<td>" + conteudoFAQ.getAlteradoPor() + "</td>");
                resultado.append("<td>" + publicado + "</td>");
                resultado.append("</tr>");
            }
        }
        
        return resultado.toString();
	}
}
