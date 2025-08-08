package novabase.itij.autoonline;

import application.properties.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;

import pt.mj.igfej.schemas.data.catalogo.Artigo;
import pt.mj.igfej.schemas.data.catalogo.Ato;
import pt.mj.igfej.schemas.data.catalogo.DistribuicaoReceita;
import pt.mj.igfej.schemas.data.catalogo.EntidadeDestinataria;
import pt.mj.igfej.schemas.data.catalogo.EntradaFicha;
import pt.mj.igfej.schemas.data.catalogo.InformacaoAto;
import pt.mj.igfej.schemas.data.catalogo.ListaArtigo;
import pt.mj.igfej.schemas.data.catalogo.ListaDistribuicaoReceita;
import pt.mj.igfej.schemas.data.catalogo.ListaEntradaFicha;
import pt.mj.igfej.schemas.data.catalogo.ListaInformacaoAto;
import pt.mj.igfej.schemas.data.catalogo.ListaQualificacao;
import pt.mj.igfej.schemas.data.catalogo.Qualificacao;
import pt.mj.igfej.schemas.data.documento.ListaTipoDocumento;
import pt.mj.igfej.schemas.data.documento.TipoDocumento;
import pt.mj.igfej.schemas.data.generico.CodDesc;
import pt.mj.igfej.schemas.data.generico.PeriodoVigencia;
import pt.mj.igfej.schemas.services.pr.requisicao.WsSrvPRRequisicaoStub;

public class MapperStubToDataRequisicao {

    public static List<VoPedidosRegisto> decodeRequisicao(WsSrvPRRequisicaoStub.Requisicao requisicao) {
        
        if (requisicao == null || requisicao.getListaPedido() == null || requisicao.getListaPedido().getPedido() == null) {
            return null;
        }
        
        List<VoPedidosRegisto> pedidos = encodeLstVoPedidosRegistoFromArrayPedido(requisicao.getListaPedido().getPedido(), requisicao);
        
        return pedidos;
    }
    
    public static List<VoPedidosRegisto> encodeLstVoPedidosRegistoFromArrayPedido(WsSrvPRRequisicaoStub.Pedido[] pedidos, WsSrvPRRequisicaoStub.Requisicao requisicao) {
        
        if (pedidos == null || pedidos.length == 0) {
            return null;
        }
        
        List<VoPedidosRegisto> result = new ArrayList<VoPedidosRegisto>();
        
        int rentacarIndex = -1;

        // verificar se estamos a receber algum pedido rentacar
        for (int i = 0; i < pedidos.length; i++) {
            if (pedidos[i].getListaAto() != null && pedidos[i].getListaAto().getAto()[0] != null &&
                Constants.TIPO_RENTACAR_PR == pedidos[i].getListaAto().getAto()[0].getId()) {
                    rentacarIndex = i;
                    continue;
            }
        }
        
        for (int i = 0; i < pedidos.length; i++) {

            // não criar o pedido referente ao rentacar
            if (rentacarIndex == i) {
                continue;
            }

            VoPedidosRegisto voPedido = encodeVoPedidosRegistoFromPedido(pedidos[i]);
            voPedido.setIdPedido(pedidos[i].getId());
            voPedido.setNumPedido(pedidos[i].getNumero());
            voPedido.setDataPedido(requisicao.getData().getTime());
            voPedido.setIdRequisicao(requisicao.getId());
            voPedido.setDataPagamento(getDataPagamento(requisicao));
            voPedido.setDataPublicacao(voPedido.getDataApresentacao());
            if(pedidos[i] != null ){
                if(pedidos[i].getListaAto() != null && pedidos[i].getListaAto().getAto() != null 
                 && pedidos[i].getListaAto().getAto()[0] != null && pedidos[i].getListaAto().getAto()[0].getDesignacao() != null){
//                    voPedido.setTipoPedido(EncodeDecodeUtils.decodeTipoPedido(pedidos[i].getListaAto().getAto()[0].getId()));
                    if(pedidos[i].getCodigoAtoOnline() != null && pedidos[i].getCodigoAtoOnline().getCodigo() != null)
                        voPedido.setTipoPedido(pedidos[i].getCodigoAtoOnline().getCodigo());
                }
                if(pedidos[i].getServico() != null){
                    voPedido.setConservatoriaArquivo(pedidos[i].getServico().getNome());
                }
            }
            if (rentacarIndex >= 0) {
                voPedido.setRentacar(Constants.SIM);
            }
            
            result.add(voPedido);
        }
        return result;
    }
    
