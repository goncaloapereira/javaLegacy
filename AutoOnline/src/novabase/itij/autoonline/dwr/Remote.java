package novabase.itij.autoonline.dwr;

import static novabase.itij.autoonline.utils.AppUtils.DateTime.DatePattern.DATE_TIME_NO_SECONDS;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.text.ParseException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.HttpSession;

import org.apache.axis2.AxisFault;
import org.apache.axis2.jaxws.BindingProvider;
import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SelectQuery;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.apache.log4j.Logger;
import org.directwebremoting.WebContext;
import org.directwebremoting.WebContextFactory;
import org.joda.time.DateTime;
import org.joda.time.Days;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.desencrypter.DesEncrypter;
import autoonline.exception.AutoOnlineException;
import autoonline.validacoesexternas.OperacoesExt;
import novabase.itij.autoonline.CreateAuditoria;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.data.TbCodigosPostais;
import novabase.itij.autoonline.ws.WsServiceFactory;
import novabase.itij.autoonline.ws.matricula.AOInput;
import novabase.itij.autoonline.ws.matricula.AOInputE;
import novabase.itij.autoonline.ws.matricula.AOOutput;
import novabase.itij.autoonline.ws.matricula.WsRAJA_Service;
import novabase.itij.autoonline.ws.valmatricula.ArgRAValMatriculaObtImposto;
import novabase.itij.autoonline.ws.valmatricula.AuditoriaType;
import novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken;
import novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto;
import novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse;
import novabase.itij.autoonline.ws.valmatricula.WsRAValMatriculaObtImposto_Service;
import pt.mj.igfej.schemas.services.pr.certidaopermanente.WsSrvPRCertidaoPermanenteStub;
import pt.mj.igfej.schemas.services.pr.veiculo.PRVeiculoBusinessServiceFault;
import pt.mj.igfej.schemas.services.pr.veiculo.WsSrvPRVeiculoStub;
import pt.mj.igfej.schemas.services.pr.veiculo.WsSrvPRVeiculoStub.Veiculo0;
import pt.mj.registoautomovel.ws.AuthToken;
import pt.mj.registoautomovel.ws.ConsultaValoresWs;
import pt.mj.registoautomovel.ws.ConsultaValoresWsService;
import pt.mj.registoautomovel.ws.RegistoAutomovelRemoteException;
import pt.mj.registoautomovel.ws.Veiculo;
import pt.mj.registoautomovel.ws.VerificaDadosVeiculo;
import pt.mj.registoautomovel.ws.VerificaDadosVeiculoResponse;

public class Remote {

    private static Logger logger = Logger.getLogger(Remote.class);
    
    public enum existsInSIRAUTO {
        SIRAUTO, IMS
    }

    /**
     *
     */
    public Remote() {

    }

