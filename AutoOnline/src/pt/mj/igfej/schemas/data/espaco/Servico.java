/**
 * Servico.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.espaco;

public class Servico  implements java.io.Serializable {
    private java.lang.Long id;

    private java.lang.String nome;

    private java.lang.String abreviatura;

    private java.lang.String nipc;

    private pt.mj.igfej.schemas.data.generico.CodDesc tipo;

    private pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia;

    private pt.mj.igfej.schemas.data.banco.ContaBancaria contaBancaria;

    public Servico() {
    }

    public Servico(
           java.lang.Long id,
           java.lang.String nome,
           java.lang.String abreviatura,
           java.lang.String nipc,
           pt.mj.igfej.schemas.data.generico.CodDesc tipo,
           pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia,
           pt.mj.igfej.schemas.data.banco.ContaBancaria contaBancaria) {
           this.id = id;
           this.nome = nome;
           this.abreviatura = abreviatura;
           this.nipc = nipc;
           this.tipo = tipo;
           this.periodoVigencia = periodoVigencia;
           this.contaBancaria = contaBancaria;
    }


    /**
     * Gets the id value for this Servico.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this Servico.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the nome value for this Servico.
     * 
     * @return nome
     */
    public java.lang.String getNome() {
        return nome;
    }


    /**
     * Sets the nome value for this Servico.
     * 
     * @param nome
     */
    public void setNome(java.lang.String nome) {
        this.nome = nome;
    }


    /**
     * Gets the abreviatura value for this Servico.
     * 
     * @return abreviatura
     */
    public java.lang.String getAbreviatura() {
        return abreviatura;
    }


    /**
     * Sets the abreviatura value for this Servico.
     * 
     * @param abreviatura
     */
    public void setAbreviatura(java.lang.String abreviatura) {
        this.abreviatura = abreviatura;
    }


    /**
     * Gets the nipc value for this Servico.
     * 
     * @return nipc
     */
    public java.lang.String getNipc() {
        return nipc;
    }


    /**
     * Sets the nipc value for this Servico.
     * 
     * @param nipc
     */
    public void setNipc(java.lang.String nipc) {
        this.nipc = nipc;
    }


    /**
     * Gets the tipo value for this Servico.
     * 
     * @return tipo
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getTipo() {
        return tipo;
    }


    /**
     * Sets the tipo value for this Servico.
     * 
     * @param tipo
     */
    public void setTipo(pt.mj.igfej.schemas.data.generico.CodDesc tipo) {
        this.tipo = tipo;
    }


    /**
     * Gets the periodoVigencia value for this Servico.
     * 
     * @return periodoVigencia
     */
    public pt.mj.igfej.schemas.data.generico.PeriodoVigencia getPeriodoVigencia() {
        return periodoVigencia;
    }


    /**
     * Sets the periodoVigencia value for this Servico.
     * 
     * @param periodoVigencia
     */
    public void setPeriodoVigencia(pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
        this.periodoVigencia = periodoVigencia;
    }


    /**
     * Gets the contaBancaria value for this Servico.
     * 
     * @return contaBancaria
     */
    public pt.mj.igfej.schemas.data.banco.ContaBancaria getContaBancaria() {
        return contaBancaria;
    }


    /**
     * Sets the contaBancaria value for this Servico.
     * 
     * @param contaBancaria
     */
    public void setContaBancaria(pt.mj.igfej.schemas.data.banco.ContaBancaria contaBancaria) {
        this.contaBancaria = contaBancaria;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Servico)) return false;
        Servico other = (Servico) obj;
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
            ((this.nome==null && other.getNome()==null) || 
             (this.nome!=null &&
              this.nome.equals(other.getNome()))) &&
            ((this.abreviatura==null && other.getAbreviatura()==null) || 
             (this.abreviatura!=null &&
              this.abreviatura.equals(other.getAbreviatura()))) &&
            ((this.nipc==null && other.getNipc()==null) || 
             (this.nipc!=null &&
              this.nipc.equals(other.getNipc()))) &&
            ((this.tipo==null && other.getTipo()==null) || 
             (this.tipo!=null &&
              this.tipo.equals(other.getTipo()))) &&
            ((this.periodoVigencia==null && other.getPeriodoVigencia()==null) || 
             (this.periodoVigencia!=null &&
              this.periodoVigencia.equals(other.getPeriodoVigencia()))) &&
            ((this.contaBancaria==null && other.getContaBancaria()==null) || 
             (this.contaBancaria!=null &&
              this.contaBancaria.equals(other.getContaBancaria())));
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
        if (getNome() != null) {
            _hashCode += getNome().hashCode();
        }
        if (getAbreviatura() != null) {
            _hashCode += getAbreviatura().hashCode();
        }
        if (getNipc() != null) {
            _hashCode += getNipc().hashCode();
        }
        if (getTipo() != null) {
            _hashCode += getTipo().hashCode();
        }
        if (getPeriodoVigencia() != null) {
            _hashCode += getPeriodoVigencia().hashCode();
        }
        if (getContaBancaria() != null) {
            _hashCode += getContaBancaria().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Servico.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "Servico"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nome");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "nome"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("abreviatura");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "abreviatura"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nipc");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "nipc"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "tipo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("periodoVigencia");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "periodoVigencia"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "PeriodoVigencia"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contaBancaria");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/banco", "contaBancaria"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/banco", "ContaBancaria"));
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