    private static Date getDataPagamento(WsSrvPRRequisicaoStub.Requisicao requisicao) {
        
        if(requisicao.getListaMeioPagamento() != null && requisicao.getListaMeioPagamento().getMeioPagamento().length > 0)
            return requisicao.getListaMeioPagamento().getMeioPagamento()[0].getDocumentoContabilistico().getReferenciaMultibanco().getDataPagamento().getTime();
    
            return null;
    }
    
    public static VoPedidosRegisto encodeVoPedidosRegistoFromPedido(WsSrvPRRequisicaoStub.Pedido pedido) {
        
        VoPedidosRegisto vo = new VoPedidosRegisto();
        
        vo.setEstado(EncodeDecodeUtils.decodeEstadoPedido(pedido.getEstado().getCodigo()));
        vo.setConfirmacaoOnline(decodeConfirmacaoOnline(pedido.getConfirmacaoOnline()));
        
        vo.setComentarios(pedido.getObservacoes());
        
        WsSrvPRRequisicaoStub.Conta c = pedido.getConta();
        
        if (c != null) {
            setVoPedidosRegistoFromConta(vo, c);
        }
        
        if (pedido.getListaEntidade() != null && pedido.getListaEntidade().getEntidade() != null && pedido.getListaEntidade().getEntidade().length > 0) {
            WsSrvPRRequisicaoStub.Veiculo v = (WsSrvPRRequisicaoStub.Veiculo) pedido.getListaEntidade().getEntidade()[0];
            setVoPedidosRegistoFromVeiculo(vo, v);
        }
        
        if (pedido.getData() != null) {
            vo.setDataEstado(pedido.getData().getTime());
        }
        
        if (pedido.getApresentacao() != null) {
            String numero = pedido.getApresentacao().getNumero();
            if (numero != null) {
                vo.setNumApresentacao(new Integer(numero));
            }
            Calendar cal = pedido.getApresentacao().getData();
            if (cal != null) {
                vo.setDataApresentacao(cal.getTime());
            }
        }
        
        if (pedido.getListaAto() != null && pedido.getListaAto().getAto() != null && pedido.getListaAto().getAto().length > 0) {
            WsSrvPRRequisicaoStub.Ato a = (WsSrvPRRequisicaoStub.Ato) pedido.getListaAto().getAto()[0];
            
            if(pedido.getCodigoAtoOnline() != null)
                vo.setTipoPedido(pedido.getCodigoAtoOnline().getCodigo());
            
            if (a.getListaInformacaoAto() != null) {
                WsSrvPRRequisicaoStub.InformacaoAto[] infoAto = a.getListaInformacaoAto().getInformacaoAto();
                setVoPedidosRegistoFromArrayInformacaoAto(vo, infoAto);
            }
        }
        
        if (pedido.getListaIntervenientePedido() != null && pedido.getListaIntervenientePedido().getIntervenientePedido() != null && pedido.getListaIntervenientePedido().getIntervenientePedido().length > 0) {
            WsSrvPRRequisicaoStub.IntervenientePedido[] intervenientesPedido = pedido.getListaIntervenientePedido().getIntervenientePedido();
            List<VoIntervenientes> lstVoInterv = encodeLstVoIntervenientesFromArrayIntervenientePedido(intervenientesPedido);
            vo.setIntervenientes(lstVoInterv);
        }
        
        if (pedido.getListaPedidoDocumento() != null && pedido.getListaPedidoDocumento().getPedidoDocumento() != null && pedido.getListaPedidoDocumento().getPedidoDocumento().length > 0) {
            WsSrvPRRequisicaoStub.PedidoDocumento[] documentos = pedido.getListaPedidoDocumento().getPedidoDocumento();
            List<VoDocumentos> lstVoDocumentos = encodeLstVoDocumentosFromArrayPedidoDocumento(documentos);
            if (lstVoDocumentos != null) {
                vo.setDocumentos(lstVoDocumentos);
            }
        }
        
        return vo;
    }
    
    private static String decodeConfirmacaoOnline(String codigo) {
        if (Constants.NAO.equals(codigo)) {
            return Constants.APROVACAO_SEM;
        } else if (Constants.SIM.equals(codigo)) {
            return Constants.APROVACAO_COM;
        }
        
        return null;
    }
    
