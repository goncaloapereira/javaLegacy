/**
 * TipoDocumento.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.documento;

public class TipoDocumento  implements java.io.Serializable {
    private java.lang.Long id;

    private java.lang.String designacao;

    private java.lang.String ativo;

    private java.lang.String receberEmitir;

    private java.lang.String obrigatorio;

    private pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia;

    private java.lang.String arquivoDigital;

    private java.lang.String codigo;

    private java.lang.String contextoEmissao;

    public TipoDocumento() {
    }

    public TipoDocumento(
           java.lang.Long id,
           java.lang.String designacao,
           java.lang.String ativo,
           java.lang.String receberEmitir,
           java.lang.String obrigatorio,
           pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia,
           java.lang.String arquivoDigital,
           java.lang.String codigo,
           java.lang.String contextoEmissao) {
           this.id = id;
           this.designacao = designacao;
           this.ativo = ativo;
           this.receberEmitir = receberEmitir;
           this.obrigatorio = obrigatorio;
           this.periodoVigencia = periodoVigencia;
           this.arquivoDigital = arquivoDigital;
           this.codigo = codigo;
           this.contextoEmissao = contextoEmissao;
    }


    /**
     * Gets the id value for this TipoDocumento.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this TipoDocumento.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the designacao value for this TipoDocumento.
     * 
     * @return designacao
     */
    public java.lang.String getDesignacao() {
        return designacao;
    }


    /**
     * Sets the designacao value for this TipoDocumento.
     * 
     * @param designacao
     */
    public void setDesignacao(java.lang.String designacao) {
        this.designacao = designacao;
    }


    /**
     * Gets the ativo value for this TipoDocumento.
     * 
     * @return ativo
     */
    public java.lang.String getAtivo() {
        return ativo;
    }


    /**
     * Sets the ativo value for this TipoDocumento.
     * 
     * @param ativo
     */
    public void setAtivo(java.lang.String ativo) {
        this.ativo = ativo;
    }


    /**
     * Gets the receberEmitir value for this TipoDocumento.
     * 
     * @return receberEmitir
     */
    public java.lang.String getReceberEmitir() {
        return receberEmitir;
    }


    /**
     * Sets the receberEmitir value for this TipoDocumento.
     * 
     * @param receberEmitir
     */
    public void setReceberEmitir(java.lang.String receberEmitir) {
        this.receberEmitir = receberEmitir;
    }


    /**
     * Gets the obrigatorio value for this TipoDocumento.
     * 
     * @return obrigatorio
     */
    public java.lang.String getObrigatorio() {
        return obrigatorio;
    }


    /**
     * Sets the obrigatorio value for this TipoDocumento.
     * 
     * @param obrigatorio
     */
    public void setObrigatorio(java.lang.String obrigatorio) {
        this.obrigatorio = obrigatorio;
    }


    /**
     * Gets the periodoVigencia value for this TipoDocumento.
     * 
     * @return periodoVigencia
     */
    public pt.mj.igfej.schemas.data.generico.PeriodoVigencia getPeriodoVigencia() {
        return periodoVigencia;
    }


    /**
     * Sets the periodoVigencia value for this TipoDocumento.
     * 
     * @param periodoVigencia
     */
    public void setPeriodoVigencia(pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
        this.periodoVigencia = periodoVigencia;
    }


    /**
     * Gets the arquivoDigital value for this TipoDocumento.
     * 
     * @return arquivoDigital
     */
    public java.lang.String getArquivoDigital() {
        return arquivoDigital;
    }


    /**
     * Sets the arquivoDigital value for this TipoDocumento.
     * 
     * @param arquivoDigital
     */
    public void setArquivoDigital(java.lang.String arquivoDigital) {
        this.arquivoDigital = arquivoDigital;
    }


    /**
     * Gets the codigo value for this TipoDocumento.
     * 
     * @return codigo
     */
    public java.lang.String getCodigo() {
        return codigo;
    }


    /**
     * Sets the codigo value for this TipoDocumento.
     * 
     * @param codigo
     */
    public void setCodigo(java.lang.String codigo) {
        this.codigo = codigo;
    }


    /**
     * Gets the contextoEmissao value for this TipoDocumento.
     * 
     * @return contextoEmissao
     */
    public java.lang.String getContextoEmissao() {
        return contextoEmissao;
    }


    /**
     * Sets the contextoEmissao value for this TipoDocumento.
     * 
     * @param contextoEmissao
     */
    public void setContextoEmissao(java.lang.String contextoEmissao) {
        this.contextoEmissao = contextoEmissao;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TipoDocumento)) return false;
        TipoDocumento other = (TipoDocumento) obj;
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
            ((this.designacao==null && other.getDesignacao()==null) || 
             (this.designacao!=null &&
              this.designacao.equals(other.getDesignacao()))) &&
            ((this.ativo==null && other.getAtivo()==null) || 
             (this.ativo!=null &&
              this.ativo.equals(other.getAtivo()))) &&
            ((this.receberEmitir==null && other.getReceberEmitir()==null) || 
             (this.receberEmitir!=null &&
              this.receberEmitir.equals(other.getReceberEmitir()))) &&
            ((this.obrigatorio==null && other.getObrigatorio()==null) || 
             (this.obrigatorio!=null &&
              this.obrigatorio.equals(other.getObrigatorio()))) &&
            ((this.periodoVigencia==null && other.getPeriodoVigencia()==null) || 
             (this.periodoVigencia!=null &&
              this.periodoVigencia.equals(other.getPeriodoVigencia()))) &&
            ((this.arquivoDigital==null && other.getArquivoDigital()==null) || 
             (this.arquivoDigital!=null &&
              this.arquivoDigital.equals(other.getArquivoDigital()))) &&
            ((this.codigo==null && other.getCodigo()==null) || 
             (this.codigo!=null &&
              this.codigo.equals(other.getCodigo()))) &&
            ((this.contextoEmissao==null && other.getContextoEmissao()==null) || 
             (this.contextoEmissao!=null &&
              this.contextoEmissao.equals(other.getContextoEmissao())));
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
        if (getDesignacao() != null) {
            _hashCode += getDesignacao().hashCode();
        }
        if (getAtivo() != null) {
            _hashCode += getAtivo().hashCode();
        }
        if (getReceberEmitir() != null) {
            _hashCode += getReceberEmitir().hashCode();
        }
        if (getObrigatorio() != null) {
            _hashCode += getObrigatorio().hashCode();
        }
        if (getPeriodoVigencia() != null) {
            _hashCode += getPeriodoVigencia().hashCode();
        }
        if (getArquivoDigital() != null) {
            _hashCode += getArquivoDigital().hashCode();
        }
        if (getCodigo() != null) {
            _hashCode += getCodigo().hashCode();
        }
        if (getContextoEmissao() != null) {
            _hashCode += getContextoEmissao().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TipoDocumento.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "TipoDocumento"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("designacao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "designacao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ativo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "ativo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("receberEmitir");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "receberEmitir"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("obrigatorio");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "obrigatorio"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
        elemField.setFieldName("arquivoDigital");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "arquivoDigital"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("codigo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "codigo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contextoEmissao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "contextoEmissao"));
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
