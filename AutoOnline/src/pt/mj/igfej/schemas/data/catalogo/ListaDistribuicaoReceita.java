/**
 * ListaDistribuicaoReceita.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class ListaDistribuicaoReceita  implements java.io.Serializable {
    private java.lang.Long totalElementos;

    private pt.mj.igfej.schemas.data.catalogo.DistribuicaoReceita[] distribuicaoReceita;

    public ListaDistribuicaoReceita() {
    }

    public ListaDistribuicaoReceita(
           java.lang.Long totalElementos,
           pt.mj.igfej.schemas.data.catalogo.DistribuicaoReceita[] distribuicaoReceita) {
           this.totalElementos = totalElementos;
           this.distribuicaoReceita = distribuicaoReceita;
    }


    /**
     * Gets the totalElementos value for this ListaDistribuicaoReceita.
     * 
     * @return totalElementos
     */
    public java.lang.Long getTotalElementos() {
        return totalElementos;
    }


    /**
     * Sets the totalElementos value for this ListaDistribuicaoReceita.
     * 
     * @param totalElementos
     */
    public void setTotalElementos(java.lang.Long totalElementos) {
        this.totalElementos = totalElementos;
    }


    /**
     * Gets the distribuicaoReceita value for this ListaDistribuicaoReceita.
     * 
     * @return distribuicaoReceita
     */
    public pt.mj.igfej.schemas.data.catalogo.DistribuicaoReceita[] getDistribuicaoReceita() {
        return distribuicaoReceita;
    }


    /**
     * Sets the distribuicaoReceita value for this ListaDistribuicaoReceita.
     * 
     * @param distribuicaoReceita
     */
    public void setDistribuicaoReceita(pt.mj.igfej.schemas.data.catalogo.DistribuicaoReceita[] distribuicaoReceita) {
        this.distribuicaoReceita = distribuicaoReceita;
    }

    public pt.mj.igfej.schemas.data.catalogo.DistribuicaoReceita getDistribuicaoReceita(int i) {
        return this.distribuicaoReceita[i];
    }

    public void setDistribuicaoReceita(int i, pt.mj.igfej.schemas.data.catalogo.DistribuicaoReceita _value) {
        this.distribuicaoReceita[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ListaDistribuicaoReceita)) return false;
        ListaDistribuicaoReceita other = (ListaDistribuicaoReceita) obj;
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
            ((this.distribuicaoReceita==null && other.getDistribuicaoReceita()==null) || 
             (this.distribuicaoReceita!=null &&
              java.util.Arrays.equals(this.distribuicaoReceita, other.getDistribuicaoReceita())));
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
        if (getDistribuicaoReceita() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDistribuicaoReceita());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDistribuicaoReceita(), i);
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
        new org.apache.axis.description.TypeDesc(ListaDistribuicaoReceita.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ListaDistribuicaoReceita"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalElementos");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "totalElementos"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("distribuicaoReceita");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "distribuicaoReceita"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "DistribuicaoReceita"));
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