    public static VoPedidosRegisto setVoPedidosRegistoFromConta(VoPedidosRegisto pedido, WsSrvPRRequisicaoStub.Conta conta) {
        pedido.setIsencaoPagamento(conta.getIsento());
        pedido.setValor(conta.getValorEmolumento().doubleValue());
        pedido.setValorTotal(conta.getValorPagar().doubleValue());
        pedido.setValorAgravamento(conta.getValorAgravamento().doubleValue());
        pedido.setValorReducao(conta.getValorReducao().doubleValue());
        pedido.setValorImpostoSelo(conta.getValorImposto().doubleValue());
        pedido.setListaArtigo(mapperWsSrvPRRequesitoStubListaArtigoToData(conta.getListaArtigo()));
        pedido.setNumConta((int) conta.getNumero());
        
        if (Constants.SIM.equals(conta.getGratuito())) {
            pedido.setEstado(Constants.PAGO);
        }
        return pedido;
    }
    
    public static ListaArtigo mapperWsSrvPRRequesitoStubListaArtigoToData(WsSrvPRRequisicaoStub.ListaArtigo wsLista) {
        if (wsLista == null) {
            return null;
        }
        
        ListaArtigo lista = new ListaArtigo();
        lista.setTotalElementos(wsLista.getTotalElementos());
        
        for (int x = 0; x < wsLista.getTotalElementos(); x++) {
            WsSrvPRRequisicaoStub.Artigo a = wsLista.getArtigo()[x];
            Artigo la = new Artigo();
            la.setArtigo(a.getArtigo());
            if (a.getAto() != null) {
                Ato ato = new Ato();
                ato.setAtoIdResultante(a.getAto().getAtoIdResultante());
                ato.setCodigo(a.getAto().getCodigo());
                ato.setDesignacao(a.getAto().getDesignacao());
                ato.setEmiteDua(a.getAto().getEmiteDua());
                ato.setGeraApresentacao(a.getAto().getGeraApresentacao());
                ato.setId(a.getAto().getId());
                ato.setPrazoCaducidade(a.getAto().getPrazoCaducidade());
                ato.setRegistoFicha(a.getAto().getRegistoFicha());
                ato.setRegistoPorDeposito(a.getAto().getRegistoPorDeposito());
                ato.setTipo(a.getAto().getTipo());
                ato.setTipoCaducidade(a.getAto().getTipoCaducidade());
                ato.setTipoSequenciaNumeracao(a.getAto().getTipoSequenciaNumeracao());
                ato.setTratamentoImediato(a.getAto().getTratamentoImediato());
                ato.setUrgente(a.getAto().getUrgente());
                la.setAto(ato);
            }
            if (a.getCategoria() != null) {
                CodDesc cat = new CodDesc(a.getCategoria().getCodigo(), a.getCategoria().getDesignacao());
                la.setCategoria(cat);
            }
            la.setDependente(a.getDependente());
            la.setDesignacao(a.getDesignacao());
            la.setDiplomaLegal(a.getDiplomaLegal());
            la.setId(a.getId());
            la.setLimiteInferior(a.getLimiteInferior());
            la.setLimiteSuperior(a.getLimiteSuperior());
            la.setListaArtigo(ListaArtigoStubToData(a.getListaArtigo()));
            if (a.getListaDistribuicaoReceita() != null && a.getListaDistribuicaoReceita().getTotalElementos() > 0) {
                ListaDistribuicaoReceita ldr = new ListaDistribuicaoReceita();
                ldr.setTotalElementos(a.getListaDistribuicaoReceita().getTotalElementos());
                
                for (int i = 0; i < a.getListaDistribuicaoReceita().getTotalElementos(); i++) {
                    DistribuicaoReceita dr = new DistribuicaoReceita();
                    dr.setId(a.getListaDistribuicaoReceita().getDistribuicaoReceita()[i].getId());
                    PeriodoVigencia pv = new PeriodoVigencia(a.getPeriodoVigencia().getDataInicio(), a.getPeriodoVigencia().getDataFim());
                    dr.setPeriodoVigencia(pv);
                    dr.setValorFixo(a.getListaDistribuicaoReceita().getDistribuicaoReceita()[i].getValorFixo());
                    dr.setValorPercentagem(a.getListaDistribuicaoReceita().getDistribuicaoReceita()[i].getValorPercentagem());
                    ldr.setDistribuicaoReceita(i, dr);
                }
                la.setListaDistribuicaoReceita(ldr);
                
                if (a.getPeriodoVigencia() != null) {
                    la.setPeriodoVigencia(new PeriodoVigencia(a.getPeriodoVigencia().getDataInicio(), a.getPeriodoVigencia().getDataFim()));
                }
                la.setPrioridadeReceita(a.getPrioridadeReceita());
                la.setValorEditavel(a.getValorEditavel());
                la.setValorFixo(a.getValorFixo());
                la.setValorPercentual(a.getValorPercentual());
                lista.setArtigo(x, la);
            }
        }
        
        return lista;
    }
    
    
    public static ListaArtigo ListaArtigoStubToData(WsSrvPRRequisicaoStub.ListaArtigo l) {
        if (l == null || l.getArtigo() == null) {
            return null;
        }

        ListaArtigo result = new ListaArtigo();
        result.setArtigo(new Artigo[l.getArtigo().length]);
        int i = 0;
        for (WsSrvPRRequisicaoStub.Artigo e : l.getArtigo()) {
            result.setArtigo(i, ArtigoStubToData(e)); 
            i++;
        }
        return result;
    }
    
