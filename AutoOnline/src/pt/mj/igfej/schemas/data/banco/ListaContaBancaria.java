/**
 * ListaContaBancaria.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.banco;

public class ListaContaBancaria  implements java.io.Serializable {
    private java.lang.Long totalElementos;

    private pt.mj.igfej.schemas.data.banco.ContaBancaria[] contaBancaria;

    public ListaContaBancaria() {
    }

    public ListaContaBancaria(
           java.lang.Long totalElementos,
           pt.mj.igfej.schemas.data.banco.ContaBancaria[] contaBancaria) {
           this.totalElementos = totalElementos;
           this.contaBancaria = contaBancaria;
    }


    /**
     * Gets the totalElementos value for this ListaContaBancaria.
     * 
     * @return totalElementos
     */
    public java.lang.Long getTotalElementos() {
        return totalElementos;
    }


    /**
     * Sets the totalElementos value for this ListaContaBancaria.
     * 
     * @param totalElementos
     */
    public void setTotalElementos(java.lang.Long totalElementos) {
        this.totalElementos = totalElementos;
    }


    /**
     * Gets the contaBancaria value for this ListaContaBancaria.
     * 
     * @return contaBancaria
     */
    public pt.mj.igfej.schemas.data.banco.ContaBancaria[] getContaBancaria() {
        return contaBancaria;
    }


    /**
     * Sets the contaBancaria value for this ListaContaBancaria.
     * 
     * @param contaBancaria
     */
    public void setContaBancaria(pt.mj.igfej.schemas.data.banco.ContaBancaria[] contaBancaria) {
        this.contaBancaria = contaBancaria;
    }

    public pt.mj.igfej.schemas.data.banco.ContaBancaria getContaBancaria(int i) {
        return this.contaBancaria[i];
    }

    public void setContaBancaria(int i, pt.mj.igfej.schemas.data.banco.ContaBancaria _value) {
        this.contaBancaria[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ListaContaBancaria)) return false;
        ListaContaBancaria other = (ListaContaBancaria) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.totalElementos==null && other.getTotalElementos()==null) || 
             (this.totalElementos!=null &&
              this.totalElementos.equals(other.getTotalElementos()))) &&
            ((this.contaBancaria==null && other.getContaBancaria()==null) || 
             (this.contaBancaria!=null &&
              java.util.Arrays.equals(this.contaBancaria, other.getContaBancaria())));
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
        if (getTotalElementos() != null) {
            _hashCode += getTotalElementos().hashCode();
        }
        if (getContaBancaria() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getContaBancaria());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getContaBancaria(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ListaContaBancaria.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/banco", "ListaContaBancaria"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalElementos");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/banco", "totalElementos"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contaBancaria");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/banco", "contaBancaria"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/banco", "ContaBancaria"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
