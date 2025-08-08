/**
 * TipoInterveniente.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class TipoInterveniente  implements java.io.Serializable {
    private java.lang.Long id;

    private pt.mj.igfej.schemas.data.catalogo.Ato ato;

    private pt.mj.igfej.schemas.data.generico.CodDesc tipo;

    private java.lang.String qualidade;

    private java.lang.String obrigatorio;

    private java.lang.String ambito;

    private java.lang.String ativo;

    public TipoInterveniente() {
    }

    public TipoInterveniente(
           java.lang.Long id,
           pt.mj.igfej.schemas.data.catalogo.Ato ato,
           pt.mj.igfej.schemas.data.generico.CodDesc tipo,
           java.lang.String qualidade,
           java.lang.String obrigatorio,
           java.lang.String ambito,
           java.lang.String ativo) {
           this.id = id;
           this.ato = ato;
           this.tipo = tipo;
           this.qualidade = qualidade;
           this.obrigatorio = obrigatorio;
           this.ambito = ambito;
           this.ativo = ativo;
    }


    /**
     * Gets the id value for this TipoInterveniente.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this TipoInterveniente.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the ato value for this TipoInterveniente.
     * 
     * @return ato
     */
    public pt.mj.igfej.schemas.data.catalogo.Ato getAto() {
        return ato;
    }


    /**
     * Sets the ato value for this TipoInterveniente.
     * 
     * @param ato
     */
    public void setAto(pt.mj.igfej.schemas.data.catalogo.Ato ato) {
        this.ato = ato;
    }


    /**
     * Gets the tipo value for this TipoInterveniente.
     * 
     * @return tipo
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getTipo() {
        return tipo;
    }


    /**
     * Sets the tipo value for this TipoInterveniente.
     * 
     * @param tipo
     */
    public void setTipo(pt.mj.igfej.schemas.data.generico.CodDesc tipo) {
        this.tipo = tipo;
    }


    /**
     * Gets the qualidade value for this TipoInterveniente.
     * 
     * @return qualidade
     */
    public java.lang.String getQualidade() {
        return qualidade;
    }


    /**
     * Sets the qualidade value for this TipoInterveniente.
     * 
     * @param qualidade
     */
    public void setQualidade(java.lang.String qualidade) {
        this.qualidade = qualidade;
    }


    /**
     * Gets the obrigatorio value for this TipoInterveniente.
     * 
     * @return obrigatorio
     */
    public java.lang.String getObrigatorio() {
        return obrigatorio;
    }


    /**
     * Sets the obrigatorio value for this TipoInterveniente.
     * 
     * @param obrigatorio
     */
    public void setObrigatorio(java.lang.String obrigatorio) {
        this.obrigatorio = obrigatorio;
    }


    /**
     * Gets the ambito value for this TipoInterveniente.
     * 
     * @return ambito
     */
    public java.lang.String getAmbito() {
        return ambito;
    }


    /**
     * Sets the ambito value for this TipoInterveniente.
     * 
     * @param ambito
     */
    public void setAmbito(java.lang.String ambito) {
        this.ambito = ambito;
    }


    /**
     * Gets the ativo value for this TipoInterveniente.
     * 
     * @return ativo
     */
    public java.lang.String getAtivo() {
        return ativo;
    }


    /**
     * Sets the ativo value for this TipoInterveniente.
     * 
     * @param ativo
     */
    public void setAtivo(java.lang.String ativo) {
        this.ativo = ativo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TipoInterveniente)) return false;
        TipoInterveniente other = (TipoInterveniente) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            ((this.ato==null && other.getAto()==null) || 
             (this.ato!=null &&
              this.ato.equals(other.getAto()))) &&
            ((this.tipo==null && other.getTipo()==null) || 
             (this.tipo!=null &&
              this.tipo.equals(other.getTipo()))) &&
            ((this.qualidade==null && other.getQualidade()==null) || 
             (this.qualidade!=null &&
              this.qualidade.equals(other.getQualidade()))) &&
            ((this.obrigatorio==null && other.getObrigatorio()==null) || 
             (this.obrigatorio!=null &&
              this.obrigatorio.equals(other.getObrigatorio()))) &&
            ((this.ambito==null && other.getAmbito()==null) || 
             (this.ambito!=null &&
              this.ambito.equals(other.getAmbito()))) &&
            ((this.ativo==null && other.getAtivo()==null) || 
             (this.ativo!=null &&
              this.ativo.equals(other.getAtivo())));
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
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        if (getAto() != null) {
            _hashCode += getAto().hashCode();
        }
        if (getTipo() != null) {
            _hashCode += getTipo().hashCode();
        }
        if (getQualidade() != null) {
            _hashCode += getQualidade().hashCode();
        }
        if (getObrigatorio() != null) {
            _hashCode += getObrigatorio().hashCode();
        }
        if (getAmbito() != null) {
            _hashCode += getAmbito().hashCode();
        }
        if (getAtivo() != null) {
            _hashCode += getAtivo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TipoInterveniente.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "TipoInterveniente"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ato");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ato"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "Ato"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "tipo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("qualidade");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "qualidade"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("obrigatorio");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "obrigatorio"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ambito");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ambito"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ativo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ativo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
