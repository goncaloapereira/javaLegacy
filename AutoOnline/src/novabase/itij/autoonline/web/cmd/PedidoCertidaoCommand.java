/**
 * 
 */
package novabase.itij.autoonline.web.cmd;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.EstatisticaCertidoes;
import novabase.itij.autoonline.business.BusinessCertidao;
import novabase.itij.autoonline.business.BusinessConservatorias;
import novabase.itij.autoonline.business.BusinessPesquisas;
import novabase.itij.autoonline.data.ChaveAcesso;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;

import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.comunicacoes.Email;
import autoonline.exception.AutoOnlineException;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
//import nl.captcha.Captcha;
import novabase.itij.autoonline.utils.AppUtils;
import novabase.itij.autoonline.utils.AppUtils.Strings;
import org.apache.commons.lang.StringUtils;
import pt.mj.igfej.auto.utils.*;

/**
 * @author NB15762
 *
 */
public class PedidoCertidaoCommand {

	private final static Logger LOG = Logger.getLogger(PedidoCertidaoCommand.class);

	public static String execute(HttpServletRequest request, HttpServletResponse response) {

		final String lang = (String)request.getSession().getAttribute("language");

		final VoPedidosRegisto pedido = new VoPedidosRegisto();
		final VoIntervenientes requerente = new VoIntervenientes();

		//Dados do Pedido
		pedido.setMatricula(request.getParameter("matricula") != null ? request.getParameter("matricula").toUpperCase() : null);
		pedido.setMarca(request.getParameter("marca"));
		pedido.setNumQuadro(request.getParameter("quadro"));

		//Dados do Requerente
		requerente.setNome(request.getParameter("nome_requerente"));
		requerente.setEmail(request.getParameter("email_requerente"));
		requerente.setDocId(-1);
		requerente.setQualidade(Constants.INTERV_REQUERENTE);

		request.setAttribute("pedido", pedido);
		request.setAttribute("requerente", requerente);

//		boolean verify=false;
//		try {
//			HttpSession session = request.getSession();		
//		    String captcha_state= (String) session.getAttribute("captcha_state");
//            if (captcha_state != null && "ok".equals(captcha_state)){
//            	verify = true; // VerifyRecaptcha.verify(gRecaptchaResponse);
//            }
//            session.setAttribute("captcha_state",null);
//		} catch (Exception e1) {
//			e1.printStackTrace();
//		}
//		if (!verify) {
//			request.setAttribute("errorMessage","error.message45");	
//			return "/pedidoCertidaoOnline1.jsp";
//		}

		//  check data consistency
		if (Strings.hasSomeEmpty(pedido.getMatricula(), requerente.getNome(), requerente.getEmail())) {
			LOG.error("some required fileds are empty.");
			request.setAttribute("errorMessage", "error.message26");
			return "/pedidoCertidaoOnline1.jsp";
		}

		// check email
		if (!Email.isValid(requerente.getEmail())) {

//			LOG.error("mail not valid: " + requerente.getEmail());

			try {
				request.setAttribute("errorMessage", 
						AppUtils.Internationalization.getPropertyValue("script.mandatory5", lang).replace("{0}",
								AppUtils.Internationalization.getPropertyValue("interv.reqemail", lang)));
			} catch (Exception e) {
				LOG.error("failed prepaing user message for invalid e-mail: " + requerente.getEmail(), e);
				request.setAttribute("errorMessage", "error.message26");
			}

			return "/pedidoCertidaoOnline1.jsp";
		}

		//  check plate
		String mensagemErro = Utils.validaMatriculaObtemImposto(pedido, Constants.ACTO_PEDIDO_CERTIDAO, Constants.REVENDEDOR_NENHUM, false);
		if(mensagemErro != null && !mensagemErro.equals("")) {
			// Erro na validação			
			request.setAttribute("errorMessage", mensagemErro);
			return "/pedidoCertidaoOnline1.jsp";
		}

		VoRefMbPedido dadosPagamento = null;
		ChaveAcesso chaveAcesso = new ChaveAcesso();
		BusinessCertidao pedidoop = new BusinessCertidao("anonimo");

		// insert on BD
		try{
			dadosPagamento = pedidoop.inserePedidoCertidao(pedido, requerente, chaveAcesso);
		}catch(Exception e){
//			LOG.error("Erro na criação do Pedido de Certidão Permanente", e.getCause());

			request.setAttribute("errorMessage", "error.message26");
			return "/pedidoCertidaoOnline1.jsp";
		}

		request.setAttribute("dadosPagamento", dadosPagamento);
		request.setAttribute("chaveAcesso", chaveAcesso);

		return "/pedidoCertidaoOnline2.jsp";         
	}

