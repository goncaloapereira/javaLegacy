/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.data;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.data.auto._VoNotificacao;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class VoNotificacao extends _VoNotificacao {

    public final static int ATIVA = 0, INATIVA = 1, CONFIRMADA = 2;
    public final static int CTT = 0, EMAIL = 1, PRESENCIAL = 2;

    public final static String NEW_NOTIFICATION_MSG = "Notificação criada com sucesso.",
            CONFIRMED_NOTIFICATION_MSG = "Notificação confirmada com sucesso.",
            INACTIVED_NOTIFICATION_MSG = "Notificação inativada com sucesso.";

    public boolean isAtiva() {
        return ATIVA == getEstadoNotificacao();
    }

    public boolean isConfirmada() {
        return CONFIRMADA == getEstadoNotificacao();
    }

    public boolean isInativa() {
        return INATIVA == getEstadoNotificacao();
    }

    public String codPostalToString() {
        StringBuilder sb = new StringBuilder(Apr.value(getCodigoPostal4())).append("-");
        sb.append(Apr.value(getCodigoPostal3())).append(" ");
        sb.append(Apr.value(getLocalidade()));
        return sb.toString();
    }

    public String getEstadoNotificacaoString() {
        switch (getEstadoNotificacao()) {
            case ATIVA:
                return "Ativa";
            case INATIVA:
                return "Inativa";
            case CONFIRMADA:
                return "Confirmada";
            default:
                return "";
        }
    }

    public String getTipoNotificacaoString() {
        switch (getTipoNotificacao()) {
            case CTT:
                return "CTT";
            case EMAIL:
                return "Email";
            case PRESENCIAL:
                return "Presencial/Pessoal";
            default:
                return "";
        }
    }

    public static class JsNotification {

        private boolean disableStatus = true, hideConfirmationDate = true, disableConfirmationDate = true, hideInactivationCause = true;
        private boolean hideBtnNew = true, hideBtnConfirm = true, hideBtnDisable = true;
        private boolean hideOperations = true;
        private int status = ATIVA, type = -1;

        public boolean isDisableStatus() {
            return disableStatus;
        }

        public void setDisableStatus(boolean disableStatus) {
            this.disableStatus = disableStatus;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public boolean isHideConfirmationDate() {
            return hideConfirmationDate;
        }

        public void setHideConfirmationDate(boolean hideConfirmationDate) {
            this.hideConfirmationDate = hideConfirmationDate;
        }

        public boolean isDisableConfirmationDate() {
            return disableConfirmationDate;
        }

        public void setDisableConfirmationDate(boolean disableConfirmationDate) {
            this.disableConfirmationDate = disableConfirmationDate;
        }

        public boolean isHideInactivationCause() {
            return hideInactivationCause;
        }

        public void setHideInactivationCause(boolean hideInactivationCause) {
            this.hideInactivationCause = hideInactivationCause;
        }

        public int getType() {
            return type;
        }

        public void setType(int type) {
            this.type = type;
        }

        public boolean isHideBtnNew() {
            return hideBtnNew;
        }

        public void setHideBtnNew(boolean hideBtnNew) {
            this.hideBtnNew = hideBtnNew;
        }

        public boolean isHideBtnConfirm() {
            return hideBtnConfirm;
        }

        public void setHideBtnConfirm(boolean hideBtnConfirm) {
            this.hideBtnConfirm = hideBtnConfirm;
        }

        public boolean isHideBtnDisable() {
            return hideBtnDisable;
        }

        public void setHideBtnDisable(boolean hideBtnDisable) {
            this.hideBtnDisable = hideBtnDisable;
        }

        public boolean isHideOperations() {
            return hideOperations;
        }

        public void setHideOperations(boolean hideOperations) {
            this.hideOperations = hideOperations;
        }

        public String toFunctionParameters() {
            StringBuilder sb = new StringBuilder();
            sb.append(disableStatus).append(",").append(status);
            sb.append(",").append(hideConfirmationDate);
            sb.append(",").append(disableConfirmationDate);
            sb.append(",").append(hideInactivationCause);
            sb.append(",").append(type);
            sb.append(",").append(hideBtnNew);
            sb.append(",").append(hideBtnConfirm);
            sb.append(",").append(hideBtnDisable);
            sb.append(",").append(hideOperations);
            return sb.toString();
        }

    }

}
