/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.web.cmd;

import autoonline.pedido.Operacoes;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import novabase.itij.autoonline.bean.PesquisaPedido;
import novabase.itij.autoonline.business.BusinessNotificacoes;
import novabase.itij.autoonline.utils.AppUtils.Enumerations;
import org.apache.commons.lang.StringUtils;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class GestaoNotificacoesCommand {

    public final static String DEFAULT_PAGE = "/Conservatorias/gestaoNotificacoes.jsp";

    public static String execute(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        session.removeAttribute("listaNotificacoes");

        PesquisaPedido pesquisaPedido = Enumerations.contains(session.getAttributeNames(), "pesquisaPedido") ? (PesquisaPedido) session.getAttribute("pesquisaPedido") : new PesquisaPedido();

        pesquisaPedido.getPesquisa().setMatricula((request.getParameter("matricula") == null) ? "" : (String) request.getParameter("matricula"));
        pesquisaPedido.getPesquisa().setNumPedido((request.getParameter("num_pedido") == null) ? "" : (String) request.getParameter("num_pedido"));

        try {

            if (StringUtils.isNotEmpty(pesquisaPedido.getPesquisa().getMatricula()) || StringUtils.isNotEmpty(pesquisaPedido.getPesquisa().getNumPedido())) {
                session.setAttribute("listaNotificacoes", BusinessNotificacoes.getNotifications(pesquisaPedido.getPesquisa()));
            }

        } catch (Exception e) {

            e.printStackTrace();

//			e.printStackTrace();
//			bErro=true;
        }

        return DEFAULT_PAGE;
    }

    public static String executeBack(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        PesquisaPedido pesquisaPedido = Enumerations.contains(session.getAttributeNames(), "pesquisaPedido")
                ? (PesquisaPedido) session.getAttribute("pesquisaPedido")
                : new PesquisaPedido();

        session.setAttribute("pesquisaPedido", pesquisaPedido);

        return DEFAULT_PAGE;

    }

}