    public Matricula validaMatricula(String matricula, String codigoActo, String revendedor, boolean transitorio, String timestamp) throws AutoOnlineException {

        boolean erroTratado = false;
        try {

            WebContext ctx = WebContextFactory.get();
            HttpSession session = ctx.getHttpServletRequest().getSession();
            if (timestamp == null || (!timestamp.equals((String) session.getAttribute("sessionTimestamp")) && !timestamp.equals("gestaoArquivo") && !timestamp.equals("gestaoNotificacoes"))) {
                erroTratado = true;
                throw new AutoOnlineException("error.message11");
            }

            WsRAJA_Service service = WsServiceFactory.getWsMatricula();
            AppProperties props = new AppProperties();

            AOInputE inputE = new AOInputE();
            AOInput input = new AOInput();
            input.setUserID(props.getPropertyValue("AO_USER_MATRICULA"));
            input.setPassword(new DesEncrypter().decrypt(props.getPropertyValue("AO_PASS_MATRICULA")));
            novabase.itij.autoonline.ws.matricula.Matricula ma = new novabase.itij.autoonline.ws.matricula.Matricula();
            try {
                ma.setMatricula(matricula.trim().toUpperCase());
            } catch (Exception e) {
                erroTratado = true;
                logger.error("A matrícula tem um formato inválido. Matrícula: " + matricula);
                throw new AutoOnlineException("error.message39");
            }
            input.setMatriculaI(ma);
            input.setCodigoActo(codigoActo);
            input.setRevendedorAutorizado(revendedor);
            input.setRegimeTransitorio(transitorio);

            inputE.setAOInput(input);
            AOOutput output = service.opRAJA(inputE).getAOOutput();

            String situacao = (output.getSituacaoRegisto() == null) ? "" : output.getSituacaoRegisto().trim();

            if (situacao.equals("")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message39");
            } else if (situacao.equals("N")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message8");
            } else if (situacao.equals("C")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message9");
            } else if (situacao.equals("P")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message40");
            } else if (situacao.equals("S")) {
                Matricula m = new Matricula();
                m.setMatricula(output.getMatriculaO().getMatricula().trim());
                m.setMarca(output.getMarca().trim());
                m.setNumQuadro(output.getQuadro().trim());
                return m;
            } else {
                erroTratado = true;
                throw new AutoOnlineException("error.message10");
            }
        } catch (AxisFault e) {
            String message = Utils.parseAxisFault(e, "tns:erro");

            if (message == null) {
                erroTratado = true;
                if (Utils.isKnownException(e)) {
                    logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Matricula: " + matricula + "\n" + e.getMessage());
                } else {
                    logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Matricula: " + matricula, e);
                }
                throw new AutoOnlineException("error.message11");
            } else {
                erroTratado = true;
                logger.error("Web Service AO: Serviço temporariamente indisponível. Matricula: " + matricula + "; Erro: " + message);
                throw new AutoOnlineException(message);
            }

        } catch (Exception e) {
            if (!erroTratado) {
                logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido.", e);
                throw new AutoOnlineException("error.message11");
            } else {
                throw (AutoOnlineException) e;
            }
        }
    }

    public Matricula validaMatriculaObtemImposto(String matricula, String codigoActo, String revendedor, boolean transitorio, String timestamp) throws AutoOnlineException {

        WebContext ctx = WebContextFactory.get();
        HttpSession session = ctx.getHttpServletRequest().getSession();
        if (timestamp == null || (!timestamp.equals((String) session.getAttribute("sessionTimestamp")) && !timestamp.equals("gestaoArquivo") && !timestamp.equals("gestaoNotificacoes"))) {
            if (timestamp == null) {
                logger.error("O timestamp do request está a ser passado a null");
            }
            if (session.getAttribute("sessionTimestamp") == null) {
                logger.error("O sessionTimestamp está a ser passado a null");
            }
            if (!timestamp.equals((String) session.getAttribute("sessionTimestamp"))) {
                logger.error("O sessionTimestamp não corresponde ao do request. SessionTimeStamp="
                        + session.getAttribute("sessionTimestamp") + " Req Timestamp=" + timestamp);
            }
            throw new AutoOnlineException("error.message11");
        }

        AppProperties app = new AppProperties();
        if ("S".equals(app.getPropertyValue("AO_USE_NEW_WS"))) {
            return validaMatricula(matricula, timestamp);
        } else {
            return validaMatriculaObtemImpostoOld(matricula, codigoActo, revendedor, transitorio, timestamp);
        }
    }
    
