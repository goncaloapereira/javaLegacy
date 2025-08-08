package novabase.itij.autoonline.web.cmd;

import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.business.BusinessPostais;
import novabase.itij.autoonline.dwr.Remote;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.log4j.Logger;

public class PostaisCommand {
	
	private static Logger logger = Logger.getLogger(PostaisCommand.class);
	
	@SuppressWarnings("unchecked")
	public static String executeUpdate(HttpServletRequest request, HttpServletResponse response) {
		
		boolean success = false;
		String mensagemErro = "";
		
		ServletFileUpload servletFileUpload = new ServletFileUpload(new DiskFileItemFactory());

		List fileItemsList = null;
		try {
			fileItemsList = servletFileUpload.parseRequest(request);
		} catch (Exception e) {
			logger.error(e.getMessage());			
			request.setAttribute("mensagemErro", "Não foi possível realizar o upload de documento.");
			return "/Conservatorias/postais.jsp";
		}			
		
		Iterator<FileItem> it = fileItemsList.iterator();
		
		while (it.hasNext()){
			FileItem fileItem = (FileItem)it.next();
			if (fileItem.isFormField()){
				/* The file item contains a simple name-value pair of a form field */				
			
			} else{
				/* The file item contains an uploaded file */
		    	String nomeDocumento="";
		    	String extensao="";

		    	String fileName = fileItem.getName();
		    	fileName = fileName.replace('\\', '/');
		    	String [] splFileName = fileName.split("/"); 
		    	
		    	if(splFileName.length>0){
		    		nomeDocumento=splFileName[splFileName.length-1];
		    		String [] splFileName2=nomeDocumento.replace(".","/").split("/");
		    		if(splFileName2.length>1){
		    			extensao = splFileName2[splFileName2.length-1];
		    			nomeDocumento = (nomeDocumento.substring(0,nomeDocumento.length()-extensao.length()-1)).replace("'", "´");
		    		}
		    	}
		    	//verifica extensoes
		    	if(!extensao.toUpperCase().equals("TXT")){
		    		mensagemErro = "Só é possivel o upload de ficheiros com extensão .txt.";
		    	}else if (extensao.equals("")){
		    		mensagemErro = "Não é possivel o upload de ficheiros sem extensão.";
		    	}else if ((nomeDocumento+"."+extensao).length()>40){
		    		mensagemErro = "O nome do ficheiro deverá ter no máximo 40 caracteres.";
		    	}else{
		    		success = BusinessPostais.addCodigosPostais(fileItem, request);
		    	}
			}
		}
		
		if(!"".equals(mensagemErro)){
			request.setAttribute("mensagemErro", mensagemErro);
		} else if (success){
			request.setAttribute("sucessoUpdate", "Actualização de códigos postais efectuada com sucesso.");
		}else {
			request.setAttribute("mensagemErro", "O nome do ficheiro deverá ter no máximo 40 caracteres.");
		}
		
		return "/Conservatorias/postais.jsp";
	}

	
	public static String executeSearch(HttpServletRequest request, HttpServletResponse response) {
		
		String Cp4 = request.getParameter("cp4");
		String Cp3 = request.getParameter("cp3");
		
		if ("".equals(Cp4) && "".equals(Cp3)) {
			request.setAttribute("localidade", "");
			return "/Conservatorias/postais.jsp";
		}
		
		Remote remote = new Remote();
		
		try {
			request.setAttribute("localidade", remote.getLocalidade(Cp4, Cp3));
			request.setAttribute("cp4", Cp4);
			request.setAttribute("cp3", Cp3);
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("msgSearch", "Código Postal indicado é inválido.");
		}
		
		return "/Conservatorias/postais.jsp";
	}
	
	
	public static String executeChange(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Conservatorias/postais.jsp";
		
		String Cp4 = Apr.nullToEmpty(request.getParameter("cp4alterar"));
		String Cp3 = Apr.nullToEmpty(request.getParameter("cp3alterar"));
		String cpalfAlterar = Apr.nullToEmpty(request.getParameter("cpalfalterar"));
		String localidadeAlt = Apr.nullToEmpty(request.getParameter("localidadealt"));
		
		request.setAttribute("cp4", Cp4);
		request.setAttribute("cp3", Cp3);
		
		if ("".equals(cpalfAlterar)) {
			request.setAttribute("msgSearch", "Por favor preencha a localidade.");
			request.setAttribute("localidade", localidadeAlt);
			return page;
		}
		
		if (BusinessPostais.changeCodigoPostal(Cp4, Cp3, cpalfAlterar)) {
			request.setAttribute("msgSearch", "Código postal alterado com sucesso.");
			request.setAttribute("localidade", cpalfAlterar);
		}else{
			request.setAttribute("msgSearch", "Serviço temporariamente indisponível. Por favor tente mais tarde.");
		}
		
		return page;
	}
	
	
	public static String executeAdd(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Conservatorias/postais.jsp";
		
		String mensagem = "";
		
		String Cp4add = Apr.nullToEmpty(request.getParameter("cp4add"));
		String Cp3add = Apr.nullToEmpty(request.getParameter("cp3add"));
		String cpalf = Apr.nullToEmpty(request.getParameter("cpalf"));
		
		request.setAttribute("cpalf", cpalf);
		request.setAttribute("cp4add", Cp4add);
		request.setAttribute("cp3add", Cp3add);
		
		if ("".equals(Cp4add) || "".equals(Cp3add) || "".equals(cpalf)) {
			request.setAttribute("erroAdd", "Por favor preencha os campos obrigatórios:");
			return page;
		}
		
		if (Cp4add.length() != 4 || Cp3add.length() != 3) {
			request.setAttribute("erroAdd", "Código Postal indicado é inválido.");
			return page;
		}
		
		if (BusinessPostais.findCodigoPostal(Cp4add, Cp3add).size() != 0) {
			request.setAttribute("erroAdd", "O código postal já existe.");
			return page;
		}
		
		mensagem = BusinessPostais.addCodigoPostal(Cp4add, Cp3add, cpalf);
		
		if ("Serviço temporariamente indisponível. Por favor tente mais tarde.".equals(mensagem)) {
			request.setAttribute("erroAdd", mensagem);
		}else {
			request.setAttribute("sucessoAdd", mensagem);
		}

		return page;
	}
	
}
