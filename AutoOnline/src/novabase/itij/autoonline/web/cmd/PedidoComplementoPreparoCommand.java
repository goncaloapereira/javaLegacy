/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.web.cmd;

import application.properties.AppProperties;
import application.properties.Constants;
import static application.properties.Constants.MAX_CMP_ARTICLE_CHARS;
import autoonline.pedido.Operacoes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoPedidosRegisto.VoPedidosRegistoList;
import novabase.itij.autoonline.data.VoSuprimentos.JsComplemento;
import novabase.itij.autoonline.utils.AppUtils.Chars;
import novabase.itij.autoonline.utils.AppUtils.Internationalization;
import novabase.itij.autoonline.utils.AppUtils.Strings;
import org.apache.cayenne.access.DataContext;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import novabase.itij.autoonline.utils.AppUtils.Numbers;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class PedidoComplementoPreparoCommand {

    public final static String DEFAULT_PAGE = "/Conservatorias/pedidosDetalhe.jsp";

    private final static Logger LOG = Logger.getLogger(PedidoComplementoPreparoCommand.class);

    public static String execute(HttpServletRequest request, HttpServletResponse response) {

        final HttpSession session = request.getSession();

        //comparar em cada passo se existe outro pedido em sessao
        final String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
        if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
            request.setAttribute("razao", "timestamp");
            return ErrorPageCommand.execute(request, response);
        }

        final String tipoPedido = StringUtils.defaultString((String) request.getParameter("tipoPedido"));
        final String tipoPedido2 = StringUtils.defaultString((String) request.getParameter("tipoPedidoActo2"));

        final String article = StringUtils.defaultString((String) request.getParameter("cmp_artigo")).trim();
        final String reason = StringUtils.defaultString((String) request.getParameter("observacoes")).trim();
        final double value = Numbers.to2DecimalsNoRound(StringUtils.defaultString((String) request.getParameter("cmp_valor")).trim().replace(Chars.COMMA, Chars.DOT)); // return 0.0 if fails conversion

        // pedido composto
        final String article2 = StringUtils.defaultString((String) request.getParameter("cmp_artigo2")).trim();
        final String reason2 = StringUtils.defaultString((String) request.getParameter("observacoesActo2")).trim();
        final double value2 = Numbers.to2DecimalsNoRound(StringUtils.defaultString((String) request.getParameter("cmp_valor2")).trim().replace(Chars.COMMA, Chars.DOT)); // return 0.0 if fails conversion

        try {

            // validations
            if (showValidationMessages(article, value, reason, article2, value2, reason2, tipoPedido, tipoPedido2, request)) {
                return PedidoDetalheResumidoCommand.execute(request, response);
            }

            final String numPedido = StringUtils.defaultString((String) request.getParameter("numPedido"));

            final List<VoPedidosRegisto> pedidos = new ArrayList<VoPedidosRegisto>(1);
            if (value > 0) {
                pedidos.add(VoPedidosRegisto.getPedido(numPedido, tipoPedido));
            }
            // exclude TIPO_RESERVA request
            if (!tipoPedido2.isEmpty() && !Constants.TIPO_RESERVA.equals(tipoPedido2) && value2 > 0) {
                pedidos.add(VoPedidosRegisto.getPedido(numPedido, tipoPedido2));
            }

            final VoPedidosRegistoList cmps = new VoPedidosRegistoList(pedidos.size());

            final Operacoes op = new Operacoes((String) session.getAttribute("login"));

            // reserve 50 chars for article
            final String fullReason = reason.isEmpty() ? reason : StringUtils.center(StringUtils.EMPTY, MAX_CMP_ARTICLE_CHARS) + reason;
            String overlayReason2 = StringUtils.EMPTY;
            if (!tipoPedido2.isEmpty()) {
                final String fullReason2 = reason2.isEmpty() ? reason2 : StringUtils.center(StringUtils.EMPTY, MAX_CMP_ARTICLE_CHARS) + reason2;
                overlayReason2 = fullReason2.isEmpty() ? fullReason2 : StringUtils.overlay(fullReason2, article2, 0, article2.length());
            }

            op.sendNotificationCMP(pedidos.get(0), cmps,
                    op.createCMP(pedidos, cmps, (fullReason.isEmpty() ? fullReason : StringUtils.overlay(fullReason, article, 0, article.length())), overlayReason2, value, value2));

            DataContext.getThreadDataContext().commitChanges();

            request.setAttribute("numPedido", pedidos.get(0).getNumPedido());
            request.setAttribute("goodMessage", "Foi efetuado com sucesso o registo de pedido(s) de complemento de preparo com o(s) nº(s): <b>" + VoPedidosRegisto.getNumerosPedido(cmps) + "</b>.");

        } catch (Exception ex) {

            return ErrorPageCommand.execute(request, response);
        }

//        try {
//            
//        } catch (Exception e) {
//            context.rollbackChanges();
//            LOG.error(e.getMessage(), e);
//            return ErrorPageCommand.execute(request, response);
//        }
        return PedidoDetalheResumidoCommand.execute(request, response);
    }

    public static boolean showValidationMessages(
            final String article, final double value, final String reason,
            final String article2, final double value2, final String reason2,
            final String requestType, final String requestType2, final HttpServletRequest request
    ) throws IOException {

        final JsComplemento jsComplemento = new JsComplemento(), jsComplemento2 = new JsComplemento(requestType2);

        final boolean isCompound = !requestType2.isEmpty();
        String validations = Strings.EMPTY;

        if (!(new StringBuilder(article).append(reason).toString().isEmpty()) || value > 0) {
            validations = validateFields(article, value, reason, requestType);
            if (!validations.isEmpty()) {
                jsComplemento.setShowSubmitCmp(true);
                jsComplemento.setArticle(article);
                jsComplemento.setValue(Double.toString(value));
                jsComplemento.setReason(reason);
                if (isCompound) {
                    jsComplemento2.setIsCompound(true);
                    jsComplemento2.setShowSubmitCmp(true);
                    jsComplemento2.setArticle(article2);
                    jsComplemento2.setValue(Double.toString(value2));
                    jsComplemento2.setReason(reason2);                    
                }
            }
        }

        // compound
        if (isCompound && validations.isEmpty() && (!(new StringBuilder(article2).append(reason2).toString().isEmpty()) || value2 > 0)) {
            validations = validateFields(article2, value2, reason2, requestType2);
            if (!validations.isEmpty()) {
                jsComplemento2.setIsCompound(true);
                jsComplemento2.setShowSubmitCmp(true);
                jsComplemento2.setArticle(article2);
                jsComplemento2.setValue(Double.toString(value2));
                jsComplemento2.setReason(reason2);
                // first 
                jsComplemento.setShowSubmitCmp(true);
                jsComplemento.setArticle(article);
                jsComplemento.setValue(Double.toString(value));
                jsComplemento.setReason(reason);
            }
        }

        // check if there are at least one full filled:) KISS
        if (validations.isEmpty() && !isCompound && article.isEmpty()) {
            validations = Internationalization.getPropertyValue("required.cmp.single");
            jsComplemento.setShowSubmitCmp(true);
        } else if (validations.isEmpty() && new StringBuilder(article).append(article2).toString().isEmpty()) {
            validations = Internationalization.getPropertyValue("required.cmp");
            jsComplemento.setShowSubmitCmp(true);
            if (isCompound) {
                jsComplemento2.setIsCompound(true);
            }
        }

        // values sum of compound
        if (isCompound && validations.isEmpty() && value > 0 && value2 > 0) {
            final double compoundSum = value + value2;

            final Double minValue = Double.parseDouble(AppProperties.getInstance().getProperty("pedido.complemento.valor.min"));
            final Double maxValue = Double.parseDouble(AppProperties.getInstance().getProperty("pedido.complemento.valor.max"));

            if (Double.compare(compoundSum, minValue) < 0 || Double.compare(maxValue, compoundSum) < 0) {

                validations = Internationalization.getPropertyValue("request.notrange").replace(
                        "{0}", Internationalization.getPropertyValue("pedido.complementopreparo")).replace(
                        "{1}", Strings.toFriendlyFormat(minValue) + "€").replace(
                        "{2}", Strings.toFriendlyFormat(maxValue) + "€");

                jsComplemento.setShowSubmitCmp(true);
                jsComplemento.setArticle(article);
                jsComplemento.setValue(Double.toString(value));
                jsComplemento.setReason(reason);
                if (isCompound) {
                    jsComplemento2.setIsCompound(true);
                    jsComplemento2.setShowSubmitCmp(true);
                    jsComplemento2.setArticle(article2);
                    jsComplemento2.setValue(Double.toString(value2));
                    jsComplemento2.setReason(reason2);
                }

            }
        }

        if (!validations.isEmpty()) {
            request.setAttribute("jsComplemento", jsComplemento);
            request.setAttribute("jsComplemento2", jsComplemento2);

            request.setAttribute("errorMsg", validations);

            return true;
        }

        return false;

    }

    public static String validateFields(final String article, final double value, final String reason, final String requestType) throws IOException {

        // article
        if (StringUtils.isEmpty(article)) {
            return Internationalization.getPropertyValue("required.field").replace("{0}", "Artigo").replace("{1}", VoPedidosRegisto.getTipoPedidoByKey(requestType));
        }

        // value
        /*if (StringUtils.isEmpty(value)) {
            return Internationalization.getPropertyValue("required.field").replace("{0}", "Valor");
        } else if (!NumberUtils.isNumber(value)) {
            return Internationalization.getPropertyValue("notnumber.field").replace("{0}", "Valor");
        }*/
        // value - range between min and max
        final Double minValue = Double.parseDouble(AppProperties.getInstance().getProperty("pedido.complemento.valor.min"));
        final Double maxValue = Double.parseDouble(AppProperties.getInstance().getProperty("pedido.complemento.valor.max"));
        if (Double.compare(value, minValue) < 0 || Double.compare(maxValue, value) < 0) {
            return Internationalization.getPropertyValue("number.notrange").replace(
                    "{0}", "Valor").replace("{1}", Strings.toFriendlyFormat(minValue) + "€").replace(
                    "{2}", Strings.toFriendlyFormat(maxValue) + "€").replace(
                    "{3}", VoPedidosRegisto.getTipoPedidoByKey(requestType));
        }

        // reason
        if (StringUtils.isEmpty(reason)) {
            return Internationalization.getPropertyValue("required.field").replace("{0}", "Motivo").replace("{1}", VoPedidosRegisto.getTipoPedidoByKey(requestType));
        }

        return StringUtils.EMPTY;

    }

}
