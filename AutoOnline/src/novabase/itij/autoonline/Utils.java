package novabase.itij.autoonline;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.StringReader;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpSession;
import javax.xml.parsers.DocumentBuilderFactory;

import novabase.itij.autoonline.business.BusinessCertificados;
import novabase.itij.autoonline.data.Feriados;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.dwr.Matricula;
import novabase.itij.autoonline.ws.WsServiceFactory;
import novabase.itij.autoonline.ws.matricula.AOInput;
import novabase.itij.autoonline.ws.matricula.AOInputE;
import novabase.itij.autoonline.ws.matricula.AOOutput;
import novabase.itij.autoonline.ws.matricula.WsRAJA_Service;
import novabase.itij.autoonline.ws.proprietario.ArgRaValidaProprietario;
import novabase.itij.autoonline.ws.proprietario.AuditoriaType;
import novabase.itij.autoonline.ws.proprietario.RAValidaProprietario;
import novabase.itij.autoonline.ws.proprietario.RAValidaProprietarioResponse;
import novabase.itij.autoonline.ws.proprietario.Texto160;
import novabase.itij.autoonline.ws.proprietario.Texto9;
import novabase.itij.autoonline.ws.proprietario.TipoIdProprietario;
import novabase.itij.autoonline.ws.proprietario.TipoOutput;
import novabase.itij.autoonline.ws.proprietario.WsRAValidaProprietarioVeiculo_Service;
import novabase.itij.autoonline.ws.reginicial.ArgRAValidaRegistoInicial;
import novabase.itij.autoonline.ws.reginicial.DadosPesquisa;
import novabase.itij.autoonline.ws.reginicial.RAValidaRegistoInicial;
import novabase.itij.autoonline.ws.reginicial.RAValidaRegistoInicialResponse;
import novabase.itij.autoonline.ws.reginicial.WsRAValidaRegistoInicial_Service;
import novabase.itij.autoonline.ws.valmatricula.ArgRAValMatriculaObtImposto;
import novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto;
import novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse;
import novabase.itij.autoonline.ws.valmatricula.WsRAValMatriculaObtImposto_Service;

import org.apache.axis2.AxisFault;
import org.apache.log4j.Logger;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

import pt.mj.registoautomovel.ws.AuthToken;
import pt.mj.registoautomovel.ws.ConsultaValoresWs;
import pt.mj.registoautomovel.ws.ConsultaValoresWsService;
import pt.mj.registoautomovel.ws.DadosPagamento;
import pt.mj.registoautomovel.ws.Emolumento;
import pt.mj.registoautomovel.ws.ObtemDadosPagamentoActo;
import pt.mj.registoautomovel.ws.ObtemDadosPagamentoActoResponse;
import pt.mj.registoautomovel.ws.RegistoAutomovelRemoteException;
import pt.mj.registoautomovel.ws.Veiculo;
import pt.mj.registoautomovel.ws.VerificaDadosVeiculo;
import pt.mj.registoautomovel.ws.VerificaDadosVeiculoResponse;
import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.desencrypter.DesEncrypter;
import autoonline.exception.AutoOnlineException;
import autoonline.exception.InterruptPresentationException;
import java.text.ParseException;
import novabase.itij.autoonline.enums.VehicleType;

public class Utils {

    private static Logger logger = Logger.getLogger(Utils.class);
    //private static AppProperties props = new AppProperties();
    private static final NumberFormat nf = NumberFormat.getInstance(new Locale("PT"));

    private Utils() {
    }

    public static String parseAxisFault(AxisFault axisFault, String namespace) {
        try {
            Document XMLDoc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(axisFault.getDetail().toString())));
            return XMLDoc.getDocumentElement().getElementsByTagName(namespace).item(0).getFirstChild().getNodeValue();
        } catch (Exception e) {

        }

        return null;
    }

    /**
     * @deprecated @param value
     * @return
     */
    public static double bigDecimalToDouble(BigDecimal value) {
        if (value != null) {
            return value.doubleValue();
        }

        return 0;
    }

    /**
     * @deprecated @param value
     * @return
     */
    public static int bigDecimalToInt(BigDecimal value) {
        if (value != null) {
            return value.intValue();
        }

        return 0;
    }

    public static String formatMoneyValues(String value) {
        if (value == null) {
            return "0,00";
        }

        try {
            String tmp = nf.format(Double.parseDouble(value));

            if (tmp.indexOf(",") == -1) {
                tmp += ",00";
            }

            if (tmp.indexOf(",") == (tmp.length() - 2)) {
                tmp += "0";
            }

            return tmp;
        } catch (NumberFormatException e) {

        }

        return value;
    }

    public static String formatMoneyValues(Double value) {
        if (value == null) {
            return "0,00";
        }

        return formatMoneyValues(value.toString());
    }