    public static VoPedidosRegisto setVoPedidosRegistoFromVeiculo(VoPedidosRegisto pedido, WsSrvPRRequisicaoStub.Veiculo veiculo) {
        pedido.setIdMatricula(veiculo.getId());
        pedido.setMatricula(veiculo.getMatricula());
        pedido.setMarca(veiculo.getMarca());
        pedido.setNumQuadro(veiculo.getNumeroQuadro());
        pedido.setDataNegocio(veiculo.getDataMatricula() == null ? null : veiculo.getDataMatricula().getTime());
        pedido.setTipoVeiculo(veiculo.getTipificacao());
        return pedido;
    }
    
    private static void setVoPedidosRegistoFromArrayInformacaoAto(VoPedidosRegisto vo, WsSrvPRRequisicaoStub.InformacaoAto[] infoAto) {
        if (infoAto == null) {
            return;
        }
        
        for (int i = 0; i < infoAto.length; i++) {
            setVoPedidosRegistoFromArrayInformacaoAto(vo, infoAto[i]);
        }
        
    }
    
    private static void setVoPedidosRegistoFromArrayInformacaoAto(VoPedidosRegisto vo, WsSrvPRRequisicaoStub.InformacaoAto informacaoAto) {
        String codigo = informacaoAto.getDesignacao();
        String valor = informacaoAto.getValor();
        
        if (Constants.DATA_CONFIRMACAO.equals(codigo)) {
            vo.setDataConfirmacao(valor);
        } else if (Constants.DATA_NEGOCIO.equals(codigo)) {
            vo.setDataNegocio(valor);
            vo.setDataAA(valor);
        } else if (Constants.DESCRITIVO_TRIBUNAL.equals(codigo)) {
            vo.setDescritivoTribunal(valor);
        } else if (Constants.N_PROCESSO.equals(codigo)) {
            vo.setNProcesso(valor);
        } else if (Constants.RENTACAR.equals(codigo)) {
            vo.setRentacar(valor);
        } else if (Constants.QUANTIA_RESERVA.equals(codigo)) {
            vo.setQuantiaReserva(Double.parseDouble(valor));
        } else if (Constants.CLAUSULAPENAL_RESERVA.equals(codigo)) {
            vo.setClausulapenalReserva(Double.parseDouble(valor));
        } else if (Constants.DATA_INICIO_LOCACAO.equals(codigo)) {
            vo.setDataInicioLocacao(valor);
        } else if (Constants.DATA_FIM_LOCACAO.equals(codigo)) {
            vo.setDataFimLocacao(valor);
        } else if (Constants.DATA_CONTRATO.equals(codigo)) {
            vo.setDataContrato(valor);
        } else if (Constants.NUM_APRESENTACAO_REGISTO.equals(codigo)) {
            vo.setNumApresentacaoRegisto(Integer.parseInt(valor));
        } else if (Constants.DATA_APRESENTACAO_REGISTO.equals(codigo)) {
            vo.setDataApresentacaoRegisto(valor);
        } else if (Constants.NOME_ANTERIOR.equals(codigo)) {
            vo.setNomeAnterior(valor);
        } else if (Constants.QUANTIA_HPA.equals(codigo)) {
            vo.setQuantiaHpa(Double.parseDouble(valor));
        } else if (Constants.MOTIVO_SEGUNDA_VIA.equals(codigo)) {
            vo.setMotivoSegundaVia(valor);
        } else if (Constants.DATA_AA.equals(codigo)) {
            vo.setDataAA(valor);
        }
    }
    
