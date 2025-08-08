/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.business;

import application.properties.Constants;
import static application.properties.Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL;
import autoonline.certificado.Certificado;
import autoonline.pedido.Operacoes;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import novabase.itij.autoonline.MapperStubToDataResume;
import novabase.itij.autoonline.bean.PesquisaAvancada;
import novabase.itij.autoonline.data.VoNotificacao;
import static novabase.itij.autoonline.data.VoNotificacao.CONFIRMADA;
import static novabase.itij.autoonline.data.VoNotificacao.INATIVA;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.utils.AppUtils.DateTime.DatePattern;
import static novabase.itij.autoonline.utils.AppUtils.DateTime.DatePattern.DATE2;
import static novabase.itij.autoonline.utils.AppUtils.DateTime.DatePattern.DATE_TIME2;
import static novabase.itij.autoonline.utils.AppUtils.DateTime.DatePattern.DATE_TIME2_ORACLE;
import org.apache.axis2.AxisFault;
import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.cayenne.query.SelectQuery;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateFormatUtils;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoBusinessServiceFault;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoMaxRowsFault;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class BusinessNotificacoes {

    public static VoNotificacao getLastNotification(VoPedidosRegisto pedido) throws NoNotificationException {

        if (pedido.getDataNotificacao() == null) {
            throw new NoNotificationException(pedido);
        }

        StringBuilder select = new StringBuilder("SELECT ID FROM VO_NOTIFICACAO WHERE NUM_PEDIDO = '");
        select.append(pedido.getNumPedido()).append("'");
        select.append(" AND TO_CHAR(DATA_NOTIFICACAO,'").append(DatePattern.DATE2).append("')");
        select.append(" = '").append(DateFormatUtils.format(pedido.getDataNotificacao(), DatePattern.DATE2.toString())).append("'");
        select.append(" AND ESTADO_NOTIFICACAO != ").append(INATIVA);
        select.append(" ORDER BY ID DESC");

        SQLTemplate query = new SQLTemplate(VoNotificacao.class, select.toString());
        query.setRefreshingObjects(true);

        List<VoNotificacao> result = DataContext.getThreadDataContext().performQuery(query);

        if (result == null || result.isEmpty()) {
            throw new NoNotificationException(pedido);
        }

        return result.get(0);
    }

    public static List<VoNotificacao> getNotifications(VoPedidosRegisto pedido) throws NoNotificationException {

        if (pedido.getDataNotificacao() == null) {
            throw new NoNotificationException(pedido);
        }

        StringBuilder select = new StringBuilder("SELECT ID FROM VO_NOTIFICACAO WHERE NUM_PEDIDO = '");
        select.append(pedido.getNumPedido()).append("'");
        select.append(" AND TO_CHAR(DATA_NOTIFICACAO,'").append(DatePattern.DATE2).append("')");
        select.append(" = '").append(DateFormatUtils.format(pedido.getDataNotificacao(), DatePattern.DATE2.toString())).append("'");
        select.append(" ORDER BY ID DESC");

        SQLTemplate query = new SQLTemplate(VoNotificacao.class, select.toString());
        query.setRefreshingObjects(true);

        List<VoNotificacao> result = DataContext.getThreadDataContext().performQuery(query);

        if (result == null || result.isEmpty()) {
            throw new NoNotificationException(pedido);
        }

        return result;
    }

    public static List<VoNotificacao> getNotifications(PesquisaAvancada pesquisa) {

        StringBuilder conditions = new StringBuilder();

        conditions.append(StringUtils.isNotEmpty(pesquisa.getNumPedido()) ? " AND NUM_PEDIDO = '" + pesquisa.getNumPedido() + "'" : "");
        conditions.append(StringUtils.isNotEmpty(pesquisa.getMatricula()) ? " AND MATRICULA = '" + pesquisa.getMatricula() + "'" : "");

        StringBuilder select = new StringBuilder();
        select.append("SELECT ID FROM VO_NOTIFICACAO WHERE 1=1");
        select.append(conditions);

        SQLTemplate sqlTemplateQuery = new SQLTemplate(VoNotificacao.class, select.toString());

        try {
            sqlTemplateQuery.setFetchLimit(Integer.parseInt(new Properties().getProperty(Constants.AO_FETCH_LIMIT)));
        } catch (NumberFormatException e) {
            // quiet exception
        }
        sqlTemplateQuery.setRefreshingObjects(true);

        return DataContext.getThreadDataContext().performQuery(sqlTemplateQuery.createQuery(null));

    }

    public static List<VoNotificacao> getNotifications(Certificado certificado) {

        StringBuilder select = new StringBuilder();
        select.append("SELECT ID FROM VO_NOTIFICACAO WHERE ID_PEDIDO IN ");
        select.append("(");
        select.append("SELECT DISTINCT R.ID ");
        select.append("FROM VO_PEDIDOS_REGISTO R, VO_INTERVENIENTES I ");
        select.append("WHERE R.NUM_PEDIDO = I.NUM_PEDIDO ");
        select.append("AND R.TIPO_PEDIDO = '").append(TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL).append("' ");
        select.append("AND I.ID_CERTIFICADO = ").append(certificado.getDbID());
        select.append(") ");
        //select.append("AND ESTADO_NOTIFICACAO != ").append(INATIVA);        

        SQLTemplate query = new SQLTemplate(VoNotificacao.class, select.toString());
        query.setRefreshingObjects(true);

       List<VoNotificacao> result = DataContext.getThreadDataContext().performQuery(query);
       
        if (result == null) {
            return new ArrayList<VoNotificacao>(0);
        }
        
        return result;
    }

    public static VoNotificacao getNotificacao(String id) {
        SelectQuery select = new SelectQuery(VoNotificacao.class, ExpressionFactory.matchExp(VoNotificacao.ID_PROPERTY, Integer.valueOf(id)));
        select.setRefreshingObjects(true);
        return (VoNotificacao) DataContext.getThreadDataContext().performQuery(select).get(0);
    }

    public static void confirm(Date date, VoNotificacao notification, String user) {

        DataContext ctx = DataContext.getThreadDataContext();

        Date now = Calendar.getInstance().getTime();

        final StringBuilder update = new StringBuilder("UPDATE VO_NOTIFICACAO ");
        update.append("SET DATA_CONFIRMACAO = ");
        update.append("TO_DATE('").append(DateFormatUtils.format(date, DATE2.toString())).append("','").append(DATE2).append("')");
        update.append(", ALTERADO_EM = ");
        update.append("TO_DATE('").append(DateFormatUtils.format(now, DATE_TIME2.toString())).append("','").append(DATE_TIME2_ORACLE).append("')");
        update.append(", ALTERADO_POR = ").append("'").append(user).append("'");
        update.append(", ESTADO_NOTIFICACAO = ").append(CONFIRMADA);
        update.append(" WHERE ID = ").append(notification.getId());

        ctx.performNonSelectingQuery(new SQLTemplate(VoNotificacao.class, update.toString()));

        ctx.commitChanges();

        notification.setEstadoNotificacao(CONFIRMADA);
        notification.setDataConfirmacao(date);
        notification.setAlteradoEm(now);
        notification.setAlteradoPor(user);

    }

    public static void disable(String cause, VoNotificacao notification, String user) {

        DataContext ctx = DataContext.getThreadDataContext();

        Date now = Calendar.getInstance().getTime();

        final StringBuilder update = new StringBuilder("UPDATE VO_NOTIFICACAO ");
        update.append("SET ALTERADO_EM = ");
        update.append("TO_DATE('").append(DateFormatUtils.format(now, DATE_TIME2.toString())).append("','").append(DATE_TIME2_ORACLE).append("')");
        update.append(", ALTERADO_POR = ").append("'").append(user).append("'");
        update.append(", ESTADO_NOTIFICACAO = ").append(INATIVA);
        update.append(", MOTIVO_INACTIVACAO = '").append(cause).append("'");
        update.append(" WHERE ID = ").append(notification.getId());

        ctx.performNonSelectingQuery(new SQLTemplate(VoNotificacao.class, update.toString()));

        ctx.commitChanges();

        notification.setMotivoInactivacao(cause);
        notification.setEstadoNotificacao(INATIVA);
        notification.setAlteradoEm(now);
        notification.setAlteradoPor(user);

    }

    public static class NoNotificationException extends Exception {

        public NoNotificationException(VoPedidosRegisto pedido) {
            super("No Notification for VoPedidosRegisto: " + pedido.getNumPedido());
        }

    }

    /*
        Opereções PR obter as notificações dos pedidos criados na PR
    */
    
    public static List<VoNotificacao> getNotifications(Long uId) throws RemoteException, AxisFault, PRNotificacaoBusinessServiceFault, PRNotificacaoMaxRowsFault {
        List<VoNotificacao> result = MapperStubToDataResume.NotificacaoStubToData(Operacoes.getNotificacoesByUtilizadorId(uId));
        
        if (result == null) {
            return new ArrayList<VoNotificacao>();
        }
        
        return result;
    }
}