//	public static String convertValueWithReducao(Double value) {
//
//		if(value == null) {
//			return "0";
//		}
//
//		return Utils.formatMoneyValues(value * Double.parseDouble(props.getPropertyValue("AO_REDUCAO")));
//	}
    
    
    public static Matricula validaMatricula(String matricula, String timestamp, VoPedidosRegisto pedido) throws AutoOnlineException {

        boolean erroTratado = false;
        try {

            AppProperties app = new AppProperties();
            VerificaDadosVeiculo parameters = new VerificaDadosVeiculo();
            String matriculaWs = matricula.trim().toUpperCase();
            if (!matriculaWs.matches(Constants.MATRICULA_REGEX)) {
                logger.error("A matricula tem um formato inválido. Matricula: " + matriculaWs);
                throw new RuntimeException();
            }
            parameters.setMatricula(matriculaWs);

            AuthToken authToken = new AuthToken();
            authToken.setUser(app.getPropertyValue("AO_USER_VALMATRICULA"));
            authToken.setPass(new DesEncrypter().decrypt(app.getPropertyValue("AO_PASS_VALMATRICULA")));

            ConsultaValoresWsService serviceVal = new ConsultaValoresWsService();
            ConsultaValoresWs consultaValoresWs = serviceVal.getConsultaValoresWsPort();
            VerificaDadosVeiculoResponse response = consultaValoresWs.verificaDadosVeiculo(parameters, authToken);

            Veiculo output = response.getReturn();

            String situacao = (output.getSituacaoMatricula() == null) ? "" : output.getSituacaoMatricula().trim();

            if (situacao.equals("")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message39");
            } else if (situacao.equals("N")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message8");
            } else if (situacao.equals("C")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message9");
            } else if (situacao.equals("S")) {
                Matricula m = new Matricula();
                m.setMatricula(output.getMatricula().trim());
                pedido.setMarca(output.getMarca().trim());
                pedido.setNumQuadro(output.getQuadro().trim());
                m.setMarca(output.getMarca().trim());
                m.setNumQuadro(output.getQuadro().trim());
                return m;
            } else {
                erroTratado = true;
                throw new AutoOnlineException("error.message10");
            }
        } catch (RegistoAutomovelRemoteException e) {
            erroTratado = true;
            String message = e.getFaultInfo().getMessage();

            if (message == null) {
                logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Matricula: " + matricula, e);
                throw new AutoOnlineException("error.message11");
            } else {
                erroTratado = true;
                logger.error("Web Service AO: Serviço temporariamente indisponível. Matricula: " + matricula + "; Erro: " + message);
                throw new AutoOnlineException("error.message39");
            }

        } catch (RuntimeException e) {
            throw new AutoOnlineException("error.message39", e);

        } catch (Exception e) {
            if (!erroTratado) {
                logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido.", e);
                throw new AutoOnlineException("error.message11");
            } else {
                throw (AutoOnlineException) e;
            }
        }
    }

    
    
    public static String validaMatricula(VoPedidosRegisto pedido, String codigoActo, String revendedor, boolean transitorio) {

        try {
            WsRAJA_Service service = WsServiceFactory.getWsMatricula();
            AppProperties props = new AppProperties();

            AOInputE inputE = new AOInputE();
            AOInput input = new AOInput();
            input.setUserID(props.getPropertyValue("AO_USER_MATRICULA"));
            input.setPassword(new DesEncrypter().decrypt(props.getPropertyValue("AO_PASS_MATRICULA")));
            novabase.itij.autoonline.ws.matricula.Matricula ma = new novabase.itij.autoonline.ws.matricula.Matricula();
            ma.setMatricula(pedido.getMatricula().toUpperCase());
            input.setMatriculaI(ma);
            input.setCodigoActo(codigoActo);
            input.setRevendedorAutorizado(revendedor);
            input.setRegimeTransitorio(transitorio);

            inputE.setAOInput(input);
            AOOutput output = service.opRAJA(inputE).getAOOutput();

            String situacao = (output.getSituacaoRegisto() == null) ? "" : output.getSituacaoRegisto().trim();

            if (situacao.equals("N")) {
                return "error.message8";
            } else if (situacao.equals("C")) {
                return "error.message9";
            } else if (situacao.equals("")) {
                pedido.setMarca(output.getMarca().trim());
                pedido.setNumQuadro(output.getQuadro().trim());
                try {
                    pedido.setValorImpostoSelo(Double.valueOf(output.getImpostoSelo().trim().replace(",", ".")));
                } catch (NumberFormatException e) {
                }
                pedido.setValor(Double.valueOf(output.getValor().trim().replace(",", ".")));

                if (codigoActo.equals(Constants.ACTO_PEDIDO_CERTIDAO)) {
                    pedido.setValorTotal(pedido.getValor());
                }
                return "";
            } else {
                return "error.message10";
            }

        } catch (AxisFault e) {

            try {
                String message = Utils.parseAxisFault(e, "tns:erro");

                if (message == null || message.length() == 0) {
                    if (Utils.isKnownException(e)) {
                        logger.error("Erro na validação da matrícula: " + pedido.getMatricula() + " | msg = " + e.getMessage());
                    } else {
                        logger.error("Erro na validação da matrícula: " + pedido.getMatricula(), e);
                    }
                    return "error.message11";
                }
                logger.error("Erro na validação da matrícula: " + pedido.getMatricula() + "; Erro: " + message);
                return "error.message39";
            } catch (Exception e1) {
                return "error.message11";
            }

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return "error.message11";
        }
    }

    public static String validaMatriculaObtemImposto(VoPedidosRegisto pedido, String codigoActo, String revendedor, boolean transitorio) {
        AppProperties app = new AppProperties();
        if ("S".equals(app.getPropertyValue("AO_USE_NEW_WS"))) {
            return obtemDadosPagamentoActo(pedido, codigoActo, revendedor);
        } else {
            return validaMatriculaObtemImpostoOld(pedido, codigoActo, revendedor, transitorio);
        }
    }

    public static String obtemDadosPagamentoActo(VoPedidosRegisto pedido, String codigoActo, String revendedor) {
        try {
            AppProperties app = new AppProperties();
            ObtemDadosPagamentoActo parameters = new ObtemDadosPagamentoActo();
            String matriculaWs = pedido.getMatricula().toUpperCase();
            if (!matriculaWs.matches(Constants.MATRICULA_REGEX)) {
                logger.error("A matrícula tem um formato inválido. Matrícula: " + matriculaWs);
                throw new RuntimeException();
            }

            parameters.setCodigoActo(codigoActo);
            parameters.setMatricula(matriculaWs);
            parameters.setFuncaoRevendedor(revendedor);

            Date data = null;
            if (pedido.getDataNegocio() != null) {
                data = pedido.getDataNegocio();
            } else if (pedido.getDataContrato() != null) {
                data = pedido.getDataContrato();
            }
            if (data != null) {
                Calendar dataFacto = Calendar.getInstance();
                dataFacto.setTime(data);
                parameters.setDataFacto(dataFacto);
            }

            AuthToken authToken = new AuthToken();
            authToken.setUser(app.getPropertyValue("AO_USER_VALMATRICULA"));
            authToken.setPass(new DesEncrypter().decrypt(app.getPropertyValue("AO_PASS_VALMATRICULA")));

            ConsultaValoresWsService serviceVal = new ConsultaValoresWsService();
            ConsultaValoresWs consultaValoresWs = serviceVal.getConsultaValoresWsPort();
            ObtemDadosPagamentoActoResponse response = consultaValoresWs.obtemDadosPagamentoActo(parameters, authToken);
            DadosPagamento output = response.getReturn();
            Veiculo veiculo = output.getVeiculo();
            Emolumento emolumento = output.getEmolumento();

            String situacao = (veiculo.getSituacaoMatricula() == null) ? "" : veiculo.getSituacaoMatricula().trim();
            if (situacao.equals("")) {
                return "error.message39";
            } else if (situacao.equals("N")) {
                return "error.message8";
            } else if (situacao.equals("C")) {
                return "error.message9";
            } else if (situacao.equals("P")) {
                return "error.message40";
            } else if (situacao.equals("S") || situacao.equals("M")) {
                pedido.setMarca(veiculo.getMarca().trim());
                pedido.setNumQuadro(veiculo.getQuadro().trim());
                // TODO: Obter valor da isencao de combustivel a partir do WS
//				if(output.getVeiculo().getIsentoCombustivel() != null && 
//						(output.getIsentoCombustivel().equals("N") || output.getIsentoCombustivel().equals("S")))
//					pedido.setIsencaoPagamento(output.getIsentoCombustivel());
                pedido.setIsencaoPagamento("N");

                // TODO: Obter valor do imposto de selo a partir do WS
//				try {
//					pedido.setValorImpostoSelo(Double.valueOf(output.getImpostoSelo().trim().replace(",",".")));
//				} catch (NumberFormatException e) {
//					if("".equals(output.getImpostoSelo())) {
                pedido.setValorImpostoSelo(0.0);
//					}
//				}

                pedido.setValor(emolumento.getValorBase().doubleValue());

                if (codigoActo.equals(Constants.ACTO_PEDIDO_CERTIDAO)) {
                    pedido.setValorTotal(pedido.getValor());
                    pedido.setIsencaoPagamento(null);
                }

                // vehicle type - December, 2015
                pedido.setTipoVeiculo(VehicleType.get(codigoActo, revendedor, situacao).toString());

                return "";
            } else {
                return "error.message10";
            }
        } catch (RegistoAutomovelRemoteException e) {
            String message = e.getFaultInfo().getMessage();

            if (message == null) {
                logger.error("Erro na validação da matrícula: " + pedido.getMatricula(), e);
                return "error.message11";
            } else {
                logger.error("Erro na validação da matrícula: " + pedido.getMatricula() + "; Erro: " + message);
                return "error.message39";
            }

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return "error.message11";
        }
    }

    @Deprecated
    public static String validaMatriculaObtemImpostoOld(VoPedidosRegisto pedido, String codigoActo, String revendedor, boolean transitorio) {
        try {
            AppProperties app = new AppProperties();
            ArgRAValMatriculaObtImposto argumentos = new ArgRAValMatriculaObtImposto();
            novabase.itij.autoonline.ws.valmatricula.Matricula ma = new novabase.itij.autoonline.ws.valmatricula.Matricula();
            try {
                ma.setMatricula(pedido.getMatricula().toUpperCase());
            } catch (RuntimeException e) {
                logger.error("A matrícula tem um formato inválido. Matrícula: " + pedido.getMatricula().toUpperCase());
                throw new RuntimeException();
            }
            argumentos.setCodigoActo(codigoActo);
            argumentos.setMatricula(ma);
            argumentos.setRegimeTransitorio(transitorio);
            argumentos.setRevendedorAutorizado(revendedor);

            novabase.itij.autoonline.ws.valmatricula.AuditoriaType auditoria = new novabase.itij.autoonline.ws.valmatricula.AuditoriaType();
            auditoria.setAplicacao(Constants.AUD_APLICACAO);
            auditoria.setIdProcesso(Constants.AUD_IDPROCESSO_VALMATRICULA);
            auditoria.setNome("ValMatriculaObtImposto");
            auditoria.setUtilizador("Utils.java");
            auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
            auditoria.setServico(Constants.AUD_IDPROCESSO_VALMATRICULA);

            RAValMatriculaObtImposto valMatriculaObtImposto = new RAValMatriculaObtImposto();
            valMatriculaObtImposto.setArgumentos(argumentos);
            valMatriculaObtImposto.setAuditoria(auditoria);

            novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken userPass = new novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken();
            userPass.setPassword(new DesEncrypter().decrypt(app.getPropertyValue("AO_PASS_VALMATRICULA")));
            userPass.setUsername(app.getPropertyValue("AO_USER_VALMATRICULA"));

            WsRAValMatriculaObtImposto_Service service = WsServiceFactory.getWsValMatriculaObtImposto();
            RAValMatriculaObtImpostoResponse response = service.RAValMatriculaObtImposto(valMatriculaObtImposto, userPass);

            novabase.itij.autoonline.ws.valmatricula.DadosPesquisa output = response.getDadosPesquisa();

            String situacao = (output.getSituacaoRegisto() == null) ? "" : output.getSituacaoRegisto().trim();

            if (situacao.equals("")) {
                return "error.message39";
            } else if (situacao.equals("N")) {
                return "error.message8";
            } else if (situacao.equals("C")) {
                return "error.message9";
            } else if (situacao.equals("P")) {
                return "error.message40";
            } else if (situacao.equals("S") || situacao.equals("M")) {
                pedido.setMarca(output.getMarca().trim());
                pedido.setNumQuadro(output.getQuadro().trim());
                if (output.getIsentoCombustivel() != null
                        && (output.getIsentoCombustivel().equals("N") || output.getIsentoCombustivel().equals("S"))) {
                    pedido.setIsencaoPagamento(output.getIsentoCombustivel());
                }

                try {
                    pedido.setValorImpostoSelo(Double.valueOf(output.getImpostoSelo().trim().replace(",", ".")));
                } catch (NumberFormatException e) {
                    if ("".equals(output.getImpostoSelo())) {
                        pedido.setValorImpostoSelo(0.0);
                    }
                }
                pedido.setValor(Double.valueOf(output.getValor().trim().replace(",", ".")));

                if (codigoActo.equals(Constants.ACTO_PEDIDO_CERTIDAO)) {
                    pedido.setValorTotal(pedido.getValor());
                    pedido.setIsencaoPagamento(null);
                }

                // vehicle type - December, 2015                                
                pedido.setTipoVeiculo(VehicleType.get(codigoActo, revendedor, situacao).toString());

                return "";
            } else {
                return "error.message10";
            }
        } catch (AxisFault e) {

            try {
                String message = Utils.parseAxisFault(e, "faultstring");

                if (message == null || message.length() == 0) {
                    if (Utils.isKnownException(e)) {
                        logger.error("Erro na validação da matrícula: " + pedido.getMatricula() + " | msg = " + e.getMessage());
                    } else {
                        logger.error("Erro na validação da matrícula: " + pedido.getMatricula(), e);
                    }
                    return "error.message11";
                }
                logger.error("Erro na validação da matrícula: " + pedido.getMatricula() + "; Erro: " + message);
                return message;
            } catch (Exception e1) {
                return "error.message11";
            }

        } catch (RuntimeException e) {
            return "error.message39";

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return "error.message11";
        }
    }

    public static String validaRegistoInicial(VoPedidosRegisto pedido) {

        try {

            AppProperties app = new AppProperties();
            ArgRAValidaRegistoInicial argumentos = new ArgRAValidaRegistoInicial();
            argumentos.setCodActo(Constants.ACTO_REGISTOINICIAL);
            argumentos.setMatricula(pedido.getMatricula());

            novabase.itij.autoonline.ws.reginicial.AuditoriaType auditoria = new novabase.itij.autoonline.ws.reginicial.AuditoriaType();
            auditoria.setAplicacao(Constants.AUD_APLICACAO);
            auditoria.setIdProcesso(Constants.AUD_IDPROCESSO_REGISTOINICIAL);
            auditoria.setNome(Constants.AUD_IDPROCESSO_REGISTOINICIAL);
            auditoria.setUtilizador("anonimo");
            auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
            auditoria.setServico("anonimo");

            RAValidaRegistoInicial validaRegistoInicialAO = new RAValidaRegistoInicial();
            validaRegistoInicialAO.setArgumentos(argumentos);
            validaRegistoInicialAO.setAuditoria(auditoria);
            //validaRegistoInicialAO.setTipoOutput();

            novabase.itij.autoonline.ws.reginicial.ITIJUsernameToken userPass = new novabase.itij.autoonline.ws.reginicial.ITIJUsernameToken();
            userPass.setPassword(new DesEncrypter().decrypt(app.getPropertyValue("AO_PASS_REGISTOINICIAL")));
            userPass.setUsername(app.getPropertyValue("AO_USER_REGISTOINICIAL"));

            WsRAValidaRegistoInicial_Service service = WsServiceFactory.getWsRegistoInicial();
            RAValidaRegistoInicialResponse response = service.RAValidaRegistoInicial(validaRegistoInicialAO, userPass);

            DadosPesquisa output = response.getDadosPesquisa();
            String codigo = output.getCodRetorno();
            if (codigo.equals("00") || codigo.equals("10")) {
                pedido.setMarca(output.getMarca());
                pedido.setNumQuadro(output.getQuadro());
                pedido.setValor(Double.valueOf(output.getValor().trim().replace(",", ".")));
                pedido.setValorImpostoSelo(Double.valueOf(output.getImpostoSelo().trim().replace(",", ".")));

                pedido.setTipoVeiculo("00".equals(codigo) ? VehicleType.V.toString() : VehicleType.M.toString());

                Map<String, Double> emolParams;
                try {
                    emolParams = Utils.getParamsEmolumento();
                } catch (AutoOnlineException e) {
                    logger.error("Erro no parse das propriedades dos emolumentos.", e);
                    return "error.message46";
                }

                try {
                    pedido.setValorAgravamento(0.0);
                    if (output.getDataMatricula() != null) {
                        SimpleDateFormat formater = new SimpleDateFormat("yyyyMMdd");
                        Date parsedDate = formater.parse(output.getDataMatricula());

                        Date today = new Date();
                        long days = (today.getTime() - parsedDate.getTime()) / 1000 / 60 / 60 / 24;

                        if (days > Integer.parseInt(app.getPropertyValue("AO_DIAS_AGRAVAMENTO"))) {
                            pedido.setValorAgravamento(roundToDecimals((pedido.getValor() * emolParams.get("AO_MULTA")), 2));
                        }

                        pedido.setDataNegocio(parsedDate);
                    }
                } catch (Exception e) {
                    logger.error("Erro no parse da data de matrícula. Data a converter: " + output.getDataMatricula());
                    return "error.message46";
                }
                try {

                    double reducao = 0.0;

                    if ("N".equals(output.getIndIsentComb())) {
                        pedido.setIsencaoPagamento("N");
                        if (Features.agravamentoSemReducao()) {
                            reducao = -roundToDecimals(pedido.getValor() * emolParams.get("AO_REDUCAO"), 2);
                        } else {
                            reducao = -roundToDecimals((pedido.getValor() + pedido.getValorAgravamento()) * emolParams.get("AO_REDUCAO"), 2);
                        }
                    } else {
                        pedido.setIsencaoPagamento("S");
                    }

                    pedido.setValorReducao(reducao);

                } catch (Exception e) {
                    logger.error("Erro no Cálculo do Valor Redução.");
                    return "error.message46";
                }
                try {
                    pedido.setValorTotal(roundToDecimals(pedido.getValor() + pedido.getValorReducao() + pedido.getValorAgravamento() + pedido.getValorImpostoSelo(), 1));
                } catch (Exception e) {
                    logger.error("Erro no Cálculo do Valor Total.");
                    return "error.message46";
                }

                return "";

            } else if (codigo.equals("01")) {
                return "error.message47";

            } else if (codigo.equals("02")) {
                return "error.message49";

            } else if (codigo.equals("03") || codigo.equals("04")) {
                return "error.message48";
            }

            return "defaultMessage";

        } catch (AxisFault e) {
            try {
                logger.error(e.getDetail().toString(), e);
            } catch (Exception e1) {

            }
            //return "Serviço temporariamente indisponível. Por favor tente mais tarde.";	
            return "error.message11";
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            //return "Serviço temporariamente indisponível. Por favor tente mais tarde.";
            return "error.message11";
        }
    }

    public static String validaProprietario(String matricula, VoIntervenientes proprietario, String qualidade) {
        AppProperties app = new AppProperties();
        String resposta = "";
        try {
            if (proprietario.getNumDocId().length() > 9) {
                resposta = "error.message35";
            } else {

                TipoIdProprietario tipoId = null;
                if (proprietario.getDocId() == 0) {
                    tipoId = TipoIdProprietario.BI;
                } else if (proprietario.getDocId() == 1) {
                    tipoId = TipoIdProprietario.PC;
                } else if (proprietario.getDocId() == 3) {
                    tipoId = TipoIdProprietario.OO;
                }
                ArgRaValidaProprietario args = new ArgRaValidaProprietario();
                novabase.itij.autoonline.ws.proprietario.Matricula m = new novabase.itij.autoonline.ws.proprietario.Matricula();
                m.setMatricula(matricula);
                args.setMatricula(m);
                Texto160 texto160 = new Texto160();
                texto160.setTexto160(proprietario.getNome().toUpperCase());
                args.setNomeProprietario(texto160);
                Texto9 texto9 = new Texto9();
                texto9.setTexto9(proprietario.getNumDocId());
                args.setNumIdProprietario(texto9);
                args.setTipoIdProprietario(tipoId);
                AuditoriaType auditoria = new AuditoriaType();
                auditoria.setAplicacao(Constants.AUD_APLICACAO);
                auditoria.setIdProcesso(Constants.AUD_IDPROCESSO_PROPRIETARIO);
                auditoria.setNome(proprietario.getNome());
                auditoria.setUtilizador(Apr.value(proprietario.getNif()));
                auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
                auditoria.setServico(qualidade);

                RAValidaProprietario pesquisa = new RAValidaProprietario();
                pesquisa.setArgumentos(args);
                pesquisa.setAuditoria(auditoria);
                TipoOutput to = new TipoOutput();
                to.setTipoOutput(2);
                pesquisa.setTipoOutput(to);
                novabase.itij.autoonline.ws.proprietario.ITIJUsernameToken userPass = new novabase.itij.autoonline.ws.proprietario.ITIJUsernameToken();
                userPass.setPassword(new DesEncrypter().decrypt(app.getPropertyValue("AO_PASS_PROPRIETARIO")));
                userPass.setUsername(app.getPropertyValue("AO_USER_PROPRIETARIO"));

                WsRAValidaProprietarioVeiculo_Service service = WsServiceFactory.getWsValidaProprietario();
                RAValidaProprietarioResponse response = service.RAValidaProprietario(pesquisa, userPass);
                String codigo = response.getDadosPesquisa().getCodRetorno().getTexto2();
                if (codigo.equals("01")) {
                    resposta = "error.message8";
                } else if (codigo.equals("02")) {
                    resposta = "error.message9";
                } else if (codigo.equals("03")) {
                    resposta = "error.message36";
                } else if (codigo.equals("05")) {
                    resposta = "error.message37";
                } else {
                    resposta = codigo.trim();
                }
            }
            return resposta;
        } catch (AxisFault e) {
            try {
                logger.error(e.getDetail().toString(), e);
            } catch (Exception e1) {
                logger.error(e);
            }
        } catch (Exception e) {
            logger.error("Proprietário: " + proprietario);
            logger.error(e.getMessage());

        }
        return "error.message38";
    }

