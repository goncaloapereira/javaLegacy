/**
 * ListaEntradaFicha.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class ListaEntradaFicha  implements java.io.Serializable {
    private java.lang.Long totalElementos;

    private pt.mj.igfej.schemas.data.catalogo.EntradaFicha[] entradaFicha;

    public ListaEntradaFicha() {
    }

    public ListaEntradaFicha(
           java.lang.Long totalElementos,
           pt.mj.igfej.schemas.data.catalogo.EntradaFicha[] entradaFicha) {
           this.totalElementos = totalElementos;
           this.entradaFicha = entradaFicha;
    }


    /**
     * Gets the totalElementos value for this ListaEntradaFicha.
     * 
     * @return totalElementos
     */
    public java.lang.Long getTotalElementos() {
        return totalElementos;
    }


    /**
     * Sets the totalElementos value for this ListaEntradaFicha.
     * 
     * @param totalElementos
     */
    public void setTotalElementos(java.lang.Long totalElementos) {
        this.totalElementos = totalElementos;
    }


    /**
     * Gets the entradaFicha value for this ListaEntradaFicha.
     * 
     * @return entradaFicha
     */
    public pt.mj.igfej.schemas.data.catalogo.EntradaFicha[] getEntradaFicha() {
        return entradaFicha;
    }


    /**
     * Sets the entradaFicha value for this ListaEntradaFicha.
     * 
     * @param entradaFicha
     */
    public void setEntradaFicha(pt.mj.igfej.schemas.data.catalogo.EntradaFicha[] entradaFicha) {
        this.entradaFicha = entradaFicha;
    }

    public pt.mj.igfej.schemas.data.catalogo.EntradaFicha getEntradaFicha(int i) {
        return this.entradaFicha[i];
    }

    public void setEntradaFicha(int i, pt.mj.igfej.schemas.data.catalogo.EntradaFicha _value) {
        this.entradaFicha[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ListaEntradaFicha)) return false;
        ListaEntradaFicha other = (ListaEntradaFicha) obj;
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
            ((this.entradaFicha==null && other.getEntradaFicha()==null) || 
             (this.entradaFicha!=null &&
              java.util.Arrays.equals(this.entradaFicha, other.getEntradaFicha())));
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
        if (getEntradaFicha() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getEntradaFicha());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getEntradaFicha(), i);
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
        new org.apache.axis.description.TypeDesc(ListaEntradaFicha.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ListaEntradaFicha"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalElementos");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "totalElementos"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("entradaFicha");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "entradaFicha"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "EntradaFicha"));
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
