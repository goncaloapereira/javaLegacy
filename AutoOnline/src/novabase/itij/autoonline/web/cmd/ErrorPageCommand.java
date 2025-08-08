package novabase.itij.autoonline.web.cmd;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.bean.NifUser;
import autoonline.certificado.Certificado;


public class ErrorPageCommand {

	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		session.removeAttribute("mensagem");
				
		String codConservatoria = (session.getAttribute("entidade")==null)?"":(String)session.getAttribute("entidade");
		Certificado certificado = (session.getAttribute("certificado")==null)?null:(Certificado)session.getAttribute("certificado");
		NifUser nifUser = (session.getAttribute("NifUser")==null)?null:(NifUser) session.getAttribute("NifUser");		
		String area = "homepage";
		if(!codConservatoria.equals("")){
			area = "/Conservatorias";
		} else if(certificado!=null){
			area = "/Certificados";
		} else if(nifUser!=null){
			area = "/Contribuintes";
		}
		String razao = (request.getAttribute("razao")==null)?"":(String)request.getAttribute("razao");
		
		String page = area + "/error_page.jsp";		
		String mensagem = (request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
		
		if(area.equals("/Conservatorias")){
			
			String perfil = (session.getAttribute("perfil")==null)?"":(String)request.getAttribute("perfil");
			if("SA".equals(perfil)){
				mensagem = mensagem.equals("")?"error.message66":mensagem;
			}
			
		} else if(area.equals("/Certificados")){
			
			if(razao.equals("certinvalido")){
				mensagem = mensagem.equals("")?"error.message53":mensagem;
				session.setAttribute("certificado",null);
			}		
			if(razao.equals("certvalidarautenticidade")){
				mensagem = mensagem.equals("")?"error.message54":mensagem;
				session.setAttribute("certificado",null);
			}
			if(razao.equals("certrevogado")){
				
				mensagem = mensagem.equals("")?"error.message55":mensagem;
				
				if(certificado.getTipo() != null  && certificado.getTipo().equalsIgnoreCase("C")){
					mensagem = mensagem.equals("")?"error.message77":mensagem;
				}
				
				session.setAttribute("certificado",null);
			}
			if(razao.equals("nocert")){
				mensagem = mensagem.equals("")?"error.message56":mensagem;
			}
			if(razao.equals("timestamp")){
				mensagem = mensagem.equals("")?"error.message41":mensagem;
			}
			if(razao.equals("insereBD")){
				mensagem = mensagem.equals("")?"error.message50":mensagem;
			}
			if(razao.equals("suprimentoNaoPago")){
				mensagem = mensagem.equals("")?"error.message84":mensagem;
			}
			
		} else if(area.equals("/Contribuintes")){
									
			if(razao.equals("timestamp")){
				mensagem = mensagem.equals("")?"error.message41":mensagem;
			}
			if(razao.equals("insereBD")){
				mensagem = mensagem.equals("")?"error.message50":mensagem;
			}
			
		} else if(area.equals("homepage")){
			
			page = "/error_page.jsp";
			
			if(razao.equals("pessoaColectiva")){
				mensagem = mensagem.equals("")?"error.message61":mensagem;
			
			} else if(razao.equals("dgita")){
				mensagem = mensagem.equals("")?"error.message62":mensagem;
			
			} else if(razao.equals("nocert")){
				mensagem = mensagem.equals("")?"error.message63":mensagem;
					
			}

			session.setAttribute("mensagem", mensagem);
		}
		
		request.setAttribute("mensagem", mensagem);
		
		return page;
	}
}
