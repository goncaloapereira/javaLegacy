/**
 * Artigo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class Artigo  implements java.io.Serializable {
    private java.lang.Long id;

    private java.lang.String artigo;

    private pt.mj.igfej.schemas.data.generico.CodDesc categoria;

    private java.lang.String designacao;

    private java.math.BigDecimal valorFixo;

    private java.math.BigDecimal valorPercentual;

    private java.lang.String valorEditavel;

    private java.math.BigDecimal limiteInferior;

    private java.math.BigDecimal limiteSuperior;

    private pt.mj.igfej.schemas.data.catalogo.ListaDistribuicaoReceita listaDistribuicaoReceita;

    private pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia;

    private java.lang.String diplomaLegal;

    private java.lang.Long prioridadeReceita;

    private pt.mj.igfej.schemas.data.catalogo.Ato ato;

    private pt.mj.igfej.schemas.data.catalogo.ListaArtigo listaArtigo;

    private java.lang.String dependente;

    public Artigo() {
    }

    public Artigo(
           java.lang.Long id,
           java.lang.String artigo,
           pt.mj.igfej.schemas.data.generico.CodDesc categoria,
           java.lang.String designacao,
           java.math.BigDecimal valorFixo,
           java.math.BigDecimal valorPercentual,
           java.lang.String valorEditavel,
           java.math.BigDecimal limiteInferior,
           java.math.BigDecimal limiteSuperior,
           pt.mj.igfej.schemas.data.catalogo.ListaDistribuicaoReceita listaDistribuicaoReceita,
           pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia,
           java.lang.String diplomaLegal,
           java.lang.Long prioridadeReceita,
           pt.mj.igfej.schemas.data.catalogo.Ato ato,
           pt.mj.igfej.schemas.data.catalogo.ListaArtigo listaArtigo,
           java.lang.String dependente) {
           this.id = id;
           this.artigo = artigo;
           this.categoria = categoria;
           this.designacao = designacao;
           this.valorFixo = valorFixo;
           this.valorPercentual = valorPercentual;
           this.valorEditavel = valorEditavel;
           this.limiteInferior = limiteInferior;
           this.limiteSuperior = limiteSuperior;
           this.listaDistribuicaoReceita = listaDistribuicaoReceita;
           this.periodoVigencia = periodoVigencia;
           this.diplomaLegal = diplomaLegal;
           this.prioridadeReceita = prioridadeReceita;
           this.ato = ato;
           this.listaArtigo = listaArtigo;
           this.dependente = dependente;
    }


    /**
     * Gets the id value for this Artigo.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this Artigo.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the artigo value for this Artigo.
     * 
     * @return artigo
     */
    public java.lang.String getArtigo() {
        return artigo;
    }


    /**
     * Sets the artigo value for this Artigo.
     * 
     * @param artigo
     */
    public void setArtigo(java.lang.String artigo) {
        this.artigo = artigo;
    }


    /**
     * Gets the categoria value for this Artigo.
     * 
     * @return categoria
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getCategoria() {
        return categoria;
    }


    /**
     * Sets the categoria value for this Artigo.
     * 
     * @param categoria
     */
    public void setCategoria(pt.mj.igfej.schemas.data.generico.CodDesc categoria) {
        this.categoria = categoria;
    }


    /**
     * Gets the designacao value for this Artigo.
     * 
     * @return designacao
     */
    public java.lang.String getDesignacao() {
        return designacao;
    }


    /**
     * Sets the designacao value for this Artigo.
     * 
     * @param designacao
     */
    public void setDesignacao(java.lang.String designacao) {
        this.designacao = designacao;
    }


    /**
     * Gets the valorFixo value for this Artigo.
     * 
     * @return valorFixo
     */
    public java.math.BigDecimal getValorFixo() {
        return valorFixo;
    }


    /**
     * Sets the valorFixo value for this Artigo.
     * 
     * @param valorFixo
     */
    public void setValorFixo(java.math.BigDecimal valorFixo) {
        this.valorFixo = valorFixo;
    }


    /**
     * Gets the valorPercentual value for this Artigo.
     * 
     * @return valorPercentual
     */
    public java.math.BigDecimal getValorPercentual() {
        return valorPercentual;
    }


    /**
     * Sets the valorPercentual value for this Artigo.
     * 
     * @param valorPercentual
     */
    public void setValorPercentual(java.math.BigDecimal valorPercentual) {
        this.valorPercentual = valorPercentual;
    }


    /**
     * Gets the valorEditavel value for this Artigo.
     * 
     * @return valorEditavel
     */
    public java.lang.String getValorEditavel() {
        return valorEditavel;
    }


    /**
     * Sets the valorEditavel value for this Artigo.
     * 
     * @param valorEditavel
     */
    public void setValorEditavel(java.lang.String valorEditavel) {
        this.valorEditavel = valorEditavel;
    }


    /**
     * Gets the limiteInferior value for this Artigo.
     * 
     * @return limiteInferior
     */
    public java.math.BigDecimal getLimiteInferior() {
        return limiteInferior;
    }


    /**
     * Sets the limiteInferior value for this Artigo.
     * 
     * @param limiteInferior
     */
    public void setLimiteInferior(java.math.BigDecimal limiteInferior) {
        this.limiteInferior = limiteInferior;
    }


    /**
     * Gets the limiteSuperior value for this Artigo.
     * 
     * @return limiteSuperior
     */
    public java.math.BigDecimal getLimiteSuperior() {
        return limiteSuperior;
    }


    /**
     * Sets the limiteSuperior value for this Artigo.
     * 
     * @param limiteSuperior
     */
    public void setLimiteSuperior(java.math.BigDecimal limiteSuperior) {
        this.limiteSuperior = limiteSuperior;
    }


    /**
     * Gets the listaDistribuicaoReceita value for this Artigo.
     * 
     * @return listaDistribuicaoReceita
     */
    public pt.mj.igfej.schemas.data.catalogo.ListaDistribuicaoReceita getListaDistribuicaoReceita() {
        return listaDistribuicaoReceita;
    }


    /**
     * Sets the listaDistribuicaoReceita value for this Artigo.
     * 
     * @param listaDistribuicaoReceita
     */
    public void setListaDistribuicaoReceita(pt.mj.igfej.schemas.data.catalogo.ListaDistribuicaoReceita listaDistribuicaoReceita) {
        this.listaDistribuicaoReceita = listaDistribuicaoReceita;
    }


    /**
     * Gets the periodoVigencia value for this Artigo.
     * 
     * @return periodoVigencia
     */
    public pt.mj.igfej.schemas.data.generico.PeriodoVigencia getPeriodoVigencia() {
        return periodoVigencia;
    }


    /**
     * Sets the periodoVigencia value for this Artigo.
     * 
     * @param periodoVigencia
     */
    public void setPeriodoVigencia(pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
        this.periodoVigencia = periodoVigencia;
    }


    /**
     * Gets the diplomaLegal value for this Artigo.
     * 
     * @return diplomaLegal
     */
    public java.lang.String getDiplomaLegal() {
        return diplomaLegal;
    }


    /**
     * Sets the diplomaLegal value for this Artigo.
     * 
     * @param diplomaLegal
     */
    public void setDiplomaLegal(java.lang.String diplomaLegal) {
        this.diplomaLegal = diplomaLegal;
    }


    /**
     * Gets the prioridadeReceita value for this Artigo.
     * 
     * @return prioridadeReceita
     */
    public java.lang.Long getPrioridadeReceita() {
        return prioridadeReceita;
    }


    /**
     * Sets the prioridadeReceita value for this Artigo.
     * 
     * @param prioridadeReceita
     */
    public void setPrioridadeReceita(java.lang.Long prioridadeReceita) {
        this.prioridadeReceita = prioridadeReceita;
    }


    /**
     * Gets the ato value for this Artigo.
     * 
     * @return ato
     */
    public pt.mj.igfej.schemas.data.catalogo.Ato getAto() {
        return ato;
    }


    /**
     * Sets the ato value for this Artigo.
     * 
     * @param ato
     */
    public void setAto(pt.mj.igfej.schemas.data.catalogo.Ato ato) {
        this.ato = ato;
    }


    /**
     * Gets the listaArtigo value for this Artigo.
     * 
     * @return listaArtigo
     */
    public pt.mj.igfej.schemas.data.catalogo.ListaArtigo getListaArtigo() {
        return listaArtigo;
    }


    /**
     * Sets the listaArtigo value for this Artigo.
     * 
     * @param listaArtigo
     */
    public void setListaArtigo(pt.mj.igfej.schemas.data.catalogo.ListaArtigo listaArtigo) {
        this.listaArtigo = listaArtigo;
    }


    /**
     * Gets the dependente value for this Artigo.
     * 
     * @return dependente
     */
    public java.lang.String getDependente() {
        return dependente;
    }


    /**
     * Sets the dependente value for this Artigo.
     * 
     * @param dependente
     */
    public void setDependente(java.lang.String dependente) {
        this.dependente = dependente;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Artigo)) return false;
        Artigo other = (Artigo) obj;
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
            ((this.artigo==null && other.getArtigo()==null) || 
             (this.artigo!=null &&
              this.artigo.equals(other.getArtigo()))) &&
            ((this.categoria==null && other.getCategoria()==null) || 
             (this.categoria!=null &&
              this.categoria.equals(other.getCategoria()))) &&
            ((this.designacao==null && other.getDesignacao()==null) || 
             (this.designacao!=null &&
              this.designacao.equals(other.getDesignacao()))) &&
            ((this.valorFixo==null && other.getValorFixo()==null) || 
             (this.valorFixo!=null &&
              this.valorFixo.equals(other.getValorFixo()))) &&
            ((this.valorPercentual==null && other.getValorPercentual()==null) || 
             (this.valorPercentual!=null &&
              this.valorPercentual.equals(other.getValorPercentual()))) &&
            ((this.valorEditavel==null && other.getValorEditavel()==null) || 
             (this.valorEditavel!=null &&
              this.valorEditavel.equals(other.getValorEditavel()))) &&
            ((this.limiteInferior==null && other.getLimiteInferior()==null) || 
             (this.limiteInferior!=null &&
              this.limiteInferior.equals(other.getLimiteInferior()))) &&
            ((this.limiteSuperior==null && other.getLimiteSuperior()==null) || 
             (this.limiteSuperior!=null &&
              this.limiteSuperior.equals(other.getLimiteSuperior()))) &&
            ((this.listaDistribuicaoReceita==null && other.getListaDistribuicaoReceita()==null) || 
             (this.listaDistribuicaoReceita!=null &&
              this.listaDistribuicaoReceita.equals(other.getListaDistribuicaoReceita()))) &&
            ((this.periodoVigencia==null && other.getPeriodoVigencia()==null) || 
             (this.periodoVigencia!=null &&
              this.periodoVigencia.equals(other.getPeriodoVigencia()))) &&
            ((this.diplomaLegal==null && other.getDiplomaLegal()==null) || 
             (this.diplomaLegal!=null &&
              this.diplomaLegal.equals(other.getDiplomaLegal()))) &&
            ((this.prioridadeReceita==null && other.getPrioridadeReceita()==null) || 
             (this.prioridadeReceita!=null &&
              this.prioridadeReceita.equals(other.getPrioridadeReceita()))) &&
            ((this.ato==null && other.getAto()==null) || 
             (this.ato!=null &&
              this.ato.equals(other.getAto()))) &&
            ((this.listaArtigo==null && other.getListaArtigo()==null) || 
             (this.listaArtigo!=null &&
              this.listaArtigo.equals(other.getListaArtigo()))) &&
            ((this.dependente==null && other.getDependente()==null) || 
             (this.dependente!=null &&
              this.dependente.equals(other.getDependente())));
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
        if (getArtigo() != null) {
            _hashCode += getArtigo().hashCode();
        }
        if (getCategoria() != null) {
            _hashCode += getCategoria().hashCode();
        }
        if (getDesignacao() != null) {
            _hashCode += getDesignacao().hashCode();
        }
        if (getValorFixo() != null) {
            _hashCode += getValorFixo().hashCode();
        }
        if (getValorPercentual() != null) {
            _hashCode += getValorPercentual().hashCode();
        }
        if (getValorEditavel() != null) {
            _hashCode += getValorEditavel().hashCode();
        }
        if (getLimiteInferior() != null) {
            _hashCode += getLimiteInferior().hashCode();
        }
        if (getLimiteSuperior() != null) {
            _hashCode += getLimiteSuperior().hashCode();
        }
        if (getListaDistribuicaoReceita() != null) {
            _hashCode += getListaDistribuicaoReceita().hashCode();
        }
        if (getPeriodoVigencia() != null) {
            _hashCode += getPeriodoVigencia().hashCode();
        }
        if (getDiplomaLegal() != null) {
            _hashCode += getDiplomaLegal().hashCode();
        }
        if (getPrioridadeReceita() != null) {
            _hashCode += getPrioridadeReceita().hashCode();
        }
        if (getAto() != null) {
            _hashCode += getAto().hashCode();
        }
        if (getListaArtigo() != null) {
            _hashCode += getListaArtigo().hashCode();
        }
        if (getDependente() != null) {
            _hashCode += getDependente().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Artigo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "Artigo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("artigo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "artigo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("categoria");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "categoria"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("designacao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "designacao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
        elemField.setFieldName("valorPercentual");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "valorPercentual"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "decimal"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("valorEditavel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "valorEditavel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("limiteInferior");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "limiteInferior"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "decimal"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("limiteSuperior");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "limiteSuperior"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "decimal"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("listaDistribuicaoReceita");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "listaDistribuicaoReceita"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ListaDistribuicaoReceita"));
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
        elemField.setFieldName("diplomaLegal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "diplomaLegal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prioridadeReceita");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "prioridadeReceita"));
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
        elemField.setFieldName("listaArtigo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "listaArtigo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ListaArtigo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dependente");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "dependente"));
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
