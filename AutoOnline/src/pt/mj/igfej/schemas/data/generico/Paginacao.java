/**
 * Paginacao.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.generico;

public class Paginacao  implements java.io.Serializable {
    private java.lang.Long primeiraLinha;

    private java.lang.Long ultimaLinha;

    public Paginacao() {
    }

    public Paginacao(
           java.lang.Long primeiraLinha,
           java.lang.Long ultimaLinha) {
           this.primeiraLinha = primeiraLinha;
           this.ultimaLinha = ultimaLinha;
    }


    /**
     * Gets the primeiraLinha value for this Paginacao.
     * 
     * @return primeiraLinha
     */
    public java.lang.Long getPrimeiraLinha() {
        return primeiraLinha;
    }


    /**
     * Sets the primeiraLinha value for this Paginacao.
     * 
     * @param primeiraLinha
     */
    public void setPrimeiraLinha(java.lang.Long primeiraLinha) {
        this.primeiraLinha = primeiraLinha;
    }


    /**
     * Gets the ultimaLinha value for this Paginacao.
     * 
     * @return ultimaLinha
     */
    public java.lang.Long getUltimaLinha() {
        return ultimaLinha;
    }


    /**
     * Sets the ultimaLinha value for this Paginacao.
     * 
     * @param ultimaLinha
     */
    public void setUltimaLinha(java.lang.Long ultimaLinha) {
        this.ultimaLinha = ultimaLinha;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Paginacao)) return false;
        Paginacao other = (Paginacao) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.primeiraLinha==null && other.getPrimeiraLinha()==null) || 
             (this.primeiraLinha!=null &&
              this.primeiraLinha.equals(other.getPrimeiraLinha()))) &&
            ((this.ultimaLinha==null && other.getUltimaLinha()==null) || 
             (this.ultimaLinha!=null &&
              this.ultimaLinha.equals(other.getUltimaLinha())));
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
        if (getPrimeiraLinha() != null) {
            _hashCode += getPrimeiraLinha().hashCode();
        }
        if (getUltimaLinha() != null) {
            _hashCode += getUltimaLinha().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Paginacao.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "Paginacao"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("primeiraLinha");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "primeiraLinha"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ultimaLinha");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "ultimaLinha"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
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