//	public static String apresentacaoAutomatica(VoPedidosRegisto pedido) throws AutoOnlineException {
//		List<VoPedidosRegisto> pedidos = new ArrayList<VoPedidosRegisto>();
//
//		pedidos.add(pedido);
//		return apresentacaoAutomatica(pedidos);
//	}
//	public static String apresentacaoAutomatica(List<VoPedidosRegisto> pedidos) throws AutoOnlineException {
//		AppProperties app = new AppProperties();
//		ApresentacaoAO apresentacaoAO = new ApresentacaoAO();
//		String resposta = "";
//		boolean actosVsPedidosNormal = true;
//		try {
//			VoPedidosRegisto pedido1 = pedidos.get(0);
//			VoPedidosRegisto pedido2 = null;
//
//			ActoIn actoIn1 = null;
//			ActoIn actoIn2 = null;
//			ActoIn[] actos = null;
//
//			String indicadorTransitorio = "n";
//			String indicadorPedidoComposto = "1";
//			boolean indicadorPenhora = false;
//			String indicadorTipoApresentacao = "APO";
//
//			String sujeitoActivo = Constants.INTERV_SUJACTIVO;
//			String repSujeitoActivo = Constants.INTERV_SUJREPACTIVO;
//			String sujeitoPassivo = Constants.INTERV_SUJPASSIVO;
//			String repSujeitoPassivo = Constants.INTERV_SUJREPPASSIVO;
//
//			if(pedidos.size()>1){
//
//				pedido2 = pedidos.get(1);
//
//				//Fase IV - Novo tipo de pedido Cancelamento de Hipoteca + Compra e Venda
//				if(Constants.TIPO_ALTERACAONOME.equals(pedido1.getTipoPedido()) || 
//						Constants.TIPO_EXTINCAOLOCACAO.equals(pedido1.getTipoPedido()) || 
//						Constants.TIPO_EXTINCAORESERVA.equals(pedido1.getTipoPedido()) ||
//						Constants.TIPO_CANCELAMENTOHIPOTECA.equals(pedido1.getTipoPedido())){
//					actoIn1 = preencheActo(pedido1, sujeitoActivo, repSujeitoActivo);
//					actoIn2 = preencheActo(pedido2, sujeitoActivo, repSujeitoActivo);
//				} else if(Constants.TIPO_ALTERACAONOME.equals(pedido2.getTipoPedido()) || 
//						Constants.TIPO_EXTINCAOLOCACAO.equals(pedido2.getTipoPedido()) || 
//						Constants.TIPO_EXTINCAORESERVA.equals(pedido2.getTipoPedido()) ||
//						Constants.TIPO_CANCELAMENTOHIPOTECA.equals(pedido2.getTipoPedido())){
//					actosVsPedidosNormal = false;
//					actoIn1 = preencheActo(pedido2, sujeitoActivo, repSujeitoActivo);
//					actoIn2 = preencheActo(pedido1, sujeitoActivo, repSujeitoActivo);
//				} else if(Constants.TIPO_COMPRAVENDA.equals(pedido1.getTipoPedido())){
//					actoIn1 = preencheActo(pedido1, sujeitoActivo, repSujeitoActivo);
//					if(Constants.TIPO_LOCACAO.equals(pedido2.getTipoPedido()) || Constants.TIPO_HIPOTECAVOLUNTARIA.equals(pedido2.getTipoPedido())){
//						actoIn2 = preencheActo(pedido2, Constants.INTERV_SUJLOCATARIO, Constants.INTERV_SUJREPLOCATARIO);
//					} else {
//						actoIn2 = preencheActo(pedido2, sujeitoActivo, repSujeitoActivo);
//					}
//				} else {
//					actosVsPedidosNormal = false;
//					actoIn1 = preencheActo(pedido2, sujeitoActivo, repSujeitoActivo);
//					if(Constants.TIPO_LOCACAO.equals(pedido1.getTipoPedido()) || Constants.TIPO_HIPOTECAVOLUNTARIA.equals(pedido1.getTipoPedido())){
//						actoIn2 = preencheActo(pedido1, Constants.INTERV_SUJLOCATARIO, Constants.INTERV_SUJREPLOCATARIO);
//					} else {
//						actoIn2 = preencheActo(pedido1, sujeitoActivo, repSujeitoActivo);
//					}
//				}
//
//				indicadorPedidoComposto = "2";
//
//			} else if(pedido1!=null){
//
//				if(Constants.TIPO_TRANSITORIO.equals(pedido1.getTipoPedido())){
//					indicadorTransitorio = "s";
//					indicadorTipoApresentacao = "ADT";
//					sujeitoActivo =Constants.INTERV_COMPRADOR;
//					repSujeitoActivo = Constants.INTERV_REPCOMPRADOR;
//					sujeitoPassivo =Constants.INTERV_VENDEDOR;
//					repSujeitoPassivo = Constants.INTERV_REPVENDEDOR;
//				} else if(Constants.TIPO_PENHORA.equals(pedido1.getTipoPedido())){
//					indicadorPenhora = true;
//					sujeitoActivo = "A";
//					sujeitoPassivo = "P";
//				}
//
//				actoIn1 = preencheActo(pedido1, sujeitoActivo, repSujeitoActivo);
//
//			} else {
//				return "De momento não é possível fazer a Apresentação Automática";
//			}
//
//			if(indicadorPedidoComposto.equals("2")){
//				actos = new ActoIn[]{actoIn1, actoIn2};
//			} else {
//				actos = new ActoIn[]{actoIn1};
//			}			
//
//			ArgApresentacaoAO args = new ArgApresentacaoAO();			
//			args.setMatricula(pedido1.getMatricula());
//			args.setNumPedidoSite(pedido1.getNumPedido());
//			args.setPedidoDeSolicitador(indicadorPenhora);
//			args.setEstadoCorrectivo("n");
//			args.setIndicadorPedidoComposto(indicadorPedidoComposto);
//			args.setCodConservatoria(pedido1.getCodConservatoria());
//			args.setRegimeTransitorio(indicadorTransitorio);
//			args.setActo(actos);
//			args.setTipoPagamento("T");
//			args.setIsencaoPagamento("n");
//			args.setEmissaoTitulo("s");
//
//			args.setSujeitoPassivo(preencheSujeitoPassivo(pedido1, sujeitoPassivo, repSujeitoPassivo));	
//
//			if(indicadorTipoApresentacao.equals("APO")){
//				if(actoIn1.getSujeitoActivo().getIdentificacao().getRevendedor().equals("s")
//						|| (actoIn2!=null && actoIn2.getSujeitoActivo().getIdentificacao().getRevendedor().equals("s"))
//						|| (args.getSujeitoPassivo()!=null && args.getSujeitoPassivo().getIdentificacao().getRevendedor().equals("s"))){
//
//					indicadorTipoApresentacao = "ARV";
//				}
//			}
//			args.setTipoApresentacao(indicadorTipoApresentacao);
//
//			novabase.itij.autoonline.ws.apresentacao.AuditoriaType auditoria = new novabase.itij.autoonline.ws.apresentacao.AuditoriaType();
//			auditoria.setAplicacao(Constants.AUD_APLICACAO);
//			auditoria.setIdProcesso(Constants.AUD_IDPROCESSO_AP);
//			auditoria.setNome("Apresentacao Automática");
//			auditoria.setUtilizador("anonimo");
//			auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
//			auditoria.setServico("anonimo");
//
//			apresentacaoAO.setArgumentos(args);
//			apresentacaoAO.setAuditoria(auditoria);
//			novabase.itij.autoonline.ws.apresentacao.TipoOutput to = new novabase.itij.autoonline.ws.apresentacao.TipoOutput();
//			to.setTipoOutput(2);
//			apresentacaoAO.setTipoOutput(to);
//
//			pt.mj.itij.schemas.data.itijusernametoken.ITIJUsernameToken userPass = new pt.mj.itij.schemas.data.itijusernametoken.ITIJUsernameToken();
//			userPass.setPassword(new DesEncrypter().decrypt(app.getPropertyValue("AO_PASS_APRESENTACAO")));
//			userPass.setUsername(app.getPropertyValue("AO_USER_APRESENTACAO"));		
//
//			WsApresentacaoAO_Service service = WsServiceFactory.getWsApresentacaoAutomatica();
//			ApresentacaoAOResponse response = service.apresentacaoAO(apresentacaoAO, userPass);
//
//			if(!response.getDadosPesquisa().getIndicadorConclusao().equals("0")){
//				logger.error(dadosEnviados(apresentacaoAO));
//				return response.getDadosPesquisa().getDescritivoErro();
//
//			} else {
//				DateFormat df = new SimpleDateFormat("yyyyMMdd");
//				ActoOut acto1 = null;
//				if(actosVsPedidosNormal) {
//					acto1 = response.getDadosPesquisa().getActo()[0];
//				} else {
//					acto1 = response.getDadosPesquisa().getActo()[1];
//				}
//				pedido1.setEstado(Constants.APRESENTADO);
//				try {
//					pedido1.setNumApresentacao(Integer.valueOf(acto1.getNumApresentacao()));
//				} catch (Exception e) {
//					logger.error("numApresentacao vazio");
//				}
//				try {
//					pedido1.setNumConta(Integer.valueOf(acto1.getNumConta()));
//				} catch (Exception e) {
//					logger.error("numConta vazio");
//				}
//				try {
//					pedido1.setDataApresentacao(df.parse(acto1.getDataApresentacao()));
//				} catch (Exception e) {
//					logger.error("dataApresentacao vazio");	
//				}
//				pedido1.setAlteradoEm(new Date());
//				pedido1.setAlteradoPor("_APRESENTACAO_AUTOMATICA_");
//
//				logger.error("(Dados recebidos pedido1) Apr:"+pedido1.getNumApresentacao()+" Conta:"+pedido1.getNumConta()+" Data:"+Apr.date(pedido1.getDataApresentacao()));
//				if(indicadorPedidoComposto.equals("2")){
//					ActoOut acto2 = null;
//					if(actosVsPedidosNormal) {
//						acto2 = response.getDadosPesquisa().getActo()[1];
//					} else {
//						acto2 = response.getDadosPesquisa().getActo()[0];
//					}
//					pedido2.setEstado(Constants.APRESENTADO);
//					try {
//						pedido2.setNumApresentacao(Integer.valueOf(acto2.getNumApresentacao()));
//					} catch (Exception e) {
//						logger.error("numApresentacao vazio");
//					}
//					try {
//						pedido2.setNumConta(Integer.valueOf(acto2.getNumConta()));
//					} catch (Exception e) {
//						logger.error("numConta vazio");
//					}
//					try {
//						pedido2.setDataApresentacao(df.parse(acto2.getDataApresentacao()));
//					} catch (Exception e) {
//						logger.error("dataApresentacao vazio");						
//					}	
//					pedido2.setAlteradoEm(new Date());
//					pedido2.setAlteradoPor("_APRESENTACAO_AUTOMATICA_");
//					logger.error("(Dados recebidos pedido2) Apr:"+pedido2.getNumApresentacao()+" Conta:"+pedido2.getNumConta()+" Data:"+Apr.date(pedido2.getDataApresentacao()));
//				}
//
//
//				/*				
//				System.out.println(response.getDadosPesquisa().getActo()[0].getNumApresentacao());
//				System.out.println(response.getDadosPesquisa().getActo()[0].getNumConta());
//				System.out.println(response.getDadosPesquisa().getActo()[0].getDataApresentacao());
//				System.out.println(pedido1);
//				 */				
//			}	
//
//			logger.error(dadosEnviados(apresentacaoAO));
//			return resposta;
//		} catch(AxisFault e) {
//			logger.error(dadosEnviados(apresentacaoAO));
//			try {
//				logger.error(e.getDetail().toString(), e);
//			} catch (Exception e1) {
//				logger.error(e);
//			}
//			handlePresentationException(e);
//		} catch(Exception e) {
//			logger.error(e.getMessage(), e);
//			logger.error(dadosEnviados(apresentacaoAO));
//		}
//
//		throw new AutoOnlineException("Ocorreu um erro na execução da Apresentação Automática.");
//	}
//	private static ActoIn preencheActo(VoPedidosRegisto pedido, String sujActivo, String repSujeitoActivo){
//		ActoIn actoIn = new ActoIn();
//		actoIn.setTipoActoRegisto(pedido.getActoPedido());
//		actoIn.setEmolumento(convertValueWithReducao(pedido.getValor()));
//		actoIn.setMulta(convertValueWithReducao(pedido.getValorAgravamento()));
//		actoIn.setImpostoSelo(formatMoneyValues(pedido.getValorImpostoSelo()));
//		actoIn.setTotalPago(formatMoneyValues(pedido.getValorTotal()));
//
//		actoIn.setSujeitoActivo(preencheSujeitoActivo(pedido, sujActivo, repSujeitoActivo));
//
//		return actoIn;
//	}
//	private static Sujeito1 preencheSujeitoActivo(VoPedidosRegisto pedido, String sujActivo, String repSujeitoActivo){
//		Sujeito1 sujeito = new Sujeito1();
//		Identificacao identificacao = new Identificacao();
//		Residencia residencia = new Residencia();
//
//		identificacao.setRevendedor("n");
//		for (int i = 0; i < pedido.getPedidoToIntervenientes().size(); i++) {
//			VoIntervenientes interveniente = (VoIntervenientes)pedido.getPedidoToIntervenientes().get(i);
//
//			if(interveniente.getQualidade().equals(sujActivo)){
//				int docId = 0;
//				if(interveniente.getDocId() > 1) {
//					docId = 3;
//					identificacao.setNumIdentificacao("");
//				} else {
//					docId = interveniente.getDocId() + 1;
//					identificacao.setNumIdentificacao(Apr.nullToEmpty(interveniente.getNumDocId()));
//				}
//
//				identificacao.setTipoIdentificacao(Integer.toString(docId));				
//				identificacao.setNumFiscal(Apr.nullToEmpty(interveniente.getNif()));
//				identificacao.setNome(convertChar(toUpperCase(Apr.nullToEmpty(interveniente.getNome()))));
//
//
//				residencia.setCodPostal4(Apr.nullToEmpty(interveniente.getCodigoPostal4()));
//				residencia.setCodPostal3(Apr.nullToEmpty(interveniente.getCodigoPostal3()));
//				residencia.setLocalidadePostal(toUpperCase(Apr.nullToEmpty(interveniente.getLocalidade())));
//				residencia.setMorada(convertChar(toUpperCase(Apr.nullToEmpty(interveniente.getMorada()))));
//				sujeito.setResidencia(residencia);
//			}	
//
//			if(interveniente.getQualidade().equals(repSujeitoActivo)){
//				if(interveniente.getOutroDocId()!=null && Constants.DOC_OUTRO_IDREVENDEDOR==interveniente.getOutroDocId()){
//					identificacao.setRevendedor("s");
//				}
//			}
//		}	
//		sujeito.setIdentificacao(identificacao);
//		sujeito.setResidencia(residencia);
//
//		return sujeito;
//	}
//	private static Sujeito2 preencheSujeitoPassivo(VoPedidosRegisto pedido, String sujPassivo, String repSujeitoPassivo){
//		Sujeito2 sujeito = new Sujeito2();
//		Identificacao identificacao = new Identificacao();
//
//		identificacao.setRevendedor("n");
//		boolean found = false;
//		for (int i = 0; i < pedido.getPedidoToIntervenientes().size(); i++) {
//			VoIntervenientes interveniente = (VoIntervenientes)pedido.getPedidoToIntervenientes().get(i);
//
//			if(interveniente.getQualidade().equals(sujPassivo)){
//				int docId = 0;
//				if(interveniente.getDocId() > 1) {
//					docId = 3;
//					identificacao.setNumIdentificacao("");
//				} else {
//					docId = interveniente.getDocId() + 1;
//					identificacao.setNumIdentificacao(Apr.nullToEmpty(interveniente.getNumDocId()));
//				}
//				identificacao.setTipoIdentificacao(Apr.nullToEmpty(Integer.toString(docId)));
//				identificacao.setNumFiscal(Apr.nullToEmpty(interveniente.getNif()));
//				identificacao.setNome(convertChar(toUpperCase(Apr.nullToEmpty(interveniente.getNome()))));
//
//				found = true;
//			}	
//			if(interveniente.getQualidade().equals(repSujeitoPassivo)){
//				if(interveniente.getOutroDocId()!=null && Constants.DOC_OUTRO_IDREVENDEDOR==interveniente.getOutroDocId()){
//					identificacao.setRevendedor("s");
//				}
//			}
//		}	
//		sujeito.setIdentificacao(identificacao);
//
//		if(found) {
//			return sujeito;
//		}
//
//		return null;
//	}
    public static String optionsEstadosConservatorias(VoPedidosRegisto pedido, String perfil) {

        final StringBuilder options = new StringBuilder();

        if (perfil.equals(Constants.PERFIL_ADMIN)) {

            options.append("<option ");
            if (pedido.getEstado().equals(Constants.APRESENTADO)) {
                options.append("selected ");
            }
            options.append("value=\"9\">Apresentado</option>");

            if (!pedido.getTipoPedido().equals(Constants.TIPO_REGISTOINICIAL)
                    && !pedido.getTipoPedido().equals(Constants.TIPO_RESERVA)
                    && !pedido.getTipoPedido().equals(Constants.TIPO_CMP)) {
                options.append("<option ");
                if (pedido.getEstado().equals(Constants.CORRECTIVO)) {
                    options.append("selected ");
                }
                options.append("value=\"7\">Correctivo</option>");
            }

        } else {

            if (pedido.getEstado().equals(Constants.APRESENTADO)) {
                options.append("<option value=\"9\">Apresentado</option>");
            }
            if (!pedido.getTipoPedido().equals(Constants.TIPO_REGISTOINICIAL)
                    && !pedido.getTipoPedido().equals(Constants.TIPO_RESERVA)
                    && !pedido.getTipoPedido().equals(Constants.TIPO_CMP)) {
                options.append("<option ");
                if (pedido.getEstado().equals(Constants.CORRECTIVO)) {
                    options.append("selected ");
                }
                options.append("value=\"7\">Correctivo</option>");
            }
        }

        options.append("<option ");
        if (pedido.getEstado().equals(Constants.CONCLUIDO)) {
            options.append("selected ");
        }
        options.append("value=\"4\">Concluído</option>");

        if (!pedido.getTipoPedido().equals(Constants.TIPO_CMP)) {
            options.append("<option ");
            if (pedido.getEstado().equals(Constants.RECUSADO)) {
                options.append("selected ");
            }
            options.append("value=\"3\">Recusado</option>");
        }

        return options.toString();
    }

    public static String removeFirstZeros(String bi) {
        if (bi == null) {
            return null;
        }
        int i = 0;
        for (; i < bi.length(); i++) {
            String temp = bi.substring(i, i + 1);
            if (!"0".equals(temp)) {
                break;
            }
        }
        return bi.substring(i, bi.length());
    }

    public static String obtemCampoInterveniente(VoPedidosRegisto pedido, String qualidade, String campo) {
        String result = null;

        for (int i = 0; i < pedido.getPedidoToIntervenientes().size(); i++) {
            VoIntervenientes interv = (VoIntervenientes) pedido.getPedidoToIntervenientes().get(i);
            if (interv.getQualidade().equals(qualidade)) {
                if (campo.equals("nome")) {
                    result = interv.getNome();
                }
                if (campo.equals("email")) {
                    result = interv.getEmail();
                }
            }
        }

        return result;
    }