	public static String executeBackoffice(HttpServletRequest request, HttpServletResponse response) 
	{
		HttpSession session = request.getSession();
		String login = (String)session.getAttribute("login");
		String perfil = (String)session.getAttribute("perfil");
		String codConservatoria = (String) session.getAttribute("entidade");
		String page = "/Conservatorias/criacaoCertidao.jsp";

		if(request.getParameter("matricula") == null || request.getAttribute("chaveAcesso") != null) {
			return page;
		}		

		VoPedidosRegisto pedido = new VoPedidosRegisto();
		VoIntervenientes requerente = new VoIntervenientes();

		//Dados do Pedido
		pedido.setMatricula(request.getParameter("matricula").toUpperCase());
		pedido.setComentarios(request.getParameter("motivo"));

		//Dados do Requerente
		BusinessConservatorias bcons = new BusinessConservatorias();
		try {
			if(perfil.equals(Constants.PERFIL_SUPERADMIN))
			{
				LOG.error("SUPERADMIN impedido de criar Pedido de Certidão Permanente");
				request.setAttribute("errorMessage", "error.message88");
				return page;
				// requerente.setNome(login);
				// pedido.setCriadoPor(login);
			}
			else
			{
				requerente.setNome(bcons.obtemNomeConservatoriaPorCodigo(codConservatoria));
				pedido.setCriadoPor(codConservatoria);
			}
		} catch (AutoOnlineException e1) {
			LOG.error("Erro na criação do Pedido de Certidão Permanente", e1.getCause());
			request.setAttribute("errorMessage", "error.message26");
			return page;
		}
		requerente.setDocId(-1);
		requerente.setQualidade(Constants.INTERV_REQUERENTE);

		//valida matricula
		String mensagemErro = Utils.validaMatriculaObtemImposto(pedido, Constants.ACTO_PEDIDO_CERTIDAO, Constants.REVENDEDOR_NENHUM, false);

		pedido.setValor(0.0);
		pedido.setValorTotal(0.0);

		request.setAttribute("pedidoCertidao", pedido);

		if(mensagemErro != null && !mensagemErro.equals("")) {
			// Erro na validação			
			request.setAttribute("errorMessage", mensagemErro);
			return page;
		}

		ChaveAcesso chaveAcesso = new ChaveAcesso();
		BusinessCertidao bc = new BusinessCertidao(login);

		try{
			bc.inserePedidoCertidaoBackoffice(pedido, requerente, chaveAcesso);
		}catch(Exception e){
			LOG.error("Erro na criação do Pedido de Certidão Permanente", e.getCause());
			request.setAttribute("errorMessage", "error.message26");
			return page;
		}

		request.setAttribute("chaveAcesso", chaveAcesso);

		return page;
	}

	public static String executeBackofficePesquisar(HttpServletRequest request, HttpServletResponse response) 
	{
		HttpSession session = request.getSession();
		String login = (String)session.getAttribute("login");
		String perfil = (String)session.getAttribute("perfil");
		String page = "/Conservatorias/criacaoCertidao.jsp";
		String criadoPor = "";

		if(request.getParameter("matriculaPesquisa") == null) {
			return page;
		}

		request.setAttribute("matriculaPesquisa", request.getParameter("matriculaPesquisa"));

		//Dados do utilizador
		if(perfil.equals(Constants.PERFIL_SUPERADMIN))
		{
			//criadoPor = login;
		}
		else
		{
			criadoPor = (String) session.getAttribute("entidade");
		}

		BusinessPesquisas bp = new BusinessPesquisas();
		List<ChaveAcesso> listaChavesCertidoesBackoffice = bp.obtemCertidoesBackoffice(request.getParameter("matriculaPesquisa").toUpperCase(), criadoPor);

		session.setAttribute("listaChavesCertidoesBackoffice", listaChavesCertidoesBackoffice);

		return page;
	}

