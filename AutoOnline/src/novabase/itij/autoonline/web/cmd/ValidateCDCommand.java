package novabase.itij.autoonline.web.cmd;

import java.security.cert.X509Certificate;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import novabase.itij.autoonline.web.CertificadosController;

import sun.security.x509.X509CertImpl;

import autoonline.certificado.Certificado;
import autoonline.certificado.OperacoesCD;

public class ValidateCDCommand {
	
	private static Logger logger = Logger.getLogger(ValidateCDCommand.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		String page = ErrorPageCommand.execute(request,response);
		
		HttpSession session = request.getSession();
		
		boolean bErro = false;
		
		
		if(request.getAttribute("javax.servlet.request.X509Certificate")!=null){
						
			bErro = !isCertificateValid(request, response);
			
			if(bErro){
				return "/Certificados/error_page.jsp";
			}
			
			String logOut = (session.getAttribute("logout")==null)?"N":(String)session.getAttribute("logout");

			Certificado certificado = (Certificado) session.getAttribute("certificado");
			String razao = (request.getAttribute("razao")==null)?"":(String)request.getAttribute("razao");
			
			if(certificado == null) {
				session.setAttribute("certificado",null);
				request.setAttribute("razao", "nocert");
				return ErrorPageCommand.execute(request, response);			
			}else if(!razao.equals("")){
				return ErrorPageCommand.execute(request, response);	
			}else if(logOut.equals("Y")){
				page = "/homepage.jsp";	
			}else if(request.getParameter("op")==null){
				CertificadosController.removeSessions(request, response);
				page = "/Certificados/ServicosOnline.jsp";
			}else if(((String)request.getParameter("op")).equals("1")){
				if(request.getParameter("regime")==null)
					page = "/Certificados/PrePasso1.jsp?novoPedido=1";
				else if(((String)request.getParameter("regime")).equals("T"))
					page = NovoPedidoRTCommand.execute(request, response);
				else if(((String)request.getParameter("regime")).equals("A"))
					page = NovoPedidoApCommand.execute(request, response);
			}else if(((String)request.getParameter("op")).equals("2")){
				page = "/Certificados/pedidosConsulta.jsp";			
			}else if(((String)request.getParameter("op")).equals("3")){
				String id=(request.getParameter("id")==null)?"":(String)request.getParameter("id");  
				page = "/Certificados/pedidosDetalhe.jsp?chaveAcesso="+id;
			}
		}else{
			session.setAttribute("certificado",null);
			request.setAttribute("razao", "nocert");
			return ErrorPageCommand.execute(request, response);
		}			
		
		return page;
	}
	
	public static boolean isCertificateValid(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		if(request.getAttribute("javax.servlet.request.X509Certificate")!=null){
			
			X509Certificate ax509certificate[] = (X509Certificate[])request.getAttribute("javax.servlet.request.X509Certificate");
			
			Certificado certificado = new Certificado();
			OperacoesCD operacoes = new OperacoesCD();
			try {
				certificado = operacoes.validateCD((X509CertImpl)ax509certificate[0]);

			} catch (Exception e) {
				logger.error(e.getMessage(), e);
				request.setAttribute("mensagem","error.message75");
				return false;
			}
			
			if(certificado.getEstado().equals("A")){
				session.setAttribute("certificado",certificado);
			}else if(certificado.getEstado().equals("I")){
				request.setAttribute("razao","certinvalido");
				session.setAttribute("certificado",certificado);
			}else if(certificado.getEstado().equals("N")){
				session.setAttribute("certificado",certificado);
				request.setAttribute("razao","certvalidarautenticidade");
			}else if(certificado.getEstado().equals("R")){
				session.setAttribute("certificado",certificado);
				request.setAttribute("razao","certrevogado");
			}
			return true;
		}
		
		return false;
	}

}