    private static List<VoIntervenientes> encodeLstVoIntervenientesFromArrayIntervenientePedido(WsSrvPRRequisicaoStub.IntervenientePedido[] intervenientesPedido) {
        
        if (intervenientesPedido == null || intervenientesPedido.length == 0) {
            return null;
        }
        
        List<VoIntervenientes> lstVoInterv = new ArrayList<VoIntervenientes>();
        
        for (int i = 0; i < intervenientesPedido.length; i++) {
            lstVoInterv.add(encodeVoIntervenientesFromInterPedido(intervenientesPedido[i]));
        }
        
        return lstVoInterv;
    }
    
    private static VoIntervenientes encodeVoIntervenientesFromInterPedido(WsSrvPRRequisicaoStub.IntervenientePedido intervenientePedido) {
        VoIntervenientes voIntervenientes = new VoIntervenientes();
        
        voIntervenientes.setNome(intervenientePedido.getNome());
        
        voIntervenientes.setDataEmissao(intervenientePedido.getDataEmissaoDocumento() == null ? null : intervenientePedido.getDataEmissaoDocumento().getTime());
        voIntervenientes.setEntidadeEmitente(intervenientePedido.getEntidadeEmissoraDocumento());
        
        WsSrvPRRequisicaoStub.Contatos contatos = intervenientePedido.getContatos();
        if (contatos != null) {
            voIntervenientes.setEmail(contatos.getEmail());
            voIntervenientes.setTelefone(contatos.getTelemovel());
        }
        
        if (!Utils.NullOrEmpty(intervenientePedido.getBi())) {
            voIntervenientes.setDocId(Constants.DOC_BI);
            voIntervenientes.setNumDocId(intervenientePedido.getBi());
            voIntervenientes.setNif(String.valueOf(intervenientePedido.getNif_nipc()));
        } else {
            voIntervenientes.setDocId(Constants.DOC_PC);
            voIntervenientes.setNumDocId(String.valueOf(intervenientePedido.getNif_nipc()));
            
        }
        
        WsSrvPRRequisicaoStub.Identificacao identificacao = intervenientePedido.getIdentificacao();
        if (intervenientePedido.getIdentificacao() != null) {
            voIntervenientes.setNumDocId(identificacao.getNumero());
            String codTipo = identificacao.getTipo().getCodigo();
            String tipo = EncodeDecodeUtils.decodeTipoDocumentoIdentificacao(codTipo);
            int tipoInt = Integer.parseInt(tipo);
            
            if (Constants.DOC_CEDULA_PROF_ADVOGADO_PR.equals(codTipo)
                    || Constants.DOC_CEDULA_PROF_SOLICITADOR_PR.equals(codTipo)
                    || Constants.DOC_CEDULA_PROF_NOTARIO_PR.equals(codTipo)) {
                voIntervenientes.setDocId(tipoInt);
            } else {
                voIntervenientes.setDocId(Constants.DOC_OUTRO);
                voIntervenientes.setOutroDocId(tipoInt);
            }
        }
        
        if (intervenientePedido.getListaEstabelecimento() != null && intervenientePedido.getListaEstabelecimento().getEstabelecimento() != null && intervenientePedido.getListaEstabelecimento().getEstabelecimento().length > 0) {
            WsSrvPRRequisicaoStub.Estabelecimento estabelecimento = intervenientePedido.getListaEstabelecimento().getEstabelecimento()[0];
            setVoIntervenientesFromEstabelecimento(voIntervenientes, estabelecimento);
        }
        
        voIntervenientes.setMaiorMenor(decodeMenorIdade(intervenientePedido.getMenorIdade()));
        voIntervenientes.setQualidade(intervenientePedido.getTipoSujeito().getCodigo());
        
        return voIntervenientes;
    }
    
