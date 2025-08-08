/**
 * MaxRowsException.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data._interface;

public class MaxRowsException  extends pt.mj.igfej.schemas.data._interface.BusinessServiceException  implements java.io.Serializable {
    private long maximumAllowed;

    private long countResult;

    public MaxRowsException() {
    }

    public MaxRowsException(
           java.lang.String faultCode1,
           java.lang.String faultString1,
           java.lang.String description,
           long maximumAllowed,
           long countResult) {
        super(
            faultCode1,
            faultString1,
            description);
        this.maximumAllowed = maximumAllowed;
        this.countResult = countResult;
    }


    /**
     * Gets the maximumAllowed value for this MaxRowsException.
     * 
     * @return maximumAllowed
     */
    public long getMaximumAllowed() {
        return maximumAllowed;
    }


    /**
     * Sets the maximumAllowed value for this MaxRowsException.
     * 
     * @param maximumAllowed
     */
    public void setMaximumAllowed(long maximumAllowed) {
        this.maximumAllowed = maximumAllowed;
    }


    /**
     * Gets the countResult value for this MaxRowsException.
     * 
     * @return countResult
     */
    public long getCountResult() {
        return countResult;
    }


    /**
     * Sets the countResult value for this MaxRowsException.
     * 
     * @param countResult
     */
    public void setCountResult(long countResult) {
        this.countResult = countResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof MaxRowsException)) return false;
        MaxRowsException other = (MaxRowsException) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.maximumAllowed == other.getMaximumAllowed() &&
            this.countResult == other.getCountResult();
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        _hashCode += new Long(getMaximumAllowed()).hashCode();
        _hashCode += new Long(getCountResult()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(MaxRowsException.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/interface", "MaxRowsException"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("maximumAllowed");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/interface", "maximumAllowed"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/interface", "countResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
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


    /**
     * Writes the exception data to the faultDetails
     */
    public void writeDetails(javax.xml.namespace.QName qname, org.apache.axis.encoding.SerializationContext context) throws java.io.IOException {
        context.serialize(qname, null, this);
    }
}
