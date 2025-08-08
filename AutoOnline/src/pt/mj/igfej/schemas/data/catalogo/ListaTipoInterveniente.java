/**
 * ListaTipoInterveniente.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class ListaTipoInterveniente  implements java.io.Serializable {
    private java.lang.Long totalElementos;

    private pt.mj.igfej.schemas.data.catalogo.TipoInterveniente[] tipoInterveniente;

    public ListaTipoInterveniente() {
    }

    public ListaTipoInterveniente(
           java.lang.Long totalElementos,
           pt.mj.igfej.schemas.data.catalogo.TipoInterveniente[] tipoInterveniente) {
           this.totalElementos = totalElementos;
           this.tipoInterveniente = tipoInterveniente;
    }


    /**
     * Gets the totalElementos value for this ListaTipoInterveniente.
     * 
     * @return totalElementos
     */
    public java.lang.Long getTotalElementos() {
        return totalElementos;
    }


    /**
     * Sets the totalElementos value for this ListaTipoInterveniente.
     * 
     * @param totalElementos
     */
    public void setTotalElementos(java.lang.Long totalElementos) {
        this.totalElementos = totalElementos;
    }


    /**
     * Gets the tipoInterveniente value for this ListaTipoInterveniente.
     * 
     * @return tipoInterveniente
     */
    public pt.mj.igfej.schemas.data.catalogo.TipoInterveniente[] getTipoInterveniente() {
        return tipoInterveniente;
    }


    /**
     * Sets the tipoInterveniente value for this ListaTipoInterveniente.
     * 
     * @param tipoInterveniente
     */
    public void setTipoInterveniente(pt.mj.igfej.schemas.data.catalogo.TipoInterveniente[] tipoInterveniente) {
        this.tipoInterveniente = tipoInterveniente;
    }

    public pt.mj.igfej.schemas.data.catalogo.TipoInterveniente getTipoInterveniente(int i) {
        return this.tipoInterveniente[i];
    }

    public void setTipoInterveniente(int i, pt.mj.igfej.schemas.data.catalogo.TipoInterveniente _value) {
        this.tipoInterveniente[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ListaTipoInterveniente)) return false;
        ListaTipoInterveniente other = (ListaTipoInterveniente) obj;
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
            ((this.tipoInterveniente==null && other.getTipoInterveniente()==null) || 
             (this.tipoInterveniente!=null &&
              java.util.Arrays.equals(this.tipoInterveniente, other.getTipoInterveniente())));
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
        if (getTipoInterveniente() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTipoInterveniente());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTipoInterveniente(), i);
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
        new org.apache.axis.description.TypeDesc(ListaTipoInterveniente.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ListaTipoInterveniente"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalElementos");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "totalElementos"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoInterveniente");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "tipoInterveniente"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "TipoInterveniente"));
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
