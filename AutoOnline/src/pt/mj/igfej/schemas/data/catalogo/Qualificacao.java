/**
 * Qualificacao.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class Qualificacao  implements java.io.Serializable {
    private java.lang.Long id;

    private java.lang.Long atoId;

    private java.lang.String codigo;

    private java.lang.String designacao;

    private pt.mj.igfej.schemas.data.catalogo.ListaEntradaFicha listaEntradaFicha;

    public Qualificacao() {
    }

    public Qualificacao(
           java.lang.Long id,
           java.lang.Long atoId,
           java.lang.String codigo,
           java.lang.String designacao,
           pt.mj.igfej.schemas.data.catalogo.ListaEntradaFicha listaEntradaFicha) {
           this.id = id;
           this.atoId = atoId;
           this.codigo = codigo;
           this.designacao = designacao;
           this.listaEntradaFicha = listaEntradaFicha;
    }


    /**
     * Gets the id value for this Qualificacao.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this Qualificacao.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the atoId value for this Qualificacao.
     * 
     * @return atoId
     */
    public java.lang.Long getAtoId() {
        return atoId;
    }


    /**
     * Sets the atoId value for this Qualificacao.
     * 
     * @param atoId
     */
    public void setAtoId(java.lang.Long atoId) {
        this.atoId = atoId;
    }


    /**
     * Gets the codigo value for this Qualificacao.
     * 
     * @return codigo
     */
    public java.lang.String getCodigo() {
        return codigo;
    }


    /**
     * Sets the codigo value for this Qualificacao.
     * 
     * @param codigo
     */
    public void setCodigo(java.lang.String codigo) {
        this.codigo = codigo;
    }


    /**
     * Gets the designacao value for this Qualificacao.
     * 
     * @return designacao
     */
    public java.lang.String getDesignacao() {
        return designacao;
    }


    /**
     * Sets the designacao value for this Qualificacao.
     * 
     * @param designacao
     */
    public void setDesignacao(java.lang.String designacao) {
        this.designacao = designacao;
    }


    /**
     * Gets the listaEntradaFicha value for this Qualificacao.
     * 
     * @return listaEntradaFicha
     */
    public pt.mj.igfej.schemas.data.catalogo.ListaEntradaFicha getListaEntradaFicha() {
        return listaEntradaFicha;
    }


    /**
     * Sets the listaEntradaFicha value for this Qualificacao.
     * 
     * @param listaEntradaFicha
     */
    public void setListaEntradaFicha(pt.mj.igfej.schemas.data.catalogo.ListaEntradaFicha listaEntradaFicha) {
        this.listaEntradaFicha = listaEntradaFicha;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Qualificacao)) return false;
        Qualificacao other = (Qualificacao) obj;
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
            ((this.atoId==null && other.getAtoId()==null) || 
             (this.atoId!=null &&
              this.atoId.equals(other.getAtoId()))) &&
            ((this.codigo==null && other.getCodigo()==null) || 
             (this.codigo!=null &&
              this.codigo.equals(other.getCodigo()))) &&
            ((this.designacao==null && other.getDesignacao()==null) || 
             (this.designacao!=null &&
              this.designacao.equals(other.getDesignacao()))) &&
            ((this.listaEntradaFicha==null && other.getListaEntradaFicha()==null) || 
             (this.listaEntradaFicha!=null &&
              this.listaEntradaFicha.equals(other.getListaEntradaFicha())));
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
        if (getAtoId() != null) {
            _hashCode += getAtoId().hashCode();
        }
        if (getCodigo() != null) {
            _hashCode += getCodigo().hashCode();
        }
        if (getDesignacao() != null) {
            _hashCode += getDesignacao().hashCode();
        }
        if (getListaEntradaFicha() != null) {
            _hashCode += getListaEntradaFicha().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Qualificacao.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "Qualificacao"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("atoId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "atoId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("codigo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "codigo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("designacao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "designacao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("listaEntradaFicha");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "listaEntradaFicha"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ListaEntradaFicha"));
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