    private static VoIntervenientes setVoIntervenientesFromEstabelecimento(VoIntervenientes voInterveniente, WsSrvPRRequisicaoStub.Estabelecimento estabelecimento) {
        WsSrvPRRequisicaoStub.Morada morada = estabelecimento.getMorada();
        if (morada == null) {
            return null;
        }
        
        voInterveniente.setMorada(morada.getDesignacaoArteria());
        voInterveniente.setCodigoPostal4(morada.getCodigoPostal().getCodigo4());
        voInterveniente.setCodigoPostal3(morada.getCodigoPostal().getCodigo3());
        voInterveniente.setLocalidade(morada.getCodigoPostal().getLocalidadePostal());
        
        return voInterveniente;
    }
    
    private static String decodeMenorIdade(String codigo) {
        if (Constants.NAO.equals(codigo)) {
            return Constants.MAIOR_IDADE;
        } else if (Constants.SIM.equals(codigo)) {
            return Constants.MENOR_IDADE;
        }
        
        return null;
    }
    
    private static List<VoDocumentos> encodeLstVoDocumentosFromArrayPedidoDocumento(WsSrvPRRequisicaoStub.PedidoDocumento[] documentos) {
        if (documentos == null || documentos.length == 0) {
            return null;
        }
        
        List<VoDocumentos> lstVoDocumentos = new ArrayList<VoDocumentos>();
        
        for (int i = 0; i < documentos.length; i++) {
            if (Utils.NullOrEmpty(documentos[i].getCodigoCertidao())) {
                lstVoDocumentos.add(encodeVoDocumentosFromPedidoDocumento(documentos[i]));
            }
        }
        
        if (lstVoDocumentos.size() > 0) {
            return lstVoDocumentos;
        } else {
            return null;
        }
    }
    
    private static VoDocumentos encodeVoDocumentosFromPedidoDocumento(WsSrvPRRequisicaoStub.PedidoDocumento pedidoDocumento) {
        VoDocumentos voDocumento = new VoDocumentos();
        
        WsSrvPRRequisicaoStub.Documento documento = pedidoDocumento.getDocumento();
        if (documento != null) {
            voDocumento.setNome(documento.getNome());
            voDocumento.setIdFilenet(documento.getIdFilenet());
            voDocumento.setTipoDocumento(mapperWsSrvPRRequisicaoDocumentoToData(documento.getTipoDocumento()));
        }
        
        voDocumento.setEstado(Constants.ESTADO_DOC_NOVO);
        return voDocumento;
    }
    
    public static TipoDocumento mapperWsSrvPRRequisicaoDocumentoToData(WsSrvPRRequisicaoStub.TipoDocumento wsDocumento) {
        TipoDocumento result = new TipoDocumento();
        result.setArquivoDigital(wsDocumento.getArquivoDigital());
        result.setAtivo(wsDocumento.getAtivo());
        result.setCodigo(wsDocumento.getCodigo());
        result.setContextoEmissao(wsDocumento.getContextoEmissao());
        result.setDesignacao(wsDocumento.getDesignacao());
        result.setId(wsDocumento.getId());
        result.setObrigatorio(wsDocumento.getObrigatorio());
        result.setPeriodoVigencia(new PeriodoVigencia(wsDocumento.getPeriodoVigencia().getDataInicio(), wsDocumento.getPeriodoVigencia().getDataFim()));
        result.setReceberEmitir(wsDocumento.getReceberEmitir());
        return result;
    }
    
    
    public static ListaDistribuicaoReceita ListaDistribuicaoReceitaStubToData(WsSrvPRRequisicaoStub.ListaDistribuicaoReceita l) {
        if (l == null || l.getDistribuicaoReceita() == null) {
            return null;
        }

        int i = 0;
        ListaDistribuicaoReceita result = new ListaDistribuicaoReceita();
        for (WsSrvPRRequisicaoStub.DistribuicaoReceita e : l.getDistribuicaoReceita()) {
            result.setDistribuicaoReceita(i,DistribuicaoReceitaStubToData(e));
            i++;
        }
        return result;
    }
    
    public static DistribuicaoReceita DistribuicaoReceitaStubToData(WsSrvPRRequisicaoStub.DistribuicaoReceita e) {
        if (e == null) {
            return null;
        }

        DistribuicaoReceita result = new DistribuicaoReceita();
        result.setArtigo(ArtigoStubToData(e.getArtigo()));
        result.setEntidadeDestinataria(EntidadeDestinatariaStubToData(e.getEntidadeDestinataria()));
        result.setId(e.getId());
        result.setPeriodoVigencia(PeriodoVigenciaStubToData(e.getPeriodoVigencia()));
        result.setValorFixo(e.getValorFixo());
        result.setValorPercentagem(e.getValorPercentagem());
        return result;
    }
    
