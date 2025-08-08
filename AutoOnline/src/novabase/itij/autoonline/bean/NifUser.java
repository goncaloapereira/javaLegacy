package novabase.itij.autoonline.bean;

import java.io.Serializable;

public class NifUser implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = -4298682513119813795L;
    private String nif;
    private String userName;
    private String sessionID;
    private String userID;
    private String DbID;
    private String tipo;
    private String estado;

    public String getNif() {
        return nif;
    }

    public void setNif(final String nif) {
        this.nif = nif;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(final String userName) {
        this.userName = userName;
    }

    public String getSessionID() {
        return sessionID;
    }

    public void setSessionID(final String sessionID) {
        this.sessionID = sessionID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(final String userID) {
        this.userID = userID;
    }

    public String getDbID() {
        return DbID;
    }

    public void setDbID(final String dbID) {
        this.DbID = dbID;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(final String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(final String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "NifUser{" + "nif=" + nif + ", userName=" + userName + ", sessionID=" + sessionID + ", userID=" + userID + ", DbID=" + DbID + ", tipo=" + tipo + ", estado=" + estado + '}';
    }

}