    public static byte[] obtemCertidaoPermanente(String chave) throws AutoOnlineException, IOException{
        WsSrvPRCertidaoPermanenteStub.PRCertidaoPermanenteConsultar consultar = new WsSrvPRCertidaoPermanenteStub.PRCertidaoPermanenteConsultar();
        WsSrvPRCertidaoPermanenteStub.ArgPRCertidaoPermanenteConsultar argumentos = new WsSrvPRCertidaoPermanenteStub.ArgPRCertidaoPermanenteConsultar();
        argumentos.setChave(chave);
        
        WsSrvPRCertidaoPermanenteStub.TipoOutput tipoOutput = new WsSrvPRCertidaoPermanenteStub.TipoOutput();
        tipoOutput.setTipoOutput(0);
        
        WsSrvPRCertidaoPermanenteStub.AuditoriaType auditoria = CreateAuditoria.createAuditoriaCertidaoPermanente(null);

        consultar.setArgumentos(argumentos);
        consultar.setAuditoria(auditoria);
        consultar.setTipoOutput(tipoOutput);
        
        WsSrvPRCertidaoPermanenteStub.PRCertidaoPermanenteConsultarResponse response = new WsSrvPRCertidaoPermanenteStub.PRCertidaoPermanenteConsultarResponse();

        try {
                WsSrvPRCertidaoPermanenteStub service = WsServiceFactory.getWsCertidaoPermanenteSirauto();
                response = service.PRCertidaoPermanenteConsultar(consultar);
        } catch (Exception e) {
                throw new AutoOnlineException();
        }

        if(response.getDadosPesquisa() != null && response.getDadosPesquisa().getCertificadoPermanente() != null){
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            response.getDadosPesquisa().getCertificadoPermanente().writeTo(output);
            return output.toByteArray();
//                return org.apache.commons.io.IOUtils.toByteArray(response.getDadosPesquisa().getCertificadoPermanente().getInputStream());
        }else{
            //1001	Inexistente
            //1002	A aguardar pagamento
            //1003	Cancelado por não ter sido pago
            //1004	Com o prazo de consulta terminado 
            ByteBuffer b = ByteBuffer.allocate(4);
            if(response.getMensagem().getCodigo() == 1001)
                b.putInt(1001);
            else if(response.getMensagem().getCodigo() == 1002)
                b.putInt(1002);
            else if(response.getMensagem().getCodigo() == 1003)
                b.putInt(1003);
            else if(response.getMensagem().getCodigo() == 1004)
                b.putInt(1004);
            
            return b.array();
        }
    }

