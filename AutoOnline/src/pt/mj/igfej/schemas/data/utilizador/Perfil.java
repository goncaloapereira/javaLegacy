/**
 * Perfil.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.utilizador;

public class Perfil  implements java.io.Serializable {
    private java.lang.Long id;

    private java.lang.String nome;

    private java.lang.String ativo;

    private pt.mj.igfej.schemas.data.generico.CodDesc tipoAtribuicao;

    private pt.mj.igfej.schemas.data.utilizador.ListaOperacao listaOperacao;

    private pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia;

    public Perfil() {
    }

    public Perfil(
           java.lang.Long id,
           java.lang.String nome,
           java.lang.String ativo,
           pt.mj.igfej.schemas.data.generico.CodDesc tipoAtribuicao,
           pt.mj.igfej.schemas.data.utilizador.ListaOperacao listaOperacao,
           pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
           this.id = id;
           this.nome = nome;
           this.ativo = ativo;
           this.tipoAtribuicao = tipoAtribuicao;
           this.listaOperacao = listaOperacao;
           this.periodoVigencia = periodoVigencia;
    }


    /**
     * Gets the id value for this Perfil.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this Perfil.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the nome value for this Perfil.
     * 
     * @return nome
     */
    public java.lang.String getNome() {
        return nome;
    }


    /**
     * Sets the nome value for this Perfil.
     * 
     * @param nome
     */
    public void setNome(java.lang.String nome) {
        this.nome = nome;
    }


    /**
     * Gets the ativo value for this Perfil.
     * 
     * @return ativo
     */
    public java.lang.String getAtivo() {
        return ativo;
    }


    /**
     * Sets the ativo value for this Perfil.
     * 
     * @param ativo
     */
    public void setAtivo(java.lang.String ativo) {
        this.ativo = ativo;
    }


    /**
     * Gets the tipoAtribuicao value for this Perfil.
     * 
     * @return tipoAtribuicao
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getTipoAtribuicao() {
        return tipoAtribuicao;
    }


    /**
     * Sets the tipoAtribuicao value for this Perfil.
     * 
     * @param tipoAtribuicao
     */
    public void setTipoAtribuicao(pt.mj.igfej.schemas.data.generico.CodDesc tipoAtribuicao) {
        this.tipoAtribuicao = tipoAtribuicao;
    }


    /**
     * Gets the listaOperacao value for this Perfil.
     * 
     * @return listaOperacao
     */
    public pt.mj.igfej.schemas.data.utilizador.ListaOperacao getListaOperacao() {
        return listaOperacao;
    }


    /**
     * Sets the listaOperacao value for this Perfil.
     * 
     * @param listaOperacao
     */
    public void setListaOperacao(pt.mj.igfej.schemas.data.utilizador.ListaOperacao listaOperacao) {
        this.listaOperacao = listaOperacao;
    }


    /**
     * Gets the periodoVigencia value for this Perfil.
     * 
     * @return periodoVigencia
     */
    public pt.mj.igfej.schemas.data.generico.PeriodoVigencia getPeriodoVigencia() {
        return periodoVigencia;
    }


    /**
     * Sets the periodoVigencia value for this Perfil.
     * 
     * @param periodoVigencia
     */
    public void setPeriodoVigencia(pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
        this.periodoVigencia = periodoVigencia;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Perfil)) return false;
        Perfil other = (Perfil) obj;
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
            ((this.ativo==null && other.getAtivo()==null) || 
             (this.ativo!=null &&
              this.ativo.equals(other.getAtivo()))) &&
            ((this.tipoAtribuicao==null && other.getTipoAtribuicao()==null) || 
             (this.tipoAtribuicao!=null &&
              this.tipoAtribuicao.equals(other.getTipoAtribuicao()))) &&
            ((this.listaOperacao==null && other.getListaOperacao()==null) || 
             (this.listaOperacao!=null &&
              this.listaOperacao.equals(other.getListaOperacao()))) &&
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
        if (getNome() != null) {
            _hashCode += getNome().hashCode();
        }
        if (getAtivo() != null) {
            _hashCode += getAtivo().hashCode();
        }
        if (getTipoAtribuicao() != null) {
            _hashCode += getTipoAtribuicao().hashCode();
        }
        if (getListaOperacao() != null) {
            _hashCode += getListaOperacao().hashCode();
        }
        if (getPeriodoVigencia() != null) {
            _hashCode += getPeriodoVigencia().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Perfil.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "Perfil"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nome");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "nome"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ativo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "ativo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoAtribuicao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "tipoAtribuicao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("listaOperacao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "listaOperacao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "ListaOperacao"));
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
