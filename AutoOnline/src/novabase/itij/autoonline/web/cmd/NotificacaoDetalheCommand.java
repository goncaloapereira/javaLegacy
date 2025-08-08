/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.web.cmd;

import static application.properties.Constants.PERFIL_ADMIN;
import static application.properties.Constants.PERFIL_SUPERADMIN;
import autoonline.comunicacoes.Comunicacoes;
import autoonline.pedido.Operacoes;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import novabase.itij.autoonline.bean.PesquisaPedido;
import novabase.itij.autoonline.business.BusinessNotificacoes;
import novabase.itij.autoonline.data.VoNotificacao;
import static novabase.itij.autoonline.data.VoNotificacao.ATIVA;
import static novabase.itij.autoonline.data.VoNotificacao.CONFIRMED_NOTIFICATION_MSG;
import static novabase.itij.autoonline.data.VoNotificacao.INACTIVED_NOTIFICATION_MSG;
import novabase.itij.autoonline.data.VoNotificacao.JsNotification;
import static novabase.itij.autoonline.data.VoNotificacao.NEW_NOTIFICATION_MSG;
import novabase.itij.autoonline.utils.AppUtils;
import static novabase.itij.autoonline.utils.AppUtils.DateTime.DatePattern.DATE2;
import novabase.itij.autoonline.utils.AppUtils.Enumerations;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.apache.log4j.Logger;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class NotificacaoDetalheCommand {

    public final static String DEFAULT_PAGE = "/Conservatorias/notificacaoDetalhe.jsp";
    public final static String CARTA_NOTIFICACAO_PAGE = "/Conservatorias/printCartaNotificacaoRPE.jsp";

    private final static Logger logger = Logger.getLogger(NotificacaoDetalheCommand.class);

    public static String execute(HttpServletRequest request, HttpServletResponse response) {

        final HttpSession session = request.getSession();

        final String action = (String) request.getParameter("action");
        final String user = (String) session.getAttribute("login");

        final PesquisaPedido pesquisaPedido = Enumerations.contains(session.getAttributeNames(), "pesquisaPedido") ? (PesquisaPedido) session.getAttribute("pesquisaPedido") : new PesquisaPedido();
        //JsNotification jsNotification = Enumerations.contains(session.getAttributeNames(), "jsNotification") ? (JsNotification) session.getAttribute("jsNotification") : new JsNotification();
        final JsNotification jsNotification = new JsNotification();

        String perfil = (session.getAttribute("perfil") == null) ? "" : (String) session.getAttribute("perfil");

        try {

            if (action.equals("criarNotificacao")) {

                // just a stupid code for "some kind of people"
                if (PERFIL_SUPERADMIN.equals(perfil)) {
                    return GestaoNotificacoesCommand.DEFAULT_PAGE;
                }

                pesquisaPedido.setPedidoPesquisa(Operacoes.getPedido(request.getParameter("numPedido")));
                pesquisaPedido.setNotificacao(new VoNotificacao());

                // notification address
                pesquisaPedido.getNotificacao().setNome(pesquisaPedido.getComprador().getNome());
                pesquisaPedido.getNotificacao().setMorada(pesquisaPedido.getComprador().getMorada());
                pesquisaPedido.getNotificacao().setCodigoPostal4(pesquisaPedido.getComprador().getCodigoPostal4());
                pesquisaPedido.getNotificacao().setCodigoPostal3(pesquisaPedido.getComprador().getCodigoPostal3());
                pesquisaPedido.getNotificacao().setLocalidade(pesquisaPedido.getComprador().getLocalidade());
                pesquisaPedido.getNotificacao().setEmail(pesquisaPedido.getComprador().getEmail());

                jsNotification.setHideBtnNew(false);

            } else if (action.equals("efetuarNotificacao")) {

                pesquisaPedido.setNotificacao(new VoNotificacao());

                pesquisaPedido.getNotificacao().setIdPedido(pesquisaPedido.getPedidoPesquisa().getId());
                pesquisaPedido.getNotificacao().setNumPedido(pesquisaPedido.getPedidoPesquisa().getNumPedido());
                pesquisaPedido.getNotificacao().setMarca(pesquisaPedido.getPedidoPesquisa().getMarca());
                pesquisaPedido.getNotificacao().setMatricula(pesquisaPedido.getPedidoPesquisa().getMatricula());
                // notification address
                pesquisaPedido.getNotificacao().setNome(request.getParameter("nome"));
                pesquisaPedido.getNotificacao().setMorada(request.getParameter("morada"));
                pesquisaPedido.getNotificacao().setCodigoPostal4(request.getParameter("codPostal4"));
                pesquisaPedido.getNotificacao().setCodigoPostal3(request.getParameter("codPostal3"));
                pesquisaPedido.getNotificacao().setLocalidade(request.getParameter("localidade"));
                pesquisaPedido.getNotificacao().setEmail(request.getParameter("email"));
                // missing elements        
                pesquisaPedido.getNotificacao().setElementosFalta(request.getParameter("elementosFalta"));
                // notification details
                pesquisaPedido.getNotificacao().setTipoNotificacao(Integer.valueOf(request.getParameter("tipoNotificacao")));
                pesquisaPedido.getNotificacao().setEstadoNotificacao(ATIVA);

                new Operacoes(user).insertNotification(pesquisaPedido.getNotificacao());

                pesquisaPedido.getPedidoPesquisa().setDataNotificacao(pesquisaPedido.getNotificacao().getDataNotificacao());

                // set values                
                jsNotification.setType(pesquisaPedido.getNotificacao().getTipoNotificacao());
                jsNotification.setStatus(pesquisaPedido.getNotificacao().getEstadoNotificacao());

                // graphical elements
                if (PERFIL_ADMIN.equals(perfil) && pesquisaPedido.getNotificacao().isAtiva()) {
                    jsNotification.setHideOperations(false);
                } else if ((!(PERFIL_ADMIN.equals(perfil) || PERFIL_SUPERADMIN.equals(perfil))) && pesquisaPedido.getNotificacao().isAtiva()) {
                    jsNotification.setHideConfirmationDate(false);
                    jsNotification.setDisableConfirmationDate(false);
                    jsNotification.setHideBtnConfirm(false);
                }

                request.setAttribute("goodMessage", NEW_NOTIFICATION_MSG);

            } else if (action.equals("ultimanotificacaodetalhe") && StringUtils.isNotEmpty(request.getParameter("numPedido"))) {

                pesquisaPedido.setPedidoPesquisa(Operacoes.getPedido(request.getParameter("numPedido")));
                pesquisaPedido.setNotificacao(BusinessNotificacoes.getLastNotification(pesquisaPedido.getPedidoPesquisa()));

                // set values                
                jsNotification.setType(pesquisaPedido.getNotificacao().getTipoNotificacao());
                jsNotification.setStatus(pesquisaPedido.getNotificacao().getEstadoNotificacao());

                // graphical elements
                if (PERFIL_ADMIN.equals(perfil) && pesquisaPedido.getNotificacao().isAtiva()) {
                    jsNotification.setHideOperations(false);
                } else if ((!(PERFIL_ADMIN.equals(perfil) || PERFIL_SUPERADMIN.equals(perfil))) && pesquisaPedido.getNotificacao().isAtiva()) {
                    jsNotification.setHideConfirmationDate(false);
                    jsNotification.setDisableConfirmationDate(false);
                    jsNotification.setHideBtnConfirm(false);
                } else if (pesquisaPedido.getNotificacao().isConfirmada()) {
                    jsNotification.setHideConfirmationDate(false);
                } else if (pesquisaPedido.getNotificacao().isInativa()) {
                    jsNotification.setHideInactivationCause(false);
                }

            } else if (action.equals("notificacaodetalhe") && StringUtils.isNotEmpty(request.getParameter("idNotificacao"))) {

                // set objects
                pesquisaPedido.setNotificacao(BusinessNotificacoes.getNotificacao(request.getParameter("idNotificacao")));
                pesquisaPedido.setPedidoPesquisa(Operacoes.getPedido(pesquisaPedido.getNotificacao().getNumPedido()));

                // set values                
                jsNotification.setType(pesquisaPedido.getNotificacao().getTipoNotificacao());
                jsNotification.setStatus(pesquisaPedido.getNotificacao().getEstadoNotificacao());

                // graphical elements
                if (PERFIL_ADMIN.equals(perfil) && pesquisaPedido.getNotificacao().isAtiva()) {
                    jsNotification.setHideOperations(false);
                } else if ((!(PERFIL_ADMIN.equals(perfil) || PERFIL_SUPERADMIN.equals(perfil))) && pesquisaPedido.getNotificacao().isAtiva()) {
                    jsNotification.setHideConfirmationDate(false);
                    jsNotification.setDisableConfirmationDate(false);
                    jsNotification.setHideBtnConfirm(false);
                } else if (pesquisaPedido.getNotificacao().isConfirmada()) {
                    jsNotification.setHideConfirmationDate(false);
                } else if (pesquisaPedido.getNotificacao().isInativa()) {
                    jsNotification.setHideInactivationCause(false);
                }

            } else if (action.equals("confirmarNotificacao")) {

                VoNotificacao notification = pesquisaPedido.getNotificacao();
                
                BusinessNotificacoes.confirm(DateUtils.parseDate(request.getParameter("dataConfirmacao"), new String[]{DATE2.toString()}), notification, user);

                // set values                
                jsNotification.setType(notification.getTipoNotificacao());
                jsNotification.setStatus(notification.getEstadoNotificacao());
                jsNotification.setHideConfirmationDate(false);
                
                // notification via email
                Comunicacoes.sendNotificationTemplate(pesquisaPedido);               
                
                request.setAttribute("goodMessage", CONFIRMED_NOTIFICATION_MSG);

            } else if (action.equals("inativarNotificacao")) {

                VoNotificacao notification = pesquisaPedido.getNotificacao();

                BusinessNotificacoes.disable(request.getParameter("motivoInactivacao"), notification, user);

                // set values                
                jsNotification.setType(notification.getTipoNotificacao());
                jsNotification.setStatus(notification.getEstadoNotificacao());
                jsNotification.setHideInactivationCause(false);

                request.setAttribute("goodMessage", INACTIVED_NOTIFICATION_MSG);

            } else if (action.equals("cartanotificacao") && StringUtils.isNotEmpty(request.getParameter("id")) && StringUtils.isNotEmpty(request.getParameter("numPedido"))) {

                pesquisaPedido.setNotificacao(BusinessNotificacoes.getNotificacao(request.getParameter("id")));
                pesquisaPedido.setPedidoPesquisa(Operacoes.getPedido(request.getParameter("numPedido")));                
                
                session.setAttribute("pesquisaPedido", pesquisaPedido);

                return CARTA_NOTIFICACAO_PAGE;

            } else {

                return GestaoNotificacoesCommand.DEFAULT_PAGE;

            }

        } catch (Exception ex) {

            logger.error(ex.getMessage(), ex);

        }

        request.setAttribute("optionsTipoNotificacao", AppUtils.UI.getSelectOptions("TN", "", "", true, false));
        request.setAttribute("optionsEstadoNotificacao", AppUtils.UI.getSelectOptions("EN", "", "", true, false));
        session.setAttribute("jsNotification", jsNotification);
        session.setAttribute("pesquisaPedido", pesquisaPedido);

        return DEFAULT_PAGE;
    }

    /*public static String confirm() throws IOException {

     final StringBuilder xml = new StringBuilder();
     xml.append(XML.encoding);
     xml.append("<notification>");

     try {
     BusinessNotificacoes.confirm(DateUtils.parseDate(request.getParameter("date"), new String[]{DATE2.toString()}), pesquisaPedido.getNotificacao(), user);                   
     xml.append("<msg>").append(CONFIRMED_NOTIFICATION_MSG).append("</msg>");
     } catch (Exception ex) {
     xml.append("<errorMsg>").append("De momento não foi possivel realizar esta operação. Por favor tente de novo.").append("</errorMsg>");
     }

     xml.append("</notification>");

     response.setContentType(XML.toString());
     response.getWriter().write(xml.toString());

     return DEFAULT_PAGE;
  
     }*/
}
