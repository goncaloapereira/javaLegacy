/**
 * ListaTipoDocumento.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.documento;

public class ListaTipoDocumento  implements java.io.Serializable {
    private java.lang.Long totalElementos;

    private pt.mj.igfej.schemas.data.documento.TipoDocumento[] tipoDocumento;

    public ListaTipoDocumento() {
    }

    public ListaTipoDocumento(
           java.lang.Long totalElementos,
           pt.mj.igfej.schemas.data.documento.TipoDocumento[] tipoDocumento) {
           this.totalElementos = totalElementos;
           this.tipoDocumento = tipoDocumento;
    }


    /**
     * Gets the totalElementos value for this ListaTipoDocumento.
     * 
     * @return totalElementos
     */
    public java.lang.Long getTotalElementos() {
        return totalElementos;
    }


    /**
     * Sets the totalElementos value for this ListaTipoDocumento.
     * 
     * @param totalElementos
     */
    public void setTotalElementos(java.lang.Long totalElementos) {
        this.totalElementos = totalElementos;
    }


    /**
     * Gets the tipoDocumento value for this ListaTipoDocumento.
     * 
     * @return tipoDocumento
     */
    public pt.mj.igfej.schemas.data.documento.TipoDocumento[] getTipoDocumento() {
        return tipoDocumento;
    }


    /**
     * Sets the tipoDocumento value for this ListaTipoDocumento.
     * 
     * @param tipoDocumento
     */
    public void setTipoDocumento(pt.mj.igfej.schemas.data.documento.TipoDocumento[] tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public pt.mj.igfej.schemas.data.documento.TipoDocumento getTipoDocumento(int i) {
        return this.tipoDocumento[i];
    }

    public void setTipoDocumento(int i, pt.mj.igfej.schemas.data.documento.TipoDocumento _value) {
        this.tipoDocumento[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ListaTipoDocumento)) return false;
        ListaTipoDocumento other = (ListaTipoDocumento) obj;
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
            ((this.tipoDocumento==null && other.getTipoDocumento()==null) || 
             (this.tipoDocumento!=null &&
              java.util.Arrays.equals(this.tipoDocumento, other.getTipoDocumento())));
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
        if (getTipoDocumento() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTipoDocumento());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTipoDocumento(), i);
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
        new org.apache.axis.description.TypeDesc(ListaTipoDocumento.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "ListaTipoDocumento"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalElementos");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "totalElementos"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoDocumento");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "tipoDocumento"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "TipoDocumento"));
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
