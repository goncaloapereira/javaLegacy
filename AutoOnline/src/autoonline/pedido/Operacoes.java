package autoonline.pedido;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.naming.InitialContext;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.Contabilidade;
import novabase.itij.autoonline.bean.PesquisaAvancada;
import novabase.itij.autoonline.bean.ReferenciaMultibanco;
import novabase.itij.autoonline.business.BusinessPagamentos;
import novabase.itij.autoonline.business.BusinessPedidos;
import novabase.itij.autoonline.data.Conservatoria;
import novabase.itij.autoonline.data.VoCertificados;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;
import novabase.itij.autoonline.data.VoSuprimentos;

import org.apache.cayenne.DataObject;
import org.apache.cayenne.DataRow;
import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.certificado.Certificado;
import autoonline.comunicacoes.Comunicacoes;
import autoonline.exception.AutoOnlineException;
import java.rmi.RemoteException;
import novabase.itij.autoonline.CreateAuditoria;
import novabase.itij.autoonline.EncodeDecodeUtils;
import novabase.itij.autoonline.MapperStubToDataRequisicao;
import novabase.itij.autoonline.MapperStubToDataResume;
import novabase.itij.autoonline.data.VoNotificacao;
import novabase.itij.autoonline.data.VoPedidosRegisto.VoPedidosRegistoList;
import novabase.itij.autoonline.utils.AppUtils;
import novabase.itij.autoonline.ws.WsServiceFactory;
import org.apache.axis2.AxisFault;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateFormatUtils;
import pt.mj.igfej.schemas.data._interface.MaxRowsException;
import pt.mj.igfej.schemas.data.utilizador.Utilizador;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoBusinessServiceFault;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoGeralBindingQSServiceStub;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoGeralBindingQSServiceStub.ArgPRNotificacaoGeralPesquisar;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoGeralBindingQSServiceStub.Notificacao;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoGeralBindingQSServiceStub.PRNotificacaoGeralPesquisar;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoGeralBindingQSServiceStub.PRNotificacaoGeralPesquisarResponse;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoGeralBindingQSServiceStub.Paginacao0;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoGeralBindingQSServiceStub.TipoOutput;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoMaxRowsFault;
import pt.mj.igfej.schemas.services.pr.pedidoassociado.PRPedidoBusinessServiceFault;
import pt.mj.igfej.schemas.services.pr.pedidoassociado.WsSrvPRPedidoAssociadoStub;
import pt.mj.igfej.schemas.services.pr.requisicao.PRRequisicaoMaxRowsFault;
import pt.mj.igfej.schemas.services.pr.requisicao.WsSrvPRRequisicaoStub;

/**
 * @deprecated @author NB15762
 *
 */
public class Operacoes {

    private static Logger logger = Logger.getLogger(Operacoes.class);

    private Connection con = null;
    private Statement stm = null;
    private String sqlDebug = "";
    private String jdbc = "";
    AppProperties app = new AppProperties();
    private Properties appProperties = new Properties();
    private String utilizador = "";

    public Operacoes() {
        appProperties = app.getProperties();
        jdbc = appProperties.getProperty("AO_JDBC");
        sqlDebug = appProperties.getProperty("AO_DEBUG_SQL");
    }

    public Operacoes(String utilizador) {
        this();
        this.utilizador = utilizador;
    }

    public String inserePedidoRT_VO(VoPedidosRegisto pedido, ArrayList<VoIntervenientes> listaIntev, ArrayList<VoDocumentos> docs, String emailAddr) throws AutoOnlineException {

        DataContext context = DataContext.getThreadDataContext();

        Calendar cal = Calendar.getInstance();

        String sql = "SELECT CONCAT(TO_CHAR(ID_VO_NUM_PEDIDO.NEXTVAL),CONCAT('/',TO_CHAR(SYSDATE,'YYYY'))) FROM DUAL";
        String numPedido = "";
        ResultSet rsNumPedido;
        try {
            rsNumPedido = doSelect(sql);
            rsNumPedido.next();
            numPedido = rsNumPedido.getString(1);
            rsNumPedido.close();
        } catch (Exception e) {
            logger.error("[insere_transitorio] obtem nº pedido=" + numPedido + " " + e, e.getCause());
        } finally {
            try {
                con.close();
            } catch (SQLException sqle) {
            }
        }
        pedido.setNumPedido(numPedido);

        pedido.setDataPedido(cal.getTime());
        pedido.setTipoPedido(Constants.TIPO_TRANSITORIO);
        pedido.setCodConservatoria(Constants.CONSERVATORIA_INICIAL);
        pedido.setCriadoEm(cal.getTime());
        pedido.setCriadoPor(utilizador);
        pedido.setAlteradoEm(cal.getTime());
        pedido.setAlteradoPor(utilizador);
        pedido.setEstado(1);
        pedido.setDocumentoArquivado(0);

        //obtem referencia
        BusinessPagamentos opDP = new BusinessPagamentos();
        ReferenciaMultibanco refMb = new ReferenciaMultibanco();
        try {
            refMb = opDP.generateRefMb(pedido, false);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            logger.error("[insere_transitorio] criaReferencia:" + pedido.getNumPedido());
            throw new AutoOnlineException("Ocorreu um erro na criação do pedido. Por favor tente mais tarde. Obrigado.");
        }

        // limpa do datacontext, caso já lá exista
        cleanContextForDataObject(pedido, context);

        context.registerNewObject(pedido);

        try {
            context.commitChanges();
        } catch (Exception e) {
            logger.error("Ocorreu um erro ao fazer commit do pedido " + numPedido);
            logger.error(e.getMessage(), e);

            context.rollbackChanges();

            throw new AutoOnlineException("Ocorreu um erro na criação do pedido. Por favor tente mais tarde. Obrigado.");
        }

        VoRefMbPedido dadosPagamento = new VoRefMbPedido();

        try {

            //insere intervenientes		
            Iterator<VoIntervenientes> it = listaIntev.iterator();
            while (it.hasNext()) {
                VoIntervenientes i = it.next();

                if (i.getNome() != null && !i.getNome().equals("")) {

                    i.setNumPedido(numPedido);
                    i.setCriadoEm(cal.getTime());
                    i.setCriadoPor(utilizador);
                    i.setAlteradoEm(cal.getTime());
                    i.setAlteradoPor(utilizador);
                    cleanContextForDataObject(i, context);
                    context.registerNewObject(i);

                    pedido.addToPedidoToIntervenientes(i);
                }
            }

            //insere dados de pagamento					
            dadosPagamento.setData(cal.getTime());
            dadosPagamento.setEstado("Novo");
            dadosPagamento.setIdReferencia(refMb.getTransactionId());
            dadosPagamento.setEntidade(refMb.getEntity());
            dadosPagamento.setReferencia(refMb.getRef());
            SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
            try {
                dadosPagamento.setDataLimite(formater.parse(refMb.getLimitDate()));
            } catch (ParseException e) {
            }
            dadosPagamento.setValor(pedido.getValorTotal());
            dadosPagamento.setCriadoEm(cal.getTime());
            dadosPagamento.setCriadoPor(utilizador);
            dadosPagamento.setAlteradoEm(cal.getTime());
            dadosPagamento.setAlteradoPor(utilizador);

            cleanContextForDataObject(dadosPagamento, context);

            context.registerNewObject(dadosPagamento);
            dadosPagamento.addToRefMbToPedido(pedido);

            //insere documentos
            Iterator<VoDocumentos> it2 = docs.iterator();
            while (it2.hasNext()) {
                VoDocumentos docBD = it2.next();

                docBD.setNumPedido(numPedido);
                docBD.setCriadoEm(cal.getTime());
                docBD.setCriadoPor(utilizador);
                docBD.setAlteradoEm(cal.getTime());
                docBD.setAlteradoPor(utilizador);
                docBD.setEstado("Novo");

                cleanContextForDataObject(docBD, context);

                context.registerNewObject(docBD);

                pedido.addToPedidoToDocumentos(docBD);
            }

            context.commitChanges();

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            context.rollbackChanges();
            try {
                removePedidoByNumPedido(numPedido);
            } catch (Exception e1) {
            }

            throw new AutoOnlineException("Ocorreu um erro na criação do pedido. Por favor tente mais tarde. Obrigado.");

        }

        // Envio de Notificação via Email
        if (!emailAddr.equals("")) {
            Comunicacoes comunicacao = new Comunicacoes();
            comunicacao.enviaTempaltePagamento(emailAddr, pedido.getNumPedido(), pedido.getMatricula(), pedido.getMarca(),
                    dadosPagamento.getEntidade(), dadosPagamento.getReferencia(), dadosPagamento.getValor().toString(), Apr.date(dadosPagamento.getDataLimite()));
        }

        return numPedido;
    }

    public String insertNotification(VoNotificacao notification) {

        DataContext ctx = DataContext.getThreadDataContext();

        Date now = Calendar.getInstance().getTime();

        notification.setCriadoPor(utilizador);
        notification.setAlteradoPor(utilizador);
        notification.setDataNotificacao(now);
        notification.setCriadoEm(now);
        notification.setAlteradoEm(now);
        ctx.registerNewObject(notification);

        // update pedido
        StringBuilder updatePedido = new StringBuilder("UPDATE VO_PEDIDOS_REGISTO ");
        updatePedido.append("SET DATA_NOTIFICACAO = ");
        updatePedido.append("TO_DATE('");
        updatePedido.append(DateFormatUtils.format(notification.getDataNotificacao(), AppUtils.DateTime.DatePattern.DATE2.toString()));
        updatePedido.append("','").append(AppUtils.DateTime.DatePattern.DATE2).append("')");
        updatePedido.append(" WHERE NUM_PEDIDO = '").append(notification.getNumPedido()).append("'");
        ctx.performNonSelectingQuery(new SQLTemplate(VoPedidosRegisto.class, updatePedido.toString()));

        ctx.commitChanges();

        return notification.getNumPedido();

    }

    public String corrigePedidoRT_VO(VoPedidosRegisto pedido, ArrayList<VoIntervenientes> listaIntev, ArrayList<VoDocumentos> docs) throws AutoOnlineException {

        DataContext ctx = DataContext.getThreadDataContext();

        Date now = new Date();

        try {
            pedido.setEstado(Constants.APRESENTADO);
            pedido.setAlteradoEm(now);
            pedido.setAlteradoPor(utilizador);

            //insere intervenientes		
            Iterator<VoIntervenientes> it = listaIntev.iterator();
            while (it.hasNext()) {
                VoIntervenientes i = it.next();
                if (i.getNome() != null && !i.getNome().equals("")) {
                    i.setNumPedido(pedido.getNumPedido());
                    if (i.getCriadoEm() == null) {
                        i.setCriadoEm(now);
                    }
                    if (i.getCriadoPor() == null) {
                        i.setCriadoPor(utilizador);
                    }
                    i.setAlteradoEm(now);
                    i.setAlteradoPor(utilizador);

                    ctx.registerNewObject(i);

                    i.addToIntervenienteFromPedido(pedido);
                }
            }

            //insere documentos
            Iterator<VoDocumentos> it2 = docs.iterator();
            while (it2.hasNext()) {
                VoDocumentos docBD = it2.next();
                if (docBD.getNumPedido() == null) {
                    docBD.setNumPedido(pedido.getNumPedido());
                    docBD.setEstado("Novo");
                    docBD.setCriadoEm(now);
                    docBD.setCriadoPor(utilizador);
                    docBD.setAlteradoEm(now);
                    docBD.setAlteradoPor(utilizador);

                    cleanContextForDataObject(docBD, ctx);

                    ctx.registerNewObject(docBD);

                    docBD.setDocumentoFromPedido(pedido);
                }

            }

            ctx.commitChanges();

        } catch (Exception e) {
            ctx.rollbackChanges();
            logger.error(e.getMessage(), e);
            e.printStackTrace();
            throw new AutoOnlineException("Ocorreu um erro na alteração do pedido.");
        }

        return pedido.getNumPedido();

    }

