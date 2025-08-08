/**
 * EntidadeDestinataria.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class EntidadeDestinataria  implements java.io.Serializable {
    private java.lang.Long nipc;

    private java.lang.String denominacao;

    private java.lang.String abreviatura;

    private pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia;

    public EntidadeDestinataria() {
    }

    public EntidadeDestinataria(
           java.lang.Long nipc,
           java.lang.String denominacao,
           java.lang.String abreviatura,
           pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
           this.nipc = nipc;
           this.denominacao = denominacao;
           this.abreviatura = abreviatura;
           this.periodoVigencia = periodoVigencia;
    }


    /**
     * Gets the nipc value for this EntidadeDestinataria.
     * 
     * @return nipc
     */
    public java.lang.Long getNipc() {
        return nipc;
    }


    /**
     * Sets the nipc value for this EntidadeDestinataria.
     * 
     * @param nipc
     */
    public void setNipc(java.lang.Long nipc) {
        this.nipc = nipc;
    }


    /**
     * Gets the denominacao value for this EntidadeDestinataria.
     * 
     * @return denominacao
     */
    public java.lang.String getDenominacao() {
        return denominacao;
    }


    /**
     * Sets the denominacao value for this EntidadeDestinataria.
     * 
     * @param denominacao
     */
    public void setDenominacao(java.lang.String denominacao) {
        this.denominacao = denominacao;
    }


    /**
     * Gets the abreviatura value for this EntidadeDestinataria.
     * 
     * @return abreviatura
     */
    public java.lang.String getAbreviatura() {
        return abreviatura;
    }


    /**
     * Sets the abreviatura value for this EntidadeDestinataria.
     * 
     * @param abreviatura
     */
    public void setAbreviatura(java.lang.String abreviatura) {
        this.abreviatura = abreviatura;
    }


    /**
     * Gets the periodoVigencia value for this EntidadeDestinataria.
     * 
     * @return periodoVigencia
     */
    public pt.mj.igfej.schemas.data.generico.PeriodoVigencia getPeriodoVigencia() {
        return periodoVigencia;
    }


    /**
     * Sets the periodoVigencia value for this EntidadeDestinataria.
     * 
     * @param periodoVigencia
     */
    public void setPeriodoVigencia(pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
        this.periodoVigencia = periodoVigencia;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof EntidadeDestinataria)) return false;
        EntidadeDestinataria other = (EntidadeDestinataria) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.nipc==null && other.getNipc()==null) || 
             (this.nipc!=null &&
              this.nipc.equals(other.getNipc()))) &&
            ((this.denominacao==null && other.getDenominacao()==null) || 
             (this.denominacao!=null &&
              this.denominacao.equals(other.getDenominacao()))) &&
            ((this.abreviatura==null && other.getAbreviatura()==null) || 
             (this.abreviatura!=null &&
              this.abreviatura.equals(other.getAbreviatura()))) &&
            ((this.periodoVigencia==null && other.getPeriodoVigencia()==null) || 
             (this.periodoVigencia!=null &&
              this.periodoVigencia.equals(other.getPeriodoVigencia())));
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
        if (getNipc() != null) {
            _hashCode += getNipc().hashCode();
        }
        if (getDenominacao() != null) {
            _hashCode += getDenominacao().hashCode();
        }
        if (getAbreviatura() != null) {
            _hashCode += getAbreviatura().hashCode();
        }
        if (getPeriodoVigencia() != null) {
            _hashCode += getPeriodoVigencia().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(EntidadeDestinataria.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "EntidadeDestinataria"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nipc");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "nipc"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("denominacao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "denominacao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("abreviatura");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "abreviatura"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
