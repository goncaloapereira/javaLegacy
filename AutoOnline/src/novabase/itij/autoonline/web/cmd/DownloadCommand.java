package novabase.itij.autoonline.web.cmd;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import autoonline.certificado.Certificado;

public class DownloadCommand {
	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
				
		HttpSession session = request.getSession();
		
		Certificado certificado = (session.getAttribute("certificado")==null)?null:(Certificado)session.getAttribute("certificado");
		String area = "/Conservatorias";
		if(certificado!=null){
			area = "/Certificados";
		}
		
		String page = area + "/error_page.jsp";		
		
		String tipo = (session.getAttribute("tipo")==null)?"":(String)session.getAttribute("tipo");
		if(tipo.equals("")){
			tipo = (request.getParameter("tipo")==null)?"":request.getParameter("tipo");
		}
				
		if(tipo.equals("backoffice") || tipo.equals("estatistica") || tipo.equals("contabilidade")){
			
			page = "/Conservatorias/DownloadRelatorio";
		
		} else if(tipo.equals("certidao")){
			
			page = "/DownloadCertidao";
			
		} else if(tipo.equals("file")){
			
			page = area + "/DownloadFile";

		} else if(tipo.equals("faq")){
			
			page = "/DownloadFAQ";
			
		}
		
		return page;
	}

}