    /**
     * Obtem o estado actual da matricula indicada
     *
     * @param matricula A matricula a pesquisar
     * @param timestamp token para identificacao da sessao
     * @return Matricula - objecto contendo os dados do veiculo correspondente a
     * matricula indicada
     * @throws AutoOnlineException
     */
    public Matricula validaMatricula(String matricula, String timestamp) throws AutoOnlineException {

        boolean erroTratado = false;
        try {

            WebContext ctx = WebContextFactory.get();
            HttpSession session = ctx.getHttpServletRequest().getSession();
            if (timestamp == null || (!timestamp.equals((String) session.getAttribute("sessionTimestamp")) && !timestamp.equals("gestaoArquivo") && !timestamp.equals("gestaoNotificacoes"))) {
                erroTratado = true;
                throw new AutoOnlineException("error.message11");
            }

            AppProperties app = new AppProperties();
            VerificaDadosVeiculo parameters = new VerificaDadosVeiculo();
            String matriculaWs = matricula.trim().toUpperCase();
            if (!matriculaWs.matches(Constants.MATRICULA_REGEX)) {
                logger.error("A matrícula tem um formato inválido. Matrícula: " + matriculaWs);
                throw new RuntimeException();
            }
            parameters.setMatricula(matriculaWs);

            AuthToken authToken = new AuthToken();
            authToken.setUser(app.getPropertyValue("AO_USER_VALMATRICULA"));
            authToken.setPass(new DesEncrypter().decrypt(app.getPropertyValue("AO_PASS_VALMATRICULA")));

            ConsultaValoresWsService serviceVal = new ConsultaValoresWsService();
            ConsultaValoresWs consultaValoresWs = serviceVal.getConsultaValoresWsPort();
            ((BindingProvider) consultaValoresWs).getRequestContext().put(BindingProvider.SESSION_MAINTAIN_PROPERTY, true);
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

    @Deprecated
    public Matricula validaMatriculaObtemImpostoOld(String matricula, String codigoActo, String revendedor, boolean transitorio, String timestamp) throws AutoOnlineException {

        boolean erroTratado = false;
        try {

            WebContext ctx = WebContextFactory.get();
            HttpSession session = ctx.getHttpServletRequest().getSession();
            if (timestamp == null || (!timestamp.equals((String) session.getAttribute("sessionTimestamp")) && !timestamp.equals("gestaoArquivo") && !timestamp.equals("gestaoNotificacoes"))) {
                erroTratado = true;
                throw new AutoOnlineException("error.message11");
            }

            AppProperties app = new AppProperties();
            ArgRAValMatriculaObtImposto argumentos = new ArgRAValMatriculaObtImposto();
            novabase.itij.autoonline.ws.valmatricula.Matricula ma = new novabase.itij.autoonline.ws.valmatricula.Matricula();
            try {
                ma.setMatricula(matricula.trim().toUpperCase());
            } catch (RuntimeException e) {
                logger.error("A matrícula tem um formato inválido. Matrícula: " + matricula);
                throw new RuntimeException();
            }
            argumentos.setCodigoActo(codigoActo);
            argumentos.setMatricula(ma);
            argumentos.setRegimeTransitorio(transitorio);
            argumentos.setRevendedorAutorizado(revendedor);

            AuditoriaType auditoria = new AuditoriaType();
            auditoria.setAplicacao(Constants.AUD_APLICACAO);
            auditoria.setIdProcesso(Constants.AUD_IDPROCESSO_VALMATRICULA);
            auditoria.setNome("ValMatriculaObtImposto");
            auditoria.setUtilizador("Remote.java");
            auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
            auditoria.setServico("ValMatriculaObtImposto");

            RAValMatriculaObtImposto valMatriculaObtImposto = new RAValMatriculaObtImposto();
            valMatriculaObtImposto.setArgumentos(argumentos);
            valMatriculaObtImposto.setAuditoria(auditoria);

            ITIJUsernameToken userPass = new ITIJUsernameToken();
            userPass.setPassword(new DesEncrypter().decrypt(app.getPropertyValue("AO_PASS_VALMATRICULA")));
            userPass.setUsername(app.getPropertyValue("AO_USER_VALMATRICULA"));

            WsRAValMatriculaObtImposto_Service service = WsServiceFactory.getWsValMatriculaObtImposto();
            RAValMatriculaObtImpostoResponse response = service.RAValMatriculaObtImposto(valMatriculaObtImposto, userPass);

            novabase.itij.autoonline.ws.valmatricula.DadosPesquisa output = response.getDadosPesquisa();

            String situacao = (output.getSituacaoRegisto() == null) ? "" : output.getSituacaoRegisto().trim();

            if (situacao.equals("")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message39");
            } else if (situacao.equals("N")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message8");
            } else if (situacao.equals("C")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message9");
            } else if (situacao.equals("P")) {
                erroTratado = true;
                throw new AutoOnlineException("error.message40");
            } else if (situacao.equals("S") || situacao.equals("M")) {
                Matricula m = new Matricula();
                m.setMatricula(output.getMatricula().getMatricula().trim());
                m.setMarca(output.getMarca().trim());
                m.setNumQuadro(output.getQuadro().trim());
                return m;
            } else {
                erroTratado = true;
                throw new AutoOnlineException("error.message10");
            }
        } catch (AxisFault e) {

            String message = Utils.parseAxisFault(e, "faultstring");

            if (message == null) {
                erroTratado = true;
                if (Utils.isKnownException(e)) {
                    logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Matricula: " + matricula + "\n" + e.getMessage());
                } else {
                    logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Matricula: " + matricula, e);
                }
                throw new AutoOnlineException("error.message11");
            } else {
                erroTratado = true;
                logger.error("Web Service AO: Serviço temporariamente indisponível. Matricula: " + matricula + "; Erro: " + message);
                throw new AutoOnlineException("error.message39");
            }

        } catch (RuntimeException e) {
            throw new AutoOnlineException("error.message39");

        } catch (Exception e) {
            if (!erroTratado) {
                logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido.", e);
                throw new AutoOnlineException("error.message11");
            } else {
                throw (AutoOnlineException) e;
            }
        }
    }

    @SuppressWarnings("unchecked")
    public String getLocalidade(String cp4, String cp3) throws AutoOnlineException {

        DataContext ctx = DataContext.createDataContext();

        Expression qualifier = ExpressionFactory.matchExp(TbCodigosPostais.CP4_PROPERTY, cp4);
        qualifier = qualifier.andExp(ExpressionFactory.matchExp(TbCodigosPostais.CP3_PROPERTY, cp3));

        SelectQuery select = new SelectQuery(TbCodigosPostais.class, qualifier);
        List<TbCodigosPostais> result = ctx.performQuery(select);

        if (result == null || result.size() == 0) {
            throw new AutoOnlineException("error.message33");
        }

        //return result.get(0).getLocalidade();
        return result.get(0).getCpalf();
    }

    public void validaCertidaoComercial(String idCertidao) throws AutoOnlineException {

        OperacoesExt opExt = new OperacoesExt();
        if (!opExt.validaCertidaoComercial(idCertidao)) {
            throw new AutoOnlineException("error.message34");
        }
    }

    public String validateDates(String labelDate1, String date1, String labelDate2, String date2, int intervalBetween) {

        final Date today = new Date();

        Date _date1, _date2;

        try {
            _date1 = DateUtils.parseDate(date1, new String[]{DATE_TIME_NO_SECONDS.toString()});
        } catch (ParseException pex) {
            //throw new AutoOnlineException("A \"" + labelDate1 + "\" é inválida.");
            return "A \"" + labelDate1 + "\" é inválida.";
        }

        if (_date1.after(today)) {
            //throw new AutoOnlineException("A \"" + labelDate1 + "\" não pode ser superior á data atual.");
            return "A \"" + labelDate1 + "\" não pode ser superior á data atual.";
        }

        if (!StringUtils.defaultString(date2).isEmpty()) {

            try {
                _date2 = DateUtils.parseDate(date2, new String[]{DATE_TIME_NO_SECONDS.toString()});
            } catch (ParseException pex) {
                //throw new AutoOnlineException("A \"" + labelDate1 + "\" é inválida.");
                return "A \"" + labelDate1 + "\" é inválida.";
            }

            if (_date2.after(today)) {
                //throw new AutoOnlineException("A \"" + labelDate1 + "\" não pode ser superior á data atual.");
                return "A \"" + labelDate1 + "\" não pode ser superior á data atual.";
            }

            if (intervalBetween > 0
                    && Days.daysBetween(new DateTime(_date1), new DateTime(_date2)).getDays() > intervalBetween) {
                return "A \"" + labelDate1 + "\" e a \"" + labelDate2 + "\" não podem ter entre si um intervalo  superior a " + intervalBetween + " dias.";
                // throw new AutoOnlineException("A \"" + labelDate1 + "\" e a \"" + labelDate2 + "\" não podem ter entre si um intervalo  superior a " + intervalBetween + " dias.");
            }

        }

        return StringUtils.EMPTY;

    }

//    public static void main(String[] args) {
//
//        System.out.println(org.apache.axis2.databinding.utils.ConverterUtil.convertToString("P-70883 ").matches("([a-zA-Z0-9]|[\\-]){3,8}"));
//    }
    public static String encriptaString(String val) throws GeneralSecurityException{
        return Base64.getEncoder().encodeToString(encrypt(Constants.ENC_KEY, val)).replaceAll("\\+","%2B");
    }
    
    public static String desencriptaString(String val) throws GeneralSecurityException{
        return decrypt(Constants.ENC_KEY, Base64.getDecoder().decode(val));
    }

    public static byte[] encrypt(String key, String value)
            throws GeneralSecurityException {

        byte[] raw = key.getBytes(Charset.forName("UTF-8"));
        if (raw.length != 16) {
            throw new IllegalArgumentException("Invalid key size.");
        }

        SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, skeySpec,
                new IvParameterSpec(new byte[16]));
        return cipher.doFinal(value.getBytes(Charset.forName("UTF-8")));
    }

    public static String decrypt(String key, byte[] encrypted)
            throws GeneralSecurityException {

        byte[] raw = key.getBytes(Charset.forName("UTF-8"));
        if (raw.length != 16) {
            throw new IllegalArgumentException("Invalid key size.");
        }
        SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, skeySpec,
                new IvParameterSpec(new byte[16]));
        byte[] original = cipher.doFinal(encrypted);

        return new String(original, Charset.forName("UTF-8"));
    }