    public void confirmaPedido(VoPedidosRegisto pedido, VoPedidosRegisto pedido2) throws AutoOnlineException {

        DataContext context = DataContext.getThreadDataContext();

        Calendar cal = Calendar.getInstance();
        double valorReferencia = 0.0;

        BusinessPagamentos opDP = new BusinessPagamentos();
        ReferenciaMultibanco refMb = null;

        // Angaria o Valor Total da referencia multibanco a gerar
        if (pedido.getValorTotal() != null) {
            valorReferencia = pedido.getValorTotal().doubleValue();
        }
        if (pedido2 != null && pedido2.getTipoPedido() != null) {
            if (pedido2.getValorTotal() != null) {
                valorReferencia = valorReferencia + pedido2.getValorTotal().doubleValue();
            }
        }

        try {
            refMb = opDP.generateRefMb(valorReferencia, pedido.getNumPedido(), false);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            logger.error("[aprova_pedido] criaReferencia:" + pedido.getNumPedido());
        }
        VoRefMbPedido dadosPagamento = new VoRefMbPedido();
        dadosPagamento.setCriadoEm(cal.getTime());
        dadosPagamento.setCriadoPor(utilizador);
        dadosPagamento.setAlteradoEm(cal.getTime());
        dadosPagamento.setAlteradoPor(utilizador);
        dadosPagamento.setData(cal.getTime());
        dadosPagamento.setEstado("Novo");
        dadosPagamento.setIdReferencia(refMb.getTransactionId());
        dadosPagamento.setEntidade(refMb.getEntity());
        dadosPagamento.setReferencia(refMb.getRef());

        //SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");

        /*try {

		//dadosPagamento.setDataLimite(formater.parse(refMb.getLimitDate()));


		} catch (ParseException e) {}*/
        dadosPagamento.setDataLimite(refMb.getPaymentLimitDate());
        dadosPagamento.setValor(valorReferencia);
        context.registerNewObject(dadosPagamento);

        // Depois da criação da referência multibanco é que actualiza o estado dos pedidos
        pedido.setDataConfirmacao(new Date());
        pedido.setEstado(Constants.REQUERIDO);
        pedido.setAlteradoEm(cal.getTime());
        pedido.setAlteradoPor(utilizador);
        pedido.setPedidoToRefMb(dadosPagamento);
        //pedido composto
        if (pedido2 != null && pedido2.getTipoPedido() != null) {
            pedido2.setDataConfirmacao(pedido.getDataConfirmacao());
            pedido2.setEstado(pedido.getEstado());
            pedido2.setAlteradoEm(cal.getTime());
            pedido2.setAlteradoPor(utilizador);
            pedido2.setPedidoToRefMb(dadosPagamento);
        }

        context.commitChanges();

        //Envio de Notificação via E-mail
        String emailAddr = "";
        Iterator<VoIntervenientes> it = (pedido.getPedidoToIntervenientes()).iterator();
        while (it.hasNext()) {
            VoIntervenientes i = it.next();

            if (i.getIdCertificado() != null) {
                emailAddr = i.getEmail();
                break;
            }
        }
        if (!emailAddr.equals("")) {
            Comunicacoes comunicacao = new Comunicacoes();
            comunicacao.enviaTempaltePagamento(emailAddr, pedido.getNumPedido(), pedido.getMatricula(), pedido.getMarca(),
                    dadosPagamento.getEntidade(), dadosPagamento.getReferencia(),
                    Utils.formatMoneyValues(dadosPagamento.getValor().toString()), Apr.date(dadosPagamento.getDataLimite()));
        }

    }

    @SuppressWarnings("unchecked")
    public boolean validaPermissao(String numPedido, Certificado certificado) {

        final DataContext context = DataContext.getThreadDataContext();

        StringBuilder docUserLogic = new StringBuilder("AND R.DOC_CONFIRMACAO='").append(certificado.getDocumentoUtilizador()).append("'");

        if (Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())) {
            docUserLogic.append(" OR R.DOC_CONFIRMACAO='").append(certificado.getDocumentoUtilizadorRaw().substring(0,8)).append("')");
//            logger.error("[INFO DOCUSERLOGIC] docUserLogic fetch " + docUserLogic);
//            logger.error("[INFO DOCUSERLOGIC] GetDocRaw fetch " + certificado.getDocumentoUtilizadorRaw());
            docUserLogic = new StringBuilder(StringUtils.overlay(docUserLogic.toString(), "(", 4, 4));
        }

        final SQLTemplate sqlTemplateQuery = new SQLTemplate(VoPedidosRegisto.class,
                "SELECT R.ID "
                + "from VO_PEDIDOS_REGISTO R, VO_INTERVENIENTES I "
                + "WHERE R.NUM_PEDIDO = I.NUM_PEDIDO AND R.NUM_PEDIDO='" + numPedido + "'"
                + " AND (I.ID_CERTIFICADO=" + certificado.getDbID() + " OR (R.CONFIRMACAO_ONLINE='V' AND R.TIPO_CONFIRMACAO='" + certificado.getTipo() + "' "
                + docUserLogic
                + "))");

