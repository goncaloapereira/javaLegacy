/**
 * CodigoPostal.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.morada;

public class CodigoPostal  implements java.io.Serializable {
    private java.lang.String codigo4;

    private java.lang.String codigo3;

    private java.lang.String localidadePostal;

    private pt.mj.igfej.schemas.data.morada.Distrito distrito;

    private pt.mj.igfej.schemas.data.morada.Concelho concelho;

    private pt.mj.igfej.schemas.data.morada.Freguesia freguesia;

    public CodigoPostal() {
    }

    public CodigoPostal(
           java.lang.String codigo4,
           java.lang.String codigo3,
           java.lang.String localidadePostal,
           pt.mj.igfej.schemas.data.morada.Distrito distrito,
           pt.mj.igfej.schemas.data.morada.Concelho concelho,
           pt.mj.igfej.schemas.data.morada.Freguesia freguesia) {
           this.codigo4 = codigo4;
           this.codigo3 = codigo3;
           this.localidadePostal = localidadePostal;
           this.distrito = distrito;
           this.concelho = concelho;
           this.freguesia = freguesia;
    }


    /**
     * Gets the codigo4 value for this CodigoPostal.
     * 
     * @return codigo4
     */
    public java.lang.String getCodigo4() {
        return codigo4;
    }


    /**
     * Sets the codigo4 value for this CodigoPostal.
     * 
     * @param codigo4
     */
    public void setCodigo4(java.lang.String codigo4) {
        this.codigo4 = codigo4;
    }


    /**
     * Gets the codigo3 value for this CodigoPostal.
     * 
     * @return codigo3
     */
    public java.lang.String getCodigo3() {
        return codigo3;
    }


    /**
     * Sets the codigo3 value for this CodigoPostal.
     * 
     * @param codigo3
     */
    public void setCodigo3(java.lang.String codigo3) {
        this.codigo3 = codigo3;
    }


    /**
     * Gets the localidadePostal value for this CodigoPostal.
     * 
     * @return localidadePostal
     */
    public java.lang.String getLocalidadePostal() {
        return localidadePostal;
    }


    /**
     * Sets the localidadePostal value for this CodigoPostal.
     * 
     * @param localidadePostal
     */
    public void setLocalidadePostal(java.lang.String localidadePostal) {
        this.localidadePostal = localidadePostal;
    }


    /**
     * Gets the distrito value for this CodigoPostal.
     * 
     * @return distrito
     */
    public pt.mj.igfej.schemas.data.morada.Distrito getDistrito() {
        return distrito;
    }


    /**
     * Sets the distrito value for this CodigoPostal.
     * 
     * @param distrito
     */
    public void setDistrito(pt.mj.igfej.schemas.data.morada.Distrito distrito) {
        this.distrito = distrito;
    }


    /**
     * Gets the concelho value for this CodigoPostal.
     * 
     * @return concelho
     */
    public pt.mj.igfej.schemas.data.morada.Concelho getConcelho() {
        return concelho;
    }


    /**
     * Sets the concelho value for this CodigoPostal.
     * 
     * @param concelho
     */
    public void setConcelho(pt.mj.igfej.schemas.data.morada.Concelho concelho) {
        this.concelho = concelho;
    }


    /**
     * Gets the freguesia value for this CodigoPostal.
     * 
     * @return freguesia
     */
    public pt.mj.igfej.schemas.data.morada.Freguesia getFreguesia() {
        return freguesia;
    }


    /**
     * Sets the freguesia value for this CodigoPostal.
     * 
     * @param freguesia
     */
    public void setFreguesia(pt.mj.igfej.schemas.data.morada.Freguesia freguesia) {
        this.freguesia = freguesia;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CodigoPostal)) return false;
        CodigoPostal other = (CodigoPostal) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.codigo4==null && other.getCodigo4()==null) || 
             (this.codigo4!=null &&
              this.codigo4.equals(other.getCodigo4()))) &&
            ((this.codigo3==null && other.getCodigo3()==null) || 
             (this.codigo3!=null &&
              this.codigo3.equals(other.getCodigo3()))) &&
            ((this.localidadePostal==null && other.getLocalidadePostal()==null) || 
             (this.localidadePostal!=null &&
              this.localidadePostal.equals(other.getLocalidadePostal()))) &&
            ((this.distrito==null && other.getDistrito()==null) || 
             (this.distrito!=null &&
              this.distrito.equals(other.getDistrito()))) &&
            ((this.concelho==null && other.getConcelho()==null) || 
             (this.concelho!=null &&
              this.concelho.equals(other.getConcelho()))) &&
            ((this.freguesia==null && other.getFreguesia()==null) || 
             (this.freguesia!=null &&
              this.freguesia.equals(other.getFreguesia())));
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
        if (getCodigo4() != null) {
            _hashCode += getCodigo4().hashCode();
        }
        if (getCodigo3() != null) {
            _hashCode += getCodigo3().hashCode();
        }
        if (getLocalidadePostal() != null) {
            _hashCode += getLocalidadePostal().hashCode();
        }
        if (getDistrito() != null) {
            _hashCode += getDistrito().hashCode();
        }
        if (getConcelho() != null) {
            _hashCode += getConcelho().hashCode();
        }
        if (getFreguesia() != null) {
            _hashCode += getFreguesia().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CodigoPostal.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "CodigoPostal"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("codigo4");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "codigo4"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("codigo3");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "codigo3"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("localidadePostal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "localidadePostal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("distrito");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "distrito"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "Distrito"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("concelho");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "concelho"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "Concelho"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("freguesia");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "freguesia"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "Freguesia"));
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
