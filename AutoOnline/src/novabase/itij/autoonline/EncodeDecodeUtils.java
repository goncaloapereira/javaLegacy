package novabase.itij.autoonline;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.certificado.Certificado;
import edu.emory.mathcs.backport.java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import novabase.itij.autoonline.bean.NifUser;
import pt.mj.igfej.schemas.data.generico.CodDesc;
import pt.mj.igfej.schemas.data.utilizador.Utilizador;

public class EncodeDecodeUtils {

    private static AppProperties appProperties = new AppProperties();

    private EncodeDecodeUtils() {
    }

    public static String encodeTipoIdentificacaoFromTipoUtilizador(String codigo) {
        if (Constants.TIPO_AUT_REVENDEDOR.equals(codigo)) {
            return Constants.DOC_OUTRO_IDREVENDEDOR_PR;
        } else if (Constants.TIPO_AUT_ADVOGADO.equals(codigo)) {
            return Constants.DOC_CEDULA_PROF_ADVOGADO_PR;
        } else if (Constants.TIPO_AUT_SOLICITADOR.equals(codigo)) {
            return Constants.DOC_CEDULA_PROF_SOLICITADOR_PR;
        } else if (Constants.TIPO_AUT_NOTARIO.equals(codigo)) {
            return Constants.DOC_CEDULA_PROF_NOTARIO_PR;
        } else if(Constants.TIPO_AUT_CIDADAO.equals(codigo)) {
        	return Constants.DOC_CARTAO_CIDADAO_PR;
        }
        return "";
    }
    
