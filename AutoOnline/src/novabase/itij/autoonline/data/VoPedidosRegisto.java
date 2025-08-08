package novabase.itij.autoonline.data;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SelectQuery;

import application.properties.Constants;
import java.util.ArrayList;
import novabase.itij.autoonline.data.VoIntervenientes.VoIntervenientesList;
import novabase.itij.autoonline.data.VoSuprimentos.VoSuprimentosList;

import novabase.itij.autoonline.data.auto._VoPedidosRegisto;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.commons.lang.StringUtils;
import pt.mj.igfej.schemas.data.catalogo.ListaArtigo;

public class VoPedidosRegisto extends _VoPedidosRegisto {

    private static final long serialVersionUID = 5564013221338440895L;

    private String attPath;
    private String qualidRev;
    private boolean erroMatricula;
    private String descricaoErro;

    // certificado matricula especial
    private boolean veiculoOwner;
    // transferencia propriedade - especial
    private boolean celebracaoContrato;
    private boolean noTrasmissaoPropriedade, requerenteIdoneidade;
    
    //campos PR
    private VoRefMbPedido refMB;
    private ListaArtigo listaArtigo;
    private Long idMatricula;
    private Long idRequisicao;
    private Long idPedido;
    private String estadoUltimoSuprimento;
    
    private List<VoIntervenientes> intervenientes = new ArrayList<VoIntervenientes>();
    private List<VoDocumentos> documentos = new ArrayList<VoDocumentos>();
    private List<VoSuprimentos> suprimentos = new ArrayList<VoSuprimentos>();

    public boolean isCelebracaoContrato() {
        return celebracaoContrato;
    }

    public void setCelebracaoContrato(boolean celebracaoContrato) {
        this.celebracaoContrato = celebracaoContrato;
    }

    public boolean isVeiculoOwner() {
        return veiculoOwner;
    }

    public void setVeiculoOwner(boolean veiculoOwner) {
        this.veiculoOwner = veiculoOwner;
    }

    public boolean isNoTrasmissaoPropriedade() {
        return noTrasmissaoPropriedade;
    }

    public void setNoTrasmissaoPropriedade(boolean noTrasmissaoPropriedade) {
        this.noTrasmissaoPropriedade = noTrasmissaoPropriedade;
    }

    public boolean isRequerenteIdoneidade() {
        return requerenteIdoneidade;
    }

    public void setRequerenteIdoneidade(boolean requerenteIdoneidade) {
        this.requerenteIdoneidade = requerenteIdoneidade;
    }

    public String getDescricaoErro() {
        return descricaoErro;
    }

    public void setDescricaoErro(String descricaoErro) {
        this.descricaoErro = descricaoErro;
    }

    public Date getDataPagamento() {
        try {
            if(super.getDataPagamento() != null)
                return super.getDataPagamento();
            
            else if (getPedidoToRefMb() != null) {
                return ((VoRefMbPedido) getPedidoToRefMb()).getDataPagamento();
                
            }
        } catch (Exception e) {
            
        }
        return null;
    }

    public String getEstadoApr() {

        return getEstadoAprTrd(Constants.LANGUAGE_PT);
    }

    public String getEstadoAprTrd(String lang) {
        int i = super.getEstado();

        if (Constants.LANGUAGE_EN.equals(lang)) {
            if (i == Constants.PENDENTE) {
                return "Pending";
            } else if (i == Constants.REQUERIDO) {
                return "Requested";
            } else if (i == Constants.PAGO) {
                return "Payed";
            } else if (i == Constants.RECUSADO) {
                return "Denied";
            } else if (i == Constants.CONCLUIDO) {
                return "Concluded";
            } else if (i == Constants.CANCELADO) {
                return "Cancelled";
            } else if (i == Constants.ARQUIVADO) {
                return "Archived";
            } else if (i == Constants.CORRECTIVO) {
                return "Correctional";
            } else if (i == Constants.NOTIFICADO) {
                return "Notified";
            } else if (i == Constants.APRESENTADO) {
                return "Submitted";
            }
        } else if (i == Constants.PENDENTE) {
            return "Pendente";
        } else if (i == Constants.REQUERIDO) {
            return "Requerido";
        } else if (i == Constants.PAGO) {
            return "Pago";
        } else if (i == Constants.RECUSADO) {
            return "Recusado";
        } else if (i == Constants.CONCLUIDO) {
            return "Concluído";
        } else if (i == Constants.CANCELADO) {
            return "Cancelado";
        } else if (i == Constants.ARQUIVADO) {
            return "Arquivado";
        } else if (i == Constants.CORRECTIVO) {
            return "Correctivo";
        } else if (i == Constants.NOTIFICADO) {
            return "Notificado";
        } else if (i == Constants.APRESENTADO) {
            return "Apresentado";
        }
        return "----";
    }

