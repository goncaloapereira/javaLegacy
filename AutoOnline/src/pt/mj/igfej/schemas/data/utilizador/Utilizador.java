/**
 * Utilizador.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.utilizador;

public class Utilizador  implements java.io.Serializable {
    private java.lang.Long id;

    private java.lang.String username;

    private java.lang.String nome;

    private pt.mj.igfej.schemas.data.generico.CodDesc tipoAutenticacao;

    private pt.mj.igfej.schemas.data.espaco.ListaServicoEspaco listaServicoEspaco;

    private pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia;

    private java.util.Calendar dataHoraUltimoLogin;

    public Utilizador() {
    }

    public Utilizador(
           java.lang.Long id,
           java.lang.String username,
           java.lang.String nome,
           pt.mj.igfej.schemas.data.generico.CodDesc tipoAutenticacao,
           pt.mj.igfej.schemas.data.espaco.ListaServicoEspaco listaServicoEspaco,
           pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia,
           java.util.Calendar dataHoraUltimoLogin) {
           this.id = id;
           this.username = username;
           this.nome = nome;
           this.tipoAutenticacao = tipoAutenticacao;
           this.listaServicoEspaco = listaServicoEspaco;
           this.periodoVigencia = periodoVigencia;
           this.dataHoraUltimoLogin = dataHoraUltimoLogin;
    }


    /**
     * Gets the id value for this Utilizador.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this Utilizador.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the username value for this Utilizador.
     * 
     * @return username
     */
    public java.lang.String getUsername() {
        return username;
    }


    /**
     * Sets the username value for this Utilizador.
     * 
     * @param username
     */
    public void setUsername(java.lang.String username) {
        this.username = username;
    }


    /**
     * Gets the nome value for this Utilizador.
     * 
     * @return nome
     */
    public java.lang.String getNome() {
        return nome;
    }


    /**
     * Sets the nome value for this Utilizador.
     * 
     * @param nome
     */
    public void setNome(java.lang.String nome) {
        this.nome = nome;
    }


    /**
     * Gets the tipoAutenticacao value for this Utilizador.
     * 
     * @return tipoAutenticacao
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getTipoAutenticacao() {
        return tipoAutenticacao;
    }


    /**
     * Sets the tipoAutenticacao value for this Utilizador.
     * 
     * @param tipoAutenticacao
     */
    public void setTipoAutenticacao(pt.mj.igfej.schemas.data.generico.CodDesc tipoAutenticacao) {
        this.tipoAutenticacao = tipoAutenticacao;
    }


    /**
     * Gets the listaServicoEspaco value for this Utilizador.
     * 
     * @return listaServicoEspaco
     */
    public pt.mj.igfej.schemas.data.espaco.ListaServicoEspaco getListaServicoEspaco() {
        return listaServicoEspaco;
    }


    /**
     * Sets the listaServicoEspaco value for this Utilizador.
     * 
     * @param listaServicoEspaco
     */
    public void setListaServicoEspaco(pt.mj.igfej.schemas.data.espaco.ListaServicoEspaco listaServicoEspaco) {
        this.listaServicoEspaco = listaServicoEspaco;
    }


    /**
     * Gets the periodoVigencia value for this Utilizador.
     * 
     * @return periodoVigencia
     */
    public pt.mj.igfej.schemas.data.generico.PeriodoVigencia getPeriodoVigencia() {
        return periodoVigencia;
    }


    /**
     * Sets the periodoVigencia value for this Utilizador.
     * 
     * @param periodoVigencia
     */
    public void setPeriodoVigencia(pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
        this.periodoVigencia = periodoVigencia;
    }


    /**
     * Gets the dataHoraUltimoLogin value for this Utilizador.
     * 
     * @return dataHoraUltimoLogin
     */
    public java.util.Calendar getDataHoraUltimoLogin() {
        return dataHoraUltimoLogin;
    }


    /**
     * Sets the dataHoraUltimoLogin value for this Utilizador.
     * 
     * @param dataHoraUltimoLogin
     */
    public void setDataHoraUltimoLogin(java.util.Calendar dataHoraUltimoLogin) {
        this.dataHoraUltimoLogin = dataHoraUltimoLogin;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Utilizador)) return false;
        Utilizador other = (Utilizador) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            ((this.username==null && other.getUsername()==null) || 
             (this.username!=null &&
              this.username.equals(other.getUsername()))) &&
            ((this.nome==null && other.getNome()==null) || 
             (this.nome!=null &&
              this.nome.equals(other.getNome()))) &&
            ((this.tipoAutenticacao==null && other.getTipoAutenticacao()==null) || 
             (this.tipoAutenticacao!=null &&
              this.tipoAutenticacao.equals(other.getTipoAutenticacao()))) &&
            ((this.listaServicoEspaco==null && other.getListaServicoEspaco()==null) || 
             (this.listaServicoEspaco!=null &&
              this.listaServicoEspaco.equals(other.getListaServicoEspaco()))) &&
            ((this.periodoVigencia==null && other.getPeriodoVigencia()==null) || 
             (this.periodoVigencia!=null &&
              this.periodoVigencia.equals(other.getPeriodoVigencia()))) &&
            ((this.dataHoraUltimoLogin==null && other.getDataHoraUltimoLogin()==null) || 
             (this.dataHoraUltimoLogin!=null &&
              this.dataHoraUltimoLogin.equals(other.getDataHoraUltimoLogin())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        if (getUsername() != null) {
            _hashCode += getUsername().hashCode();
        }
        if (getNome() != null) {
            _hashCode += getNome().hashCode();
        }
        if (getTipoAutenticacao() != null) {
            _hashCode += getTipoAutenticacao().hashCode();
        }
        if (getListaServicoEspaco() != null) {
            _hashCode += getListaServicoEspaco().hashCode();
        }
        if (getPeriodoVigencia() != null) {
            _hashCode += getPeriodoVigencia().hashCode();
        }
        if (getDataHoraUltimoLogin() != null) {
            _hashCode += getDataHoraUltimoLogin().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Utilizador.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "Utilizador"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("username");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "username"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nome");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "nome"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoAutenticacao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "tipoAutenticacao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("listaServicoEspaco");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "listaServicoEspaco"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "ListaServicoEspaco"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("periodoVigencia");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "periodoVigencia"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "PeriodoVigencia"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dataHoraUltimoLogin");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "dataHoraUltimoLogin"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