    public static Long encodeTipoPedido(String codigo) {

        if (Constants.TIPO_ALTERACAOLOCACAO.equals(codigo)) {
            return Constants.TIPO_ALTERACAOLOCACAO_PR;
        } else if (Constants.TIPO_ALTERACAONOME_MORADA.equals(codigo)) {
            return Constants.TIPO_ALTERACAONOME_MORADA_PR;
        } else if (Constants.TIPO_APREENSAO.equals(codigo)) {
            return Constants.TIPO_APREENSAO_PR;
        } else if (Constants.TIPO_CANCELAMENTOHIPOTECA.equals(codigo)) {
            return Constants.TIPO_CANCELAMENTOHIPOTECA_PR;
        } else if (Constants.TIPO_CANCELAMENTOMATRICULA.equals(codigo)) {
            return Constants.TIPO_CANCELAMENTOMATRICULA_PR;
        } else if (Constants.TIPO_CANCELAMENTOPENHORA.equals(codigo)) {
            return Constants.TIPO_CANCELAMENTOPENHORA_PR;
        } else if (Constants.TIPO_CANCELAMENTOREGISTOACCAO.equals(codigo)) {
            return Constants.TIPO_CANCELAMENTOREGISTOACCAO_PR;
        } else if (Constants.TIPO_CERTIDAOONLINE.equals(codigo)) {
            return Constants.TIPO_CERTIDAOONLINE_PR;
        } else if (Constants.TIPO_COMPRAVENDA.equals(codigo)) {
            return Constants.TIPO_COMPRAVENDA_PR;
        } else if (Constants.TIPO_RESERVA.equals(codigo)) {
            return Constants.TIPO_RESERVA_PR;
        } else if (Constants.TIPO_DECISAOJUDICIAL.equals(codigo)) {
            return Constants.TIPO_DECISAOJUDICIAL_PR;
        } else if (Constants.TIPO_EXTINCAOLOCACAO.equals(codigo)) {
            return Constants.TIPO_EXTINCAOLOCACAO_PR;
        } else if (Constants.TIPO_EXTINCAORESERVA.equals(codigo)) {
            return Constants.TIPO_EXTINCAORESERVA_PR;
        } else if (Constants.TIPO_HIPOTECAJUDICIAL.equals(codigo)) {
            return Constants.TIPO_HIPOTECAJUDICIAL_PR;
        } else if (Constants.TIPO_HIPOTECALEGAL.equals(codigo)) {
            return Constants.TIPO_HIPOTECALEGAL_PR;
        } else if (Constants.TIPO_HIPOTECAVOLUNTARIA.equals(codigo)) {
            return Constants.TIPO_HIPOTECAVOLUNTARIA_PR;
        } else if (Constants.TIPO_LOCACAO.equals(codigo)) {
            return Constants.TIPO_LOCACAO_PR;
        } else if (Constants.TIPO_PENHORA.equals(codigo)) {
            return Constants.TIPO_PENHORA_PR;
        } else if (Constants.TIPO_REGISTOACCAO.equals(codigo)) {
            return Constants.TIPO_REGISTOACCAO_PR;
        } else if (Constants.TIPO_RENTACAR.equals(codigo)) {
            return Constants.TIPO_RENTACAR_PR;
        } else if (Constants.TIPO_REGISTOINICIAL.equals(codigo)) {
            return Constants.TIPO_REGISTOINICIAL_PR;
        } else if (Constants.TIPO_SEGUNDAVIAMATRICULA.equals(codigo)) {
            return Constants.TIPO_SEGUNDAVIAMATRICULA_PR;
        } else if (Constants.TIPO_TRANSMISSAODOACAO.equals(codigo)) {
            return Constants.TIPO_TRANSMISSAODOACAO_PR;
        } else if (Constants.TIPO_TRANSMISSAOFUSAO.equals(codigo)) {
            return Constants.TIPO_TRANSMISSAOFUSAO_PR;
        } else if (Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR.equals(codigo)) {
            return Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_PR;
        } else if (Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO.equals(codigo)) {
            return Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_PR;
        } else if (Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO.equals(codigo)) {
            return Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_PR;
        } else if (Constants.TIPO_TRANSMISSAOPARTILHAHERANCA.equals(codigo)) {
            return Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_PR;
        } // tipos compostos
        else if (Constants.TIPO_COMPRAVENDA_RESERVA.equals(codigo)
                || Constants.TIPO_COMPRAVENDA_LOCACAO.equals(codigo)
                || Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA.equals(codigo)
                || Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO.equals(codigo)
                || Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA.equals(codigo)
                || Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA.equals(codigo)) {
            return Constants.TIPO_COMPRAVENDA_PR;
        } //Tipos Novos
        else if (Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL.equals(codigo)) {
            return Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL_PR;
        } 
        else if (Constants.TIPO_COMPRAVENDA_ALDESPECIAL.equals(codigo)) {
            return Constants.TIPO_COMPRAVENDA_ALDESPECIAL_PR;
        } 
        else if (Constants.TIPO_COMPRAVENDAALDESPECIAL.equals(codigo)) {
            return Constants.TIPO_COMPRAVENDAALDESPECIAL_PR;
        } 
        else if (Constants.TIPO_CERTIFICADOMATRICULAESPECIAL.equals(codigo)) {
            return Constants.TIPO_CERTIFICADOMATRICULAESPECIAL_PR;
        } 
        else if (Constants.TIPO_ALTERACAONOME.equals(codigo)) {
            return Constants.TIPO_ALTERACAONOME_MORADA_PR;
        } 
        else if (Constants.TIPO_ALTERACAOMORADA.equals(codigo)) {
            return Constants.TIPO_ALTERACAONOME_MORADA_PR;
        } 
        else if (Constants.TIPO_TRANSITORIO.equals(codigo)) {
        	return Constants.TIPO_COMPRAVENDA_PR;
        }
        //else if(("'" + Constants.TIPO_APREENSAO + "','" + Constants.TIPO_PENHORA + "','" + Constants.TIPO_CERTIDAOONLINE + "'").equals(codigo)){
            //return Constants.;
        //}
        
        return null;
    }

