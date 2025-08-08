/**
 * 
 */
package novabase.itij.autoonline.web.cmd;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.business.BusinessUtilizadores;

import application.properties.Constants;
import autoonline.codigos.Utilizador;
import nl.captcha.Captcha;

/**
 * @author NB15762
 *
 */
public class LoginCommand {

	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Conservatorias/login.jsp";
		
		HttpSession session = request.getSession();
		
		final String captchaImage = (request.getParameter("captchaImage") == null) ? "": (String) request.getParameter("captchaImage");	
                
                final Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);

		if (captcha != null && !captcha.isCorrect(captchaImage)) {
			request.setAttribute("errorMessage","error.message45");
			request.setAttribute("loginValue", request.getParameter("login"));
			request.setAttribute("passwordValue", request.getParameter("password"));
			return page;
		}
		
		//Codigos login = new Codigos();
		BusinessUtilizadores login = new BusinessUtilizadores();
		try {
			Utilizador utilizador = login.executaLogin(request.getParameter("login"), request.getParameter("password"), 1);
			
			if(!utilizador.getCodUtilizador().equals("")) { 
				session.setAttribute("login",utilizador.getCodUtilizador());
				session.setAttribute("entidade",utilizador.getCodEntidade());
				session.setAttribute("datalogin",utilizador.getDataLogin());
				session.setAttribute("perfil",utilizador.getPerfil());
				session.setAttribute("acedearquivo", utilizador.getAcedeArquivo());
				
				if(utilizador.getPerfil().equals(Constants.PERFIL_CASA) || utilizador.getPerfil().equals(Constants.PERFIL_GRAL)){
					page = StatsCASACommand.execute(request, response);
				
				} else {
					if (request.getParameter("login").equalsIgnoreCase(request.getParameter("password")))
					{
						session.setAttribute("alteraPassword", "true");
						page = UsersCommand.executePerfil(request, response);
					}
					else
					{
						page = PedidosConsultaAllCommand.execute(request, response);
					}
				}
				
			} else {
				session.setAttribute("login",null);
				session.setAttribute("entidade",null);
				session.setAttribute("datalogin",null);
				session.setAttribute("perfil",null);
				session.setAttribute("acedearquivo", null);
			}
		} catch(Exception e) {
			session.setAttribute("login",null);
			session.setAttribute("entidade",null);
			session.setAttribute("datalogin",null);
			session.setAttribute("perfil",null);
			session.setAttribute("acedearquivo", null);
			
			request.setAttribute("errorMessage", e.getMessage());
		} 
		
		return page;
	}
}
