/**
 * ListaCategoriaPedido.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class ListaCategoriaPedido  implements java.io.Serializable {
    private java.lang.Long totalElementos;

    private pt.mj.igfej.schemas.data.catalogo.CategoriaPedido[] categoriaPedido;

    public ListaCategoriaPedido() {
    }

    public ListaCategoriaPedido(
           java.lang.Long totalElementos,
           pt.mj.igfej.schemas.data.catalogo.CategoriaPedido[] categoriaPedido) {
           this.totalElementos = totalElementos;
           this.categoriaPedido = categoriaPedido;
    }


    /**
     * Gets the totalElementos value for this ListaCategoriaPedido.
     * 
     * @return totalElementos
     */
    public java.lang.Long getTotalElementos() {
        return totalElementos;
    }


    /**
     * Sets the totalElementos value for this ListaCategoriaPedido.
     * 
     * @param totalElementos
     */
    public void setTotalElementos(java.lang.Long totalElementos) {
        this.totalElementos = totalElementos;
    }


    /**
     * Gets the categoriaPedido value for this ListaCategoriaPedido.
     * 
     * @return categoriaPedido
     */
    public pt.mj.igfej.schemas.data.catalogo.CategoriaPedido[] getCategoriaPedido() {
        return categoriaPedido;
    }


    /**
     * Sets the categoriaPedido value for this ListaCategoriaPedido.
     * 
     * @param categoriaPedido
     */
    public void setCategoriaPedido(pt.mj.igfej.schemas.data.catalogo.CategoriaPedido[] categoriaPedido) {
        this.categoriaPedido = categoriaPedido;
    }

    public pt.mj.igfej.schemas.data.catalogo.CategoriaPedido getCategoriaPedido(int i) {
        return this.categoriaPedido[i];
    }

    public void setCategoriaPedido(int i, pt.mj.igfej.schemas.data.catalogo.CategoriaPedido _value) {
        this.categoriaPedido[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ListaCategoriaPedido)) return false;
        ListaCategoriaPedido other = (ListaCategoriaPedido) obj;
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
            ((this.categoriaPedido==null && other.getCategoriaPedido()==null) || 
             (this.categoriaPedido!=null &&
              java.util.Arrays.equals(this.categoriaPedido, other.getCategoriaPedido())));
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
        if (getCategoriaPedido() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCategoriaPedido());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCategoriaPedido(), i);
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
        new org.apache.axis.description.TypeDesc(ListaCategoriaPedido.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ListaCategoriaPedido"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalElementos");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "totalElementos"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("categoriaPedido");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "categoriaPedido"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "CategoriaPedido"));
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