    /**
     * Obtem o estado actual da matricula indicada
     *
     * @param matricula A matricula a pesquisar
     * @param timestamp token para identificacao da sessao
     * @return Matricula - objecto contendo os dados do veiculo correspondente a
     * matricula indicada
     * @throws AutoOnlineException
     */
    public static Matricula validaMatriculaPR(String matricula, String timestamp) throws AutoOnlineException {

        boolean erroTratado = false;
        try {

            String matriculaWs = matricula.trim().toUpperCase();
            if (!matricula.matches(Constants.MATRICULA_REGEX)) {
                erroTratado = true;
                throw new AutoOnlineException("error.message89");
            }
            
            WsSrvPRVeiculoStub service = WsServiceFactory.getWsVeiculo();
            WsSrvPRVeiculoStub.PRVeiculoConsultar consultar = new WsSrvPRVeiculoStub.PRVeiculoConsultar();
            WsSrvPRVeiculoStub.ArgPRVeiculoConsultar argumentos = new WsSrvPRVeiculoStub.ArgPRVeiculoConsultar();
            WsSrvPRVeiculoStub.TipoOutput tipoOutput = new WsSrvPRVeiculoStub.TipoOutput();
            tipoOutput.setTipoOutput(0);

            AppProperties app = new AppProperties();
            WsSrvPRVeiculoStub.AuditoriaType auditoria = new WsSrvPRVeiculoStub.AuditoriaType();
            auditoria.setAplicacao(Constants.AUD_APLICACAO);
            auditoria.setIdProcesso("NA");
            auditoria.setDepartamento("600002470");
            auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
            auditoria.setNome("Utilizador RollOut Shift");
            auditoria.setServico("Particular");
            auditoria.setUtilizador("1");

            argumentos.setMatricula(matriculaWs);
            consultar.setArgumentos(argumentos);
            consultar.setAuditoria(auditoria);
            consultar.setTipoOutput(tipoOutput);        

            WsSrvPRVeiculoStub.PRVeiculoConsultarResponse dadosPesquisa = service.PRVeiculoConsultar(consultar);
            WsSrvPRVeiculoStub.Veiculo0 v = dadosPesquisa.getDadosPesquisa().getVeiculo();

            if (v == null) {
                erroTratado = true;
                throw new AutoOnlineException("error.message10");
            }

            String estadoMatricula = v.getEstadoMatricula().getCodigo();

//            if (estadoMatricula.equals(Constants.MATRICULA_ACTIVA)) {
		    if (v.getMatricula() != null && !v.getMatricula().equals("")) {
            	if(estadoMatricula.equals(Constants.MATRICULA_ACTIVA)) {
                    Matricula m = new Matricula();
                    m.setMarca(v.getMarca());
                    m.setMatricula(v.getMatricula());
                    m.setNumQuadro(v.getNumeroQuadro());
                    return m;
            	} else {
                    erroTratado = true;
                    throw new AutoOnlineException("error.message9");
            	}
            } else {
                erroTratado = true;
                throw new AutoOnlineException("error.message10");
            }

        } catch (PRVeiculoBusinessServiceFault e) {
            erroTratado = true;
            String message = e.getMessage();

            if (message == null) {
                logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Matricula: " + matricula, e);
                throw new AutoOnlineException("error.message11");
            } else if(e.getFaultMessage()!=null && e.getFaultMessage().getBusinessServiceException() != null 
            		&& "01|04|05".contains(e.getFaultMessage().getBusinessServiceException().getFaultCode())) {
                erroTratado = true;
                //logger.error("Web Service AO: Matricula inexistente. Matricula: " + matricula + "; Erro: " + message);
                throw new AutoOnlineException("error.message10");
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
    
    public static Map<Enum, Veiculo0> getVeiculoOwner(String matricula, String timestamp) throws AutoOnlineException {

        boolean erroTratado = false;
		Map<Enum, Veiculo0> result = new HashMap();
        try {

            String matriculaWs = matricula.trim().toUpperCase();
            if (!matricula.matches(Constants.MATRICULA_REGEX)) {
                erroTratado = true;
                throw new AutoOnlineException("error.message89");
            }
            
            WsSrvPRVeiculoStub service = WsServiceFactory.getWsVeiculo();
            WsSrvPRVeiculoStub.PRVeiculoConsultar consultar = new WsSrvPRVeiculoStub.PRVeiculoConsultar();
            WsSrvPRVeiculoStub.ArgPRVeiculoConsultar argumentos = new WsSrvPRVeiculoStub.ArgPRVeiculoConsultar();
            WsSrvPRVeiculoStub.TipoOutput tipoOutput = new WsSrvPRVeiculoStub.TipoOutput();
            tipoOutput.setTipoOutput(0);

            AppProperties app = new AppProperties();
            WsSrvPRVeiculoStub.AuditoriaType auditoria = new WsSrvPRVeiculoStub.AuditoriaType();
            auditoria.setAplicacao(Constants.AUD_APLICACAO);
            auditoria.setIdProcesso("NA");
            auditoria.setDepartamento("600002470");
            auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
            auditoria.setNome("Utilizador RollOut Shift");
            auditoria.setServico("Particular");
            auditoria.setUtilizador("1");

            argumentos.setMatricula(matriculaWs);
            consultar.setArgumentos(argumentos);
            consultar.setAuditoria(auditoria);
            consultar.setTipoOutput(tipoOutput);        

            WsSrvPRVeiculoStub.PRVeiculoConsultarResponse dadosPesquisa = service.PRVeiculoConsultar(consultar);
            WsSrvPRVeiculoStub.Veiculo0 v = dadosPesquisa.getDadosPesquisa().getVeiculo();
            
            if (v != null) {
                String estadoMatricula = v.getEstadoMatricula().getCodigo();

                if (v.getMatricula() != null && !v.getMatricula().equals("")) {
                	if(estadoMatricula.equals(Constants.MATRICULA_ACTIVA)) {
                		Matricula m = new Matricula();
                      	m.setMarca(v.getMarca());
                      	m.setMatricula(v.getMatricula());
                      	m.setNumQuadro(v.getNumeroQuadro());
                      	result.put(existsInSIRAUTO.SIRAUTO, dadosPesquisa.getDadosPesquisa().getVeiculo());
                	}
                }

            } else {
            	throw new AutoOnlineException("error.message10");
            }

        } catch (PRVeiculoBusinessServiceFault e) {
            String message = e.getMessage();

            if (message == null) {
                erroTratado = true;
                logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Matricula: " + matricula, e);
                throw new AutoOnlineException("error.message11");
            }
            
            erroTratado = true;
            if((e.getFaultMessage()!=null && e.getFaultMessage().getBusinessServiceException() != null 
            		&& e.getFaultMessage().getBusinessServiceException().getFaultCode().equals("0")) || 
            		(e.getFaultMessage()!=null && e.getFaultMessage().getBusinessServiceException() != null 
            		&& e.getFaultMessage().getBusinessServiceException().getFaultCode().equals("01"))) {
            	result.put(existsInSIRAUTO.SIRAUTO, null);
            } else {
            	result.put(existsInSIRAUTO.IMS, null);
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
        
        return result;
    }
}
