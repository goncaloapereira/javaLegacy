/**
 * Morada.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.morada;

public class Morada  implements java.io.Serializable {
    private java.lang.Long id;

    private pt.mj.igfej.schemas.data.morada.Pais pais;

    private java.lang.String tipo;

    private pt.mj.igfej.schemas.data.generico.CodDesc tipoArteria;

    private java.lang.String designacaoArteria;

    private pt.mj.igfej.schemas.data.generico.CodDesc tipoEdificio;

    private java.lang.String numeroPorta;

    private java.lang.String andar;

    private java.lang.String lado;

    private java.lang.String lugar;

    private java.lang.String localidade;

    private pt.mj.igfej.schemas.data.morada.CodigoPostal codigoPostal;

    private java.lang.String regiaoEstrangeira;

    private java.lang.String moradaEstrangeira;

    private java.lang.String moradaCompleta;

    public Morada() {
    }

    public Morada(
           java.lang.Long id,
           pt.mj.igfej.schemas.data.morada.Pais pais,
           java.lang.String tipo,
           pt.mj.igfej.schemas.data.generico.CodDesc tipoArteria,
           java.lang.String designacaoArteria,
           pt.mj.igfej.schemas.data.generico.CodDesc tipoEdificio,
           java.lang.String numeroPorta,
           java.lang.String andar,
           java.lang.String lado,
           java.lang.String lugar,
           java.lang.String localidade,
           pt.mj.igfej.schemas.data.morada.CodigoPostal codigoPostal,
           java.lang.String regiaoEstrangeira,
           java.lang.String moradaEstrangeira,
           java.lang.String moradaCompleta) {
           this.id = id;
           this.pais = pais;
           this.tipo = tipo;
           this.tipoArteria = tipoArteria;
           this.designacaoArteria = designacaoArteria;
           this.tipoEdificio = tipoEdificio;
           this.numeroPorta = numeroPorta;
           this.andar = andar;
           this.lado = lado;
           this.lugar = lugar;
           this.localidade = localidade;
           this.codigoPostal = codigoPostal;
           this.regiaoEstrangeira = regiaoEstrangeira;
           this.moradaEstrangeira = moradaEstrangeira;
           this.moradaCompleta = moradaCompleta;
    }


    /**
     * Gets the id value for this Morada.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this Morada.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the pais value for this Morada.
     * 
     * @return pais
     */
    public pt.mj.igfej.schemas.data.morada.Pais getPais() {
        return pais;
    }


    /**
     * Sets the pais value for this Morada.
     * 
     * @param pais
     */
    public void setPais(pt.mj.igfej.schemas.data.morada.Pais pais) {
        this.pais = pais;
    }


    /**
     * Gets the tipo value for this Morada.
     * 
     * @return tipo
     */
    public java.lang.String getTipo() {
        return tipo;
    }


    /**
     * Sets the tipo value for this Morada.
     * 
     * @param tipo
     */
    public void setTipo(java.lang.String tipo) {
        this.tipo = tipo;
    }


    /**
     * Gets the tipoArteria value for this Morada.
     * 
     * @return tipoArteria
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getTipoArteria() {
        return tipoArteria;
    }


    /**
     * Sets the tipoArteria value for this Morada.
     * 
     * @param tipoArteria
     */
    public void setTipoArteria(pt.mj.igfej.schemas.data.generico.CodDesc tipoArteria) {
        this.tipoArteria = tipoArteria;
    }


    /**
     * Gets the designacaoArteria value for this Morada.
     * 
     * @return designacaoArteria
     */
    public java.lang.String getDesignacaoArteria() {
        return designacaoArteria;
    }


    /**
     * Sets the designacaoArteria value for this Morada.
     * 
     * @param designacaoArteria
     */
    public void setDesignacaoArteria(java.lang.String designacaoArteria) {
        this.designacaoArteria = designacaoArteria;
    }


    /**
     * Gets the tipoEdificio value for this Morada.
     * 
     * @return tipoEdificio
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getTipoEdificio() {
        return tipoEdificio;
    }


    /**
     * Sets the tipoEdificio value for this Morada.
     * 
     * @param tipoEdificio
     */
    public void setTipoEdificio(pt.mj.igfej.schemas.data.generico.CodDesc tipoEdificio) {
        this.tipoEdificio = tipoEdificio;
    }


    /**
     * Gets the numeroPorta value for this Morada.
     * 
     * @return numeroPorta
     */
    public java.lang.String getNumeroPorta() {
        return numeroPorta;
    }


    /**
     * Sets the numeroPorta value for this Morada.
     * 
     * @param numeroPorta
     */
    public void setNumeroPorta(java.lang.String numeroPorta) {
        this.numeroPorta = numeroPorta;
    }


    /**
     * Gets the andar value for this Morada.
     * 
     * @return andar
     */
    public java.lang.String getAndar() {
        return andar;
    }


    /**
     * Sets the andar value for this Morada.
     * 
     * @param andar
     */
    public void setAndar(java.lang.String andar) {
        this.andar = andar;
    }


    /**
     * Gets the lado value for this Morada.
     * 
     * @return lado
     */
    public java.lang.String getLado() {
        return lado;
    }


    /**
     * Sets the lado value for this Morada.
     * 
     * @param lado
     */
    public void setLado(java.lang.String lado) {
        this.lado = lado;
    }


    /**
     * Gets the lugar value for this Morada.
     * 
     * @return lugar
     */
    public java.lang.String getLugar() {
        return lugar;
    }


    /**
     * Sets the lugar value for this Morada.
     * 
     * @param lugar
     */
    public void setLugar(java.lang.String lugar) {
        this.lugar = lugar;
    }


    /**
     * Gets the localidade value for this Morada.
     * 
     * @return localidade
     */
    public java.lang.String getLocalidade() {
        return localidade;
    }


    /**
     * Sets the localidade value for this Morada.
     * 
     * @param localidade
     */
    public void setLocalidade(java.lang.String localidade) {
        this.localidade = localidade;
    }


    /**
     * Gets the codigoPostal value for this Morada.
     * 
     * @return codigoPostal
     */
    public pt.mj.igfej.schemas.data.morada.CodigoPostal getCodigoPostal() {
        return codigoPostal;
    }


    /**
     * Sets the codigoPostal value for this Morada.
     * 
     * @param codigoPostal
     */
    public void setCodigoPostal(pt.mj.igfej.schemas.data.morada.CodigoPostal codigoPostal) {
        this.codigoPostal = codigoPostal;
    }


    /**
     * Gets the regiaoEstrangeira value for this Morada.
     * 
     * @return regiaoEstrangeira
     */
    public java.lang.String getRegiaoEstrangeira() {
        return regiaoEstrangeira;
    }


    /**
     * Sets the regiaoEstrangeira value for this Morada.
     * 
     * @param regiaoEstrangeira
     */
    public void setRegiaoEstrangeira(java.lang.String regiaoEstrangeira) {
        this.regiaoEstrangeira = regiaoEstrangeira;
    }


    /**
     * Gets the moradaEstrangeira value for this Morada.
     * 
     * @return moradaEstrangeira
     */
    public java.lang.String getMoradaEstrangeira() {
        return moradaEstrangeira;
    }


    /**
     * Sets the moradaEstrangeira value for this Morada.
     * 
     * @param moradaEstrangeira
     */
    public void setMoradaEstrangeira(java.lang.String moradaEstrangeira) {
        this.moradaEstrangeira = moradaEstrangeira;
    }


    /**
     * Gets the moradaCompleta value for this Morada.
     * 
     * @return moradaCompleta
     */
    public java.lang.String getMoradaCompleta() {
        return moradaCompleta;
    }


    /**
     * Sets the moradaCompleta value for this Morada.
     * 
     * @param moradaCompleta
     */
    public void setMoradaCompleta(java.lang.String moradaCompleta) {
        this.moradaCompleta = moradaCompleta;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Morada)) return false;
        Morada other = (Morada) obj;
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
            ((this.pais==null && other.getPais()==null) || 
             (this.pais!=null &&
              this.pais.equals(other.getPais()))) &&
            ((this.tipo==null && other.getTipo()==null) || 
             (this.tipo!=null &&
              this.tipo.equals(other.getTipo()))) &&
            ((this.tipoArteria==null && other.getTipoArteria()==null) || 
             (this.tipoArteria!=null &&
              this.tipoArteria.equals(other.getTipoArteria()))) &&
            ((this.designacaoArteria==null && other.getDesignacaoArteria()==null) || 
             (this.designacaoArteria!=null &&
              this.designacaoArteria.equals(other.getDesignacaoArteria()))) &&
            ((this.tipoEdificio==null && other.getTipoEdificio()==null) || 
             (this.tipoEdificio!=null &&
              this.tipoEdificio.equals(other.getTipoEdificio()))) &&
            ((this.numeroPorta==null && other.getNumeroPorta()==null) || 
             (this.numeroPorta!=null &&
              this.numeroPorta.equals(other.getNumeroPorta()))) &&
            ((this.andar==null && other.getAndar()==null) || 
             (this.andar!=null &&
              this.andar.equals(other.getAndar()))) &&
            ((this.lado==null && other.getLado()==null) || 
             (this.lado!=null &&
              this.lado.equals(other.getLado()))) &&
            ((this.lugar==null && other.getLugar()==null) || 
             (this.lugar!=null &&
              this.lugar.equals(other.getLugar()))) &&
            ((this.localidade==null && other.getLocalidade()==null) || 
             (this.localidade!=null &&
              this.localidade.equals(other.getLocalidade()))) &&
            ((this.codigoPostal==null && other.getCodigoPostal()==null) || 
             (this.codigoPostal!=null &&
              this.codigoPostal.equals(other.getCodigoPostal()))) &&
            ((this.regiaoEstrangeira==null && other.getRegiaoEstrangeira()==null) || 
             (this.regiaoEstrangeira!=null &&
              this.regiaoEstrangeira.equals(other.getRegiaoEstrangeira()))) &&
            ((this.moradaEstrangeira==null && other.getMoradaEstrangeira()==null) || 
             (this.moradaEstrangeira!=null &&
              this.moradaEstrangeira.equals(other.getMoradaEstrangeira()))) &&
            ((this.moradaCompleta==null && other.getMoradaCompleta()==null) || 
             (this.moradaCompleta!=null &&
              this.moradaCompleta.equals(other.getMoradaCompleta())));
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
        if (getPais() != null) {
            _hashCode += getPais().hashCode();
        }
        if (getTipo() != null) {
            _hashCode += getTipo().hashCode();
        }
        if (getTipoArteria() != null) {
            _hashCode += getTipoArteria().hashCode();
        }
        if (getDesignacaoArteria() != null) {
            _hashCode += getDesignacaoArteria().hashCode();
        }
        if (getTipoEdificio() != null) {
            _hashCode += getTipoEdificio().hashCode();
        }
        if (getNumeroPorta() != null) {
            _hashCode += getNumeroPorta().hashCode();
        }
        if (getAndar() != null) {
            _hashCode += getAndar().hashCode();
        }
        if (getLado() != null) {
            _hashCode += getLado().hashCode();
        }
        if (getLugar() != null) {
            _hashCode += getLugar().hashCode();
        }
        if (getLocalidade() != null) {
            _hashCode += getLocalidade().hashCode();
        }
        if (getCodigoPostal() != null) {
            _hashCode += getCodigoPostal().hashCode();
        }
        if (getRegiaoEstrangeira() != null) {
            _hashCode += getRegiaoEstrangeira().hashCode();
        }
        if (getMoradaEstrangeira() != null) {
            _hashCode += getMoradaEstrangeira().hashCode();
        }
        if (getMoradaCompleta() != null) {
            _hashCode += getMoradaCompleta().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Morada.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "Morada"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pais");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "pais"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "Pais"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "tipo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoArteria");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "tipoArteria"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("designacaoArteria");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "designacaoArteria"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoEdificio");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "tipoEdificio"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("numeroPorta");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "numeroPorta"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("andar");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "andar"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lado");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "lado"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lugar");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "lugar"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("localidade");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "localidade"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("codigoPostal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "codigoPostal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "CodigoPostal"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("regiaoEstrangeira");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "regiaoEstrangeira"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("moradaEstrangeira");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "moradaEstrangeira"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("moradaCompleta");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/morada", "moradaCompleta"));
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
