/**
 * Ato.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package pt.mj.igfej.schemas.data.catalogo;

public class Ato  implements java.io.Serializable {
    private java.lang.Long id;

    private java.lang.String codigo;

    private java.lang.String designacao;

    private java.lang.String tipo;

    private java.lang.String registoFicha;

    private java.lang.String geraApresentacao;

    private java.lang.String registoPorDeposito;

    private pt.mj.igfej.schemas.data.catalogo.Ato grupo;

    private pt.mj.igfej.schemas.data.catalogo.ListaArtigo listaArtigo;

    private pt.mj.igfej.schemas.data.documento.ListaTipoDocumento listaTipoDocumento;

    private pt.mj.igfej.schemas.data.catalogo.ListaQualificacao listaQualificacao;

    private pt.mj.igfej.schemas.data.catalogo.ListaInformacaoAto listaInformacaoAto;

    private pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia;

    private pt.mj.igfej.schemas.data.generico.CodDesc incidenciaFicha;

    private java.lang.String onusEncargo;

    private java.lang.Long numeroIntervenientes;

    private java.lang.String tratamentoImediato;

    private java.lang.String urgente;

    private java.lang.Long tipoSequenciaNumeracao;

    private java.lang.String emiteDua;

    private java.lang.Long atoIdResultante;

    private java.lang.String tipoCaducidade;

    private java.lang.Long prazoCaducidade;

    private java.lang.String pluralidadeObjetos;

    public Ato() {
    }

    public Ato(
           java.lang.Long id,
           java.lang.String codigo,
           java.lang.String designacao,
           java.lang.String tipo,
           java.lang.String registoFicha,
           java.lang.String geraApresentacao,
           java.lang.String registoPorDeposito,
           pt.mj.igfej.schemas.data.catalogo.Ato grupo,
           pt.mj.igfej.schemas.data.catalogo.ListaArtigo listaArtigo,
           pt.mj.igfej.schemas.data.documento.ListaTipoDocumento listaTipoDocumento,
           pt.mj.igfej.schemas.data.catalogo.ListaQualificacao listaQualificacao,
           pt.mj.igfej.schemas.data.catalogo.ListaInformacaoAto listaInformacaoAto,
           pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia,
           pt.mj.igfej.schemas.data.generico.CodDesc incidenciaFicha,
           java.lang.String onusEncargo,
           java.lang.Long numeroIntervenientes,
           java.lang.String tratamentoImediato,
           java.lang.String urgente,
           java.lang.Long tipoSequenciaNumeracao,
           java.lang.String emiteDua,
           java.lang.Long atoIdResultante,
           java.lang.String tipoCaducidade,
           java.lang.Long prazoCaducidade,
           java.lang.String pluralidadeObjetos) {
           this.id = id;
           this.codigo = codigo;
           this.designacao = designacao;
           this.tipo = tipo;
           this.registoFicha = registoFicha;
           this.geraApresentacao = geraApresentacao;
           this.registoPorDeposito = registoPorDeposito;
           this.grupo = grupo;
           this.listaArtigo = listaArtigo;
           this.listaTipoDocumento = listaTipoDocumento;
           this.listaQualificacao = listaQualificacao;
           this.listaInformacaoAto = listaInformacaoAto;
           this.periodoVigencia = periodoVigencia;
           this.incidenciaFicha = incidenciaFicha;
           this.onusEncargo = onusEncargo;
           this.numeroIntervenientes = numeroIntervenientes;
           this.tratamentoImediato = tratamentoImediato;
           this.urgente = urgente;
           this.tipoSequenciaNumeracao = tipoSequenciaNumeracao;
           this.emiteDua = emiteDua;
           this.atoIdResultante = atoIdResultante;
           this.tipoCaducidade = tipoCaducidade;
           this.prazoCaducidade = prazoCaducidade;
           this.pluralidadeObjetos = pluralidadeObjetos;
    }


    /**
     * Gets the id value for this Ato.
     * 
     * @return id
     */
    public java.lang.Long getId() {
        return id;
    }


    /**
     * Sets the id value for this Ato.
     * 
     * @param id
     */
    public void setId(java.lang.Long id) {
        this.id = id;
    }


    /**
     * Gets the codigo value for this Ato.
     * 
     * @return codigo
     */
    public java.lang.String getCodigo() {
        return codigo;
    }


    /**
     * Sets the codigo value for this Ato.
     * 
     * @param codigo
     */
    public void setCodigo(java.lang.String codigo) {
        this.codigo = codigo;
    }


    /**
     * Gets the designacao value for this Ato.
     * 
     * @return designacao
     */
    public java.lang.String getDesignacao() {
        return designacao;
    }


    /**
     * Sets the designacao value for this Ato.
     * 
     * @param designacao
     */
    public void setDesignacao(java.lang.String designacao) {
        this.designacao = designacao;
    }


    /**
     * Gets the tipo value for this Ato.
     * 
     * @return tipo
     */
    public java.lang.String getTipo() {
        return tipo;
    }


    /**
     * Sets the tipo value for this Ato.
     * 
     * @param tipo
     */
    public void setTipo(java.lang.String tipo) {
        this.tipo = tipo;
    }


    /**
     * Gets the registoFicha value for this Ato.
     * 
     * @return registoFicha
     */
    public java.lang.String getRegistoFicha() {
        return registoFicha;
    }


    /**
     * Sets the registoFicha value for this Ato.
     * 
     * @param registoFicha
     */
    public void setRegistoFicha(java.lang.String registoFicha) {
        this.registoFicha = registoFicha;
    }


    /**
     * Gets the geraApresentacao value for this Ato.
     * 
     * @return geraApresentacao
     */
    public java.lang.String getGeraApresentacao() {
        return geraApresentacao;
    }


    /**
     * Sets the geraApresentacao value for this Ato.
     * 
     * @param geraApresentacao
     */
    public void setGeraApresentacao(java.lang.String geraApresentacao) {
        this.geraApresentacao = geraApresentacao;
    }


    /**
     * Gets the registoPorDeposito value for this Ato.
     * 
     * @return registoPorDeposito
     */
    public java.lang.String getRegistoPorDeposito() {
        return registoPorDeposito;
    }


    /**
     * Sets the registoPorDeposito value for this Ato.
     * 
     * @param registoPorDeposito
     */
    public void setRegistoPorDeposito(java.lang.String registoPorDeposito) {
        this.registoPorDeposito = registoPorDeposito;
    }


    /**
     * Gets the grupo value for this Ato.
     * 
     * @return grupo
     */
    public pt.mj.igfej.schemas.data.catalogo.Ato getGrupo() {
        return grupo;
    }


    /**
     * Sets the grupo value for this Ato.
     * 
     * @param grupo
     */
    public void setGrupo(pt.mj.igfej.schemas.data.catalogo.Ato grupo) {
        this.grupo = grupo;
    }


    /**
     * Gets the listaArtigo value for this Ato.
     * 
     * @return listaArtigo
     */
    public pt.mj.igfej.schemas.data.catalogo.ListaArtigo getListaArtigo() {
        return listaArtigo;
    }


    /**
     * Sets the listaArtigo value for this Ato.
     * 
     * @param listaArtigo
     */
    public void setListaArtigo(pt.mj.igfej.schemas.data.catalogo.ListaArtigo listaArtigo) {
        this.listaArtigo = listaArtigo;
    }


    /**
     * Gets the listaTipoDocumento value for this Ato.
     * 
     * @return listaTipoDocumento
     */
    public pt.mj.igfej.schemas.data.documento.ListaTipoDocumento getListaTipoDocumento() {
        return listaTipoDocumento;
    }


    /**
     * Sets the listaTipoDocumento value for this Ato.
     * 
     * @param listaTipoDocumento
     */
    public void setListaTipoDocumento(pt.mj.igfej.schemas.data.documento.ListaTipoDocumento listaTipoDocumento) {
        this.listaTipoDocumento = listaTipoDocumento;
    }


    /**
     * Gets the listaQualificacao value for this Ato.
     * 
     * @return listaQualificacao
     */
    public pt.mj.igfej.schemas.data.catalogo.ListaQualificacao getListaQualificacao() {
        return listaQualificacao;
    }


    /**
     * Sets the listaQualificacao value for this Ato.
     * 
     * @param listaQualificacao
     */
    public void setListaQualificacao(pt.mj.igfej.schemas.data.catalogo.ListaQualificacao listaQualificacao) {
        this.listaQualificacao = listaQualificacao;
    }


    /**
     * Gets the listaInformacaoAto value for this Ato.
     * 
     * @return listaInformacaoAto
     */
    public pt.mj.igfej.schemas.data.catalogo.ListaInformacaoAto getListaInformacaoAto() {
        return listaInformacaoAto;
    }


    /**
     * Sets the listaInformacaoAto value for this Ato.
     * 
     * @param listaInformacaoAto
     */
    public void setListaInformacaoAto(pt.mj.igfej.schemas.data.catalogo.ListaInformacaoAto listaInformacaoAto) {
        this.listaInformacaoAto = listaInformacaoAto;
    }


    /**
     * Gets the periodoVigencia value for this Ato.
     * 
     * @return periodoVigencia
     */
    public pt.mj.igfej.schemas.data.generico.PeriodoVigencia getPeriodoVigencia() {
        return periodoVigencia;
    }


    /**
     * Sets the periodoVigencia value for this Ato.
     * 
     * @param periodoVigencia
     */
    public void setPeriodoVigencia(pt.mj.igfej.schemas.data.generico.PeriodoVigencia periodoVigencia) {
        this.periodoVigencia = periodoVigencia;
    }


    /**
     * Gets the incidenciaFicha value for this Ato.
     * 
     * @return incidenciaFicha
     */
    public pt.mj.igfej.schemas.data.generico.CodDesc getIncidenciaFicha() {
        return incidenciaFicha;
    }


    /**
     * Sets the incidenciaFicha value for this Ato.
     * 
     * @param incidenciaFicha
     */
    public void setIncidenciaFicha(pt.mj.igfej.schemas.data.generico.CodDesc incidenciaFicha) {
        this.incidenciaFicha = incidenciaFicha;
    }


    /**
     * Gets the onusEncargo value for this Ato.
     * 
     * @return onusEncargo
     */
    public java.lang.String getOnusEncargo() {
        return onusEncargo;
    }


    /**
     * Sets the onusEncargo value for this Ato.
     * 
     * @param onusEncargo
     */
    public void setOnusEncargo(java.lang.String onusEncargo) {
        this.onusEncargo = onusEncargo;
    }


    /**
     * Gets the numeroIntervenientes value for this Ato.
     * 
     * @return numeroIntervenientes
     */
    public java.lang.Long getNumeroIntervenientes() {
        return numeroIntervenientes;
    }


    /**
     * Sets the numeroIntervenientes value for this Ato.
     * 
     * @param numeroIntervenientes
     */
    public void setNumeroIntervenientes(java.lang.Long numeroIntervenientes) {
        this.numeroIntervenientes = numeroIntervenientes;
    }


    /**
     * Gets the tratamentoImediato value for this Ato.
     * 
     * @return tratamentoImediato
     */
    public java.lang.String getTratamentoImediato() {
        return tratamentoImediato;
    }


    /**
     * Sets the tratamentoImediato value for this Ato.
     * 
     * @param tratamentoImediato
     */
    public void setTratamentoImediato(java.lang.String tratamentoImediato) {
        this.tratamentoImediato = tratamentoImediato;
    }


    /**
     * Gets the urgente value for this Ato.
     * 
     * @return urgente
     */
    public java.lang.String getUrgente() {
        return urgente;
    }


    /**
     * Sets the urgente value for this Ato.
     * 
     * @param urgente
     */
    public void setUrgente(java.lang.String urgente) {
        this.urgente = urgente;
    }


    /**
     * Gets the tipoSequenciaNumeracao value for this Ato.
     * 
     * @return tipoSequenciaNumeracao
     */
    public java.lang.Long getTipoSequenciaNumeracao() {
        return tipoSequenciaNumeracao;
    }


    /**
     * Sets the tipoSequenciaNumeracao value for this Ato.
     * 
     * @param tipoSequenciaNumeracao
     */
    public void setTipoSequenciaNumeracao(java.lang.Long tipoSequenciaNumeracao) {
        this.tipoSequenciaNumeracao = tipoSequenciaNumeracao;
    }


    /**
     * Gets the emiteDua value for this Ato.
     * 
     * @return emiteDua
     */
    public java.lang.String getEmiteDua() {
        return emiteDua;
    }


    /**
     * Sets the emiteDua value for this Ato.
     * 
     * @param emiteDua
     */
    public void setEmiteDua(java.lang.String emiteDua) {
        this.emiteDua = emiteDua;
    }


    /**
     * Gets the atoIdResultante value for this Ato.
     * 
     * @return atoIdResultante
     */
    public java.lang.Long getAtoIdResultante() {
        return atoIdResultante;
    }


    /**
     * Sets the atoIdResultante value for this Ato.
     * 
     * @param atoIdResultante
     */
    public void setAtoIdResultante(java.lang.Long atoIdResultante) {
        this.atoIdResultante = atoIdResultante;
    }


    /**
     * Gets the tipoCaducidade value for this Ato.
     * 
     * @return tipoCaducidade
     */
    public java.lang.String getTipoCaducidade() {
        return tipoCaducidade;
    }


    /**
     * Sets the tipoCaducidade value for this Ato.
     * 
     * @param tipoCaducidade
     */
    public void setTipoCaducidade(java.lang.String tipoCaducidade) {
        this.tipoCaducidade = tipoCaducidade;
    }


    /**
     * Gets the prazoCaducidade value for this Ato.
     * 
     * @return prazoCaducidade
     */
    public java.lang.Long getPrazoCaducidade() {
        return prazoCaducidade;
    }


    /**
     * Sets the prazoCaducidade value for this Ato.
     * 
     * @param prazoCaducidade
     */
    public void setPrazoCaducidade(java.lang.Long prazoCaducidade) {
        this.prazoCaducidade = prazoCaducidade;
    }


    /**
     * Gets the pluralidadeObjetos value for this Ato.
     * 
     * @return pluralidadeObjetos
     */
    public java.lang.String getPluralidadeObjetos() {
        return pluralidadeObjetos;
    }


    /**
     * Sets the pluralidadeObjetos value for this Ato.
     * 
     * @param pluralidadeObjetos
     */
    public void setPluralidadeObjetos(java.lang.String pluralidadeObjetos) {
        this.pluralidadeObjetos = pluralidadeObjetos;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Ato)) return false;
        Ato other = (Ato) obj;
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
            ((this.codigo==null && other.getCodigo()==null) || 
             (this.codigo!=null &&
              this.codigo.equals(other.getCodigo()))) &&
            ((this.designacao==null && other.getDesignacao()==null) || 
             (this.designacao!=null &&
              this.designacao.equals(other.getDesignacao()))) &&
            ((this.tipo==null && other.getTipo()==null) || 
             (this.tipo!=null &&
              this.tipo.equals(other.getTipo()))) &&
            ((this.registoFicha==null && other.getRegistoFicha()==null) || 
             (this.registoFicha!=null &&
              this.registoFicha.equals(other.getRegistoFicha()))) &&
            ((this.geraApresentacao==null && other.getGeraApresentacao()==null) || 
             (this.geraApresentacao!=null &&
              this.geraApresentacao.equals(other.getGeraApresentacao()))) &&
            ((this.registoPorDeposito==null && other.getRegistoPorDeposito()==null) || 
             (this.registoPorDeposito!=null &&
              this.registoPorDeposito.equals(other.getRegistoPorDeposito()))) &&
            ((this.grupo==null && other.getGrupo()==null) || 
             (this.grupo!=null &&
              this.grupo.equals(other.getGrupo()))) &&
            ((this.listaArtigo==null && other.getListaArtigo()==null) || 
             (this.listaArtigo!=null &&
              this.listaArtigo.equals(other.getListaArtigo()))) &&
            ((this.listaTipoDocumento==null && other.getListaTipoDocumento()==null) || 
             (this.listaTipoDocumento!=null &&
              this.listaTipoDocumento.equals(other.getListaTipoDocumento()))) &&
            ((this.listaQualificacao==null && other.getListaQualificacao()==null) || 
             (this.listaQualificacao!=null &&
              this.listaQualificacao.equals(other.getListaQualificacao()))) &&
            ((this.listaInformacaoAto==null && other.getListaInformacaoAto()==null) || 
             (this.listaInformacaoAto!=null &&
              this.listaInformacaoAto.equals(other.getListaInformacaoAto()))) &&
            ((this.periodoVigencia==null && other.getPeriodoVigencia()==null) || 
             (this.periodoVigencia!=null &&
              this.periodoVigencia.equals(other.getPeriodoVigencia()))) &&
            ((this.incidenciaFicha==null && other.getIncidenciaFicha()==null) || 
             (this.incidenciaFicha!=null &&
              this.incidenciaFicha.equals(other.getIncidenciaFicha()))) &&
            ((this.onusEncargo==null && other.getOnusEncargo()==null) || 
             (this.onusEncargo!=null &&
              this.onusEncargo.equals(other.getOnusEncargo()))) &&
            ((this.numeroIntervenientes==null && other.getNumeroIntervenientes()==null) || 
             (this.numeroIntervenientes!=null &&
              this.numeroIntervenientes.equals(other.getNumeroIntervenientes()))) &&
            ((this.tratamentoImediato==null && other.getTratamentoImediato()==null) || 
             (this.tratamentoImediato!=null &&
              this.tratamentoImediato.equals(other.getTratamentoImediato()))) &&
            ((this.urgente==null && other.getUrgente()==null) || 
             (this.urgente!=null &&
              this.urgente.equals(other.getUrgente()))) &&
            ((this.tipoSequenciaNumeracao==null && other.getTipoSequenciaNumeracao()==null) || 
             (this.tipoSequenciaNumeracao!=null &&
              this.tipoSequenciaNumeracao.equals(other.getTipoSequenciaNumeracao()))) &&
            ((this.emiteDua==null && other.getEmiteDua()==null) || 
             (this.emiteDua!=null &&
              this.emiteDua.equals(other.getEmiteDua()))) &&
            ((this.atoIdResultante==null && other.getAtoIdResultante()==null) || 
             (this.atoIdResultante!=null &&
              this.atoIdResultante.equals(other.getAtoIdResultante()))) &&
            ((this.tipoCaducidade==null && other.getTipoCaducidade()==null) || 
             (this.tipoCaducidade!=null &&
              this.tipoCaducidade.equals(other.getTipoCaducidade()))) &&
            ((this.prazoCaducidade==null && other.getPrazoCaducidade()==null) || 
             (this.prazoCaducidade!=null &&
              this.prazoCaducidade.equals(other.getPrazoCaducidade()))) &&
            ((this.pluralidadeObjetos==null && other.getPluralidadeObjetos()==null) || 
             (this.pluralidadeObjetos!=null &&
              this.pluralidadeObjetos.equals(other.getPluralidadeObjetos())));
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
        if (getCodigo() != null) {
            _hashCode += getCodigo().hashCode();
        }
        if (getDesignacao() != null) {
            _hashCode += getDesignacao().hashCode();
        }
        if (getTipo() != null) {
            _hashCode += getTipo().hashCode();
        }
        if (getRegistoFicha() != null) {
            _hashCode += getRegistoFicha().hashCode();
        }
        if (getGeraApresentacao() != null) {
            _hashCode += getGeraApresentacao().hashCode();
        }
        if (getRegistoPorDeposito() != null) {
            _hashCode += getRegistoPorDeposito().hashCode();
        }
        if (getGrupo() != null) {
            _hashCode += getGrupo().hashCode();
        }
        if (getListaArtigo() != null) {
            _hashCode += getListaArtigo().hashCode();
        }
        if (getListaTipoDocumento() != null) {
            _hashCode += getListaTipoDocumento().hashCode();
        }
        if (getListaQualificacao() != null) {
            _hashCode += getListaQualificacao().hashCode();
        }
        if (getListaInformacaoAto() != null) {
            _hashCode += getListaInformacaoAto().hashCode();
        }
        if (getPeriodoVigencia() != null) {
            _hashCode += getPeriodoVigencia().hashCode();
        }
        if (getIncidenciaFicha() != null) {
            _hashCode += getIncidenciaFicha().hashCode();
        }
        if (getOnusEncargo() != null) {
            _hashCode += getOnusEncargo().hashCode();
        }
        if (getNumeroIntervenientes() != null) {
            _hashCode += getNumeroIntervenientes().hashCode();
        }
        if (getTratamentoImediato() != null) {
            _hashCode += getTratamentoImediato().hashCode();
        }
        if (getUrgente() != null) {
            _hashCode += getUrgente().hashCode();
        }
        if (getTipoSequenciaNumeracao() != null) {
            _hashCode += getTipoSequenciaNumeracao().hashCode();
        }
        if (getEmiteDua() != null) {
            _hashCode += getEmiteDua().hashCode();
        }
        if (getAtoIdResultante() != null) {
            _hashCode += getAtoIdResultante().hashCode();
        }
        if (getTipoCaducidade() != null) {
            _hashCode += getTipoCaducidade().hashCode();
        }
        if (getPrazoCaducidade() != null) {
            _hashCode += getPrazoCaducidade().hashCode();
        }
        if (getPluralidadeObjetos() != null) {
            _hashCode += getPluralidadeObjetos().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Ato.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "Ato"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("codigo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "codigo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
        elemField.setFieldName("tipo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "tipo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("registoFicha");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "registoFicha"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("geraApresentacao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "geraApresentacao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("registoPorDeposito");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "registoPorDeposito"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grupo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "grupo"));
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
        elemField.setFieldName("listaTipoDocumento");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "listaTipoDocumento"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/documento", "ListaTipoDocumento"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("listaQualificacao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "listaQualificacao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ListaQualificacao"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("listaInformacaoAto");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "listaInformacaoAto"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "ListaInformacaoAto"));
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
        elemField.setFieldName("incidenciaFicha");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "incidenciaFicha"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/generico", "CodDesc"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("onusEncargo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "onusEncargo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("numeroIntervenientes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "numeroIntervenientes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tratamentoImediato");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "tratamentoImediato"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("urgente");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "urgente"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoSequenciaNumeracao");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "tipoSequenciaNumeracao"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("emiteDua");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "emiteDua"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("atoIdResultante");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "atoIdResultante"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoCaducidade");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "tipoCaducidade"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prazoCaducidade");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "prazoCaducidade"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pluralidadeObjetos");
        elemField.setXmlName(new javax.xml.namespace.QName("http://igfej.mj.pt/schemas/data/catalogo", "pluralidadeObjetos"));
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
