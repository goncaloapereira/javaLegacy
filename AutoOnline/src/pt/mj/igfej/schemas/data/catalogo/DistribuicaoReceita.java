/**
 * DistribuicaoReceita.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class DistribuicaoReceita  implements java.io.Serializable {
    private java.lang.Long id;

    private pt.mj.igfej.schemas.data.catalogo.EntidadeDestinataria entidadeDestinataria;

    private java.math.BigDecimal valorPercentagem;

    private java.math.BigDecimal valorFixo;

    private pt.mj.igfej.schemas.data.catalogo.Artigo artigo;

    private pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia;

    public DistribuicaoReceita() {
    }

    public DistribuicaoReceita(
           java.lang.Long id,
           pt.mj.igfej.schemas.data.catalogo.EntidadeDestinataria entidadeDestinataria,
           java.math.BigDecimal valorPercentagem,
           java.math.BigDecimal valorFixo,
           pt.mj.igfej.schemas.data.catalogo.Artigo artigo,
           pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
           this.id = id;
           this.entidadeDestinataria = entidadeDestinataria;
           this.valorPercentagem = valorPercentagem;
           this.valorFixo = valorFixo;
           this.artigo = artigo;
           this.periodoVigencia = periodoVigencia;
    }


    /**
     * Gets the id value for this DistribuicaoReceita.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this DistribuicaoReceita.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the entidadeDestinataria value for this DistribuicaoReceita.
     * 
     * @return entidadeDestinataria
     */
    public pt.mj.igfej.schemas.data.catalogo.EntidadeDestinataria getEntidadeDestinataria() {
        return entidadeDestinataria;
    }


    /**
     * Sets the entidadeDestinataria value for this DistribuicaoReceita.
     * 
     * @param entidadeDestinataria
     */
    public void setEntidadeDestinataria(pt.mj.igfej.schemas.data.catalogo.EntidadeDestinataria entidadeDestinataria) {
        this.entidadeDestinataria = entidadeDestinataria;
    }


    /**
     * Gets the valorPercentagem value for this DistribuicaoReceita.
     * 
     * @return valorPercentagem
     */
    public java.math.BigDecimal getValorPercentagem() {
        return valorPercentagem;
    }


    /**
     * Sets the valorPercentagem value for this DistribuicaoReceita.
     * 
     * @param valorPercentagem
     */
    public void setValorPercentagem(java.math.BigDecimal valorPercentagem) {
        this.valorPercentagem = valorPercentagem;
    }


    /**
     * Gets the valorFixo value for this DistribuicaoReceita.
     * 
     * @return valorFixo
     */
    public java.math.BigDecimal getValorFixo() {
        return valorFixo;
    }


    /**
     * Sets the valorFixo value for this DistribuicaoReceita.
     * 
     * @param valorFixo
     */
    public void setValorFixo(java.math.BigDecimal valorFixo) {
        this.valorFixo = valorFixo;
    }


    /**
     * Gets the artigo value for this DistribuicaoReceita.
     * 
     * @return artigo
     */
    public pt.mj.igfej.schemas.data.catalogo.Artigo getArtigo() {
        return artigo;
    }


    /**
     * Sets the artigo value for this DistribuicaoReceita.
     * 
     * @param artigo
     */
    public void setArtigo(pt.mj.igfej.schemas.data.catalogo.Artigo artigo) {
        this.artigo = artigo;
    }


    /**
     * Gets the periodoVigencia value for this DistribuicaoReceita.
     * 
     * @return periodoVigencia
     */
    public pt.mj.igfej.schemas.data.generico.PeriodoVigencia getPeriodoVigencia() {
        return periodoVigencia;
    }


    /**
     * Sets the periodoVigencia value for this DistribuicaoReceita.
     * 
     * @param periodoVigencia
     */
    public void setPeriodoVigencia(pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
        this.periodoVigencia = periodoVigencia;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DistribuicaoReceita)) return false;
        DistribuicaoReceita other = (DistribuicaoReceita) obj;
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
            ((this.entidadeDestinataria==null && other.getEntidadeDestinataria()==null) || 
             (this.entidadeDestinataria!=null &&
              this.entidadeDestinataria.equals(other.getEntidadeDestinataria()))) &&
            ((this.valorPercentagem==null && other.getValorPercentagem()==null) || 
             (this.valorPercentagem!=null &&
              this.valorPercentagem.equals(other.getValorPercentagem()))) &&
            ((this.valorFixo==null && other.getValorFixo()==null) || 
             (this.valorFixo!=null &&
              this.valorFixo.equals(other.getValorFixo()))) &&
            ((this.artigo==null && other.getArtigo()==null) || 
             (this.artigo!=null &&
              this.artigo.equals(other.getArtigo()))) &&
            ((this.periodoVigencia==null && other.getPeriodoVigencia()==null) || 
             (this.periodoVigencia!=null &&
              this.periodoVigencia.equals(other.getPeriodoVigencia())));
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
        if (getEntidadeDestinataria() != null) {
            _hashCode += getEntidadeDestinataria().hashCode();
        }
        if (getValorPercentagem() != null) {
            _hashCode += getValorPercentagem().hashCode();
        }
        if (getValorFixo() != null) {
            _hashCode += getValorFixo().hashCode();
        }
        if (getArtigo() != null) {
            _hashCode += getArtigo().hashCode();
        }
        if (getPeriodoVigencia() != null) {
            _hashCode += getPeriodoVigencia().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DistribuicaoReceita.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "DistribuicaoReceita"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("entidadeDestinataria");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "entidadeDestinataria"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "EntidadeDestinataria"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("valorPercentagem");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "valorPercentagem"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "decimal"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("valorFixo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "valorFixo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "decimal"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("artigo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "artigo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "Artigo"));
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