    @SuppressWarnings("unchecked")
    public static String[] encodeEstados(Integer[] array) {
        if (array == null || array.length == 0) {
            return null;
        }

        List<String> estados = new ArrayList<String>();
        List<Integer> arrayEstados = Arrays.asList(array);

        for (int i = 0; i < arrayEstados.size(); i++) {
            estados.addAll(encodeListEstadoPedido(arrayEstados.get(i)));
        }

        return estados.toArray(new String[estados.size()]);

    }
    
    @SuppressWarnings("unchecked")
    public static List<String> encodeListEstadoPedido(Integer codigo) {
        if (Constants.PENDENTE == codigo) {
            return Arrays.asList(new String[]{Constants.PENDENTE_PR});
        } else if (Constants.REQUERIDO == codigo) {
            return Arrays.asList(new String[]{Constants.REQUERIDO_PR});
        } else if (Constants.RECUSADO == codigo) {
            return Arrays.asList(new String[]{Constants.RECUSADO_PR, Constants.REJEITADO_PR});
        } else if (Constants.CONCLUIDO == codigo) {
            return Arrays.asList(new String[]{Constants.CONCLUIDO_PR, Constants.CONFIRMADO_PR});
        } else if (Constants.CANCELADO == codigo) {
            return Arrays.asList(new String[]{Constants.CANCELADO_PR});
        } else if (Constants.CORRECTIVO == codigo) {
            return Arrays.asList(new String[]{Constants.CORRECTIVO_PR});
        } else if (Constants.APRESENTADO == codigo) {
            return Arrays.asList(new String[]{Constants.APRESENTADO_PR, Constants.APRESENTADO_PR_2, Constants.PENDENTE_AVALIACAO_PR});
        } else if (Constants.REJEITADO == codigo) {
            return Arrays.asList(new String[]{Constants.REJEITADO_PR});
        } else if (Constants.NOTIFICADO == codigo) {
            return Arrays.asList(new String[]{Constants.NOTIFICADO_PR});
        } else if (Constants.PAGO == codigo) {
            return Arrays.asList(new String[]{});
        } 
        return Arrays.asList(new String[]{});
    }
    
    public static Integer decodeEstadoPedido(String codigo) {
        if(codigo == null || codigo.isEmpty())
            return null;
            
        if (Constants.PENDENTE_PR.equals(codigo)) {
            return Constants.PENDENTE;
        } else if (Constants.REQUERIDO_PR.equals(codigo)) {
            return Constants.REQUERIDO;
        } else if (Constants.RECUSADO_PR.equals(codigo) || Constants.REJEITADO_PR.equals(codigo)) {
            return Constants.RECUSADO;
        } else if (Constants.CONCLUIDO_PR.equals(codigo)) {
            return Constants.CONCLUIDO;
        } else if (Constants.CANCELADO_PR.equals(codigo)) {
            return Constants.CANCELADO;
        } else if (Constants.CORRECTIVO_PR.equals(codigo)) {
            return Constants.CORRECTIVO;
        } else if (Constants.APRESENTADO_PR.equals(codigo) || Constants.APRESENTADO_PR_2.equals(codigo)) {
            return Constants.APRESENTADO;
        } else if (Constants.PENDENTE_EDICAO_ONLINE_PR.equals(codigo)) {
            return Constants.PENDENTE_EDICAO_ONLINE;
        } else if (Constants.CONFIRMADO_PR.equals(codigo)) {
            return Constants.CONCLUIDO;//Constants.CONFIRMADO;
        } else if (Constants.PENDENTE_AVALIACAO_PR.equals(codigo)) {//é um estado que não tem tradução direta da PR para o AO
            return Constants.APRESENTADO;
        } else if (Constants.NOTIFICADO_PR.equals(codigo)) {
            return Constants.NOTIFICADO;
        }
        return Constants.REQUERIDO;
    }
    