//	private static StringBuffer dadosEnviados(ApresentacaoAO apresentacaoAO){
//
//		StringBuffer result = new StringBuffer(); 
//
//		result.append("Apresentacao (dados enviados):\n");
//		ArgApresentacaoAO args =  apresentacaoAO.getArgumentos();
//		result.append("PEDIDO:");
//		result.append(" matricula:"+Apr.nullToEmpty(args.getMatricula()));
//		result.append(" numPedido:"+Apr.nullToEmpty(args.getNumPedidoSite()));
//		result.append(" pedidoSolicitador:"+Apr.nullToEmpty(args.getPedidoDeSolicitador()));
//		result.append(" estadoCorrectivo:"+Apr.nullToEmpty(args.getEstadoCorrectivo()));
//		result.append(" pedidoComposto:"+Apr.nullToEmpty(args.getIndicadorPedidoComposto()));
//		result.append(" codConservatoria:"+Apr.nullToEmpty(args.getCodConservatoria()));
//		result.append(" regimeTransitorio:"+Apr.nullToEmpty(args.getRegimeTransitorio()));
//		result.append(" tipoPagamento:"+Apr.nullToEmpty(args.getTipoPagamento()));
//		result.append(" isencaoPagamento:"+Apr.nullToEmpty(args.getIsencaoPagamento()));
//		result.append(" emissaoTitulo:"+Apr.nullToEmpty(args.getEmissaoTitulo()));
//		result.append(" tipoApresentacao:"+Apr.nullToEmpty(args.getTipoApresentacao()));		
//		result.append("\n");
//
//		if(args!=null){		
//			for (int i = 0; i < args.getActo().length; i++) {
//				ActoIn acto = args.getActo()[i];
//				result.append("ACTO"+i+1+":");
//				result.append(" actoPedido:"+Apr.nullToEmpty(acto.getTipoActoRegisto()));
//				result.append(" emolumento:"+Apr.nullToEmpty(acto.getEmolumento()));
//				result.append(" agravamento:"+Apr.nullToEmpty(acto.getMulta()));
//				result.append(" impostoSelo:"+Apr.nullToEmpty(acto.getImpostoSelo()));
//				result.append(" valorTotal:"+Apr.nullToEmpty(acto.getTotalPago()));
//				result.append("\n");
//				Identificacao identificacao = acto.getSujeitoActivo().getIdentificacao();
//				Residencia residencia = acto.getSujeitoActivo().getResidencia();
//				result.append("SUJEITO ACTIVO"+i+1+":");
//				result.append(" revendedor:"+Apr.nullToEmpty(identificacao.getRevendedor()));
//				result.append(" tipoIdentificacao:"+Apr.nullToEmpty(identificacao.getTipoIdentificacao()));
//				result.append(" numIdentificacao:"+Apr.nullToEmpty(identificacao.getNumIdentificacao()));
//				result.append(" nif:"+Apr.nullToEmpty(identificacao.getNumFiscal()));
//				result.append(" nome:"+Apr.nullToEmpty(identificacao.getNome()));
//				try {
//					result.append(" codPostal:"+Apr.nullToEmpty(residencia.getCodPostal4())+"-"+Apr.nullToEmpty(residencia.getCodPostal3()));
//					result.append(" localidade:"+Apr.nullToEmpty(residencia.getLocalidadePostal()));
//					result.append(" morada:"+Apr.nullToEmpty(residencia.getMorada()));
//				} catch (Exception e) {
//					logger.error("Residencia is null.");
//				}	
//				result.append("\n");
//			}
//
//			if(args.getSujeitoPassivo()!=null){
//				Identificacao identificacao = args.getSujeitoPassivo().getIdentificacao();
//				result.append("SUJEITO PASSIVO:");
//				result.append(" revendedor:"+Apr.nullToEmpty(identificacao.getRevendedor()));
//				result.append(" tipoIdentificacao:"+Apr.nullToEmpty(identificacao.getTipoIdentificacao()));
//				result.append(" numIdentificacao:"+Apr.nullToEmpty(identificacao.getNumIdentificacao()));
//				result.append(" nif:"+Apr.nullToEmpty(identificacao.getNumFiscal()));
//				result.append(" nome:"+Apr.nullToEmpty(identificacao.getNome()));		
//			}
//		}
//
//		return result;
//	}
    public static String toUpperCase(String value) {

        if (value == null) {
            return null;
        }

        return value.toUpperCase();
    }

    public static String convertChar(String value) {

        if (value == null) {
            return null;
        }

        return value.replaceAll("º", ".");
    }

