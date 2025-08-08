/**
 * ServicoEspaco.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.espaco;

public class ServicoEspaco  implements java.io.Serializable {
    private java.lang.Long id;

    private pt.mj.igfej.schemas.data.espaco.Servico servico;

    private pt.mj.igfej.schemas.data.espaco.Espaco espaco;

    private pt.mj.igfej.schemas.data.generico.CodDesc qualidade;

    private java.lang.String frequente;

    private pt.mj.igfej.schemas.data.utilizador.ListaGrupo listaGrupo;

    private pt.mj.igfej.schemas.data.utilizador.ListaPerfil listaPerfil;

    private pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia;

    public ServicoEspaco() {
    }

    public ServicoEspaco(
           java.lang.Long id,
           pt.mj.igfej.schemas.data.espaco.Servico servico,
           pt.mj.igfej.schemas.data.espaco.Espaco espaco,
           pt.mj.igfej.schemas.data.generico.CodDesc qualidade,
           java.lang.String frequente,
           pt.mj.igfej.schemas.data.utilizador.ListaGrupo listaGrupo,
           pt.mj.igfej.schemas.data.utilizador.ListaPerfil listaPerfil,
           pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
           this.id = id;
           this.servico = servico;
           this.espaco = espaco;
           this.qualidade = qualidade;
           this.frequente = frequente;
           this.listaGrupo = listaGrupo;
           this.listaPerfil = listaPerfil;
           this.periodoVigencia = periodoVigencia;
    }


    /**
     * Gets the id value for this ServicoEspaco.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this ServicoEspaco.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the servico value for this ServicoEspaco.
     * 
     * @return servico
     */
    public pt.mj.igfej.schemas.data.espaco.Servico getServico() {
        return servico;
    }


    /**
     * Sets the servico value for this ServicoEspaco.
     * 
     * @param servico
     */
    public void setServico(pt.mj.igfej.schemas.data.espaco.Servico servico) {
        this.servico = servico;
    }


    /**
     * Gets the espaco value for this ServicoEspaco.
     * 
     * @return espaco
     */
    public pt.mj.igfej.schemas.data.espaco.Espaco getEspaco() {
        return espaco;
    }


    /**
     * Sets the espaco value for this ServicoEspaco.
     * 
     * @param espaco
     */
    public void setEspaco(pt.mj.igfej.schemas.data.espaco.Espaco espaco) {
        this.espaco = espaco;
    }


    /**
     * Gets the qualidade value for this ServicoEspaco.
     * 
     * @return qualidade
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getQualidade() {
        return qualidade;
    }


    /**
     * Sets the qualidade value for this ServicoEspaco.
     * 
     * @param qualidade
     */
    public void setQualidade(pt.mj.igfej.schemas.data.generico.CodDesc qualidade) {
        this.qualidade = qualidade;
    }


    /**
     * Gets the frequente value for this ServicoEspaco.
     * 
     * @return frequente
     */
    public java.lang.String getFrequente() {
        return frequente;
    }


    /**
     * Sets the frequente value for this ServicoEspaco.
     * 
     * @param frequente
     */
    public void setFrequente(java.lang.String frequente) {
        this.frequente = frequente;
    }


    /**
     * Gets the listaGrupo value for this ServicoEspaco.
     * 
     * @return listaGrupo
     */
    public pt.mj.igfej.schemas.data.utilizador.ListaGrupo getListaGrupo() {
        return listaGrupo;
    }


    /**
     * Sets the listaGrupo value for this ServicoEspaco.
     * 
     * @param listaGrupo
     */
    public void setListaGrupo(pt.mj.igfej.schemas.data.utilizador.ListaGrupo listaGrupo) {
        this.listaGrupo = listaGrupo;
    }


    /**
     * Gets the listaPerfil value for this ServicoEspaco.
     * 
     * @return listaPerfil
     */
    public pt.mj.igfej.schemas.data.utilizador.ListaPerfil getListaPerfil() {
        return listaPerfil;
    }


    /**
     * Sets the listaPerfil value for this ServicoEspaco.
     * 
     * @param listaPerfil
     */
    public void setListaPerfil(pt.mj.igfej.schemas.data.utilizador.ListaPerfil listaPerfil) {
        this.listaPerfil = listaPerfil;
    }


    /**
     * Gets the periodoVigencia value for this ServicoEspaco.
     * 
     * @return periodoVigencia
     */
    public pt.mj.igfej.schemas.data.generico.PeriodoVigencia getPeriodoVigencia() {
        return periodoVigencia;
    }


    /**
     * Sets the periodoVigencia value for this ServicoEspaco.
     * 
     * @param periodoVigencia
     */
    public void setPeriodoVigencia(pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
        this.periodoVigencia = periodoVigencia;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ServicoEspaco)) return false;
        ServicoEspaco other = (ServicoEspaco) obj;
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
            ((this.servico==null && other.getServico()==null) || 
             (this.servico!=null &&
              this.servico.equals(other.getServico()))) &&
            ((this.espaco==null && other.getEspaco()==null) || 
             (this.espaco!=null &&
              this.espaco.equals(other.getEspaco()))) &&
            ((this.qualidade==null && other.getQualidade()==null) || 
             (this.qualidade!=null &&
              this.qualidade.equals(other.getQualidade()))) &&
            ((this.frequente==null && other.getFrequente()==null) || 
             (this.frequente!=null &&
              this.frequente.equals(other.getFrequente()))) &&
            ((this.listaGrupo==null && other.getListaGrupo()==null) || 
             (this.listaGrupo!=null &&
              this.listaGrupo.equals(other.getListaGrupo()))) &&
            ((this.listaPerfil==null && other.getListaPerfil()==null) || 
             (this.listaPerfil!=null &&
              this.listaPerfil.equals(other.getListaPerfil()))) &&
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
        if (getServico() != null) {
            _hashCode += getServico().hashCode();
        }
        if (getEspaco() != null) {
            _hashCode += getEspaco().hashCode();
        }
        if (getQualidade() != null) {
            _hashCode += getQualidade().hashCode();
        }
        if (getFrequente() != null) {
            _hashCode += getFrequente().hashCode();
        }
        if (getListaGrupo() != null) {
            _hashCode += getListaGrupo().hashCode();
        }
        if (getListaPerfil() != null) {
            _hashCode += getListaPerfil().hashCode();
        }
        if (getPeriodoVigencia() != null) {
            _hashCode += getPeriodoVigencia().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ServicoEspaco.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "ServicoEspaco"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("servico");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "servico"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "Servico"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("espaco");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "espaco"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "Espaco"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("qualidade");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "qualidade"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("frequente");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/espaco", "frequente"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("listaGrupo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "listaGrupo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "ListaGrupo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("listaPerfil");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "listaPerfil"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/utilizador", "ListaPerfil"));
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