    public static String decodeTipoDocumentoIdentificacao(String codigo) {
        if (Constants.DOC_CEDULA_PROF_ADVOGADO_PR.equals(codigo)) {
            return "" + Constants.DOC_CEDULA_PROF_ADVOGADO;
        } else if (Constants.DOC_CEDULA_PROF_SOLICITADOR_PR.equals(codigo)) {
            return "" + Constants.DOC_CEDULA_PROF_SOLICITADOR;
        } else if (Constants.DOC_CEDULA_PROF_NOTARIO_PR.equals(codigo)) {
            return "" + Constants.DOC_CEDULA_PROF_NOTARIO;
        } else if (Constants.DOC_OUTRO_PASSAPORTE_PR.equals(codigo)) {
            return "" + Constants.DOC_OUTRO_PASSAPORTE;
        } else if (Constants.DOC_OUTRO_RESIDENCIA_PR.equals(codigo)) {
            return "" + Constants.DOC_OUTRO_RESIDENCIA;
        } else if (Constants.DOC_OUTRO_CARTACONDUCAO_PR.equals(codigo)) {
            return "" + Constants.DOC_OUTRO_CARTACONDUCAO;
        } else if (Constants.DOC_OUTRO_IDREVENDEDOR_PR.equals(codigo)) {
            return "" + Constants.DOC_OUTRO_IDREVENDEDOR;
        }

        return null;
    }
    
    public static Utilizador encodeNifToUtilizador(NifUser nifUser) {
        Utilizador utilizador = new Utilizador();
        utilizador.setUsername(nifUser.getNif());
        utilizador.setNome((nifUser.getUserName() == null) ? "N/D" : nifUser.getUserName());
        utilizador.setTipoAutenticacao(new CodDesc());
        utilizador.getTipoAutenticacao().setCodigo(Constants.TIPO_CERT_CONTRIBUINTE);
        utilizador.setId(new Long(nifUser.getDbID()));

        return utilizador;
    }
    
    public static Utilizador encodeCertificadoToUtilizador(Certificado certificado) {

        Utilizador utilizador = new Utilizador();
        utilizador.setUsername(certificado.getDocumentoUtilizador());
        utilizador.setNome((certificado.getNomeUtilizador() == null) ? "N/D" : certificado.getNomeUtilizador());
        utilizador.setTipoAutenticacao(new CodDesc());
        utilizador.getTipoAutenticacao().setCodigo(Utils.encodeTipoCertificado(certificado.getTipo()));
        utilizador.setId(new Long(certificado.getDbID()));

        return utilizador;
    }
    
