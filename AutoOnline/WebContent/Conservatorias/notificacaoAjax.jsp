<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="static novabase.itij.autoonline.utils.AppUtils.DateTime.DatePattern.DATE2"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%@page import="static novabase.itij.autoonline.utils.AppUtils.ContentType.Type.JSON"%>
<%@page import="novabase.itij.autoonline.utils.AppUtils"%>
<%@page import="java.text.ParseException"%>
<%@page import="java.util.Date"%>
<%@page import="org.apache.commons.lang.time.DateUtils"%>
<%

    String msg = StringUtils.EMPTY;

    try {

        Date confirmationDate, presentationDate;

        try {
            confirmationDate = DateUtils.parseDate(request.getParameter("confirmationDate"), new String[]{DATE2.toString()});
        } catch (ParseException pex) {
            throw new Exception("Inseriu uma data inválida.");
        }

        if (confirmationDate.after(new Date())) {
            throw new Exception("A data de confirmação pode ser superior á data atual.");
        }

        try {
            presentationDate = DateUtils.parseDate(request.getParameter("presentationDate"), new String[]{DATE2.toString()});
        } catch (ParseException pex) {
            throw new Exception("De momento não é possivel realizar esta operação.");
        }

        if (confirmationDate.before(presentationDate)) {
            throw new Exception("A data de confirmação não pode ser inferior á data de apresentação.");
        }

    } catch (Exception ex) {
        msg = ex.getMessage();
    }

    response.setContentType(JSON.toString());    
    response.getWriter().write("{\"msg\":\"" + StringEscapeUtils.escapeJavaScript(msg) + "\"}");

%>