    public static PeriodoVigencia PeriodoVigenciaStubToData(WsSrvPRRequisicaoStub.PeriodoVigencia p) {
        if (p == null) {
            return null;
        }

        PeriodoVigencia result = new PeriodoVigencia();
        result.setDataInicio(p.getDataInicio());
        result.setDataFim(p.getDataFim());
        return result;
    }
    
    public static EntidadeDestinataria EntidadeDestinatariaStubToData(WsSrvPRRequisicaoStub.EntidadeDestinataria e) {
        if (e == null) {
            return null;
        }

        EntidadeDestinataria result = new EntidadeDestinataria();
        result.setAbreviatura(e.getAbreviatura());
        result.setDenominacao(e.getDenominacao());
        result.setNipc(e.getNipc());
        result.setPeriodoVigencia(PeriodoVigenciaStubToData(e.getPeriodoVigencia()));
        return result;
    }

    public static Artigo ArtigoStubToData(WsSrvPRRequisicaoStub.Artigo e) {
        if (e == null) {
            return null;
        }

        Artigo result = new Artigo();
        result.setArtigo(e.getArtigo());
        result.setAto(AtoStubToData(e.getAto()));
        result.setCategoria(CodDescStubToData(e.getCategoria()));
        result.setDependente(e.getDependente());
        result.setDesignacao(e.getDesignacao());
        result.setDiplomaLegal(e.getDiplomaLegal());
        result.setId(e.getId());
        result.setLimiteInferior(e.getLimiteInferior());
        result.setLimiteSuperior(e.getLimiteSuperior());
        result.setListaArtigo(ListaArtigoStubToData(e.getListaArtigo()));
        result.setListaDistribuicaoReceita(ListaDistribuicaoReceitaStubToData(e.getListaDistribuicaoReceita()));
        result.setPeriodoVigencia(PeriodoVigenciaStubToData(e.getPeriodoVigencia()));
        result.setPrioridadeReceita(e.getPrioridadeReceita());
        result.setValorEditavel(e.getValorEditavel());
        result.setValorFixo(e.getValorFixo());
        result.setValorPercentual(e.getValorPercentual());
        return result;
    }
    
    public static Ato AtoStubToData(WsSrvPRRequisicaoStub.Ato a) {
        if (a == null) {
            return null;
        }

        Ato result = new Ato();
        result.setAtoIdResultante(a.getAtoIdResultante());
        result.setCodigo(a.getCodigo());
        result.setDesignacao(a.getDesignacao());
        result.setEmiteDua(a.getEmiteDua());
        result.setGeraApresentacao(a.getGeraApresentacao());
        if(a.getGrupo() != null){
            result.setGrupo(AtoStubToData(a.getGrupo()));
        }
        result.setId(a.getId());
        result.setIncidenciaFicha(CodDescStubToData(a.getIncidenciaFicha()));
        result.setListaArtigo(ListaArtigoStubToData(a.getListaArtigo()));
        result.setListaInformacaoAto(ListaInformacaoAtoStubToData(a.getListaInformacaoAto()));
        result.setListaQualificacao(ListaQualificacaoStubToData(a.getListaQualificacao()));
        result.setListaTipoDocumento(ListaTipoDocumentoStubToData(a.getListaTipoDocumento()));
        result.setNumeroIntervenientes(a.getNumeroIntervenientes());
        result.setOnusEncargo(a.getOnusEncargo());
        result.setPeriodoVigencia(PeriodoVigenciaStubToData(a.getPeriodoVigencia()));
        result.setPluralidadeObjetos(a.getPluralidadeObjetos());
        result.setPrazoCaducidade(a.getPrazoCaducidade());
        result.setRegistoFicha(a.getRegistoFicha());
        result.setRegistoPorDeposito(a.getRegistoPorDeposito());
        result.setTipo(a.getTipo());
        result.setTipoCaducidade(a.getTipoCaducidade());
        result.setTipoSequenciaNumeracao(a.getTipoSequenciaNumeracao());        
                
        return result;
    }
    