//	@SuppressWarnings("unchecked")
//	public static void main(String[] args) {
//
//		BasicConfigurator.configure();
//
//		DataContext ctx = DataContext.createDataContext();
//
//		Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, "1580/2008");
//		SelectQuery query = new SelectQuery(VoPedidosRegisto.class, qualifier);
//
//		List<VoPedidosRegisto> list = ctx.performQuery(query);
//
////		apresentacaoAutomatica(list);
//
//		System.out.println(list.get(0).getDataPagamento());
//		System.out.println(list.get(0).getPedidoToRefMb().getDataPagamento());
//		System.out.println(list.get(0).getPedidoToRefMb().getValorPago());
//
//		try {
//			System.out.println(apresentacaoAutomatica(list));
//
//			ctx.commitChanges();
//		} catch (AutoOnlineException e) {
//			e.printStackTrace();
//		}
//
//	}
    @SuppressWarnings("unchecked")
    public static void serializeSession(HttpSession session) {

        File dir = new File("D:\\Projectos\\ITIJ\\AutoOnline\\Sessions\\" + session.getId());

        if (!dir.exists()) {
            dir.mkdir();
        } else {
            File[] fs = dir.listFiles();
            for (int i = 0; i < fs.length; i++) {
                fs[i].delete();
            }
        }

        Enumeration<String> en = session.getAttributeNames();

        while (en.hasMoreElements()) {
            String key = en.nextElement();
            writeObject(dir, key, session.getAttribute(key));
        }
    }

    public static void writeObject(File rootDir, String attribute, Object obj) {
        try {
            OutputStream os = new FileOutputStream(new File(rootDir, attribute));
            OutputStream buffer = new BufferedOutputStream(os);
            ObjectOutput output = new ObjectOutputStream(buffer);
            try {
                output.writeObject(obj);
            } finally {
                output.close();
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void handlePresentationException(AxisFault axis) throws InterruptPresentationException {
        String msg = axis.getMessage().trim();
        if ("Connection timed out: connect".equals(msg)) {
            throw new InterruptPresentationException();
        }
        if ("Connection refused: connect".equals(msg)) {
            throw new InterruptPresentationException();
        }
        if (msg != null && msg.contains("Transport error: 404 Error:")) {
            throw new InterruptPresentationException();
        }
        if ("Connection reset".equals(msg)) {
            throw new InterruptPresentationException();
        }
        if ("Internal server runtime exception".equals(msg)) {
            throw new InterruptPresentationException();
        }
        if ("Read timed out".equals(msg)) {
            throw new InterruptPresentationException();
        }
    }

    public static boolean isKnownException(AxisFault axis) {
        String msg = axis.getMessage().trim();
        if (msg != null) {
            if ("Read timed out".equals(msg)
                    || "Connection reset".equals(msg)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isFeriado(Date data, List<Feriados> listaFeriados) {
        DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
        String dataString = df.format(data);
        if (listaFeriados != null) {
            for (Iterator<Feriados> iterator = listaFeriados.iterator(); iterator.hasNext();) {
                Feriados feriado = (Feriados) iterator.next();

                if (feriado.getFeriado().equals(dataString)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static String getQualidadeSujeito(VoIntervenientes interveniente) {
        String retValue = "";

        if (interveniente != null) {

            if (interveniente.getIdCertificado() != null) {

                BusinessCertificados bc = new BusinessCertificados();
                String cert = "";
                cert = bc.getCertificadoInterveniente(interveniente.getIdCertificado());

                if (Constants.TIPO_CERT_CIDADAO.equals(cert)) {
                    retValue = Constants.TIPO_CERT_CIDADAO_DESC;
                } else if (Constants.TIPO_CERT_ADVOGADO.equals(cert)) {
                    retValue = Constants.TIPO_CERT_ADVOGADO_DESC;
                } else if (Constants.TIPO_CERT_NOTARIO.equals(cert)) {
                    retValue = Constants.TIPO_CERT_NOTARIO_DESC;
                } else if (Constants.TIPO_CERT_SOLICITADOR.equals(cert)) {
                    retValue = Constants.TIPO_CERT_SOLICITADOR_DESC;
                } else if (Constants.TIPO_CERT_REVENDEDOR.equals(cert)) {
                    retValue = Constants.TIPO_CERT_REVENDEDOR_DESC;
                }

            } else {
                retValue = "";
            }
        }
        if ("".equals(retValue)) {
            return "";

        } else {
            return "(* " + retValue + ")";
        }
    }

    public static double roundToDecimals(double d, int c) {
        BigDecimal bd = new BigDecimal(d);
        bd = bd.setScale(c, BigDecimal.ROUND_HALF_UP);
        return bd.doubleValue();
    }

    public static double arredondar(double valor, int casas, int ceilOrFloor) {

        double arredondado = valor;
        arredondado *= (Math.pow(10, casas));
        if (ceilOrFloor == 0) {
            arredondado = Math.ceil(arredondado);
        } else {
            arredondado = Math.floor(arredondado);
        }
        arredondado /= (Math.pow(10, casas));
        return arredondado;
    }

    public static Map<String, Double> getParamsEmolumento() throws AutoOnlineException {
        Map<String, Double> params = new HashMap<String, Double>();
        try {
            AppProperties props = new AppProperties();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date limit = sdf.parse(props.getPropertyValue("AO_LIMIT_OLD"));

            if ((new Date()).before(limit)) {
                params.put("AO_MULTA", Double.parseDouble(props.getPropertyValue("AO_MULTA_OLD")));
                params.put("AO_REDUCAO", Double.parseDouble(props.getPropertyValue("AO_REDUCAO_OLD")));
                params.put("AO_REDUCAO_RESERVA", Double.parseDouble(props.getPropertyValue("AO_REDUCAO_RESERVA_OLD")));
            } else {
                params.put("AO_MULTA", Double.parseDouble(props.getPropertyValue("AO_MULTA")));
                params.put("AO_REDUCAO", Double.parseDouble(props.getPropertyValue("AO_REDUCAO")));
                params.put("AO_REDUCAO_RESERVA", Double.parseDouble(props.getPropertyValue("AO_REDUCAO_RESERVA")));
            }
        } catch (Exception e) {
            throw new AutoOnlineException(e);
        }
        return params;
    }

    public static long getDaysAfter(Date date) {
        return (new Date().getTime() - date.getTime()) / 1000 / 60 / 60 / 24;
    }

    public static String encodeTipoCertificado(String tipo) {
        return "C" + tipo;
    }

    public static String decodeTipoCertificado(String tipo) {
        return tipo.substring(1);
    }
    
    public static Calendar convertStringToCalendar(String date){
        DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
        Calendar cal  = Calendar.getInstance();
        try {
                cal.setTime(df.parse(date));
        } catch (ParseException e) {
                e.printStackTrace();
        }
        return cal;
    }
    
    public static Calendar getOneWeekAgo(){
            Calendar cal = Calendar.getInstance();
            return getOneWeekAgo(cal);
    }

    public static Calendar getOneWeekAgo(String date){
            Calendar cal = Utils.convertStringToCalendar(date);
            return getOneWeekAgo(cal);
    }

    private static Calendar getOneWeekAgo(Calendar cal){
            cal.add(Calendar.DAY_OF_MONTH, -7);
            return cal;
    }
    
    public static boolean NullOrEmpty(String str){
            if(str == null || "".equals(str))
                    return true;
            else
                    return false;
    }
}