	public static String executeBackofficeEstatistica(HttpServletRequest request, HttpServletResponse response) 
	{
		HttpSession session = request.getSession();
		String page = "/Conservatorias/criacaoCertidao.jsp";

		request.setAttribute("data_inicio", request.getParameter("data_inicio"));
		request.setAttribute("data_fim", request.getParameter("data_fim"));	

		BusinessPesquisas bp = new BusinessPesquisas();
		List<EstatisticaCertidoes> estatisticaCertidoesBackoffice = bp.obtemEstatisticaCertidoesBackoffice(request.getParameter("data_inicio"), request.getParameter("data_fim"));

		session.setAttribute("estatisticaCertidoesBackoffice", estatisticaCertidoesBackoffice);

		return page;
	}

	/*public static String checkCaptcha(HttpServletRequest request) {
        
		final String captchaImage = (request.getParameter("captchaImage") == null) ? "" : (String) request.getParameter("captchaImage");
		final Captcha captcha = (Captcha) request.getSession().getAttribute(Captcha.NAME);

		if (captcha == null || !captcha.isCorrect(captchaImage)) {

			String msg = "error.message45", code = StringUtils.EMPTY;

			try {
				code = AppUtils.UI.getErrorCode(msg);
				msg = AppUtils.Internationalization.getPropertyValue(msg, (String) request.getSession().getAttribute("language"));
			} catch (Exception ex) {
				// quiet exception
			}

			final JsonObject json = new JsonObject();
			json.addProperty("msg", "<b>" + code + "</b>" + msg);

			return json.toString();

		}

		return null;
	}*/

	public static String checkFields(HttpServletRequest request){

		final String lang = (String)request.getSession().getAttribute("language");
		final JsonArray jsonArray = new JsonArray();             

		try {

			// verification code
			if (StringUtils.isEmpty((String) request.getParameter("captchaImage"))) {
				final JsonObject json = new JsonObject();
				json.addProperty("field", "captchaImage");
				json.addProperty("msg", AppUtils.Internationalization.getPropertyValue("geral.preenchimentoobrsingle", lang));
				jsonArray.add(json);
			}

			// plate
			if (StringUtils.isEmpty((String) request.getParameter("matricula"))) {
				final JsonObject json = new JsonObject();
				json.addProperty("field", "matricula");
				json.addProperty("msg", AppUtils.Internationalization.getPropertyValue("geral.preenchimentoobrsingle", lang));
				jsonArray.add(json);
			}

			// name
			if (StringUtils.isEmpty((String) request.getParameter("nome_requerente"))) {
				final JsonObject json = new JsonObject();
				json.addProperty("field", "nome_requerente");
				json.addProperty("msg", AppUtils.Internationalization.getPropertyValue("geral.preenchimentoobrsingle", lang));
				jsonArray.add(json);
			}

			// email
			final String email = (String) request.getParameter("email_requerente");
			// empty name
			if (StringUtils.isEmpty(email)) {
				final JsonObject json = new JsonObject();
				json.addProperty("field", "email_requerente");
				json.addProperty("msg", AppUtils.Internationalization.getPropertyValue("geral.preenchimentoobrsingle", lang));
				jsonArray.add(json);                   
			}else if(!Email.isValid(email)){ // not valid
				final JsonObject json = new JsonObject();
				json.addProperty("field", "email_requerente");
				final String msg = AppUtils.Internationalization.getPropertyValue("script.mandatory5.1", lang);
				json.addProperty("msg", msg.replace("{0}", AppUtils.Internationalization.getPropertyValue("geral.email.address", lang)));
				jsonArray.add(json);                    
			}

		} catch (IOException ioEx) {
			// quiet ex
		}    

		return jsonArray.size() > 0 ? jsonArray.toString() : null;

	}

}
