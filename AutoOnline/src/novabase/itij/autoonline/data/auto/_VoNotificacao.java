/*-P
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.data.auto;

import java.util.Date;
import org.apache.cayenne.CayenneDataObject;

/**
 *
 * @author pedro.m.nunes_fe
 */
public abstract class _VoNotificacao extends CayenneDataObject {

    public static final String ID_PROPERTY = "id";
    public final static String ID_PEDIDO_PROPERTY = "idPedido";
    public final static String NUM_PEDIDO_PROPERTY = "numPedido"; 
    public final static String MATRICULA_PROPERTY = "matricula";
    public final static String MARCA_PROPERTY = "marca";
    public final static String DATA_NOTIFICACAO_PROPERTY = "dataNotificacao";
    public final static String ELEMENTOS_FALTA_PROPERTY = "elementosFalta";
    public final static String TIPO_NOTIFICACAO_PROPERTY = "tipoNotificacao";
    public final static String ESTADO_NOTIFICACAO_PROPERTY = "estadoNotificacao";
    public final static String MOTIVO_INACTIVACAO_PROPERTY = "motivoInactivacao";
    public final static String DATA_CONFIRMACAO_PROPERTY = "dataConfirmacao";
    public final static String NOME_PROPERTY = "nome";
    public final static String MORADA_PROPERTY = "morada";
    public final static String CODIGO_POSTAL4_PROPERTY = "codigoPostal4";
    public final static String CODIGO_POSTAL3_PROPERTY = "codigoPostal3";
    public final static String LOCALIDADE_PROPERTY = "localidade";
    public final static String EMAIL_PROPERTY = "email";
    public static final String CRIADO_EM_PROPERTY = "criadoEm";
    public static final String CRIADO_POR_PROPERTY = "criadoPor";
    public static final String ALTERADO_EM_PROPERTY = "alteradoEm";
    public static final String ALTERADO_POR_PROPERTY = "alteradoPor";
    public final static String ESTADO_NOTIFICACAO_PR_PROPERTY = "estadoNotificacaoPR";

    public final static String ID_PK_COLUMN = "ID";

    public Integer getId() {
        return (Integer) readProperty(ID_PROPERTY);
    }
    
    public void setId(Integer id) {
        writeProperty(ID_PROPERTY, id);
    }

    public Integer getIdPedido() {
        return (Integer) readProperty(ID_PEDIDO_PROPERTY);
    }

    public void setIdPedido(Integer idPedido) {
        writeProperty(ID_PEDIDO_PROPERTY, idPedido);
    }

    public void setNumPedido(String numPedido) {
        writeProperty(NUM_PEDIDO_PROPERTY, numPedido);
    }

    public String getNumPedido() {
        return (String) readProperty(NUM_PEDIDO_PROPERTY);
    }

    public void setMatricula(String matricula) {
        writeProperty(MATRICULA_PROPERTY, matricula);
    }

    public String getMatricula() {
        return (String) readProperty(MATRICULA_PROPERTY);
    }

    public void setMarca(String marca) {
        writeProperty(MARCA_PROPERTY, marca);
    }

    public String getMarca() {
        return (String) readProperty(MARCA_PROPERTY);
    }

    public void setDataNotificacao(Date dataNotificacao) {
        writeProperty(DATA_NOTIFICACAO_PROPERTY, dataNotificacao);
    }

    public Date getDataNotificacao() {
        return (Date) readProperty(DATA_NOTIFICACAO_PROPERTY);
    }

    public void setElementosFalta(String elementosFalta) {
        writeProperty(ELEMENTOS_FALTA_PROPERTY, elementosFalta);
    }

    public String getElementosFalta() {
        return (String) readProperty(ELEMENTOS_FALTA_PROPERTY);
    }

    public void setTipoNotificacao(Integer tipoNotificacao) {
        writeProperty(TIPO_NOTIFICACAO_PROPERTY, tipoNotificacao);
    }

    public Integer getTipoNotificacao() {
        return (Integer) readProperty(TIPO_NOTIFICACAO_PROPERTY);
    }

    public void setEstadoNotificacao(Integer estadoNotificacao) {
        writeProperty(ESTADO_NOTIFICACAO_PROPERTY, estadoNotificacao);
    }

    public Integer getEstadoNotificacao() {
        return (Integer) readProperty(ESTADO_NOTIFICACAO_PROPERTY);
    }

    public void setMotivoInactivacao(String motivoInactivacao) {
        writeProperty(MOTIVO_INACTIVACAO_PROPERTY, motivoInactivacao);
    }

    public String getMotivoInactivacao() {
        return (String) readProperty(MOTIVO_INACTIVACAO_PROPERTY);
    }

    public void setDataConfirmacao(Date dataConfirmacao) {
        writeProperty(DATA_CONFIRMACAO_PROPERTY, dataConfirmacao);
    }

    public Date getDataConfirmacao() {
        return (Date) readProperty(DATA_CONFIRMACAO_PROPERTY);
    }

    public void setNome(String nome) {
        writeProperty(NOME_PROPERTY, nome);
    }

    public String getNome() {
        return (String) readProperty(NOME_PROPERTY);
    }

    public void setMorada(String morada) {
        writeProperty(MORADA_PROPERTY, morada);
    }

    public String getMorada() {
        return (String) readProperty(MORADA_PROPERTY);
    }

    public void setCodigoPostal4(String codigoPostal4) {
        writeProperty(CODIGO_POSTAL4_PROPERTY, codigoPostal4);
    }

    public String getCodigoPostal4() {
        return (String) readProperty(CODIGO_POSTAL4_PROPERTY);
    }

    public void setCodigoPostal3(String codigoPostal3) {
        writeProperty(CODIGO_POSTAL3_PROPERTY, codigoPostal3);
    }

    public String getCodigoPostal3() {
        return (String) readProperty(CODIGO_POSTAL3_PROPERTY);
    }

    public void setLocalidade(String localidade) {
        writeProperty(LOCALIDADE_PROPERTY, localidade);
    }

    public String getLocalidade() {
        return (String) readProperty(LOCALIDADE_PROPERTY);
    }

    public void setEmail(String email) {
        writeProperty(EMAIL_PROPERTY, email);
    }

    public String getEmail() {
        return (String) readProperty(EMAIL_PROPERTY);
    }

    public void setCriadoEm(Date criadoEm) {
        writeProperty(CRIADO_EM_PROPERTY, criadoEm);
    }

    public Date getCriadoEm() {
        return (Date) readProperty(CRIADO_EM_PROPERTY);
    }

    public void setCriadoPor(String criadoPor) {
        writeProperty(CRIADO_POR_PROPERTY, criadoPor);
    }

    public String getCriadoPor() {
        return (String) readProperty(CRIADO_POR_PROPERTY);
    }

    public void setAlteradoEm(Date alteradoEm) {
        writeProperty(ALTERADO_EM_PROPERTY, alteradoEm);
    }

    public Date getAlteradoEm() {
        return (Date) readProperty(ALTERADO_EM_PROPERTY);
    }

    public void setAlteradoPor(String alteradoPor) {
        writeProperty(ALTERADO_POR_PROPERTY, alteradoPor);
    }

    public String getAlteradoPor() {
        return (String) readProperty(ALTERADO_POR_PROPERTY);
    }

    public void setEstadoNotificacaoPR(String estadoNotificacaoPR) {
        writeProperty(ESTADO_NOTIFICACAO_PR_PROPERTY, estadoNotificacaoPR);
    }

    public String getEstadoNotificacaoPR() {
        return (String) readProperty(ESTADO_NOTIFICACAO_PR_PROPERTY);
    }
}
