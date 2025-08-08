/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.web.cmd;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import novabase.itij.autoonline.business.BusinessNotificacoes;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class NotificacaoDetalheFrontofficeCommand {

    public final static String DEFAULT_PAGE = "/Certificados/notificacaoDetalhe.jsp";

    private final static Logger logger = Logger.getLogger(NotificacaoDetalheFrontofficeCommand.class);

    public static String execute(HttpServletRequest request, HttpServletResponse response) {

        final HttpSession session = request.getSession();

        final String action = (String) request.getParameter("action");

        if (action.equals("notificacaodetalhe") && StringUtils.isNotEmpty(request.getParameter("idNotificacao"))) {

            session.setAttribute("notificacao", BusinessNotificacoes.getNotificacao(request.getParameter("idNotificacao")));

        }

        return DEFAULT_PAGE;

    }

    public static String executeBack(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        //request - mudanca de tab; session - detalhe do pedido
        String back = request.getParameter("back");
        if (back == null) {
            back = (session.getAttribute("back") == null) ? "" : (String) session.getAttribute("back");
        } else {
            session.setAttribute("back", back);
        }

        if (session.getAttribute("listaTotalNotificacao") == null) {
            return NotificacaoConsultaCertCommand.execute(request, response);
        }

        return NotificacaoConsultaCertCommand.DEFAULT_PAGE;

    }

}
