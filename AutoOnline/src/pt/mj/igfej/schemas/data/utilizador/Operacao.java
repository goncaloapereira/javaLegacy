/**
 * Operacao.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.utilizador;

public class Operacao  implements java.io.Serializable {
    private java.lang.Long id;

    private java.lang.String codigo;

    private java.lang.String nome;

    private java.lang.String nomeAbreviado;

    private java.lang.String controller;

    private java.lang.String action;

    private java.lang.String modoAbertura;

    private java.lang.String operacaoFrequente;

    private pt.mj.igfej.schemas.data.utilizador.ListaOperacao listaOperacao;

    private java.lang.String autonoma;

    public Operacao() {
    }

    public Operacao(
           java.lang.Long id,
           java.lang.String codigo,
           java.lang.String nome,
           java.lang.String nomeAbreviado,
           java.lang.String controller,
           java.lang.String action,
           java.lang.String modoAbertura,
           java.lang.String operacaoFrequente,
           pt.mj.igfej.schemas.data.utilizador.ListaOperacao listaOperacao,
           java.lang.String autonoma) {
           this.id = id;
           this.codigo = codigo;
           this.nome = nome;
           this.nomeAbreviado = nomeAbreviado;
           this.controller = controller;
           this.action = action;
           this.modoAbertura = modoAbertura;
           this.operacaoFrequente = operacaoFrequente;
           this.listaOperacao = listaOperacao;
           this.autonoma = autonoma;
    }


    /**
     * Gets the id value for this Operacao.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this Operacao.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the codigo value for this Operacao.
     * 
     * @return codigo
     */
    public java.lang.String getCodigo() {
        return codigo;
    }


    /**
     * Sets the codigo value for this Operacao.
     * 
     * @param codigo
     */
    public void setCodigo(java.lang.String codigo) {
        this.codigo = codigo;
    }


    /**
     * Gets the nome value for this Operacao.
     * 
     * @return nome
     */
    public java.lang.String getNome() {
        return nome;
    }


    /**
     * Sets the nome value for this Operacao.
     * 
     * @param nome
     */
    public void setNome(java.lang.String nome) {
        this.nome = nome;
    }


    /**
     * Gets the nomeAbreviado value for this Operacao.
     * 
     * @return nomeAbreviado
     */
    public java.lang.String getNomeAbreviado() {
        return nomeAbreviado;
    }


    /**
     * Sets the nomeAbreviado value for this Operacao.
     * 
     * @param nomeAbreviado
     */
    public void setNomeAbreviado(java.lang.String nomeAbreviado) {
        this.nomeAbreviado = nomeAbreviado;
    }


    /**
     * Gets the controller value for this Operacao.
     * 
     * @return controller
     */
    public java.lang.String getController() {
        return controller;
    }


    /**
     * Sets the controller value for this Operacao.
     * 
     * @param controller
     */
    public void setController(java.lang.String controller) {
        this.controller = controller;
    }


    /**
     * Gets the action value for this Operacao.
     * 
     * @return action
     */
    public java.lang.String getAction() {
        return action;
    }


    /**
     * Sets the action value for this Operacao.
     * 
     * @param action
     */
    public void setAction(java.lang.String action) {
        this.action = action;
    }


    /**
     * Gets the modoAbertura value for this Operacao.
     * 
     * @return modoAbertura
     */
    public java.lang.String getModoAbertura() {
        return modoAbertura;
    }


    /**
     * Sets the modoAbertura value for this Operacao.
     * 
     * @param modoAbertura
     */
    public void setModoAbertura(java.lang.String modoAbertura) {
        this.modoAbertura = modoAbertura;
    }


    /**
     * Gets the operacaoFrequente value for this Operacao.
     * 
     * @return operacaoFrequente
     */
    public java.lang.String getOperacaoFrequente() {
        return operacaoFrequente;
    }


    /**
     * Sets the operacaoFrequente value for this Operacao.
     * 
     * @param operacaoFrequente
     */
    public void setOperacaoFrequente(java.lang.String operacaoFrequente) {
        this.operacaoFrequente = operacaoFrequente;
    }


    /**
     * Gets the listaOperacao value for this Operacao.
     * 
     * @return listaOperacao
     */
    public pt.mj.igfej.schemas.data.utilizador.ListaOperacao getListaOperacao() {
        return listaOperacao;
    }


    /**
     * Sets the listaOperacao value for this Operacao.
     * 
     * @param listaOperacao
     */
    public void setListaOperacao(pt.mj.igfej.schemas.data.utilizador.ListaOperacao listaOperacao) {
        this.listaOperacao = listaOperacao;
    }


    /**
     * Gets the autonoma value for this Operacao.
     * 
     * @return autonoma
     */
    public java.lang.String getAutonoma() {
        return autonoma;
    }


    /**
     * Sets the autonoma value for this Operacao.
     * 
     * @param autonoma
     */
    public void setAutonoma(java.lang.String autonoma) {
        this.autonoma = autonoma;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Operacao)) return false;
        Operacao other = (Operacao) obj;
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
            ((this.codigo==null && other.getCodigo()==null) || 
             (this.codigo!=null &&
              this.codigo.equals(other.getCodigo()))) &&
            ((this.nome==null && other.getNome()==null) || 
             (this.nome!=null &&
              this.nome.equals(other.getNome()))) &&
            ((this.nomeAbreviado==null && other.getNomeAbreviado()==null) || 
             (this.nomeAbreviado!=null &&
              this.nomeAbreviado.equals(other.getNomeAbreviado()))) &&
            ((this.controller==null && other.getController()==null) || 
             (this.controller!=null &&
              this.controller.equals(other.getController()))) &&
            ((this.action==null && other.getAction()==null) || 
             (this.action!=null &&
              this.action.equals(other.getAction()))) &&
            ((this.modoAbertura==null && other.getModoAbertura()==null) || 
             (this.modoAbertura!=null &&
              this.modoAbertura.equals(other.getModoAbertura()))) &&
            ((this.operacaoFrequente==null && other.getOperacaoFrequente()==null) || 
             (this.operacaoFrequente!=null &&
              this.operacaoFrequente.equals(other.getOperacaoFrequente()))) &&
            ((this.listaOperacao==null && other.getListaOperacao()==null) || 
             (this.listaOperacao!=null &&
              this.listaOperacao.equals(other.getListaOperacao()))) &&
            ((this.autonoma==null && other.getAutonoma()==null) || 
             (this.autonoma!=null &&
              this.autonoma.equals(other.getAutonoma())));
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
        if (getCodigo() != null) {
            _hashCode += getCodigo().hashCode();
        }
        if (getNome() != null) {
            _hashCode += getNome().hashCode();
        }
        if (getNomeAbreviado() != null) {
            _hashCode += getNomeAbreviado().hashCode();
        }
        if (getController() != null) {
            _hashCode += getController().hashCode();
        }
        if (getAction() != null) {
            _hashCode += getAction().hashCode();
        }
        if (getModoAbertura() != null) {
            _hashCode += getModoAbertura().hashCode();
        }
        if (getOperacaoFrequente() != null) {
            _hashCode += getOperacaoFrequente().hashCode();
        }
        if (getListaOperacao() != null) {
            _hashCode += getListaOperacao().hashCode();
        }
        if (getAutonoma() != null) {
            _hashCode += getAutonoma().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Operacao.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "Operacao"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("codigo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "codigo"));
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
        elemField.setFieldName("nomeAbreviado");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "nomeAbreviado"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("controller");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "controller"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("action");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "action"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("modoAbertura");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "modoAbertura"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("operacaoFrequente");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "operacaoFrequente"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("listaOperacao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "listaOperacao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "ListaOperacao"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("autonoma");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "autonoma"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
