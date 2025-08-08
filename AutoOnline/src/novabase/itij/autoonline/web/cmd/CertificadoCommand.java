package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.data.VoCertificados;

import org.apache.log4j.Logger;

import autoonline.pedido.Operacoes;
 
@SuppressWarnings("deprecation")
public class CertificadoCommand {

	private static Logger logger = Logger.getLogger(CertificadoCommand.class);
			
	public static String executeSearch(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Conservatorias/certificados.jsp";
		
		HttpSession session = request.getSession();
		boolean bErro = false;
		String login = (String)session.getAttribute("login");
	
		String  numdoc1=(request.getParameter("numdocumento1")==null)?"":(String)request.getParameter("numdocumento1");
		String  numdoc2=(request.getParameter("numdocumento2")==null)?"":(String)request.getParameter("numdocumento2");
		String  tipodoc1=(request.getParameter("tipodocumentocombo1")==null)?"":(String)request.getParameter("tipodocumentocombo1");
				
		
		Operacoes op = new Operacoes(login);	
		
		try{
			ArrayList<VoCertificados> listaCertificados = op.pesquisaCertificados(numdoc1,tipodoc1,numdoc2);
			session.setAttribute("listaCertificados", listaCertificados);
			
			
		}catch(Exception e){
			logger.error(e.getMessage(), e);
			bErro = true;
		}
		
		if(bErro) {
			return ErrorPageCommand.execute(request,response);
		} else {
			page = CertificadoCommand.executeBack(request, response);
		}
		
		return page;
	}
	
	@SuppressWarnings("unchecked")
	public static String executeChange(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Conservatorias/certificados.jsp";
		
		HttpSession session = request.getSession();
		boolean bErro = false;
		String login = (String)session.getAttribute("login");
	
		ArrayList<VoCertificados> listaCertificados = (ArrayList<VoCertificados>) session.getAttribute("listaCertificados");
			
		String id1 = String.valueOf(listaCertificados.get(0).getId());
		String id2 = String.valueOf(listaCertificados.get(1).getId());
		
		logger.error("Reafectação de Certificados: " + listaCertificados.get(0).getNumDocumento() +" com o id=" + id1 + " para " + listaCertificados.get(1).getNumDocumento() + " com o id=" + id2 +" do tipo " + String.valueOf(listaCertificados.get(0).getTipo()));
		
		Operacoes op = new Operacoes(login);	
		
		try{
			
			String count = op.alteraIds(id1,id2);
			session.setAttribute("registosalterados",count);
			
		
		}catch(Exception e){
			logger.error(e.getMessage(), e);
			bErro = true;
		}
		
		if(bErro) {
			return ErrorPageCommand.execute(request,response);
		} else {
			page = CertificadoCommand.executeSucesso(request, response);
		}
		
		return page;
	}
	
	public static String executeBack(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Conservatorias/certificados.jsp";
		
		return page;
	}
	
	public static String executeSucesso(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Conservatorias/certificados.jsp?sucesso=1";
		
		return page;
	}
	
	
}