    public static String decodeTipoPedido(Long codigo) {
        if (Constants.TIPO_ALTERACAOLOCACAO_PR == codigo) {
            return Constants.TIPO_ALTERACAOLOCACAO;
        } else if (Constants.TIPO_ALTERACAONOME_MORADA_PR == codigo) {
            return Constants.TIPO_ALTERACAONOME_MORADA;
        } else if (Constants.TIPO_APREENSAO_PR == codigo) {
            return Constants.TIPO_APREENSAO;
        } else if (Constants.TIPO_CANCELAMENTOHIPOTECA_PR == codigo) {
            return Constants.TIPO_CANCELAMENTOHIPOTECA;
        } else if (Constants.TIPO_CANCELAMENTOMATRICULA_PR == codigo) {
            return Constants.TIPO_CANCELAMENTOMATRICULA;
        } else if (Constants.TIPO_CANCELAMENTOPENHORA_PR == codigo) {
            return Constants.TIPO_CANCELAMENTOPENHORA;
        } else if (Constants.TIPO_CANCELAMENTOREGISTOACCAO_PR == codigo) {
            return Constants.TIPO_CANCELAMENTOREGISTOACCAO;
        } else if (Constants.TIPO_CERTIDAOONLINE_PR == codigo) {
            return Constants.TIPO_CERTIDAOONLINE;
        } else if (Constants.TIPO_COMPRAVENDA_PR == codigo) {
            return Constants.TIPO_COMPRAVENDA;
        } else if (Constants.TIPO_RESERVA_PR == codigo) {
            return Constants.TIPO_RESERVA;
        } else if (Constants.TIPO_DECISAOJUDICIAL_PR == codigo) {
            return Constants.TIPO_DECISAOJUDICIAL;
        } else if (Constants.TIPO_EXTINCAOLOCACAO_PR == codigo) {
            return Constants.TIPO_EXTINCAOLOCACAO;
        } else if (Constants.TIPO_EXTINCAORESERVA_PR == codigo) {
            return Constants.TIPO_EXTINCAORESERVA;
        } else if (Constants.TIPO_HIPOTECAJUDICIAL_PR == codigo) {
            return Constants.TIPO_HIPOTECAJUDICIAL;
        } else if (Constants.TIPO_HIPOTECALEGAL_PR == codigo) {
            return Constants.TIPO_HIPOTECALEGAL;
        } else if (Constants.TIPO_HIPOTECAVOLUNTARIA_PR == codigo) {
            return Constants.TIPO_HIPOTECAVOLUNTARIA;
        } else if (Constants.TIPO_LOCACAO_PR == codigo) {
            return Constants.TIPO_LOCACAO;
        } else if (Constants.TIPO_PENHORA_PR == codigo) {
            return Constants.TIPO_PENHORA;
        } else if (Constants.TIPO_REGISTOACCAO_PR == codigo) {
            return Constants.TIPO_REGISTOACCAO;
        } else if (Constants.TIPO_REGISTOINICIAL_PR == codigo) {
            return Constants.TIPO_REGISTOINICIAL;
        } else if (Constants.TIPO_SEGUNDAVIAMATRICULA_PR == codigo) {
            return Constants.TIPO_SEGUNDAVIAMATRICULA;
        } else if (Constants.TIPO_TRANSMISSAODOACAO_PR == codigo) {
            return Constants.TIPO_TRANSMISSAODOACAO;
        } else if (Constants.TIPO_TRANSMISSAOFUSAO_PR == codigo) {
            return Constants.TIPO_TRANSMISSAOFUSAO;
        } else if (Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_PR == codigo) {
            return Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR;
        } else if (Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_PR == codigo) {
            return Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO;
        } else if (Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_PR == codigo) {
            return Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO;
        } else if (Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_PR == codigo) {
            return Constants.TIPO_TRANSMISSAOPARTILHAHERANCA;
        }

        return null;
    }
    
    public static String decodeTipoAutenticacaoFromTipoCertificado(String codigo) {
        if (Constants.TIPO_CERT_ADVOGADO.equals(codigo)) {
            return Constants.TIPO_AUT_ADVOGADO;
        } else if (Constants.TIPO_CERT_NOTARIO.equals(codigo)) {
            return Constants.TIPO_AUT_NOTARIO;
        } else if (Constants.TIPO_CERT_SOLICITADOR.equals(codigo)) {
            return Constants.TIPO_AUT_SOLICITADOR;
        } else if (Constants.TIPO_CERT_CIDADAO.equals(codigo) || Constants.TIPO_CERT_CONTRIBUINTE.equals(codigo)) {
            return Constants.TIPO_AUT_CIDADAO;
        } else if (Constants.TIPO_CERT_REVENDEDOR.equals(codigo)) {
            return Constants.TIPO_AUT_REVENDEDOR;
        }
        return "";
    }
    
    public static Integer encodeEstadoNotificacao(String codigo) {
        if (Constants.EST_NOTIF_POR_EXPEDIR.equals(codigo)) {
            return 4;
        } else if(Constants.EST_NOTIF_EXPEDIDA_AGUARDA_CONF.equals(codigo)){
            return 5;
        }else if(Constants.EST_NOTIF_EXPEDIDA_RECECAO_CONF.equals(codigo)){
            return 6;
        }else if(Constants.EST_NOTIF_EXPEDIDA.equals(codigo)){
            return 7;
        }else
            return 10;
    }
}