        final List<VoPedidosRegisto> pedidos = context.performQuery(sqlTemplateQuery.createQuery(null));
        if (pedidos.size() > 0) {
            return true;
        }
        return false;
    }

    private void cleanContextForDataObject(DataObject obj, DataContext ctxt) {

        try {
            if (obj.getObjectId() != null) {

                List<DataObject> l = new ArrayList<DataObject>();
                l.add(obj);
                ctxt.unregisterObjects(l);
            }

        } catch (RuntimeException e) {
            logger.info(e.getMessage(), e);
        }

    }

    /**
     * Método que limpa os pedidos introduzidos em caso de erro na inserção de
     * dados (intervenientes,
     *
     * @param numPedido
     */
    @SuppressWarnings("unchecked")
    private void removePedidoByNumPedido(String numPedido) {

        try {
            DataContext ctxt = DataContext.getThreadDataContext();
            Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
            SelectQuery select = new SelectQuery(VoPedidosRegisto.class, qualifier);
            select.setRefreshingObjects(true);

            List<VoPedidosRegisto> result = ctxt.performQuery(select);
            if (result == null || result.isEmpty()) {

                logger.error("Erro a tentar fazer rollback, removendo o pedido já inserido (pedido " + numPedido + " não econtrado)");

                ctxt.rollbackChanges();
                return;
            }

            ctxt.deleteObjects(result);
            ctxt.commitChanges();
        } catch (Exception e) {
            logger.error("Erro a tentar fazer rollback, removendo o pedido já inserido: " + numPedido);
            logger.error(e.getMessage(), e);
        }

    }

    public static ArrayList<VoPedidosRegisto> listCMP(Certificado certificate) {

        final StringBuilder query = new StringBuilder();

        // obter ID da tabela VO_PEDIDOS_REGISTO
        query.append("SELECT ID FROM VO_PEDIDOS_REGISTO WHERE ID IN (");

        // Extrair da tabela de VO_SUPRIMENTOS id do Pedido
        query.append("SELECT ID_PEDIDO FROM VO_SUPRIMENTOS WHERE ID_SUPRIMENTO IN (");

        // todos os CMPs
        query.append("SELECT R.ID FROM VO_PEDIDOS_REGISTO R WHERE R.ID IN (");

        // Todos os Pedidos com Suprimento com certificado (SUP/CMP)
        query.append("SELECT S.ID_SUPRIMENTO FROM VO_PEDIDOS_REGISTO R, VO_INTERVENIENTES I, VO_SUPRIMENTOS S ");
        query.append("WHERE R.NUM_PEDIDO = I.NUM_PEDIDO ");
        query.append("AND R.ID = S.ID_PEDIDO ");
        query.append("AND I.ID_CERTIFICADO = ").append(certificate.getDbID());

        query.append(") AND TIPO_PEDIDO='CMP'");

        query.append(")");

        query.append(") ORDER BY CRIADO_EM DESC");

        return new ArrayList<VoPedidosRegisto>(
                DataContext.getThreadDataContext().performQuery(new SQLTemplate(VoPedidosRegisto.class, query.toString()).createQuery(null)));

    }

    @SuppressWarnings("unchecked")
    public ArrayList<VoPedidosRegisto> listaPedidosAprova(Certificado certificado) {

        final ArrayList<VoPedidosRegisto> result = new ArrayList<VoPedidosRegisto>();

        StringBuilder docUserLogic = new StringBuilder("AND UPPER(R.DOC_CONFIRMACAO)='" + certificado.getDocumentoUtilizador().toUpperCase() + "' ");

        if (Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())) {
            docUserLogic.append("OR UPPER(R.DOC_CONFIRMACAO)='").append(certificado.getDocumentoUtilizadorRaw().substring(0,8)).append("')");
            docUserLogic = new StringBuilder(StringUtils.overlay(docUserLogic.toString(), "(", 4, 4));
        }

        final DataContext context = DataContext.getThreadDataContext();
        final SQLTemplate sqlTemplateQuery = new SQLTemplate(VoPedidosRegisto.class,
                "SELECT R.ID "
                + "FROM VO_PEDIDOS_REGISTO R "
                + "WHERE R.ESTADO=0 AND R.TIPO_PEDIDO IN ('" + Constants.TIPO_COMPRAVENDA + "', '" + Constants.TIPO_TRANSMISSAODOACAO + "', '" + Constants.TIPO_TRANSMISSAOFUSAO + "') AND R.DATA_CONFIRMACAO IS NULL "
                + docUserLogic
                + " AND R.TIPO_CONFIRMACAO='" + certificado.getTipo().trim() + "'");

        final List<VoPedidosRegisto> pedidos = context.performQuery(sqlTemplateQuery.createQuery(null));
        result.addAll(pedidos);

        return result;
    }

    @SuppressWarnings("unchecked")
    public ArrayList<VoPedidosRegisto> listaPedidosRelatorio(String estados, String codConservatoria, String data_inicio, String data_fim, String tipos) {
        ArrayList<VoPedidosRegisto> result = new ArrayList<VoPedidosRegisto>();

        String conservatoriaClause = "";
        if (!codConservatoria.equals("Todas")) {
            conservatoriaClause = " AND R.COD_CONSERVATORIA='" + codConservatoria + "'";
        }
        
        DataContext context = DataContext.getThreadDataContext();
        SQLTemplate sqlTemplateQuery = new SQLTemplate(VoPedidosRegisto.class,
                "SELECT R.ID "
                + "from VO_PEDIDOS_REGISTO R "
                + "LEFT OUTER JOIN VO_REF_MB_PEDIDO M ON M.ID=R.ID_REF_MB "
                + "WHERE R.TIPO_PEDIDO IN (" + tipos + ") AND R.ESTADO IN(" + estados + ") " + conservatoriaClause
                + " AND R.DATA_PUBLICACAO>=TO_DATE('" + data_inicio + "','DD-MM-YYYY HH24:MI')"
                + " AND R.DATA_PUBLICACAO<=TO_DATE('" + data_fim + "','DD-MM-YYYY HH24:MI')"
                + " AND ((r.tipo_pedido not in ('" + Constants.TIPO_APREENSAO + "') and r.ESTADO NOT IN (0,1)) "
                + " OR (r.tipo_pedido in ('" + Constants.TIPO_APREENSAO + "') and r.ESTADO IN (1,3,4,5)))"
        );

        List<VoPedidosRegisto> pedidos = context.performQuery(sqlTemplateQuery.createQuery(null));
        result.addAll(pedidos);
        
        return result;
    }

    public ResultSet obtemRelatorio(String codConservatoria, String data_inicio, String data_fim, String tipoPedido) throws AutoOnlineException {
        String sql = "";
        String tipoClause = "";
        String conservatoriaClause = "";

        if (tipoPedido.equals(Constants.TIPO_ALTERACAONOME_MORADA)) {
            tipoClause = " AND r.tipo_pedido IN ('" + Constants.TIPO_ALTERACAONOME + "', '" + Constants.TIPO_ALTERACAOMORADA + "') ";
        } else if (!tipoPedido.equals(Constants.TIPO_TODOS)) {
            tipoClause = " AND r.tipo_pedido='" + tipoPedido + "' ";
        }

        if (!codConservatoria.equals("Todas")) {
            conservatoriaClause = " AND r.COD_CONSERVATORIA='" + codConservatoria + "' ";
        }

        try {
            sql = "SELECT c.codigo, c.descricao, COUNT(r.estado), SUM(r.valor_total) FROM codigos c ,VO_PEDIDOS_REGISTO r "
                    + " WHERE c.codigo = r.estado AND C.TIPO='EP' "
                    + tipoClause + conservatoriaClause
                    + " AND r.DATA_PUBLICACAO>=TO_DATE('" + data_inicio + "','DD-MM-YYYY HH24:MI') "
                    + " AND r.DATA_PUBLICACAO<=TO_DATE('" + data_fim + "','DD-MM-YYYY HH24:MI') "
                    + " AND ((r.tipo_pedido not in ('" + Constants.TIPO_APREENSAO + "') and r.ESTADO NOT IN (0,1)) "
                    + " OR (r.tipo_pedido in ('" + Constants.TIPO_APREENSAO + "') and r.ESTADO IN (1,3,4,5))) "
                    + " GROUP BY c.codigo, c.descricao "
                    + " union "
                    + "SELECT c.codigo, c.descricao, 0, 0 FROM codigos c "
                    + " WHERE c.codigo not in ("
                    + " SELECT c.codigo FROM codigos c ,VO_PEDIDOS_REGISTO r "
                    + " WHERE c.codigo = r.estado "
                    + tipoClause + conservatoriaClause
                    + " AND r.DATA_PUBLICACAO>=TO_DATE('" + data_inicio + "','DD-MM-YYYY HH24:MI') "
                    + " AND r.DATA_PUBLICACAO<=TO_DATE('" + data_fim + "','DD-MM-YYYY HH24:MI') "
                    + " AND ((r.tipo_pedido not in ('" + Constants.TIPO_APREENSAO + "') and r.ESTADO NOT IN (0,1)) "
                    + " OR (r.tipo_pedido in ('" + Constants.TIPO_APREENSAO + "') and r.ESTADO IN (1,3,4,5))) "
                    + " ) "
                    + " and c.codigo not in (0, 1) AND C.TIPO='EP' ";

            return doSelect(sql);
        } catch (Exception e) {
            logger.error("[relatorio] " + e, e.getCause());
            throw new AutoOnlineException(e.getMessage());
        }
    }

    public ResultSet getEstatistica(String codConservatoria, String data_inicio, String data_fim, String tipoPedido, int step) throws AutoOnlineException {

        try {
            String sql = null;

            switch (step) {
                case 1:

                    sql = "select "
                            + "tipo, estado, count(estado) "
                            + "from ( "
                            + "SELECT "
                            + "distinct (i.num_pedido),  c.tipo tipo, r.estado estado "
                            + "FROM "
                            + "VO_PEDIDOS_REGISTO r, VO_INTERVENIENTES i, vo_certificados c "
                            + "WHERE "
                            + "r.num_pedido = i.num_pedido "
                            + "AND i.id_certificado = c.id "
                            + "and r.composto_com is null ";

                    if (!codConservatoria.equals("Todas")) {
                        sql += "AND r.COD_CONSERVATORIA='" + codConservatoria + "' ";
                    }

                    if (tipoPedido.equals("ANM")) {
                        sql += "AND r.TIPO_PEDIDO in ('AN', 'AM') ";
                    } else if (!tipoPedido.equals(Constants.TIPO_TODOS)) {
                        sql += "AND r.TIPO_PEDIDO='" + tipoPedido + "' ";
                    }
                    if (!data_inicio.equals("")) {
                        data_inicio += " 00:00";
                    }
                    if (!data_fim.equals("")) {
                        data_fim += " 23:59";
                    }

                    sql += "AND r.DATA_PEDIDO >= TO_DATE('" + data_inicio + "','DD-MM-YYYY HH24:MI') "
                            + "AND r.DATA_PEDIDO<=TO_DATE('" + data_fim + "','DD-MM-YYYY HH24:MI') ";

                    sql += ") "
                            + "group by tipo, estado";

                    break;

                case 2:

                    sql = "select "
                            + "tipo, state, count(state) from ( "
                            + "select distinct n_pedido, tipo_pedido, state, c.tipo tipo from vo_intervenientes i, vo_certificados c, ( "
                            + "SELECT r.num_pedido n_pedido, r.estado state, r.tipo_pedido tipo_pedido "
                            + "FROM VO_PEDIDOS_REGISTO r WHERE 1=1 ";

                    if (!codConservatoria.equals("Todas")) {
                        sql += "AND r.COD_CONSERVATORIA='" + codConservatoria + "' ";
                    }
                    if (tipoPedido.equals("ANM")) {
                        sql += "AND r.TIPO_PEDIDO in ('AN', 'AM') ";
                    } else if (!tipoPedido.equals(Constants.TIPO_TODOS)) {
                        sql += "AND r.TIPO_PEDIDO='" + tipoPedido + "' ";
                    }
                    if (!data_inicio.equals("")) {
                        data_inicio += " 00:00";
                    }
                    if (!data_fim.equals("")) {
                        data_fim += " 23:59";
                    }

                    sql += "AND r.DATA_PEDIDO >= TO_DATE('" + data_inicio + "','DD-MM-YYYY HH24:MI') "
                            + "AND r.DATA_PEDIDO<=TO_DATE('" + data_fim + "','DD-MM-YYYY HH24:MI') "
                            + "AND r.composto_com is not null) ";

                    sql += "where i.num_pedido = n_pedido and c.id = i.id_certificado "
                            + ") group by tipo, state";

                    break;

                case 3:

                    sql = "SELECT "
                            + "'S', r.estado, count(r.num_pedido) "
                            + "FROM "
                            + "VO_PEDIDOS_REGISTO r, VO_INTERVENIENTES i "
                            + "WHERE "
                            + "i.num_pedido = r.num_pedido "
                            + "AND i.id_certificado is null and qualidade='S' and r.tipo_pedido = 'P' ";

                    if (!codConservatoria.equals("Todas")) {
                        sql += "AND r.COD_CONSERVATORIA='" + codConservatoria + "' ";
                    }
                    if (!tipoPedido.equals(Constants.TIPO_TODOS)) {
                        sql += "AND r.TIPO_PEDIDO='" + tipoPedido + "' ";
                    }
                    if (!data_inicio.equals("")) {
                        data_inicio += " 00:00";
                    }
                    if (!data_fim.equals("")) {
                        data_fim += " 23:59";
                    }

                    sql += "AND r.DATA_PEDIDO >= TO_DATE('" + data_inicio + "','DD-MM-YYYY HH24:MI') "
                            + "AND r.DATA_PEDIDO<=TO_DATE('" + data_fim + "','DD-MM-YYYY HH24:MI') ";

                    sql += "group by r.estado, 'S'";

                    break;
                default:
                    break;
            }

            logger.info("SQL: " + sql);

            return doSelect(sql);

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            throw new AutoOnlineException(e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void alteraArquivoPedido(String login, String numPedido, String codConservatoriaArquivo, Integer arquivado, Date dataArquivo) {
        DataContext context = DataContext.getThreadDataContext();
        Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
        SelectQuery select = new SelectQuery(VoPedidosRegisto.class, qualifier);
        List<VoPedidosRegisto> result = context.performQuery(select);
        VoPedidosRegisto pedido = null;

        for (int i = 0; i < result.size(); i++) {
            pedido = result.get(i);
            pedido.setConservatoriaArquivo(codConservatoriaArquivo);
            pedido.setDocumentoArquivado(arquivado);
            pedido.setDataArquivo(dataArquivo);
            pedido.setAlteradoEm(new Date());
            pedido.setAlteradoPor(utilizador);
        }

        context.commitChanges();
    }

    /**
     * @throws AutoOnlineException
     * @deprecated Use
     * {@link #alteraEstadoVoPedido(String,String,String,int,String,String,Double,Integer,Integer,Date,Date,String,boolean)}
     * instead
     */
    public void alteraEstadoVoPedido(String numPedido, String tipoPedido, String login, int estado, String motivo, String descricaoAcerto, Double valorAcerto,
            Integer nApresentacao, Integer nConta, Date dtApresentacao, Date dtNotificacao, String perfil) throws AutoOnlineException {
        alteraEstadoVoPedido(numPedido,
                tipoPedido, login, estado,
                motivo, descricaoAcerto,
                valorAcerto, nApresentacao,
                nConta, dtApresentacao,
                dtNotificacao, perfil,
                true);
    }

    @SuppressWarnings("unchecked")
    public void alteraEstadoVoPedido(String numPedido, String tipoPedido, String login, int estado, String motivo, String descricaoAcerto, Double valorAcerto,
            Integer nApresentacao, Integer nConta, Date dtApresentacao,
            Date dtNotificacao, String perfil, boolean commit) throws AutoOnlineException {

        DataContext context = DataContext.getThreadDataContext();

        Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
        qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.TIPO_PEDIDO_PROPERTY, tipoPedido));
        SelectQuery select = new SelectQuery(VoPedidosRegisto.class, qualifier);
        List<VoPedidosRegisto> result = context.performQuery(select);
        VoPedidosRegisto pedido = result.get(0);

        // Se ocorrer transição de estado CORRECTIVO, transitar o suprimento activo (caso exista)
        // para o estado RECUSADO
        if (pedido.getEstado() == Constants.CORRECTIVO && estado != Constants.CORRECTIVO) {
            VoPedidosRegisto suprimento = pedido.getUltimoSuprimento();
            if (suprimento != null) {
                if (suprimento.getEstado() == Constants.APRESENTADO) {
                    suprimento.setEstado(Constants.RECUSADO);
                    suprimento.setAlteradoEm(new Date());
                    suprimento.setAlteradoPor(utilizador);
                } else {
                    throw new AutoOnlineException(String.format("Suprimento id=%d em estado inconsistente: %s", suprimento.getId(), suprimento.getEstado()),
                            "error.message85");
                }
            }
        }

        pedido.setEstado(estado);
        // Se ocorrer um Erro na actualização do campo CLOB, deve-se a ter os drivers em mais do que um sítio
        if (!Constants.TIPO_CMP.equals(tipoPedido)) {
            pedido.setComentarios(motivo);
        }
        pedido.setDescricaoAcerto(descricaoAcerto);
        pedido.setValorAcerto(valorAcerto);
        if (descricaoAcerto != null || valorAcerto != null) {
            pedido.setDataAcerto(new Date());
        }
        if (Constants.PERFIL_ADMIN.equals(perfil)) {
            pedido.setNumConta(nConta);
            pedido.setNumApresentacao(nApresentacao);
            pedido.setDataApresentacao(dtApresentacao);
        }
        pedido.setDataNotificacao(dtNotificacao);

        pedido.setAlteradoEm(new Date());
        pedido.setAlteradoPor(utilizador);

        if (commit) {
            context.commitChanges();
        }
    }

    /**
     * Envio de Notificação via E-mail ou telemóvel
     *
     * @param numPedido
     * @param numPedidoAssociado
     * @param tipoPedido
     * @param estado
     * @param motivo
     * @param refMb
     *
     */
    @SuppressWarnings("unchecked")
    public void enviaNotificacao(String numPedido, List<String> numPedidosAssociados, String tipoPedido,
            int estado, String motivo, VoRefMbPedido refMb) throws AutoOnlineException {
        String emailAddr = "";
        String telemovel = "";
        String estadoPedido = "";

        if (estado == Constants.RECUSADO || estado == Constants.CONCLUIDO || estado == Constants.CORRECTIVO) {
            DataContext context = DataContext.getThreadDataContext();
            Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
            qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.TIPO_PEDIDO_PROPERTY, tipoPedido));
            SelectQuery select = new SelectQuery(VoPedidosRegisto.class, qualifier);
            List<VoPedidosRegisto> result = context.performQuery(select);
            VoPedidosRegisto pedido = result.get(0);

            List<VoIntervenientes> intervenientes = pedido.getPedidoToIntervenientes();

            Iterator<VoIntervenientes> it = intervenientes.iterator();
            while (it.hasNext()) {
                VoIntervenientes i = it.next();

                if (i.getIdCertificado() != null) {
                    emailAddr = Apr.nullToEmpty(i.getEmail());
                    telemovel = Apr.nullToEmpty(i.getTelefone());
                }
                if (emailAddr.equals("") && telemovel.equals("") && i.getQualidade().equals("C")) {
                    emailAddr = Apr.nullToEmpty(i.getEmail());
                    telemovel = Apr.nullToEmpty(i.getTelefone());
                }
            }

            String despacho = (motivo.equals("")) ? "" : motivo.replace("'", "''");

            if (estado == Constants.CORRECTIVO) {
                estadoPedido = "Correctivo";
            } else if (estado == Constants.RECUSADO) {
                estadoPedido = "Recusado";
            } else if (estado == Constants.CONCLUIDO) {
                estadoPedido = "Concluído";
                despacho = "";
            }

            if (!emailAddr.equals("") || !telemovel.equals("")) {
                Comunicacoes comunicacao = new Comunicacoes();
                try {
                    comunicacao.enviaTemplateResultado(emailAddr, telemovel, pedido.getNumPedido(),
                            numPedidosAssociados, estadoPedido, despacho, refMb);
                } catch (Exception e) {
                    logger.error("[enviaNotificacao] " + e, e.getCause());
                    throw new AutoOnlineException(e.getMessage(), "error.message83");
                }
            }
        }
    }

    public void sendNotificationCMP(VoPedidosRegisto pedido, List<VoPedidosRegisto> cmps, VoRefMbPedido refMB) throws AutoOnlineException {

        String emailAddr = StringUtils.EMPTY;

        for (VoIntervenientes interv : pedido.getPedidoToIntervenientes()) {
            if (interv.getIdCertificado() != null) {
                emailAddr = Apr.nullToEmpty(interv.getEmail());

            }
            if (emailAddr.equals("") && interv.getQualidade().equals("C")) {
                emailAddr = Apr.nullToEmpty(interv.getEmail());
            }
        }

        Comunicacoes.sendCMPTemplate(emailAddr, pedido, cmps, refMB);

    }

    /**
     * Obtem lista de pedidos para a Gestão do Arquivo (BackOffice)
     *
     * @param tipoPedido
     * @param estado
     * @param pesquisa
     * @return
     */
    @SuppressWarnings("unchecked")
    public List<VoPedidosRegisto> obtemPedidosArquivo(PesquisaAvancada pesquisa) {

        String porNumPedido = "";
        String porMatricula = "";
        String porPredefinida = "";

        if (!pesquisa.getNumPedido().equals("")) {
            // pesquisa por numero de pedido
            porNumPedido = " and p.num_pedido = '" + pesquisa.getNumPedido() + "' ";
        } else if (!pesquisa.getMatricula().equals("")) {
            // pesquisa por matricula 
            porMatricula = " and p.matricula = '" + pesquisa.getMatricula() + "' ";
        } else if (!pesquisa.getArquivo().equals("") && !pesquisa.getData_inicio().equals("")) {
            // pesquisa "predefinida" por documentos arquivados e data de pedido
            porPredefinida = " and p.documento_arquivado = 0 and data_pedido < TO_DATE('" + pesquisa.getData_inicio() + "','DD-MM-YYYY HH24:MI') ";
        }

        // Fase IV
        DataContext context = DataContext.getThreadDataContext();
        SQLTemplate sqlTemplateQuery = new SQLTemplate(VoPedidosRegisto.class,
                "select p.id "
                + " from vo_pedidos_registo p, vo_certificados c, vo_intervenientes i "
                + " where p.num_pedido = i.num_pedido "
                + " and i.id_certificado = c.id "
                + " and c.tipo = 'R' "
                + porNumPedido
                + porMatricula
                + porPredefinida
                + " and p.estado = 4"
        );

        try {
            sqlTemplateQuery.setFetchLimit(Integer.parseInt(appProperties.getProperty(Constants.AO_FETCH_LIMIT)));
        } catch (NumberFormatException e) {

        }
        sqlTemplateQuery.setRefreshingObjects(true);

        List<VoPedidosRegisto> pedidos = context.performQuery(sqlTemplateQuery.createQuery(null));

        return pedidos;
    }

    public List<VoPedidosRegisto> obtemPedidosNotificacao(PesquisaAvancada pesquisa) {

        StringBuilder conditions = new StringBuilder();

        conditions.append(StringUtils.isNotEmpty(pesquisa.getNumPedido()) ? " and p.num_pedido = '" + pesquisa.getNumPedido() + "'" : "");
        conditions.append(StringUtils.isNotEmpty(pesquisa.getMatricula()) ? " and p.matricula = '" + pesquisa.getMatricula() + "'" : "");

        String select = "select p.id"
                + " from vo_pedidos_registo p"
                + " where 1=1"
                + conditions
                + " and p.estado = 9";

        SQLTemplate sqlTemplateQuery = new SQLTemplate(VoPedidosRegisto.class, select);

        try {
            sqlTemplateQuery.setFetchLimit(Integer.parseInt(appProperties.getProperty(Constants.AO_FETCH_LIMIT)));
        } catch (NumberFormatException e) {
            // quiet exception
        }
        sqlTemplateQuery.setRefreshingObjects(true);

        return DataContext.getThreadDataContext().performQuery(sqlTemplateQuery.createQuery(null));

    }

    @SuppressWarnings("unchecked")
    public List<VoPedidosRegisto> obtemPedidosCert(String DbID, Integer[] array, PesquisaAvancada pesquisa) {
        ArrayList<VoPedidosRegisto> result = new ArrayList<VoPedidosRegisto>();

        String tipo1 = "";
        String tipo2 = "";
        boolean distinct = false;
        if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_RESERVA)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_RESERVA;
        } else if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_LOCACAO)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_LOCACAO;
        } else if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_EXTINCAORESERVA;
        } else if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_EXTINCAOLOCACAO;
        } else if (pesquisa.getTipo().equals(Constants.TIPO_ALTERACAONOME_MORADA)) {
            tipo1 = Constants.TIPO_ALTERACAONOME;
            tipo2 = Constants.TIPO_ALTERACAOMORADA;
        } else if (pesquisa.getTipo().equals("correctivo")) {
            tipo1 = "'" + Constants.TIPO_APREENSAO + "','" + Constants.TIPO_PENHORA + "','" + Constants.TIPO_CERTIDAOONLINE + "'";
            distinct = true;
        } // Fase IV
        else if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_HIPOTECAVOLUNTARIA;
        } else if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_CANCELAMENTOHIPOTECA;
        }

        String estados = ((Integer) array[0]).toString();
        for (int j = 1; j < array.length; j++) {
            estados += ", " + array[j];
        }
        String criterioPesquisa = "";
        if (pesquisa.getNumPedido().equals("")) {

            criterioPesquisa = " AND R.ESTADO IN(" + estados + ") ";

            if (!("").equals(tipo1)) {
                if (pesquisa.getTipo().equals("correctivo")) {
                    //pedidos no estado correctivo
                    criterioPesquisa += " AND R.TIPO_PEDIDO NOT IN (" + tipo1 + ") ";
                } else if (Constants.TIPO_ALTERACAONOME.equals(tipo1)) {
                    //pedido de alteracao nome/morada
                    criterioPesquisa += " AND (R.TIPO_PEDIDO='" + tipo1 + "' OR R.TIPO_PEDIDO='" + tipo2 + "') ";
                } else {
                    //pedidos compostos
                    criterioPesquisa += " AND R.TIPO_PEDIDO='" + tipo1 + "' AND R.COMPOSTO_COM='" + tipo2 + "' ";
                }

            } else if (!pesquisa.getTipo().equals(Constants.TIPO_TODOS)) {
                criterioPesquisa += " AND R.TIPO_PEDIDO='" + pesquisa.getTipo() + "' ";
            }

            if (!pesquisa.getMatricula().equals("")) {
                criterioPesquisa += " AND R.MATRICULA='" + pesquisa.getMatricula() + "'";
            }

            if (!pesquisa.getData_inicio().equals("")) {
                criterioPesquisa += " AND R.DATA_PEDIDO>=TO_DATE('" + pesquisa.getData_inicio() + " 00:00','DD-MM-YYYY HH24:MI')";
            }

            if (!pesquisa.getData_fim().equals("")) {
                criterioPesquisa += " AND R.DATA_PEDIDO<=TO_DATE('" + pesquisa.getData_fim() + " 23:59','DD-MM-YYYY HH24:MI')";
            }
        } else {

            criterioPesquisa = " AND R.NUM_PEDIDO='" + pesquisa.getNumPedido() + "' ";
        }

        DataContext context = DataContext.getThreadDataContext();

        SQLTemplate sqlTemplateQuery = new SQLTemplate(VoPedidosRegisto.class,
                "SELECT DISTINCT R.NUM_PEDIDO AS NUM_PEDIDO, R.ID "
                + "from VO_PEDIDOS_REGISTO R, VO_INTERVENIENTES I "
                + "WHERE R.NUM_PEDIDO = I.NUM_PEDIDO AND I.ID_CERTIFICADO=" + DbID + criterioPesquisa);

        sqlTemplateQuery.setRefreshingObjects(true);

        List<VoPedidosRegisto> pedidos = context.performQuery(sqlTemplateQuery.createQuery(null));
        result.addAll(pedidos);

        if (distinct) {
            HashMap<String, String> hm = new HashMap<String, String>();

            for (int i = 0; i < result.size(); i++) {

                if (hm.get(result.get(i).getNumPedido()) != null) {
                    result.remove(i);
                    i--;
                } else {
                    hm.put(result.get(i).getNumPedido(), result.get(i).getNumPedido());
                }
            }
        }

        return result;
    }
    
    public List<VoPedidosRegisto> obtemPedidosCert(Utilizador utilizador, Integer[] array, PesquisaAvancada pesquisa, Certificado certificado) throws MaxRowsException{
            List<VoPedidosRegisto> result = new ArrayList<VoPedidosRegisto>();

            String tipo1 = "";
            String tipo2 = "";
            boolean distinct = false;
        if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_RESERVA)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_RESERVA;
        } else if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_LOCACAO)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_LOCACAO;
        } else if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_EXTINCAORESERVA;
        } else if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_EXTINCAOLOCACAO;
        } else if (pesquisa.getTipo().equals(Constants.TIPO_ALTERACAONOME_MORADA)) {
            tipo1 = Constants.TIPO_ALTERACAONOME;
            tipo2 = Constants.TIPO_ALTERACAOMORADA;
        } else if (pesquisa.getTipo().equals("correctivo")) {
            tipo1 = "'" + Constants.TIPO_APREENSAO + "','" + Constants.TIPO_PENHORA + "','" + Constants.TIPO_CERTIDAOONLINE + "'";
            distinct = true;
        } // Fase IV
        else if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_HIPOTECAVOLUNTARIA;
        } else if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA)) {
            tipo1 = Constants.TIPO_COMPRAVENDA;
            tipo2 = Constants.TIPO_CANCELAMENTOHIPOTECA;
        } 

            WsSrvPRRequisicaoStub.PRRequisicaoPesquisarPedidosAO pes = new WsSrvPRRequisicaoStub.PRRequisicaoPesquisarPedidosAO();
            WsSrvPRRequisicaoStub.ArgPRRequisicaoPesquisarPedidos argumentos = new WsSrvPRRequisicaoStub.ArgPRRequisicaoPesquisarPedidos();
            WsSrvPRRequisicaoStub.TipoOutput tipoOutput = new WsSrvPRRequisicaoStub.TipoOutput();
            tipoOutput.setTipoOutput(0);
            
            argumentos.setApresentanteTipoIdentificacao(EncodeDecodeUtils.encodeTipoIdentificacaoFromTipoUtilizador(utilizador.getTipoAutenticacao().getCodigo()));
       	 	argumentos.setApresentanteNumeroIdentificacao(utilizador.getUsername());
            argumentos.setOrigem(Constants.ORIGEM_ONLINE);
            
            if(pesquisa.getNumPedido().equals("")){
            	
            		if(!pesquisa.getTipo().equals("correctivo")){
	                    if(!("").equals(tipo1)){
	                    	if(EncodeDecodeUtils.encodeTipoPedido(tipo1) != null)
	                            argumentos.setAtoId(EncodeDecodeUtils.encodeTipoPedido(tipo1));
	                    	if(EncodeDecodeUtils.encodeTipoPedido(tipo2) != null)
	                            argumentos.setAtoId2(EncodeDecodeUtils.encodeTipoPedido(tipo2));
	                    } else if(!pesquisa.getTipo().equals("") && !pesquisa.getTipo().equals(Constants.TIPO_TODOS)){
	                            argumentos.setAtoId(EncodeDecodeUtils.encodeTipoPedido(pesquisa.getTipo()));
	                    }
            		}


                    argumentos.setPedidoEstado(EncodeDecodeUtils.encodeEstados(array));

                    if(!pesquisa.getMatricula().equals("")){
                            argumentos.setMatricula(pesquisa.getMatricula());
                    }

                    if(!pesquisa.getData_inicio().equals("")){
                            argumentos.setRequisicaoDataInicio(Utils.convertStringToCalendar(pesquisa.getData_inicio()));
                    }else{
                            if(!pesquisa.getData_fim().equals("")){
//                                    argumentos.setRequisicaoDataInicio(Utils.getOneWeekAgo(pesquisa.getData_fim()));
                            }else{
//                                    argumentos.setRequisicaoDataInicio(Utils.getOneWeekAgo());
                            }
                    }

                    if(!pesquisa.getData_fim().equals("")){
                            argumentos.setRequisicaoDataFim(Utils.convertStringToCalendar(pesquisa.getData_fim()));
                    }

            } else {
                    argumentos.setPedidoNumero(pesquisa.getNumPedido());
            }

            WsSrvPRRequisicaoStub.Paginacao0 pag = new WsSrvPRRequisicaoStub.Paginacao0();
            pag.setNumeroPagina(1);
            pag.setTamanhoPagina(2000);
            argumentos.setPaginacao(pag);

            pes.setArgumentos(argumentos);
            pes.setTipoOutput(tipoOutput);
            WsSrvPRRequisicaoStub.AuditoriaType auditoria = new WsSrvPRRequisicaoStub.AuditoriaType();
            auditoria.setAplicacao(Constants.AUD_APLICACAO);
            auditoria.setIdProcesso("NA");
            auditoria.setDepartamento("600002470");
            auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
            auditoria.setNome(utilizador == null ?"Utilizador de Formacao 1":utilizador.getNome());
            auditoria.setServico("Particular");
            auditoria.setUtilizador(utilizador == null ?"1":utilizador.getId().toString());
            pes.setAuditoria(auditoria);
            
            WsSrvPRRequisicaoStub.PRRequisicaoPesquisarPedidosAOResponse response = new WsSrvPRRequisicaoStub.PRRequisicaoPesquisarPedidosAOResponse();
            
            try {
                WsSrvPRRequisicaoStub service = WsServiceFactory.getWsRequisicao();
                response = service.PRRequisicaoPesquisarPedidosAO(pes);
            } catch (RemoteException e) {
                logger.error(this.getClass()+" RemoteException: obtemPedidosCert(utilizador: " + utilizador.getUsername() + ", array , pesquisa) \n",e);
            } catch (PRRequisicaoMaxRowsFault e) {
                logger.error(this.getClass()+" PRRequisicaoMaxRowsFault: obtemPedidosCert(utilizador: " + utilizador.getUsername() + ", array , pesquisa) \n",e);
            }

            if(response.getDadosPesquisa() != null & response.getDadosPesquisa().getListaRequisicao() != null 
                && response.getDadosPesquisa().getListaRequisicao().getRequisicao() != null 
                && response.getDadosPesquisa().getListaRequisicao().getRequisicao().length > 0){
                    WsSrvPRRequisicaoStub.Requisicao[] reqs = response.getDadosPesquisa().getListaRequisicao().getRequisicao();
                    for(int i=0; i<reqs.length; i++){
                        result.addAll(MapperStubToDataRequisicao.decodeRequisicao(reqs[i]));
                    }
            }

            return result;
    }

    @SuppressWarnings("unchecked")
    public List<VoPedidosRegisto> obtemDetalhePedidos(String numPedido, String tipoPedido, String codConservatoria, String perfil) {

        DataContext context = DataContext.getThreadDataContext();

        Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
        if (tipoPedido != null && !tipoPedido.equals("")) {
            qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.TIPO_PEDIDO_PROPERTY, tipoPedido));
        }
        if (!(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_IMTT)) && !codConservatoria.equals("")) {
            qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.COD_CONSERVATORIA_PROPERTY, codConservatoria));
        }

        SelectQuery select = new SelectQuery(VoPedidosRegisto.class, qualifier);

        select.setRefreshingObjects(true);

        List<VoPedidosRegisto> result = context.performQuery(select);

        return result;
    }

    public static VoPedidosRegisto getPedido(String numPedido) {
        return new Operacoes().obtemDetalhePedido(numPedido, null, "", "");
    }

    public VoPedidosRegisto obtemDetalhePedido(String numPedido, String tipoPedido, String codConservatoria, String perfil) {

        List<VoPedidosRegisto> pedidos = obtemDetalhePedidos(numPedido, tipoPedido, codConservatoria, perfil);
        return pedidos.get(0);
    }

    @SuppressWarnings("unchecked")
    public ArrayList<Conservatoria> criaListaConservatorias() {

        DataContext context = DataContext.getThreadDataContext();
        SQLTemplate sqlTemplateQuery = new SQLTemplate(Conservatoria.class,
                "SELECT * from CONSERVATORIA ORDER BY ordenacao ");

        List<Conservatoria> conservatorias = context.performQuery(sqlTemplateQuery.createQuery(null));

        ArrayList<Conservatoria> result = new ArrayList<Conservatoria>();
        for (int i = 0; i < conservatorias.size(); i++) {
            result.add(conservatorias.get(i));
        }
        return result;
    }

    @SuppressWarnings("unchecked")
    public List<VoDocumentos> obtemDocumentosPedido(String numPedido) {
        List<VoDocumentos> result = null;
        if (numPedido != null) {
            DataContext context = DataContext.getThreadDataContext();
            Expression qualifier = ExpressionFactory.matchExp(VoDocumentos.NUM_PEDIDO_PROPERTY, numPedido);
            SelectQuery select = new SelectQuery(VoDocumentos.class, qualifier);
            select.setRefreshingObjects(true);
            result = context.performQuery(select);
        }
        return result;
    }

    @SuppressWarnings("unchecked")
    public HashMap<String, Contabilidade> contabilidade(PesquisaAvancada pesquisa, Object[] array, String nome_conserv) {

        DataContext context = DataContext.getThreadDataContext();

        HashMap<String, Date> params = new HashMap<String, Date>();
        params.put("inicio", (Date) pesquisa.getData_inicioDtTime(true));
        params.put("fim", (Date) pesquisa.getData_fimDtTime(true));

        List<DataRow> list = (List<DataRow>) context.performQuery("Contabilidade", params, true);

        HashMap<String, Contabilidade> result = new HashMap<String, Contabilidade>();

        for (Iterator<DataRow> iterator = list.iterator(); iterator.hasNext();) {
            DataRow dataRow = (DataRow) iterator.next();
            if (((String) dataRow.get("NOME")).equals(nome_conserv) || nome_conserv.equals("Todas")) {

                Contabilidade cont = new Contabilidade();
                cont.setNumTotal(0);

                if (result.get(dataRow.get("NOME")) != null) {
                    cont = result.get(dataRow.get("NOME"));
                } else {
                    cont.setNomeConservatoria((String) dataRow.get("NOME"));
                }

                if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_COMPRAVENDA)) {
                    cont.setNumCompraVenda(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorCompraVenda(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_TRANSITORIO)) {
                    cont.setNumTransitorio(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorTransitorio(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_RESERVA)) {
                    cont.setNumReserva(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorReserva(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_LOCACAO)) {
                    cont.setNumLocacao(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorLocacao(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_EXTINCAORESERVA)) {
                    cont.setNumExtincaoReserva(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorExtincaoReserva(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_EXTINCAOLOCACAO)) {
                    cont.setNumExtincaoLocacao(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorExtincaoLocacao(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_ALTERACAONOME)) {
                    cont.setNumAlteracaoNome(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorAlteracaoNome(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_ALTERACAOMORADA)) {
                    cont.setNumAlteracaoMorada(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorAlteracaoMorada(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO)) {
                    cont.setNumTransLocacaoLocatario(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorTransLocacaoLocatario(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR)) {
                    cont.setNumTransLocacaoLocador(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorTransLocacaoLocador(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_ALTERACAOLOCACAO)) {
                    cont.setNumAlteracaoLocacao(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorAlteracaoLocacao(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_CANCELAMENTOMATRICULA)) {
                    cont.setNumTotal(cont.getNumTotal() - Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_REGISTOINICIAL)) {
                    cont.setNumRegistoInicial(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorRegistoInicial(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_APREENSAO)) {
                    cont.setNumTotal(cont.getNumTotal() - Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_PENHORA)) {
                    cont.setNumPenhora(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    if (dataRow.get("VALOR") != null) {
                        cont.setValorPenhora(((BigDecimal) dataRow.get("VALOR")).doubleValue());
                    }
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_CERTIDAOONLINE)) {
                    cont.setNumCertidao(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setNumTotal(cont.getNumTotal() - cont.getNumCertidao());
                } else if (((String) dataRow.get("TIPO")).equals("ALL")) {
                    cont.setNumTotal(cont.getNumTotal() + Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_HIPOTECALEGAL)) {
                    cont.setNumHipotecaLegal(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorHipotecaLegal(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_HIPOTECAJUDICIAL)) {
                    cont.setNumHipotecaJudicial(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorHipotecaJudicial(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_HIPOTECAVOLUNTARIA)) {
                    cont.setNumHipotecaVoluntaria(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorHipotecaVoluntaria(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_CANCELAMENTOHIPOTECA)) {
                    cont.setNumCancelamentoHipoteca(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorCancelamentoHipoteca(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_TRANSMISSAODOACAO)) {
                    cont.setNumTransDoacao(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorTransDoacao(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA)) {
                    cont.setNumTransPartilhaHeranca(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorTransPartilhaHeranca(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO)) {
                    cont.setNumTransPartilhaDivorcio(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorTransPartilhaDivorcio(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_SEGUNDAVIAMATRICULA)) {
                    cont.setNumSegundaViaMatricula(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorSegundaViaMatricula(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_REGISTOACCAO)) {
                    cont.setNumRegistoAccao(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorRegistoAccao(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO)) {
                    cont.setNumCancelaRegistoAccao(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorCancelaRegistoAccao(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_DECISAOJUDICIAL)) {
                    cont.setNumDecisaoJudicial(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorDecisaoJudicial(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_CANCELAMENTOPENHORA)) {
                    cont.setNumCancelamentoPenhora(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorCancelamentoPenhora(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_TRANSMISSAOFUSAO)) {
                    cont.setNumTransFusao(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorTransFusao(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL)) {
                    cont.setNumTransferenciaPropriedadeEspecial(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorTransferenciaPropriedadeEspecial(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL)) {
                    cont.setNumCertificadoMatriculaEspecial(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorCertificadoMatriculaEspecial(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_COMPRAVENDA_ALDESPECIAL)) {
                    cont.setNumTransferenciaALDEspecial(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorTransferenciaALDEspecial(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_SUPRIMENTO)) {
                    cont.setNumSuprimentos(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorSuprimentos(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                } else if (((String) dataRow.get("TIPO")).equals(Constants.TIPO_CMP)) {
                    cont.setNumCMP(Utils.bigDecimalToInt((BigDecimal) dataRow.get("NUM_PEDIDOS")));
                    cont.setValorCMP(Utils.bigDecimalToDouble((BigDecimal) dataRow.get("VALOR")));
                }
                
                result.put((String) dataRow.get("NOME"), cont);
            }
        }

        return result;
    }

    public Contabilidade obtemPedidosPagosForaPrazo(PesquisaAvancada pesquisa, String conserv) {
        Contabilidade cont = new Contabilidade();
        cont.setNomeConservatoria("Total de Pedidos pagos fora do prazo");
        int numTotal = 0;
        String andConservatoria = "";
        ResultSet rs;
        if (!conserv.equals("Todas")) {
            andConservatoria = "and p.cod_conservatoria = '" + conserv + "' ";
        }

        String sql = "select p.tipo_pedido tipo, count(p.num_pedido) contagem "
                + "from vo_ref_mb_pedido r, vo_pedidos_registo p "
                + "where to_date(to_char(r.data_pagamento, 'DD-MM-YYYY'), 'DD-MM-YYYY') > to_date(to_char(r.data_limite, 'DD-MM-YYYY'), 'DD-MM-YYYY') "
                + "and p.id_ref_mb = r.id "
                + "and p.data_publicacao > to_date('" + pesquisa.getData_inicio() + "', 'DD-MM-YYYY HH24:MI') "
                + "and p.data_publicacao < to_date('" + pesquisa.getData_fim() + "', 'DD-MM-YYYY HH24:MI') "
                + "and p.estado NOT IN (0,1) "
                + andConservatoria
                + "group by p.tipo_pedido";

        try {
            rs = doSelect(sql);
            while (rs.next()) {
                if (rs.getString(1).equals(Constants.TIPO_COMPRAVENDA)) {
                    cont.setNumCompraVenda(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumCompraVenda();
                } else if (rs.getString(1).equals(Constants.TIPO_TRANSITORIO)) {
                    cont.setNumTransitorio(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumTransitorio();
                } else if (rs.getString(1).equals(Constants.TIPO_PENHORA)) {
                    cont.setNumPenhora(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumPenhora();
                } else if (rs.getString(1).equals(Constants.TIPO_CERTIDAOONLINE)) {
                    cont.setNumCertidao(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumCertidao();
                } else if (rs.getString(1).equals(Constants.TIPO_RESERVA)) {
                    cont.setNumReserva(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumReserva();
                } else if (rs.getString(1).equals(Constants.TIPO_LOCACAO)) {
                    cont.setNumLocacao(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumLocacao();
                } else if (rs.getString(1).equals(Constants.TIPO_EXTINCAORESERVA)) {
                    cont.setNumExtincaoReserva(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumExtincaoReserva();
                } else if (rs.getString(1).equals(Constants.TIPO_EXTINCAOLOCACAO)) {
                    cont.setNumExtincaoLocacao(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumExtincaoLocacao();
                } else if (rs.getString(1).equals(Constants.TIPO_ALTERACAONOME)) {
                    cont.setNumAlteracaoNome(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumAlteracaoNome();
                } else if (rs.getString(1).equals(Constants.TIPO_ALTERACAOMORADA)) {
                    cont.setNumAlteracaoMorada(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumAlteracaoMorada();
                } else if (rs.getString(1).equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO)) {
                    cont.setNumTransLocacaoLocatario(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumTransLocacaoLocatario();
                } else if (rs.getString(1).equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR)) {
                    cont.setNumTransLocacaoLocador(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumTransLocacaoLocador();
                } else if (rs.getString(1).equals(Constants.TIPO_ALTERACAOLOCACAO)) {
                    cont.setNumAlteracaoLocacao(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumAlteracaoLocacao();
                    /*}else if(rs.getString(1).equals(Constants.TIPO_CANCELAMENTOMATRICULA)){
					cont.setNumCancelaMatricula(Integer.parseInt(rs.getString(2)));
					numTotal += cont.getNumCancelaMatricula();*/
                } else if (rs.getString(1).equals(Constants.TIPO_REGISTOINICIAL)) {
                    cont.setNumRegistoInicial(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumRegistoInicial();
                } else if (rs.getString(1).equals(Constants.TIPO_HIPOTECALEGAL)) {
                    cont.setNumHipotecaLegal(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumHipotecaLegal();
                } else if (rs.getString(1).equals(Constants.TIPO_HIPOTECAJUDICIAL)) {
                    cont.setNumHipotecaJudicial(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumHipotecaJudicial();
                } else if (rs.getString(1).equals(Constants.TIPO_HIPOTECAVOLUNTARIA)) {
                    cont.setNumHipotecaVoluntaria(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumHipotecaVoluntaria();
                } else if (rs.getString(1).equals(Constants.TIPO_CANCELAMENTOHIPOTECA)) {
                    cont.setNumCancelamentoHipoteca(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumCancelamentoHipoteca();
                } else if (rs.getString(1).equals(Constants.TIPO_TRANSMISSAODOACAO)) {
                    cont.setNumTransDoacao(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumTransDoacao();
                } else if (rs.getString(1).equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA)) {
                    cont.setNumTransPartilhaHeranca(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumTransPartilhaHeranca();
                } else if (rs.getString(1).equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO)) {
                    cont.setNumTransPartilhaDivorcio(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumTransPartilhaDivorcio();
                } else if (rs.getString(1).equals(Constants.TIPO_SEGUNDAVIAMATRICULA)) {
                    cont.setNumSegundaViaMatricula(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumSegundaViaMatricula();
                } else if (rs.getString(1).equals(Constants.TIPO_REGISTOACCAO)) {
                    cont.setNumRegistoAccao(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumRegistoAccao();
                } else if (rs.getString(1).equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO)) {
                    cont.setNumCancelaRegistoAccao(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumCancelaRegistoAccao();
                } else if (rs.getString(1).equals(Constants.TIPO_DECISAOJUDICIAL)) {
                    cont.setNumDecisaoJudicial(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumDecisaoJudicial();
                } else if (rs.getString(1).equals(Constants.TIPO_CANCELAMENTOPENHORA)) {
                    cont.setNumCancelamentoPenhora(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumCancelamentoPenhora();
                } else if (rs.getString(1).equals(Constants.TIPO_TRANSMISSAOFUSAO)) {
                    cont.setNumTransFusao(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumTransFusao();
                } else if (rs.getString(1).equals(Constants.TIPO_SUPRIMENTO)) {
                    cont.setNumSuprimentos(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumSuprimentos();
                } else if (rs.getString(1).equals(Constants.TIPO_CMP)) {
                    cont.setNumCMP(Integer.parseInt(rs.getString(2)));
                    numTotal += cont.getNumCMP();
                }
            }
            rs.close();
        } catch (Exception e) {
            logger.error("[obtemPedidosPagosForaPrazo] " + e, e.getCause());
        } finally {
            try {
                con.close();
            } catch (SQLException sqle) {
            }
        }
        cont.setNumTotal(numTotal);

        return cont;
    }

    /**
     * Efectua o select necessário
     */
    private ResultSet doSelect(String select) throws AutoOnlineException {
        try {
            if (stm == null) {
                stm = criaStatement();
            }

            if (sqlDebug.equals("Y")) {
                logger.debug("SQL: " + select);
            }

            return stm.executeQuery(select);
        } catch (Exception e) {
            logger.error("sql=" + select + " " + e, e);
            throw new AutoOnlineException(e.getMessage());
        }
    }

    private Statement criaStatement() throws AutoOnlineException {
        try {
            InitialContext ctx = new InitialContext();
            DataSource ds;
            ds = (DataSource) ctx.lookup(jdbc);
            con = ds.getConnection();
            return con.createStatement();
        } catch (Exception e) {
            throw new AutoOnlineException(e.getMessage());
        }
    }

    public void closeConnection() throws AutoOnlineException {
        try {
            stm.close();
        } catch (Exception e) {

        } finally {
            stm = null;
        }
        try {
            con.close();
        } catch (Exception e) {

        }
    }

    @SuppressWarnings("unchecked")
    public void actualizaEstadoApreensao(String numPedido, String perfil) {
        if (!(("SA").equals(perfil) || ("IM").equals(perfil))) {
            DataContext context = DataContext.getThreadDataContext();
            Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
            SelectQuery select = new SelectQuery(VoPedidosRegisto.class, qualifier);
            List<VoPedidosRegisto> list = context.performQuery(select);
            if (list.size() == 1) {
                VoPedidosRegisto pedido = list.get(0);
                pedido.setEstado(4);
                pedido.setAlteradoEm(new Date());
                pedido.setAlteradoPor(utilizador);
            }
            context.commitChanges();
        }
    }

    @SuppressWarnings("unchecked")
    public String getNomeConservatoria(String codConservatoria) {

        DataContext context = DataContext.getThreadDataContext();

        Expression qualifier = ExpressionFactory.matchExp(Conservatoria.CODIGO_PROPERTY, codConservatoria);

        SelectQuery select = new SelectQuery(Conservatoria.class, qualifier);
        List<Conservatoria> result = context.performQuery(select);

        if (result == null || result.size() == 0) {
            return codConservatoria;
        }

        return result.get(0).getNome();
    }

    @SuppressWarnings("unchecked")
    public String validaValoresPedidos(String codConservatoria, String data_inicio, String data_fim) {

//        logger.error("########## Início da validação de valores para os pedidos ##########");

        DataContext ctx = DataContext.createDataContext();

        String conservatoriaClause = "";
        String composto = "";
        String tipoPedido = "";
        String id_ref_mb = "";
        String id_ref_mb_2 = "";
        BigDecimal registoInicial = null;
        BigDecimal registoInicialTotal = null;
        BigDecimal registoParcial = null;
        BigDecimal valorMB = null;
        BigDecimal somatorio = null;
        int count = 0;
        String[] temp = new String[100];
        boolean trinco = false;
        DataRow row = null;
        String numerosPedidoValoresInvalidos = "";
        String numPedido = null;

        if (!codConservatoria.equals("Todas")) {
            conservatoriaClause = " AND p.COD_CONSERVATORIA='" + codConservatoria + "' ";
        }

        try {
            String calculoValorStr = "p.valor + p.valor_agravamento + p.valor_reducao + p.valor_imposto_selo";
            String calculoValorRoundStr = String.format("ROUND(%s,1)", calculoValorStr);

            SQLTemplate query = new SQLTemplate(VoPedidosRegisto.class,
                    " SELECT p.NUM_PEDIDO, " + calculoValorStr + " somatorio, p.valor_total, p.data_publicacao, m.valor, m.valor_pago, p.composto_com, p.tipo_pedido,p.id_ref_mb,p.data_pedido "
                    + " FROM VO_PEDIDOS_REGISTO p, VO_REF_MB_PEDIDO m "
                    + " WHERE m.id = p.id_ref_mb "
                    + " AND P.NUM_PEDIDO IN ("
                    + " SELECT distinct p.NUM_PEDIDO FROM VO_PEDIDOS_REGISTO p, VO_REF_MB_PEDIDO m WHERE m.id = p.id_ref_mb"
                    + conservatoriaClause
                    + " and p.DATA_PUBLICACAO>=TO_DATE('" + data_inicio + "','DD-MM-YYYY HH24:MI') "
                    + " and p.DATA_PUBLICACAO<=TO_DATE('" + data_fim + "','DD-MM-YYYY HH24:MI') "
                    + " and p.estado NOT IN (0,1) "
                    + " and (p.composto_com is null or (p.tipo_pedido <> 'AM' and p.composto_com <> 'AN'))"
                    + " and (" + calculoValorRoundStr + " != ROUND(p.valor_total, 1) "
                    + " or p.valor_total != m.valor_pago "
                    + " or m.valor_pago != m.valor "
                    + " or p.valor_total is null))"
                    + " ORDER BY p.id_ref_mb");

            query.setFetchingDataRows(true);

            List<DataRow> list = ctx.performQuery(query);
//            logger.error("Tamanho da lista de pedidos encontrados: " + list.size());

            ArrayList<String> listaPedidos = new ArrayList<String>();

            for (Iterator<DataRow> iterator = list.iterator(); iterator.hasNext();) {
                tipoPedido = "";
                id_ref_mb = "";
                id_ref_mb_2 = "";
                registoInicial = new BigDecimal("0.00");
                registoInicialTotal = new BigDecimal("0.00");
                registoParcial = new BigDecimal("0.00");
                somatorio = new BigDecimal("0.00");
                valorMB = new BigDecimal("0.00");
                count = 0;

                for (int i = 0; i < 100; i++) {
                    temp[i] = null;
                }

                if (!trinco && iterator.hasNext()) {
                    row = (DataRow) iterator.next();
                }

                composto = (String) row.get("COMPOSTO_COM");
                tipoPedido = (String) row.get("TIPO_PEDIDO");
                numPedido = (String) row.get("NUM_PEDIDO");

                if (composto == null) {

                    if (!(tipoPedido.equals(Constants.TIPO_REGISTOINICIAL) || tipoPedido.equals(Constants.TIPO_SUPRIMENTO) || tipoPedido.equals(Constants.TIPO_CMP))) {
                        listaPedidos.add(numPedido);
                        trinco = false;
                    } else {

                        id_ref_mb = Integer.toString((Integer) row.get("ID_REF_MB"));
                        registoInicial = registoInicial.add(BigDecimal.valueOf(row.get("VALOR_TOTAL") == null ? 0.0 : (Double) row.get("VALOR_TOTAL")));
                        somatorio = (BigDecimal) row.get("SOMATORIO");
                        valorMB = BigDecimal.valueOf(row.get("VALOR") == null ? 0.0 : (Double) row.get("VALOR"));
                        registoParcial = registoInicial;
                        registoInicialTotal = (BigDecimal) row.get("VALOR_PAGO");
                        listaPedidos.add(numPedido);
                        temp[count] = numPedido;
                        count++;

                        while (iterator.hasNext()) {

                            row = (DataRow) iterator.next();
                            id_ref_mb_2 = Integer.toString((Integer) row.get("ID_REF_MB"));

                            if (id_ref_mb_2.equals(id_ref_mb)) {
                                listaPedidos.add(numPedido);
                                temp[count] = numPedido;
                                count++;
                                registoInicial = registoInicial.add(BigDecimal.valueOf(row.get("VALOR_TOTAL") == null ? 0.0 : (Double) row.get("VALOR_TOTAL")));

                            } else {
                                trinco = true;
                                break;
                            }
                        }
                        registoInicial = registoInicial.setScale(1, RoundingMode.HALF_UP);
                        registoInicialTotal = registoInicialTotal.setScale(1, RoundingMode.HALF_UP);
                        valorMB = valorMB.setScale(1, RoundingMode.HALF_UP);
                        registoParcial = registoParcial.setScale(1, RoundingMode.HALF_UP);
                        somatorio = somatorio.setScale(1, RoundingMode.HALF_UP);

                        if (registoInicialTotal.equals(registoInicial) && registoInicialTotal.equals(valorMB) && registoParcial.equals(somatorio)) {

                            for (; count >= 0; count--) {
                                listaPedidos.remove(temp[count]);
                            }
                        }

                    }
                } else {

                    if (!(tipoPedido.equals(Constants.TIPO_ALTERACAOMORADA))) {

                        if (tipoPedido.equals(Constants.TIPO_ALTERACAONOME)) {

                            Double valor_1 = row.get("VALOR_TOTAL") == null ? 0.0 : (Double) row.get("VALOR_TOTAL");

                            if (valor_1 == null) {
                                valor_1 = 0.0;
                            }

                            Double valor_pago = Utils.bigDecimalToDouble((BigDecimal) row.get(("VALOR_PAGO")));

                            if (valor_pago == null) {
                                valor_pago = 0.0;
                            }

                            if ((valor_1) != valor_pago) {
                                listaPedidos.add(numPedido);
                            }

                        } else {
                            // Pedidos Compostos
                            BigDecimal valor_1 = BigDecimal.valueOf(getValue((Double) row.get("VALOR_TOTAL"), 0.00D));
                            BigDecimal somatorioPedido1 = getValue((BigDecimal) row.get("SOMATORIO"), BigDecimal.ZERO);

                            row = (DataRow) iterator.next();

                            BigDecimal valor_2 = BigDecimal.valueOf(getValue((Double) row.get("VALOR_TOTAL"), 0.00D));
                            BigDecimal somatorioPedido2 = getValue((BigDecimal) row.get("SOMATORIO"), BigDecimal.ZERO);
                            BigDecimal valor_pago = getValue((BigDecimal) row.get("VALOR_PAGO"), BigDecimal.ZERO);

                            valor_1 = valor_1.setScale(1, RoundingMode.HALF_UP);
                            valor_2 = valor_2.setScale(1, RoundingMode.HALF_UP);
                            valor_pago = valor_pago.setScale(1, RoundingMode.HALF_UP);
                            somatorioPedido1 = somatorioPedido1.setScale(1, RoundingMode.HALF_UP);
                            somatorioPedido2 = somatorioPedido2.setScale(1, RoundingMode.HALF_UP);

                            if (!(valor_1.add(valor_2)).equals(valor_pago)
                                    || !somatorioPedido1.equals(valor_1)
                                    || !somatorioPedido2.equals(valor_2)) {
                                listaPedidos.add(numPedido);
                            }
                        }
                    } else {

                        //Double vt = (Double) row.get("VALOR_TOTAL");
                        //String np = (String) row.get("NUM_PEDIDO");
                        /*if(vt.equals(0.0)){
							System.out.println("Numero de pedido: " + np);	
						}*/
                    }

                    trinco = false;
                }
            }

            //List<VoPedidosRegisto> aprList = null;
            for (Iterator iterator = listaPedidos.iterator(); iterator.hasNext();) {

                numerosPedidoValoresInvalidos += (String) iterator.next();

                if (iterator.hasNext()) {
                    numerosPedidoValoresInvalidos += ", ";
                } else {
                    numerosPedidoValoresInvalidos += ".";
                }

            }
        } catch (Exception e) {
            //logger.error("Tamanho da lista de pedidos encontrados: "+list.size());
            logger.error(e.getMessage());
        }

        try {
            ctx.getObjectStore().getDataRowCache().clear();
            ctx.getQueryCache().clear();
            ctx.rollbackChanges();
        } catch (Exception e) {
        }

        return numerosPedidoValoresInvalidos;
    }

    // TODO mover para classe utilitária
    /**
     * Devolve o valor caso não seja null. Caso contrário, devolve o valor por
     * omissão.
     *
     * @param <T> Tipo de dados do valor
     * @param value Valor
     * @param defaultValue Valor por omissão.
     * @return Um valor diferente de null.
     */
    private <T> T getValue(T value, T defaultValue) {
        return value != null ? value : defaultValue;
    }

    @SuppressWarnings("unchecked")
    public ArrayList<VoCertificados> pesquisaCertificados(String numdoc1, String tipodoc1, String numdoc2) {
        ArrayList<VoCertificados> result = new ArrayList<VoCertificados>();

        if (tipodoc1.equals(Constants.TIPO_CERT_ADVOGADO_DESC)) {
            tipodoc1 = Constants.TIPO_CERT_ADVOGADO;
        } else if (tipodoc1.equals(Constants.TIPO_CERT_NOTARIO_DESC)) {
            tipodoc1 = Constants.TIPO_CERT_NOTARIO;
        } else if (tipodoc1.equals(Constants.TIPO_CERT_SOLICITADOR_DESC)) {
            tipodoc1 = Constants.TIPO_CERT_SOLICITADOR;
        } else if (tipodoc1.equals(Constants.TIPO_CERT_REVENDEDOR_DESC)) {
            tipodoc1 = Constants.TIPO_CERT_REVENDEDOR;
        }

        DataContext context = DataContext.getThreadDataContext();
        SQLTemplate sqlTemplateQuery = new SQLTemplate(VoCertificados.class,
                "SELECT R.ID,R.NUM_DOCUMENTO,R.TIPO "
                + "FROM VO_CERTIFICADOS R "
                + "WHERE R.NUM_DOCUMENTO='" + numdoc1.toUpperCase() + "' "
                + " AND R.TIPO='" + tipodoc1 + "'");

        List<VoCertificados> certificados = context.performQuery(sqlTemplateQuery.createQuery(null));
        result.addAll(certificados);

        sqlTemplateQuery = new SQLTemplate(VoCertificados.class,
                "SELECT R.ID,R.NUM_DOCUMENTO,R.TIPO "
                + "FROM VO_CERTIFICADOS R "
                + "WHERE R.NUM_DOCUMENTO='" + numdoc2.toUpperCase() + "' "
                + " AND R.TIPO='" + tipodoc1 + "'");

        certificados = context.performQuery(sqlTemplateQuery.createQuery(null));
        result.addAll(certificados);

        return result;
    }

    @SuppressWarnings("unchecked")
    public String alteraIds(String id1, String id2) {

        DataContext context = DataContext.getThreadDataContext();

        SQLTemplate sqlTemplateQuery_count = new SQLTemplate(VoCertificados.class,
                "SELECT * "
                + "FROM VO_INTERVENIENTES R "
                + "WHERE ID_CERTIFICADO='" + id1 + "'");

        List<DataRow> list = (List<DataRow>) context.performQuery(sqlTemplateQuery_count.createQuery(null));

        SQLTemplate sqlTemplateQuery = new SQLTemplate(VoCertificados.class,
                "UPDATE VO_INTERVENIENTES SET ID_CERTIFICADO='" + id2 + "'"
                + "WHERE ID_CERTIFICADO='" + id1 + "'");

        context.performQuery(sqlTemplateQuery.createQuery(null));

        String count = (list == null) ? "" : Integer.toString(list.size());

        return count;
    }

    public VoRefMbPedido criaOuAlteraSuprimento(String numPedido,
            List<Map<String, String>> dadosSuprimentos) throws AutoOnlineException {
        return criaOuAlteraSuprimento(numPedido, dadosSuprimentos, null, true);
    }

    @SuppressWarnings("unchecked")
    public VoRefMbPedido criaOuAlteraSuprimento(String numPedido, List<Map<String, String>> dadosSuprimentos,
            List<String> numSuprimentos, boolean commit) throws AutoOnlineException {
        BusinessPedidos opBP = new BusinessPedidos(utilizador);
        List<VoPedidosRegisto> suprimentos = new ArrayList<VoPedidosRegisto>();
        VoRefMbPedido refMb = null;
        Date now = new Date();
        DataContext context = DataContext.getThreadDataContext();
        double valorReferencia = 0.0;

        for (Map<String, String> dadosSuprimento : dadosSuprimentos) {
            // Procurar pedido que deu origem ao suprimento
            Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
            qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.TIPO_PEDIDO_PROPERTY, dadosSuprimento.get("tipoPedido")));
            SelectQuery select = new SelectQuery(VoPedidosRegisto.class, qualifier);

            List<VoPedidosRegisto> result = context.performQuery(select);
            VoPedidosRegisto pedido = result.get(0);

            List<VoSuprimentos> suprList = pedido.getPedidoToSuprimentos().getVoSuprimentos();

            List<Integer> suprIdList = new ArrayList<Integer>();
            if (suprList != null) {
                for (VoSuprimentos sup : suprList) {
                    suprIdList.add(sup.getIdSuprimento());
                }
            }

            // Procurar suprimentos activos
            qualifier = ExpressionFactory.inExp(VoPedidosRegisto.ID_PROPERTY, suprIdList);
            qualifier = qualifier.andExp(ExpressionFactory.inExp(VoPedidosRegisto.ESTADO_PROPERTY,
                    Constants.REQUERIDO, Constants.PAGO, Constants.APRESENTADO));
            select = new SelectQuery(VoPedidosRegisto.class, qualifier);
            result = context.performQuery(select);
            if (result != null && result.size() > 0) { // se existe, actualiza
                if (result.size() == 1) {
                    // TODO impedir alteração do suprimento
                    /*
					VoPedidosRegisto suprimento = result.get(0);
					suprimento.setComentarios(dadosSuprimento.get("motivo"));
					suprimento.setAlteradoPor(utilizador);
					suprimento.setAlteradoEm(now);
                     */
                } else {
                    throw new AutoOnlineException("Não podem existir vários Suprimentos activos ao mesmo tempo!", "error.message81");
                }
            } else if (pedido.getEstado() != Constants.CORRECTIVO) { // senao, caso seja uma transicao de estado para CORRECTIVO, cria novo
                VoPedidosRegisto suprimento = new VoPedidosRegisto();
                suprimento.setTipoPedido(Constants.TIPO_SUPRIMENTO);
                suprimento.setEstado(Constants.REQUERIDO);
                suprimento.setDataEstado(now);
                suprimento.setComentarios(dadosSuprimento.get("motivo"));

                opBP.inserePedidoSuprimento(pedido, suprimento, commit);
                // Obter valor do suprimento via webservice
                String mensagemErro = Utils.validaMatriculaObtemImposto(suprimento, Constants.ACTO_SUPRIMENTO, "N", false);
                if (!"".equals(mensagemErro)) {
                    throw new AutoOnlineException("Ocorreu um erro ao obter preço do suprimento.", mensagemErro);
                }
                suprimento.setValorAgravamento(0.0);
                suprimento.setValorReducao(0.0);
                suprimento.setValorUrgencia(0.0);
                suprimento.setValorTotal(suprimento.getValor());
                if (suprimento.getValor() != null) {
                    valorReferencia += suprimento.getValor();
                }
                numSuprimentos.add(suprimento.getNumPedido());
                suprimentos.add(suprimento);
            }
        }

        // Criar referencia multibanco
        if (valorReferencia > 0) {

            try {
                refMb = opBP.criaReferenciaMbSuprimentos(valorReferencia, suprimentos);
            } catch (Exception e) {
                if (commit) {
                    context.rollbackChanges();
                }
                logger.error(e.getMessage(), e);
                logger.error("criaReferencia:" + numPedido);
                throw new AutoOnlineException("Ocorreu um erro na geração da referencia multibanco. Por favor tente mais tarde.",
                        "error.message82");
            }
        } else {
            // Caso se defina que efectivamente não se pode criar suprimentos com valor '0' descomentar linha seguinte.
            // throw new AutoOnlineException("Não podem existir Suprimentos com valor 0!", "error.message40");
            for (VoPedidosRegisto sup : suprimentos) {
                sup.setEstado(Constants.PAGO);
                sup.setDataPublicacao(now);
            }
        }
        if (commit) {
            context.commitChanges();
        }
        return refMb;
    }

    public VoRefMbPedido createCMP(final List<VoPedidosRegisto> pedidos, final VoPedidosRegistoList cmps, final String comentario, final String comentario2, final double valor, final double valor2) throws Exception {

        final BusinessPedidos opBP = new BusinessPedidos(utilizador);
        final Date now = new Date();

        for (int i = 0; i < pedidos.size(); i++) {            
            
            final String comment = (pedidos.size() == 1) ? (valor == 0 ? comentario2 : comentario) : (i == 1 ? comentario2 : comentario);
            final double value = (pedidos.size() == 1) ? (valor == 0 ? valor2 : valor) : (i == 1 ? valor2 : valor);

            // create new one
            final VoPedidosRegisto cmp = new VoPedidosRegisto();
            cmp.setComentarios(comment);
            cmp.setValor(value);
            cmp.setTipoPedido(Constants.TIPO_CMP);
            cmp.setEstado(Constants.REQUERIDO);
            cmp.setDataEstado(now);

            opBP.inserePedidoSuprimento(pedidos.get(i), cmp, false);
            
            cmp.setTipoVeiculo(pedidos.get(i).getTipoVeiculo());

            cmp.setValorAgravamento(0.0);
            cmp.setValorReducao(0.0);
            cmp.setValorUrgencia(0.0);
            cmp.setValorImpostoSelo(0.0);
            cmp.setValorTotal(cmp.getValor());

            cmps.add(cmp);

        }

        return opBP.criaReferenciaMbSuprimentos(cmps);

    }
    
    /* 
        Operações de consulta à PR    
    */

    public List<VoPedidosRegisto> obtemPedidosAprovacao(Utilizador utilizador) throws MaxRowsException, AutoOnlineException{
        List<VoPedidosRegisto> result = new ArrayList<VoPedidosRegisto>();
    
        WsSrvPRRequisicaoStub.PRRequisicaoPesquisarPedidos pes = new WsSrvPRRequisicaoStub.PRRequisicaoPesquisarPedidos();
        WsSrvPRRequisicaoStub.ArgPRRequisicaoPesquisarPedidos argumentos = new WsSrvPRRequisicaoStub.ArgPRRequisicaoPesquisarPedidos();
        WsSrvPRRequisicaoStub.TipoOutput tipoOutput = new WsSrvPRRequisicaoStub.TipoOutput();
        tipoOutput.setTipoOutput(0);

        argumentos.setNumeroDocumentoIdentificacao(utilizador.getUsername());		
        argumentos.setTipoDocumentoIdentificacao(EncodeDecodeUtils.encodeTipoIdentificacaoFromTipoUtilizador(utilizador.getTipoAutenticacao().getCodigo()));
        argumentos.setOrigem(Constants.ORIGEM_ONLINE);    
        argumentos.setPedidoEstado(new String[]{Constants.PENDENTE_PR});
        argumentos.setAtoId(Constants.TIPO_COMPRAVENDA_PR);
            
        WsSrvPRRequisicaoStub.Paginacao0 pag = new WsSrvPRRequisicaoStub.Paginacao0();
        pag.setNumeroPagina(1);
        pag.setTamanhoPagina(100);
        argumentos.setPaginacao(pag);

        pes.setArgumentos(argumentos);
        pes.setTipoOutput(tipoOutput);
        pes.setAuditoria(CreateAuditoria.createAuditoriaRequisicao(utilizador));

        WsSrvPRRequisicaoStub.PRRequisicaoPesquisarPedidosResponse response = new WsSrvPRRequisicaoStub.PRRequisicaoPesquisarPedidosResponse();

        try {
            WsSrvPRRequisicaoStub service = WsServiceFactory.getWsRequisicao();
            response = service.PRRequisicaoPesquisarPedidos(pes);
        } catch (RemoteException ex) { 
            logger.error(this.getClass()+" RemoteException: obtemPedidosAprovacao(utiizador:" + utilizador.getUsername() + ") \n",ex);
            throw new AutoOnlineException("Ocorreu um erro ao obter os pedidos pendentes de aprovação.");
        } catch (PRRequisicaoMaxRowsFault ex) {
            logger.error(this.getClass()+"PRRequisicaoMaxRowsFault: obtemPedidosAprovacao(utiizador:" + utilizador.getUsername() + ") \n",ex);
            throw new AutoOnlineException("Ocorreu um erro ao obter os pedidos pendentes de aprovação.");
        }

        if(response.getDadosPesquisa() != null & response.getDadosPesquisa().getListaRequisicao() != null 
            && response.getDadosPesquisa().getListaRequisicao().getRequisicao() != null 
            && response.getDadosPesquisa().getListaRequisicao().getRequisicao().length > 0){
                WsSrvPRRequisicaoStub.Requisicao[] reqs = response.getDadosPesquisa().getListaRequisicao().getRequisicao();
                for(int i=0; i<reqs.length; i++){
                    result.addAll(MapperStubToDataRequisicao.decodeRequisicao(reqs[i]));
                }
        }
        
        return result;
    }
    
    public List<VoPedidosRegisto> obtemPedidosCorretivos(Utilizador utilizador) throws MaxRowsException, AutoOnlineException{
        List<VoPedidosRegisto> result = new ArrayList<VoPedidosRegisto>();
    
        WsSrvPRPedidoAssociadoStub.PRPedidoAssociadoPesquisar pes = new WsSrvPRPedidoAssociadoStub.PRPedidoAssociadoPesquisar();
        WsSrvPRPedidoAssociadoStub.ArgPRPedidoAssociadoPesquisar argumentos = new WsSrvPRPedidoAssociadoStub.ArgPRPedidoAssociadoPesquisar();

        argumentos.setUtilizadorId(utilizador.getId());
        argumentos.setOrigem(Constants.ORIGEM_ONLINE);    
        argumentos.setPedidoEstado(Constants.CORRECTIVO_PR);
            
        WsSrvPRPedidoAssociadoStub.Paginacao0 pag = new WsSrvPRPedidoAssociadoStub.Paginacao0();
        pag.setNumeroPagina(1);
        pag.setTamanhoPagina(100);
        argumentos.setPaginacao(pag);

        pes.setArgumentos(argumentos);
        pes.setAuditoria(CreateAuditoria.createAuditoriaPedidoAssociado(utilizador));

        WsSrvPRPedidoAssociadoStub.PRPedidoAssociadoPesquisarResponse response = new WsSrvPRPedidoAssociadoStub.PRPedidoAssociadoPesquisarResponse();

        try {
            WsSrvPRPedidoAssociadoStub service = WsServiceFactory.getWsPedidoAssociado();
            response = service.PRPedidoAssociadoPesquisar(pes);
        } catch (RemoteException e) {
            logger.error(this.getClass()+" RemoteException: obtemPedidosCorretivos(utilizador: " + utilizador.getUsername() + ") \n",e);
            throw new AutoOnlineException("Ocorreu um erro ao obter os pedidos com complemento de preparo.");
        } catch (PRPedidoBusinessServiceFault e) {
            logger.error(this.getClass()+" PRPedidoBusinessServiceFault: obtemPedidosCorretivos(utilizador: " + utilizador.getUsername() + ") \n",e);
            throw new AutoOnlineException("Ocorreu um erro ao obter os pedidos com complemento de preparo.");
        }

        if(response.getDadosPesquisa() != null && response.getDadosPesquisa().getListaPedidoAssociado() != null 
            && response.getDadosPesquisa().getListaPedidoAssociado().getPedidoAssociado() != null 
            && response.getDadosPesquisa().getListaPedidoAssociado().getPedidoAssociado().length > 0){
                WsSrvPRPedidoAssociadoStub.PedidoAssociado[] reqs = response.getDadosPesquisa().getListaPedidoAssociado().getPedidoAssociado();
                result = MapperStubToDataResume.PedidoAssociadoStubToDataResume(reqs);
        }
        
        return result;
    }

    public List<VoPedidosRegisto> obtemPedidosComplemento(Utilizador utilizador) throws MaxRowsException, AutoOnlineException{
        List<VoPedidosRegisto> result = new ArrayList<VoPedidosRegisto>();
    
        WsSrvPRPedidoAssociadoStub.PRPedidoAssociadoPesquisar pes = new WsSrvPRPedidoAssociadoStub.PRPedidoAssociadoPesquisar();
        WsSrvPRPedidoAssociadoStub.ArgPRPedidoAssociadoPesquisar argumentos = new WsSrvPRPedidoAssociadoStub.ArgPRPedidoAssociadoPesquisar();

        argumentos.setUtilizadorId(utilizador.getId());
        argumentos.setOrigem(Constants.ORIGEM_ONLINE);    
        argumentos.setCodigoAto(Constants.ACTO_COMPLEMENTO_PREPARO);
            
        WsSrvPRPedidoAssociadoStub.Paginacao0 pag = new WsSrvPRPedidoAssociadoStub.Paginacao0();
        pag.setNumeroPagina(1);
        pag.setTamanhoPagina(100);
        argumentos.setPaginacao(pag);

        pes.setArgumentos(argumentos);
        pes.setAuditoria(CreateAuditoria.createAuditoriaPedidoAssociado(utilizador));

        WsSrvPRPedidoAssociadoStub.PRPedidoAssociadoPesquisarResponse response = new WsSrvPRPedidoAssociadoStub.PRPedidoAssociadoPesquisarResponse();

        try {
            WsSrvPRPedidoAssociadoStub service = WsServiceFactory.getWsPedidoAssociado();
            response = service.PRPedidoAssociadoPesquisar(pes);
        } catch (RemoteException e) {
            logger.error(this.getClass()+" RemoteException: obtemPedidosComplemento(utilizador: " + utilizador.getUsername() + ") \n",e);
            throw new AutoOnlineException("Ocorreu um erro ao obter os pedidos com complemento de preparo.");
        } catch (PRPedidoBusinessServiceFault e) {
            logger.error(this.getClass()+" PRPedidoBusinessServiceFault: obtemPedidosComplemento(utilizador: " + utilizador.getUsername() + ") \n",e);
            throw new AutoOnlineException("Ocorreu um erro ao obter os pedidos com complemento de preparo.");
        }

        if(response.getDadosPesquisa() != null && response.getDadosPesquisa().getListaPedidoAssociado() != null 
            && response.getDadosPesquisa().getListaPedidoAssociado().getPedidoAssociado() != null 
            && response.getDadosPesquisa().getListaPedidoAssociado().getPedidoAssociado().length > 0){
                WsSrvPRPedidoAssociadoStub.PedidoAssociado[] reqs = response.getDadosPesquisa().getListaPedidoAssociado().getPedidoAssociado();
                result = MapperStubToDataResume.PedidoAssociadoStubToDataResume(reqs);
        }
        
        return result;
    }

    public static Notificacao[] getNotificacoesByUtilizadorId(Long uId) throws AxisFault, RemoteException, PRNotificacaoBusinessServiceFault, PRNotificacaoMaxRowsFault{
    
        PRNotificacaoGeralBindingQSServiceStub stub = WsServiceFactory.getWsNotificacoes();

        PRNotificacaoGeralPesquisar pesquisa = new PRNotificacaoGeralPesquisar();

        PRNotificacaoGeralBindingQSServiceStub.AuditoriaType aud  = CreateAuditoria.createAuditoriaNotificacaoGeral(null);

        ArgPRNotificacaoGeralPesquisar arg = new ArgPRNotificacaoGeralPesquisar();
        Paginacao0 paginacao = new Paginacao0();
        paginacao.setNumeroPagina(1);
        paginacao.setTamanhoPagina(100);
        arg.setPaginacao(paginacao);
        arg.setUtilizadorId(uId);
        arg.setTipo(Constants.TIPO_NOTIFICACAO_ESPECIAL);

        TipoOutput tipoOut = new TipoOutput();
        tipoOut.setTipoOutput(0);       

        pesquisa.setAuditoria(aud);
        pesquisa.setArgumentos(arg);
        pesquisa.setTipoOutput(tipoOut);

        PRNotificacaoGeralPesquisarResponse res = stub.PRNotificacaoGeralPesquisar(pesquisa);

        if(res.getDadosPesquisa() != null && res.getDadosPesquisa().getListaNotificacoes() != null && res.getDadosPesquisa().getListaNotificacoes().getNotificacao().length >0){
            return res.getDadosPesquisa().getListaNotificacoes().getNotificacao();
        }
        return null;
    }
}