    public String getIsencaoPagamentoApr() {
        if (super.getIsencaoPagamento().equals("I")) {
            return "Sim";
        } else if (super.getIsencaoPagamento().equals("N")) {
            return "Não";
        } else {
            return "----";
        }
    }

    public String getTipoVeiculoApr() {
        try {
            if (super.getTipoVeiculo().equals("A")) {
                return "Veículo";
            } else if (super.getTipoVeiculo().equals("R")) {
                return "Reboque";
            } else {
                return "----";
            }
        } catch (Exception e) {
            return "----";
        }
    }

    public void setDataNegocio(String dataNegocio) {
        SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
        Date parsedDate = new Date();

        if (dataNegocio != null && !dataNegocio.equals("")) { // protecção para a tentativa de introdução de uma data "vazia" no objecto
            try {
                parsedDate = formater.parse(dataNegocio);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        } else {
            parsedDate = null;
        }
        super.setDataNegocio(parsedDate);
    }

    public void setDataContrato(String dataContrato) {
        SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
        Date parsedDate = new Date();

        if (dataContrato != null && !dataContrato.equals("")) { // protecção para a tentativa de introdução de uma data "vazia" no objecto
            try {
                parsedDate = formater.parse(dataContrato);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        } else {
            parsedDate = null;
        }
        super.setDataContrato(parsedDate);
    }

    public void setDataInicioLocacao(String dataInicioLocacao) {
        SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
        Date parsedDate = new Date();

        if (dataInicioLocacao != null && !dataInicioLocacao.equals("")) { // protecção para a tentativa de introdução de uma data "vazia" no objecto
            try {
                parsedDate = formater.parse(dataInicioLocacao);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        } else {
            parsedDate = null;
        }
        super.setDataInicioLocacao(parsedDate);
    }

    public void setDataFimLocacao(String dataFimLocacao) {
        SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
        Date parsedDate = new Date();

        if (dataFimLocacao != null && !dataFimLocacao.equals("")) { // protecção para a tentativa de introdução de uma data "vazia" no objecto
            try {
                parsedDate = formater.parse(dataFimLocacao);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        } else {
            parsedDate = null;
        }
        super.setDataFimLocacao(parsedDate);
    }

    public void setDataApresentacaoRegisto(String dataApresentacaoRegisto) {
        SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
        Date parsedDate = new Date();

        if (dataApresentacaoRegisto != null && !dataApresentacaoRegisto.equals("")) { // protecção para a tentativa de introdução de uma data "vazia" no objecto
            try {
                parsedDate = formater.parse(dataApresentacaoRegisto);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        } else {
            parsedDate = null;
        }
        super.setDataApresentacaoRegisto(parsedDate);
    }

    public String getAttPath() {
        return (attPath == null) ? "" : attPath;
    }

    public void setAttPath(String inAttPath) {
        this.attPath = inAttPath;
    }

    public String getConfirmacaoOnlineApr() {
        if ("S".equals(getConfirmacaoOnline())) {
            return "Sem Aprovação Online";
        } else if ("V".equals(getConfirmacaoOnline())) {
            return "Pelo Vendedor";
        }
        return "----";
    }

    public String getTipoConfirmacaoApr() {
        if (getTipoConfirmacao().equals("A")) {
            return "Advogado";
        } else if (getTipoConfirmacao().equals("S")) {
            return "Solicitador";
        } else if (getTipoConfirmacao().equals("N")) {
            return "Notário";
        } else if (getTipoConfirmacao().equals("C")) {
            return "Cidadão";
        } else if (getTipoConfirmacao().equals("R")) {
            return "Revendedor";
        }
        return "----";
    }

    public String getQualidRev() {
        return (qualidRev == null) ? "" : qualidRev;
    }

    public void setQualidRev(String qualidadeRevendedor) {
        this.qualidRev = qualidadeRevendedor;
    }

    public String getTipoPedidoApr() {
        String t = super.getTipoPedido();
        if (t == null) {
            return null;
        }

        return getTipoPedidoAprTrd(Constants.LANGUAGE_PT);
    }

    public String getTipoPedidoAprTrd(String lang) {
        String t = super.getTipoPedido();
        if (t == null) {
            return null;
        }

        if (Constants.LANGUAGE_EN.equals(lang)) {
            if (t.equals(Constants.TIPO_COMPRAVENDA)) {
                return Constants.TIPO_COMPRAVENDA_DESC_EN;
            } else if (t.equals(Constants.TIPO_COMPRAVENDA_RESERVA)) {
                return Constants.TIPO_COMPRAVENDA_RESERVA_DESC_EN;
            } else if (t.equals(Constants.TIPO_LOCACAO)) {
                return Constants.TIPO_LOCACAO_DESC_EN;
            } else if (t.equals(Constants.TIPO_COMPRAVENDA_LOCACAO)) {
                return Constants.TIPO_COMPRAVENDA_LOCACAO_DESC_EN;
            } else if (t.equals(Constants.TIPO_EXTINCAORESERVA)) {
                return Constants.TIPO_EXTINCAORESERVA_DESC_EN;
            } else if (t.equals(Constants.TIPO_EXTINCAOLOCACAO)) {
                return Constants.TIPO_EXTINCAOLOCACAO_DESC_EN;
            } else if (t.equals(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA)) {
                return Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA_DESC_EN;
            } else if (t.equals(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO)) {
                return Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO_DESC_EN;
            } else if (t.equals(Constants.TIPO_ALTERACAONOME)) {
                return Constants.TIPO_ALTERACAONOME_DESC_EN;
            } else if (t.equals(Constants.TIPO_ALTERACAOMORADA)) {
                return Constants.TIPO_ALTERACAOMORADA_DESC_EN;
            } else if (t.equals(Constants.TIPO_ALTERACAONOME_MORADA)) {
                return Constants.TIPO_ALTERACAONOME_MORADA_DESC_EN;
            } else if (t.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO)) {
                return Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC_EN;
            } else if (t.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR)) {
                return Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC_EN;
            } else if (t.equals(Constants.TIPO_ALTERACAOLOCACAO)) {
                return Constants.TIPO_ALTERACAOLOCACAO_DESC_EN;
            } else if (t.equals(Constants.TIPO_CANCELAMENTOMATRICULA)) {
                return Constants.TIPO_CANCELAMENTOMATRICULA_DESC_EN;
            } else if (t.equals(Constants.TIPO_TRANSITORIO)) {
                return Constants.TIPO_TRANSITORIO_DESC_EN;
            } else if (t.equals(Constants.TIPO_PENHORA)) {
                return Constants.TIPO_PENHORA_DESC_EN;
            } else if (t.equals(Constants.TIPO_CERTIDAOONLINE)) {
                return Constants.TIPO_CERTIDAOONLINE_DESC_EN;
            } else if (t.equals(Constants.TIPO_APREENSAO)) {
                return Constants.TIPO_APREENSAO_DESC_EN;
            } else if (t.equals(Constants.TIPO_RESERVA)) {
                return Constants.TIPO_RESERVA_DESC_EN;
            } else if (t.equals(Constants.TIPO_REGISTOINICIAL)) {
                return Constants.TIPO_REGISTOINICIAL_DESC_EN;
            } else if (t.equals(Constants.TIPO_HIPOTECALEGAL)) {
                return Constants.TIPO_HIPOTECALEGAL_DESC_EN;
            } else if (t.equals(Constants.TIPO_HIPOTECAJUDICIAL)) {
                return Constants.TIPO_HIPOTECAJUDICIAL_DESC_EN;
            } else if (t.equals(Constants.TIPO_HIPOTECAVOLUNTARIA)) {
                return Constants.TIPO_HIPOTECAVOLUNTARIA_DESC_EN;
            } else if (t.equals(Constants.TIPO_CANCELAMENTOHIPOTECA)) {
                return Constants.TIPO_CANCELAMENTOHIPOTECA_DESC_EN;
            } else if (t.equals(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA)) {
                return Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA_DESC_EN;
            } else if (t.equals(Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA)) {
                return Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA_DESC_EN;
            } else if (t.equals(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL)) {
                return Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL_DESC_EN;
            } else if (t.equals(Constants.TIPO_COMPRAVENDA_ALDESPECIAL)) {
                return Constants.TIPO_COMPRAVENDA_ALDESPECIAL_DESC_EN;
            } else if (t.equals(Constants.TIPO_TRANSMISSAODOACAO)) {
                return Constants.TIPO_TRANSMISSAODOACAO_DESC_EN;
            } else if (t.equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA)) {
                return Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC_EN;
            } else if (t.equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO)) {
                return Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC_EN;
            } else if (t.equals(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL)) {
                return Constants.TIPO_CERTIFICADOMATRICULAESPECIAL_DESC_EN;
            } else if (t.equals(Constants.TIPO_SEGUNDAVIAMATRICULA)) {
                return Constants.TIPO_SEGUNDAVIAMATRICULA_DESC_EN;
            } else if (t.equals(Constants.TIPO_REGISTOACCAO)) {
                return Constants.TIPO_REGISTOACCAO_DESC_EN;
            } else if (t.equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO)) {
                return Constants.TIPO_CANCELAMENTOREGISTOACCAO_DESC_EN;
            } else if (t.equals(Constants.TIPO_DECISAOJUDICIAL)) {
                return Constants.TIPO_DECISAOJUDICIAL_DESC_EN;
            } else if (t.equals(Constants.TIPO_CANCELAMENTOPENHORA)) {
                return Constants.TIPO_CANCELAMENTOPENHORA_DESC_EN;
            } else if (t.equals(Constants.TIPO_TRANSMISSAOFUSAO)) {
                return Constants.TIPO_TRANSMISSAOFUSAO_DESC_EN;
            } else if (t.equals(Constants.TIPO_SUPRIMENTO)) {
                return Constants.TIPO_SUPRIMENTO_DESC_EN;
            }
        } else if (t.equals(Constants.TIPO_COMPRAVENDA)) {
            return Constants.TIPO_COMPRAVENDA_DESC;
        } else if (t.equals(Constants.TIPO_COMPRAVENDA_RESERVA)) {
            return Constants.TIPO_COMPRAVENDA_RESERVA_DESC;
        } else if (t.equals(Constants.TIPO_LOCACAO)) {
            return Constants.TIPO_LOCACAO_DESC;
        } else if (t.equals(Constants.TIPO_COMPRAVENDA_LOCACAO)) {
            return Constants.TIPO_COMPRAVENDA_LOCACAO_DESC;
        } else if (t.equals(Constants.TIPO_EXTINCAORESERVA)) {
            return Constants.TIPO_EXTINCAORESERVA_DESC;
        } else if (t.equals(Constants.TIPO_EXTINCAOLOCACAO)) {
            return Constants.TIPO_EXTINCAOLOCACAO_DESC;
        } else if (t.equals(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA)) {
            return Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA_DESC;
        } else if (t.equals(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO)) {
            return Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO_DESC;
        } else if (t.equals(Constants.TIPO_ALTERACAONOME)) {
            return Constants.TIPO_ALTERACAONOME_DESC;
        } else if (t.equals(Constants.TIPO_ALTERACAOMORADA)) {
            return Constants.TIPO_ALTERACAOMORADA_DESC;
        } else if (t.equals(Constants.TIPO_ALTERACAONOME_MORADA)) {
            return Constants.TIPO_ALTERACAONOME_MORADA_DESC;
        } else if (t.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO)) {
            return Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC;
        } else if (t.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR)) {
            return Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC;
        } else if (t.equals(Constants.TIPO_ALTERACAOLOCACAO)) {
            return Constants.TIPO_ALTERACAOLOCACAO_DESC;
        } else if (t.equals(Constants.TIPO_CANCELAMENTOMATRICULA)) {
            return Constants.TIPO_CANCELAMENTOMATRICULA_DESC;
        } else if (t.equals(Constants.TIPO_TRANSITORIO)) {
            return Constants.TIPO_TRANSITORIO_DESC;
        } else if (t.equals(Constants.TIPO_PENHORA)) {
            return Constants.TIPO_PENHORA_DESC;
        } else if (t.equals(Constants.TIPO_CERTIDAOONLINE)) {
            return Constants.TIPO_CERTIDAOONLINE_DESC;
        } else if (t.equals(Constants.TIPO_APREENSAO)) {
            return Constants.TIPO_APREENSAO_DESC;
        } else if (t.equals(Constants.TIPO_RESERVA)) {
            return Constants.TIPO_RESERVA_DESC;
        } else if (t.equals(Constants.TIPO_REGISTOINICIAL)) {
            return Constants.TIPO_REGISTOINICIAL_DESC;
        } else if (t.equals(Constants.TIPO_HIPOTECALEGAL)) {
            return Constants.TIPO_HIPOTECALEGAL_DESC;
        } else if (t.equals(Constants.TIPO_HIPOTECAJUDICIAL)) {
            return Constants.TIPO_HIPOTECAJUDICIAL_DESC;
        } else if (t.equals(Constants.TIPO_HIPOTECAVOLUNTARIA)) {
            return Constants.TIPO_HIPOTECAVOLUNTARIA_DESC;
        } else if (t.equals(Constants.TIPO_CANCELAMENTOHIPOTECA)) {
            return Constants.TIPO_CANCELAMENTOHIPOTECA_DESC;
        } else if (t.equals(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA)) {
            return Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA_DESC;
        } else if (t.equals(Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA)) {
            return Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA_DESC;
        } else if (t.equals(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL)) {
            return Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL_DESC;
        } else if (t.equals(Constants.TIPO_COMPRAVENDA_ALDESPECIAL)) {
            return Constants.TIPO_COMPRAVENDA_ALDESPECIAL_DESC;
        } else if (t.equals(Constants.TIPO_TRANSMISSAODOACAO)) {
            return Constants.TIPO_TRANSMISSAODOACAO_DESC;
        } else if (t.equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA)) {
            return Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC;
        } else if (t.equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO)) {
            return Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC;
        } else if (t.equals(Constants.TIPO_SEGUNDAVIAMATRICULA)) {
            return Constants.TIPO_SEGUNDAVIAMATRICULA_DESC;
        } else if (t.equals(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL)) {
            return Constants.TIPO_CERTIFICADOMATRICULAESPECIAL_DESC;
        } else if (t.equals(Constants.TIPO_REGISTOACCAO)) {
            return Constants.TIPO_REGISTOACCAO_DESC;
        } else if (t.equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO)) {
            return Constants.TIPO_CANCELAMENTOREGISTOACCAO_DESC;
        } else if (t.equals(Constants.TIPO_DECISAOJUDICIAL)) {
            return Constants.TIPO_DECISAOJUDICIAL_DESC;
        } else if (t.equals(Constants.TIPO_CANCELAMENTOPENHORA)) {
            return Constants.TIPO_CANCELAMENTOPENHORA_DESC;
        } else if (t.equals(Constants.TIPO_TRANSMISSAOFUSAO)) {
            return Constants.TIPO_TRANSMISSAOFUSAO_DESC;
        } else if (t.equals(Constants.TIPO_SUPRIMENTO)) {
            return Constants.TIPO_SUPRIMENTO_DESC;
        } else if (t.equals(Constants.TIPO_CMP)) {
            return Constants.TIPO_CMP_DESC;
        }
        return "----";

    }

    public String getActoPedido() {
        String t = super.getTipoPedido();
        if (t.equals(Constants.TIPO_COMPRAVENDA)) {
            return Constants.ACTO_COMPRAVENDA;
        } else if (t.equals(Constants.TIPO_RESERVA)) {
            return Constants.ACTO_RESERVA;
        } else if (t.equals(Constants.TIPO_LOCACAO)) {
            return Constants.ACTO_LOCACAO;
        } else if (t.equals(Constants.TIPO_EXTINCAORESERVA)) {
            return Constants.ACTO_EXTINCAORESERVA;
        } else if (t.equals(Constants.TIPO_EXTINCAOLOCACAO)) {
            return Constants.ACTO_EXTINCAOLOCACAO;
        } else if (t.equals(Constants.TIPO_ALTERACAONOME)) {
            return Constants.ACTO_ALTERACAONOME;
        } else if (t.equals(Constants.TIPO_ALTERACAOMORADA)) {
            return Constants.ACTO_ALTERACAOMORADA;
        } else if (t.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO)) {
            return Constants.ACTO_TRANSMISSAOLOCACAO;
        } else if (t.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR)) {
            return Constants.ACTO_TRANSMISSAOLOCACAO;
        } else if (t.equals(Constants.TIPO_ALTERACAOLOCACAO)) {
            return Constants.ACTO_ALTERACAOLOCACAO;
        } else if (t.equals(Constants.TIPO_TRANSITORIO)) {
            return Constants.ACTO_COMPRAVENDA;
        } else if (t.equals(Constants.TIPO_PENHORA)) {
            return Constants.ACTO_PENHORA;
        } else if (t.equals(Constants.TIPO_REGISTOINICIAL)) {
            return Constants.ACTO_REGISTOINICIAL;
        } else if (t.equals(Constants.TIPO_CANCELAMENTOMATRICULA)) {
            return Constants.ACTO_CANCELAMENTO_MATRICULA;
        } else if (t.equals(Constants.TIPO_HIPOTECALEGAL)) {
            return Constants.ACTO_HIPOTECA;
        } else if (t.equals(Constants.TIPO_HIPOTECAJUDICIAL)) {
            return Constants.ACTO_HIPOTECA;
        } else if (t.equals(Constants.TIPO_HIPOTECAVOLUNTARIA)) {
            return Constants.ACTO_HIPOTECA;
        } else if (t.equals(Constants.TIPO_CANCELAMENTOHIPOTECA)) {
            return Constants.ACTO_CANCELAMENTOHIPOTECA;
        } else if (t.equals(Constants.TIPO_TRANSMISSAODOACAO)) {
            return Constants.ACTO_COMPRAVENDA;
        } else if (t.equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA)) {
            return Constants.ACTO_TRANSMISSAOPARTILHAHERANCA;
        } else if (t.equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO)) {
            return Constants.ACTO_COMPRAVENDA;
        } else if (t.equals(Constants.TIPO_SEGUNDAVIAMATRICULA)) {
            return Constants.ACTO_SEGUNDAVIAMATRICULA;
        } else if (t.equals(Constants.TIPO_REGISTOACCAO)) {
            return Constants.ACTO_REGISTOACCAO;
        } else if (t.equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO)) {
            return Constants.ACTO_CANCELAMENTOREGISTOACCAO;
        } else if (t.equals(Constants.TIPO_DECISAOJUDICIAL)) {
            return Constants.ACTO_REGISTOACCAO;
        } else if (t.equals(Constants.TIPO_CANCELAMENTOPENHORA)) {
            return Constants.ACTO_CANCELAMENTOPENHORA;
        } else if (t.equals(Constants.TIPO_TRANSMISSAOFUSAO)) {
            return Constants.ACTO_COMPRAVENDA;
        } else if (t.equals(Constants.TIPO_SUPRIMENTO)) {
            return Constants.ACTO_SUPRIMENTO;
        } else if (t.equals(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL)) {
            return Constants.ACTO_TRANSFERENCIAPROPRIEDADEESPECIAL;
        } else if (t.equals(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL)) {
            return Constants.ACTO_CERTIFICADOMATRICULAESPECIAL;
        }

        return "----";
    }

    public boolean isErroMatricula() {
        return erroMatricula;
    }

    public void setErroMatricula(boolean erroMatricula) {
        this.erroMatricula = erroMatricula;
    }

    public void setDataAA(String dataApreensaoAccao) {
        SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
        Date parsedDate = new Date();

        if (dataApreensaoAccao != null && !dataApreensaoAccao.equals("")) { // protecção para a tentativa de introdução de uma data "vazia" no objecto
            try {
                parsedDate = formater.parse(dataApreensaoAccao);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        } else {
            parsedDate = null;
        }
        super.setDataAa(parsedDate);
    }

    public boolean isEstadoEditavel() {
        if ((this.getEstado() == Constants.APRESENTADO) || (this.getEstado() == Constants.CORRECTIVO)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isEstadoEditavelAdmin() {
        if ((this.getEstado() == Constants.APRESENTADO) || (this.getEstado() == Constants.CORRECTIVO) || (this.getEstado() == Constants.RECUSADO) || (this.getEstado() == Constants.CONCLUIDO)) {
            return true;
        } else {
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public VoPedidosRegisto getUltimoSuprimento() {
        VoPedidosRegisto suprimento = null;
        DataContext context = DataContext.getThreadDataContext();
        Integer idPedido = this.getId();
        Expression exp = ExpressionFactory.matchExp(VoSuprimentos.ID_PEDIDO_PROPERTY, idPedido);
        SelectQuery query = new SelectQuery(VoSuprimentos.class, exp);
        query.addOrdering(VoSuprimentos.CRIADO_EM_PROPERTY, false);
        List<VoSuprimentos> suprimentos = context.performQuery(query);
        if (suprimentos != null && suprimentos.size() > 0) {
            for (VoSuprimentos sup : suprimentos) {
                if (Constants.TIPO_SUPRIMENTO.equals(sup.getSuprimentoFromSuprimentoPedido().getTipoPedido())) {
                    return sup.getSuprimentoFromSuprimentoPedido();
                }
            }
        }
        return suprimento;
    }

    public String getTipoRefMbApr() {

        return getTipoRefMbAprTrd(Constants.LANGUAGE_PT);
    }

    public String getTipoRefMbAprTrd(String lang) {
        int i = super.getEstado();

        if (Constants.LANGUAGE_EN.equals(lang)) {
            if (i == Constants.REQUERIDO) {
                return "Request";
            } else if (i == Constants.CORRECTIVO) {
                return "Correction";
            }
        } else if (i == Constants.REQUERIDO) {
            return "Requerimento";
        } else if (i == Constants.CORRECTIVO) {
            return "Suprimento";
        }
        return "----";
    }

//    @Override
//    public String getComentarios() {
//        return Constants.TIPO_CMP.equals(getTipoPedido()) ? Strings.defaultString(super.getComentarios()).substring(0, Constants.MAX_CMP_ARTICLE_CHARS) : super.getComentarios();
//    }
    @Override
    public VoIntervenientesList getPedidoToIntervenientes() {
        return new VoIntervenientesList(super.getPedidoToIntervenientes());
    }

    @Override
    public VoSuprimentosList getPedidoToSuprimentos() {
        return super.getPedidoToSuprimentos() != null ? new VoSuprimentosList(super.getPedidoToSuprimentos()) : new VoSuprimentosList();
    }

    public static VoPedidosRegisto getPedido(String numPedido, String tipoPedido) {
        Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
        qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.TIPO_PEDIDO_PROPERTY, tipoPedido));
        return (VoPedidosRegisto) DataContext.getThreadDataContext().performQuery(new SelectQuery(VoPedidosRegisto.class, qualifier)).get(0);
    }

    public VoPedidosRegisto getPedidoBase() {

        try {

            final StringBuilder query = new StringBuilder();

            query.append("SELECT ID FROM VO_PEDIDOS_REGISTO WHERE ID = ");
            query.append("(SELECT ID_PEDIDO FROM VO_SUPRIMENTOS WHERE ID_SUPRIMENTO = ").append(getId()).append(")");

            return (VoPedidosRegisto) DataContext.getThreadDataContext().performQuery(new SQLTemplate(VoPedidosRegisto.class, query.toString()).createQuery(null)).get(0);

        } catch (Exception ex) {
            return new VoPedidosRegisto();
        }

    }

    public static String getNumerosPedido(List<VoPedidosRegisto> pedidos) {

        final String[] numbers = new String[pedidos.size()];

        for (int i = 0; i < pedidos.size(); i++) {
            numbers[i] = pedidos.get(i).getNumPedido();
        }

        return StringUtils.strip(StringUtils.join(numbers, ", "), "[]");

    }

    public static String getTipoPedidoByKey(final String key, final String lang) {
        final VoPedidosRegisto request = new VoPedidosRegisto();
        request.setTipoPedido(key);
        return request.getTipoPedidoAprTrd(lang);
    }

    public static String getTipoPedidoByKey(final String key) {
        return getTipoPedidoByKey(key, Constants.LANGUAGE_PT);
    }

    public static class VoPedidosRegistoList extends ArrayList<VoPedidosRegisto> {

        private static final long serialVersionUID = 3340310776973426874L;

        public VoPedidosRegistoList() {
            super(0);
        }

        public VoPedidosRegistoList(int size) {
            super(size);
        }

        public double getValorTotal() {
            double value = 0.0;
            for (VoPedidosRegisto pedido : this) {
                value += pedido.getValorTotal();
            }
            return value;
        }

    }

    public VoRefMbPedido getRefMB() {
        return refMB;
    }

    public void setRefMB(VoRefMbPedido refMB) {
        this.refMB = refMB;
    }

    public ListaArtigo getListaArtigo() {
        return listaArtigo;
    }

    public void setListaArtigo(ListaArtigo listaArtigo) {
        this.listaArtigo = listaArtigo;
    }

    public Long getIdMatricula() {
        return idMatricula;
    }

    public void setIdMatricula(Long idMatricula) {
        this.idMatricula = idMatricula;
    }

    public Long getIdRequisicao() {
        return idRequisicao;
    }

    public void setIdRequisicao(Long idRequisicao) {
        this.idRequisicao = idRequisicao;
    }

    public Long getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Long idPedido) {
        this.idPedido = idPedido;
    }

    public List<VoIntervenientes> getIntervenientes() {
        return intervenientes;
    }

    public void setIntervenientes(List<VoIntervenientes> intervenientes) {
        this.intervenientes = intervenientes;
    }

    public List<VoDocumentos> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<VoDocumentos> documentos) {
        this.documentos = documentos;
    }

    public List<VoSuprimentos> getSuprimentos() {
        return suprimentos;
    }

    public void setSuprimentos(List<VoSuprimentos> suprimentos) {
        this.suprimentos = suprimentos;
    }
    
     public String getEstadoUltimoSuprimento() {
        return estadoUltimoSuprimento;
    }

    public void setEstadoUltimoSuprimento(String estadoUltimoSuprimento) {
        this.estadoUltimoSuprimento = estadoUltimoSuprimento;
    }
    
    public void setDataConfirmacao(String dataContrato) {
            SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
            Date parsedDate = new Date();

            if (dataContrato!=null && !dataContrato.equals("")){ // protecção para a tentativa de introdução de uma data "vazia" no objecto
                    try {
                            parsedDate = formater.parse(dataContrato);
                    } catch (ParseException e) {
                            e.printStackTrace();
                    }
            }
            else{
                    parsedDate = null;
            }
            super.setDataConfirmacao(parsedDate);
    }
}
