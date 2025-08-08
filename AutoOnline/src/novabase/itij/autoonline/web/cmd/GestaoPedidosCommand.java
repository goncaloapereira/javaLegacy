package novabase.itij.autoonline.web.cmd;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;
import novabase.itij.autoonline.data.VoSuprimentos;

import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.exception.AutoOnlineException;

public class GestaoPedidosCommand {

	private static Logger logger = Logger.getLogger(GestaoPedidosCommand.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {

		HttpSession session = request.getSession();
		String login = (String)session.getAttribute("login");
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		if(!perfil.equals(Constants.PERFIL_SUPERADMIN)){
			logger.error("O utilizador " + login + " não tem permissões para a acção pretendida");
			return ErrorPageCommand.execute(request, response);
		}
		return "/Conservatorias/gestaoPedidos.jsp";
	}
	@SuppressWarnings("unchecked")
	public static String executeAtrasoAmaAdmin(HttpServletRequest request, HttpServletResponse response) {
		logger.error("########## Início da Correcção de Pedidos por Atraso dos lotes da AMA ##########");

		HttpSession session = request.getSession();
		String login = (String)session.getAttribute("login");
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		String report = "";
		int nrCorrections = 0;
		List<String> notCorrected = new ArrayList<String>();
		if(perfil.equals(Constants.PERFIL_SUPERADMIN)){
			DataContext ctx = DataContext.createDataContext();
			Date now = new Date();
			String minDate = request.getParameter("data_inicio");
			String maxDate = request.getParameter("data_fim");
			request.setAttribute("data_inicio", minDate);
			request.setAttribute("data_fim", maxDate);
			if(minDate == null || maxDate == null) {
				// Escrever mensagem de erro
				return ErrorPageCommand.execute(request, response);
			}
			SQLTemplate sqlTemplateQuery = new SQLTemplate(VoPedidosRegisto.class,
					"SELECT P.* from VO_PEDIDOS_REGISTO P JOIN VO_REF_MB_PEDIDO REF_MB ON REF_MB.ID = P.ID_REF_MB " +
					"WHERE P.ESTADO IN (" + Constants.REQUERIDO + "," + Constants.CANCELADO +") AND " +
					"REF_MB.DATA_LIMITE > to_date('" + minDate + "', 'dd-mm-yyyy') AND " +
					"REF_MB.DATA_LIMITE < to_date('" + maxDate + "', 'dd-mm-yyyy')");
			List<VoPedidosRegisto> list = ctx.performQuery(sqlTemplateQuery.createQuery(null));
			for (VoPedidosRegisto pedido: list) {
				try {
					if(pedido.getEstado() == Constants.CANCELADO) {
						if(Constants.TIPO_SUPRIMENTO.equals(pedido.getTipoPedido())) {
							// Analisar o pedido base para decidir se se faz alteracoes
							VoSuprimentos suprimento = pedido.getSuprimentoToSuprimentoPedido();
							VoPedidosRegisto pedidoBase = suprimento.getPedidoFromSuprimentoPedidos();
							if(pedidoBase.getEstado() != Constants.APRESENTADO) {
								notCorrected.add(pedido.getNumPedido() + " - O pedido base já foi tratado pela Conservatória");
								throw new AutoOnlineException("O suprimento " + pedido.getNumPedido() + 
										" não pode ser corrigido relativamente ao atraso nos lotes da AMA " +
										"porque o pedido base já foi tratado pela Conservatória");
							}
							pedidoBase.setEstado(Constants.CORRECTIVO);
							pedidoBase.setAlteradoEm(now);
							pedidoBase.setAlteradoPor(login);
						}
						pedido.setEstado(Constants.REQUERIDO);
						pedido.setAlteradoEm(now);
						pedido.setAlteradoPor(login);
					}
					VoRefMbPedido refMb = pedido.getPedidoToRefMb();
					SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
					refMb.setDataLimite(formater.parse(maxDate));
					refMb.setAlteradoEm(now);
					refMb.setAlteradoPor(login);
					ctx.commitChanges();
					nrCorrections++;
					logger.error("O pedido " + pedido.getNumPedido() + " foi corrigido relativamente ao atraso nos lotes da AMA.");
				} catch (AutoOnlineException e) {
					notCorrected.add(pedido.getNumPedido() + " - " + e.getMessage());
					logger.error(e.getMessage());
					ctx.rollbackChanges();
				} catch (Exception e) {
					notCorrected.add(pedido.getNumPedido() + " - " + e.getMessage());
					logger.error("Ocorreu um erro que impediu a correcção relativamente ao atraso nos lotes da AMA do pedido " + pedido.getNumPedido(), e);
					ctx.rollbackChanges();
				}
			}
		} else {
			// Escrever mensagem de erro
			logger.error("O utilizador " + login + " não tem permissões para a acção pretendida");
			return ErrorPageCommand.execute(request, response);
		}
		report = "Foram corrigidos " + nrCorrections + " pedidos.";
		if(notCorrected.size() > 0) {
			report += "<br/>Os seguintes pedidos não puderam ser corrigidos:";
			for(String nrPedido: notCorrected) {
				report += "<br/>- " + nrPedido;
			}
		}
		request.setAttribute("report",report);
		return "/Conservatorias/gestaoPedidos.jsp";
	}

}
