/**
 * ListaAreaFuncional.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class ListaAreaFuncional  implements java.io.Serializable {
    private java.lang.Long totalElementos;

    private pt.mj.igfej.schemas.data.catalogo.AreaFuncional[] areaFuncional;

    public ListaAreaFuncional() {
    }

    public ListaAreaFuncional(
           java.lang.Long totalElementos,
           pt.mj.igfej.schemas.data.catalogo.AreaFuncional[] areaFuncional) {
           this.totalElementos = totalElementos;
           this.areaFuncional = areaFuncional;
    }


    /**
     * Gets the totalElementos value for this ListaAreaFuncional.
     * 
     * @return totalElementos
     */
    public java.lang.Long getTotalElementos() {
        return totalElementos;
    }


    /**
     * Sets the totalElementos value for this ListaAreaFuncional.
     * 
     * @param totalElementos
     */
    public void setTotalElementos(java.lang.Long totalElementos) {
        this.totalElementos = totalElementos;
    }


    /**
     * Gets the areaFuncional value for this ListaAreaFuncional.
     * 
     * @return areaFuncional
     */
    public pt.mj.igfej.schemas.data.catalogo.AreaFuncional[] getAreaFuncional() {
        return areaFuncional;
    }


    /**
     * Sets the areaFuncional value for this ListaAreaFuncional.
     * 
     * @param areaFuncional
     */
    public void setAreaFuncional(pt.mj.igfej.schemas.data.catalogo.AreaFuncional[] areaFuncional) {
        this.areaFuncional = areaFuncional;
    }

    public pt.mj.igfej.schemas.data.catalogo.AreaFuncional getAreaFuncional(int i) {
        return this.areaFuncional[i];
    }

    public void setAreaFuncional(int i, pt.mj.igfej.schemas.data.catalogo.AreaFuncional _value) {
        this.areaFuncional[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ListaAreaFuncional)) return false;
        ListaAreaFuncional other = (ListaAreaFuncional) obj;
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
            ((this.areaFuncional==null && other.getAreaFuncional()==null) || 
             (this.areaFuncional!=null &&
              java.util.Arrays.equals(this.areaFuncional, other.getAreaFuncional())));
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
        if (getAreaFuncional() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAreaFuncional());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAreaFuncional(), i);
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
        new org.apache.axis.description.TypeDesc(ListaAreaFuncional.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ListaAreaFuncional"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalElementos");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "totalElementos"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("areaFuncional");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "areaFuncional"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "AreaFuncional"));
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
