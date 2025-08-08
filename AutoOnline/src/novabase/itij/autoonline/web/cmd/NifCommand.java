package novabase.itij.autoonline.web.cmd;

import application.properties.AppProperties;
import autoonline.certificado.OperacoesCD;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.NifUser;
import org.apache.axis2.AxisFault;
import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import pt.mj.igfej.auto.services.soa.SoaServicesCredentials;
import pt.mj.igfej.services.soa.hub.SoaServicesHub;
import pt.mj.igfej.schemas.services.dgita.validaCredencial.messages.ArgDGITAValidaCredencial;
import pt.mj.igfej.schemas.services.dgita.validaCredencial.messages.Mensagem;

public class NifCommand {

    private final static Logger LOG = Logger.getLogger(NifCommand.class);

    public static String execute(HttpServletRequest request, HttpServletResponse response) {

        String page = ErrorPageCommand.execute(request, response);

        HttpSession session = request.getSession();

        String nif = (String) request.getParameter("nif");

        if (nif == null) {
            return ErrorPageCommand.execute(request, response);
        }

        if (!(("1").equals(nif.substring(0, 1)) || ("2").equals(nif.substring(0, 1)))) {
            request.setAttribute("razao", "pessoaColectiva");
            return ErrorPageCommand.execute(request, response);
        }

        AppProperties app = new AppProperties();
        NifUser nifUser = new NifUser();

        nifUser.setNif(request.getParameter("nif"));
        nifUser.setSessionID(request.getParameter("sessionID"));
        nifUser.setUserID(request.getParameter("userID"));
        nifUser.setUserName(checkString(request.getParameter("userName")));
        nifUser.setTipo("NF");
        nifUser.setEstado("A");

        Mensagem msg = null;
        ArgDGITAValidaCredencial credential = null;

        try {
            msg = SoaServicesHub.executeValidaCredencial(
                    credential = new ArgDGITAValidaCredencial(app.getPropertyValue("AO_DGITA_IDSISTEMA"), nifUser.getNif(), Integer.parseInt(nifUser.getUserID()), nifUser.getSessionID()),
                    SoaServicesCredentials.USERNAME_TOKEN,
                    SoaServicesCredentials.CABECALHO,
                    SoaServicesCredentials.Services.VALIDA_CREDENCIAL.endpoint);
        } catch (AxisFault e) {
            if (Utils.isKnownException(e)) {
                LOG.error("Error validating nif " + e.getMessage());
            } else {
                LOG.error(e.getMessage(), e);
            }
            return ErrorPageCommand.execute(request, response);
        } catch (Exception e) {
            LOG.error(e.getMessage(), e);
            return ErrorPageCommand.execute(request, response);
        }

        if (msg.getCodigo() != 0) {
            request.setAttribute("razao", "dgita");
            LOG.error("Problema na credencial do NIF: " + credential.getNif() + " " + msg.getCodigo() + " " + msg.getDescricao());
            return ErrorPageCommand.execute(request, response);

        } else if (msg.getCodigo() == 0) {
            OperacoesCD op = new OperacoesCD();
            try {
                nifUser = op.insereNif(nifUser, true);
            } catch (Exception e) {
                LOG.error(e.getMessage(), e);
                return ErrorPageCommand.execute(request, response);
            }

            session.setAttribute("NifUser", nifUser);

            page = "/Contribuintes/ServicosOnline.jsp";
        }

        return page;
    }

    private static String checkString(String str) {
        //String[] DENYED_CHARS = {"<", ">", ";", ":", "?", "=", "*"}
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        for (String s : new String[]{"<", ">", ";", ":", "?", "=", "*"}) {
            if (str.contains(s)) {
                return StringEscapeUtils.escapeHtml(str);
            }
        }
        return str;
    }

}
