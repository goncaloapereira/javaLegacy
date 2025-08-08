package autoonline.certificado;

import java.io.Serializable;

public class Certificado implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = -8508941719250036686L;
    private String serialNumber;
    private String subjectDN;
    private String estado;
    private String descricaoEstado;
    private String nomeUtilizador;
    private String emailUtilizador;
    private String documentoUtilizador;
    private String documentoUtilizadorRaw;
    private String tipo;
    private String codigoPostal4;
    private String codigoPostal3;
    private String localidade;
    private String morada;
    private String nif;
    private String dbID;
    private String nomeEmpresa;

    public Certificado() {
    }

    public String getSerialNumber() {
        return (serialNumber == null) ? "" : serialNumber;
    }

    public String getSerialNumber(boolean gui) {
        return (getSerialNumber().equals("")) ? "----" : getSerialNumber();
    }

    public void setSerialNumber(String SerialNumber) {
        this.serialNumber = SerialNumber;
    }

    public String getSubjectDN() {
        return (subjectDN == null) ? "" : subjectDN;
    }

    public String getSubjectDN(boolean gui) {
        return (getSubjectDN().equals("")) ? "----" : getSubjectDN();
    }

    public void setSubjectDN(String SubjectDN) {
        this.subjectDN = SubjectDN;
    }

    public String getEstado() {
        return (estado == null) ? "" : estado;
    }

    public String getEstado(boolean gui) {
        return (getEstado().equals("")) ? "----" : getEstado();
    }

    public void setEstado(String Estado) {
        this.estado = Estado;
    }

    public String getDescricaoEstado() {
        return (descricaoEstado == null) ? "" : descricaoEstado;
    }

    public String getDescricaoEstado(boolean gui) {
        return (getDescricaoEstado().equals("")) ? "----" : getDescricaoEstado();
    }

    public void setDescricaoEstado(String DescricaoEstado) {
        this.descricaoEstado = DescricaoEstado;
    }

    public String getNomeUtilizador() {
        return (nomeUtilizador == null) ? "" : nomeUtilizador;
    }

    public String getNomeUtilizador(boolean gui) {
        return (getNomeUtilizador().equals("")) ? "----" : getNomeUtilizador();
    }

    public void setNomeUtilizador(String NomeUtilizador) {
        this.nomeUtilizador = NomeUtilizador;
    }

    public String getEmailUtilizador() {
        return (emailUtilizador == null) ? "" : emailUtilizador;
    }

    public String getEmailUtilizador(boolean gui) {
        return (getEmailUtilizador().equals("")) ? "----" : getEmailUtilizador();
    }

    public void setEmailUtilizador(String EmailUtilizador) {
        this.emailUtilizador = EmailUtilizador;
    }

    public String getDocumentoUtilizador() {
        return (documentoUtilizador == null) ? "" : documentoUtilizador;
    }

    public String getDocumentoUtilizador(boolean gui) {
        return (getDocumentoUtilizador().equals("")) ? "----" : getDocumentoUtilizador();
    }

    public void setDocumentoUtilizador(String DocumentoUtilizador) {
        this.documentoUtilizador = DocumentoUtilizador;
    }

    public String getDocumentoUtilizadorRaw() {
        if (documentoUtilizadorRaw == null) {
            return null;
        }
        return documentoUtilizadorRaw.length() <= 9 ? this.documentoUtilizadorRaw : this.documentoUtilizadorRaw.substring(0, 8);
    }

    public void setDocumentoUtilizadorRaw(String documentoUtilizadorRaw) {
        this.documentoUtilizadorRaw = documentoUtilizadorRaw;
    }

    public String getTipo() {
        return (tipo == null) ? "" : tipo;
    }

    public String getTipoApr() {
        if (("C").equals(getTipo())) {
            return "Particular";
        } else if (("S").equals(getTipo())) {
            return "Solicitador";
        } else if (("A").equals(getTipo())) {
            return "Advogado";
        } else if (("N").equals(getTipo())) {
            return "Notário";
        } else {
            return "Revendedor";
        }
    }

    public String getTipo(boolean gui) {
        return (getTipo().equals("")) ? "----" : getTipo();
    }

    public void setTipo(String Tipo) {
        this.tipo = Tipo;
    }

    public String getCodigoPostal4() {
        return (codigoPostal4 == null) ? "" : codigoPostal4;
    }

    public String getCodigoPostal4(boolean gui) {
        return (getCodigoPostal4().equals("")) ? "----" : getCodigoPostal4();
    }

    public void setCodigoPostal4(String CodigoPostal4) {
        this.codigoPostal4 = CodigoPostal4;
    }

    public String getCodigoPostal3() {
        return (codigoPostal3 == null) ? "" : codigoPostal3;
    }

    public String getCodigoPostal3(boolean gui) {
        return (getCodigoPostal3().equals("")) ? "----" : getCodigoPostal3();
    }

    public void setCodigoPostal3(String CodigoPostal3) {
        this.codigoPostal3 = CodigoPostal3;
    }

    public String getLocalidade() {
        return (localidade == null) ? "" : localidade;
    }

    public String getLocalidade(boolean gui) {
        return (getLocalidade().equals("")) ? "----" : getLocalidade();
    }

    public void setLocalidade(String Localidade) {
        this.localidade = Localidade;
    }

    public String getMorada() {
        return (morada == null) ? "" : morada;
    }

    public String getMorada(boolean gui) {
        return (getMorada().equals("")) ? "----" : getMorada();
    }

    public void setMorada(String Morada) {
        this.morada = Morada;
    }

    public String getNif() {
        return (nif == null) ? "" : nif;
    }

    public String getNif(boolean gui) {
        return (getNif().equals("")) ? "----" : getNif();
    }

    public void setNif(String Nif) {
        this.nif = Nif;
    }

    public String getDbID() {
        return (dbID == null) ? "" : dbID;
    }

    public String getDbID(boolean gui) {
        return (getDbID().equals("")) ? "----" : getDbID();
    }

    public void setDbID(String DbID) {
        this.dbID = DbID;
    }

    public String getNomeEmpresa() {
        return (nomeEmpresa == null) ? "" : nomeEmpresa;
    }

    public String getNomeEmpresa(boolean gui) {
        return (getNomeEmpresa().equals("")) ? "----" : getNomeEmpresa();
    }

    public void setNomeEmpresa(String NomeEmpresa) {
        this.nomeEmpresa = NomeEmpresa;
    }

    @Override
    public String toString() {
        return "Certificado [subjectDN=" + subjectDN + "]";
    }
}