    public static ListaTipoDocumento ListaTipoDocumentoStubToData(WsSrvPRRequisicaoStub.ListaTipoDocumento l) {
        if (l == null || l.getTipoDocumento() == null) {
            return null;
        }
        int i = 0;
        ListaTipoDocumento result = new ListaTipoDocumento();
        result.setTipoDocumento(new TipoDocumento[l.getTipoDocumento().length]);
        for (WsSrvPRRequisicaoStub.TipoDocumento e : l.getTipoDocumento()) {
            result.setTipoDocumento(i, TipoDocumentoStubToData(e));
            i++;
        }
        return result;
    }
    
    public static TipoDocumento TipoDocumentoStubToData(WsSrvPRRequisicaoStub.TipoDocumento e) {
        if (e == null) {
            return null;
        }

        TipoDocumento result = new TipoDocumento();
        result.setArquivoDigital(e.getArquivoDigital());
        result.setAtivo(e.getAtivo());
        result.setCodigo(e.getCodigo());
        result.setContextoEmissao(e.getContextoEmissao());
        result.setDesignacao(e.getDesignacao());
        result.setId(e.getId());
        result.setObrigatorio(e.getObrigatorio());
        result.setPeriodoVigencia(PeriodoVigenciaStubToData(e.getPeriodoVigencia()));
        result.setReceberEmitir(e.getReceberEmitir());
//        result.setRegistoFicha(e.get);
        return result;
    }  
    
    public static ListaQualificacao ListaQualificacaoStubToData(WsSrvPRRequisicaoStub.ListaQualificacao l) {
        if (l == null || l.getQualificacao() == null) {
            return null;
        }
        int i = 0;
        ListaQualificacao result = new ListaQualificacao();
        for (WsSrvPRRequisicaoStub.Qualificacao e : l.getQualificacao()) {
            result.setQualificacao(i,QualificacaoStubToData(e));
            i++;
        }
        return result;
    }   
    
    public static Qualificacao QualificacaoStubToData(WsSrvPRRequisicaoStub.Qualificacao e) {
        if (e == null) {
            return null;
        }

        Qualificacao result = new Qualificacao();
        result.setAtoId(e.getAtoId());
        result.setCodigo(e.getCodigo());
        result.setDesignacao(e.getDesignacao());
        result.setId(e.getId());
        result.setListaEntradaFicha(ListaEntradaFichaStubToData(e.getListaEntradaFicha()));
        return result;
    }
    
    public static ListaEntradaFicha ListaEntradaFichaStubToData(WsSrvPRRequisicaoStub.ListaEntradaFicha l) {
        if (l == null || l.getEntradaFicha() == null) {
            return null;
        }
        int i = 0;
        ListaEntradaFicha result = new ListaEntradaFicha();
        result.setEntradaFicha(new EntradaFicha[l.getEntradaFicha().length]);
        for (WsSrvPRRequisicaoStub.EntradaFicha e : l.getEntradaFicha()) {
            result.setEntradaFicha(i, EntradaFichaStubToData(e));
            i++;
        }
        return result;
    }  
    
    public static EntradaFicha EntradaFichaStubToData(WsSrvPRRequisicaoStub.EntradaFicha e) {
        if (e == null) {
            return null;
        }

        EntradaFicha result = new EntradaFicha();
        result.setCodigo(e.getCodigo());
        result.setDesignacao(e.getDesignacao());
        return result;
    }
    
    public static ListaInformacaoAto ListaInformacaoAtoStubToData(WsSrvPRRequisicaoStub.ListaInformacaoAto l) {
        if (l == null || l.getInformacaoAto() == null) {
            return null;
        }

        ListaInformacaoAto result = new ListaInformacaoAto();
        result.setInformacaoAto(new InformacaoAto[l.getInformacaoAto().length]);
        int i = 0;
        for (WsSrvPRRequisicaoStub.InformacaoAto e : l.getInformacaoAto()) {
            result.setInformacaoAto(i, InformacaoAtoStubToData(e));
            i++;
        }
        return result;
    }
    
    public static InformacaoAto InformacaoAtoStubToData(WsSrvPRRequisicaoStub.InformacaoAto e) {
        if (e == null) {
            return null;
        }

        InformacaoAto result = new InformacaoAto();
        result.setDesignacao(e.getDesignacao());
        result.setValor(e.getValor());
        return result;
    }
    
    public static CodDesc CodDescStubToData(WsSrvPRRequisicaoStub.CodDesc c) {
        if (c == null) {
            return null;
        }

        CodDesc result = new CodDesc();
        result.setCodigo(c.getCodigo());
        result.setDesignacao(c.getDesignacao());
        return result;
    }
    
}
