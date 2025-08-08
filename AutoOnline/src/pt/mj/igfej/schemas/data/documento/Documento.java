/**
 * Documento.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.documento;

public class Documento  implements java.io.Serializable {
    private java.lang.Long id;

    private pt.mj.igfej.schemas.data.documento.TipoDocumento tipoDocumento;

    private java.lang.String idFilenet;

    private java.lang.String nome;

    private pt.mj.igfej.schemas.data.generico.CodDesc ambito;

    private pt.mj.igfej.schemas.data.generico.CodDesc associadoA;

    private java.lang.String numeroApPedido;

    private java.util.Calendar dataApPedido;

    private java.lang.String descricao;

    private java.util.Calendar dataEntrega;

    private java.lang.String uploadRealizado;

    public Documento() {
    }

    public Documento(
           java.lang.Long id,
           pt.mj.igfej.schemas.data.documento.TipoDocumento tipoDocumento,
           java.lang.String idFilenet,
           java.lang.String nome,
           pt.mj.igfej.schemas.data.generico.CodDesc ambito,
           pt.mj.igfej.schemas.data.generico.CodDesc associadoA,
           java.lang.String numeroApPedido,
           java.util.Calendar dataApPedido,
           java.lang.String descricao,
           java.util.Calendar dataEntrega,
           java.lang.String uploadRealizado) {
           this.id = id;
           this.tipoDocumento = tipoDocumento;
           this.idFilenet = idFilenet;
           this.nome = nome;
           this.ambito = ambito;
           this.associadoA = associadoA;
           this.numeroApPedido = numeroApPedido;
           this.dataApPedido = dataApPedido;
           this.descricao = descricao;
           this.dataEntrega = dataEntrega;
           this.uploadRealizado = uploadRealizado;
    }


    /**
     * Gets the id value for this Documento.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this Documento.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the tipoDocumento value for this Documento.
     * 
     * @return tipoDocumento
     */
    public pt.mj.igfej.schemas.data.documento.TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }


    /**
     * Sets the tipoDocumento value for this Documento.
     * 
     * @param tipoDocumento
     */
    public void setTipoDocumento(pt.mj.igfej.schemas.data.documento.TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }


    /**
     * Gets the idFilenet value for this Documento.
     * 
     * @return idFilenet
     */
    public java.lang.String getIdFilenet() {
        return idFilenet;
    }


    /**
     * Sets the idFilenet value for this Documento.
     * 
     * @param idFilenet
     */
    public void setIdFilenet(java.lang.String idFilenet) {
        this.idFilenet = idFilenet;
    }


    /**
     * Gets the nome value for this Documento.
     * 
     * @return nome
     */
    public java.lang.String getNome() {
        return nome;
    }


    /**
     * Sets the nome value for this Documento.
     * 
     * @param nome
     */
    public void setNome(java.lang.String nome) {
        this.nome = nome;
    }


    /**
     * Gets the ambito value for this Documento.
     * 
     * @return ambito
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getAmbito() {
        return ambito;
    }


    /**
     * Sets the ambito value for this Documento.
     * 
     * @param ambito
     */
    public void setAmbito(pt.mj.igfej.schemas.data.generico.CodDesc ambito) {
        this.ambito = ambito;
    }


    /**
     * Gets the associadoA value for this Documento.
     * 
     * @return associadoA
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getAssociadoA() {
        return associadoA;
    }


    /**
     * Sets the associadoA value for this Documento.
     * 
     * @param associadoA
     */
    public void setAssociadoA(pt.mj.igfej.schemas.data.generico.CodDesc associadoA) {
        this.associadoA = associadoA;
    }


    /**
     * Gets the numeroApPedido value for this Documento.
     * 
     * @return numeroApPedido
     */
    public java.lang.String getNumeroApPedido() {
        return numeroApPedido;
    }


    /**
     * Sets the numeroApPedido value for this Documento.
     * 
     * @param numeroApPedido
     */
    public void setNumeroApPedido(java.lang.String numeroApPedido) {
        this.numeroApPedido = numeroApPedido;
    }


    /**
     * Gets the dataApPedido value for this Documento.
     * 
     * @return dataApPedido
     */
    public java.util.Calendar getDataApPedido() {
        return dataApPedido;
    }


    /**
     * Sets the dataApPedido value for this Documento.
     * 
     * @param dataApPedido
     */
    public void setDataApPedido(java.util.Calendar dataApPedido) {
        this.dataApPedido = dataApPedido;
    }


    /**
     * Gets the descricao value for this Documento.
     * 
     * @return descricao
     */
    public java.lang.String getDescricao() {
        return descricao;
    }


    /**
     * Sets the descricao value for this Documento.
     * 
     * @param descricao
     */
    public void setDescricao(java.lang.String descricao) {
        this.descricao = descricao;
    }


    /**
     * Gets the dataEntrega value for this Documento.
     * 
     * @return dataEntrega
     */
    public java.util.Calendar getDataEntrega() {
        return dataEntrega;
    }


    /**
     * Sets the dataEntrega value for this Documento.
     * 
     * @param dataEntrega
     */
    public void setDataEntrega(java.util.Calendar dataEntrega) {
        this.dataEntrega = dataEntrega;
    }


    /**
     * Gets the uploadRealizado value for this Documento.
     * 
     * @return uploadRealizado
     */
    public java.lang.String getUploadRealizado() {
        return uploadRealizado;
    }


    /**
     * Sets the uploadRealizado value for this Documento.
     * 
     * @param uploadRealizado
     */
    public void setUploadRealizado(java.lang.String uploadRealizado) {
        this.uploadRealizado = uploadRealizado;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Documento)) return false;
        Documento other = (Documento) obj;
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
            ((this.tipoDocumento==null && other.getTipoDocumento()==null) || 
             (this.tipoDocumento!=null &&
              this.tipoDocumento.equals(other.getTipoDocumento()))) &&
            ((this.idFilenet==null && other.getIdFilenet()==null) || 
             (this.idFilenet!=null &&
              this.idFilenet.equals(other.getIdFilenet()))) &&
            ((this.nome==null && other.getNome()==null) || 
             (this.nome!=null &&
              this.nome.equals(other.getNome()))) &&
            ((this.ambito==null && other.getAmbito()==null) || 
             (this.ambito!=null &&
              this.ambito.equals(other.getAmbito()))) &&
            ((this.associadoA==null && other.getAssociadoA()==null) || 
             (this.associadoA!=null &&
              this.associadoA.equals(other.getAssociadoA()))) &&
            ((this.numeroApPedido==null && other.getNumeroApPedido()==null) || 
             (this.numeroApPedido!=null &&
              this.numeroApPedido.equals(other.getNumeroApPedido()))) &&
            ((this.dataApPedido==null && other.getDataApPedido()==null) || 
             (this.dataApPedido!=null &&
              this.dataApPedido.equals(other.getDataApPedido()))) &&
            ((this.descricao==null && other.getDescricao()==null) || 
             (this.descricao!=null &&
              this.descricao.equals(other.getDescricao()))) &&
            ((this.dataEntrega==null && other.getDataEntrega()==null) || 
             (this.dataEntrega!=null &&
              this.dataEntrega.equals(other.getDataEntrega()))) &&
            ((this.uploadRealizado==null && other.getUploadRealizado()==null) || 
             (this.uploadRealizado!=null &&
              this.uploadRealizado.equals(other.getUploadRealizado())));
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
        if (getTipoDocumento() != null) {
            _hashCode += getTipoDocumento().hashCode();
        }
        if (getIdFilenet() != null) {
            _hashCode += getIdFilenet().hashCode();
        }
        if (getNome() != null) {
            _hashCode += getNome().hashCode();
        }
        if (getAmbito() != null) {
            _hashCode += getAmbito().hashCode();
        }
        if (getAssociadoA() != null) {
            _hashCode += getAssociadoA().hashCode();
        }
        if (getNumeroApPedido() != null) {
            _hashCode += getNumeroApPedido().hashCode();
        }
        if (getDataApPedido() != null) {
            _hashCode += getDataApPedido().hashCode();
        }
        if (getDescricao() != null) {
            _hashCode += getDescricao().hashCode();
        }
        if (getDataEntrega() != null) {
            _hashCode += getDataEntrega().hashCode();
        }
        if (getUploadRealizado() != null) {
            _hashCode += getUploadRealizado().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Documento.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "Documento"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoDocumento");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "tipoDocumento"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "TipoDocumento"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("idFilenet");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "idFilenet"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nome");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "nome"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ambito");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "ambito"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("associadoA");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "associadoA"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("numeroApPedido");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "numeroApPedido"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dataApPedido");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "dataApPedido"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("descricao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "descricao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dataEntrega");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "dataEntrega"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("uploadRealizado");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "uploadRealizado"));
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
