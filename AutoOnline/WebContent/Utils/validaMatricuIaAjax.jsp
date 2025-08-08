<%@page import="com.google.gson.Gson"%>
<%@page import="static novabase.itij.autoonline.utils.AppUtils.ContentType.Type.JSON"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%@page import="java.io.IOException"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.utils.AppUtils"%>
<%@page import="pt.mj.igfej.auto.utils.*"%>
<%@page import="org.apache.log4j.Logger" %>
<%@page import="java.util.Map" %>
<%@page import="java.util.Enumeration" %>
<%@page import="java.util.regex.Pattern" %>
<%@page import="java.util.regex.Matcher" %>

<%
    Logger logger = Logger.getLogger("NFP");
    final VoPedidosRegisto pedido = new VoPedidosRegisto();
    String plate=request.getParameter("plate");
  	String gRecaptchaResponse = request.getParameter("gRecaptchaResponse");
    //@page import="nl.captcha.Captcha"
	  //String captchaImage=request.getParameter("captcha");
	  boolean verify=false;
	  String nomeReq= request.getParameter("nome_requerente");
	  String emailReq= request.getParameter("email_requerente");
    String allParameters="IP:"+request.getRemoteAddr();
	  Integer val_mat_tot= (Integer) session.getAttribute("val_mat_tot");
	  if (val_mat_tot==null) val_mat_tot=3;
//	  try {
//			verify = VerifyRecaptcha.verify(gRecaptchaResponse);
//	  } catch (IOException ioEx) {
//			logger.error("DDEBUG PEDIDO CERT: RECAPTCHA FAILED :"+ioEx);
//    }
    verify = true;

    /*Map<String, String[]> parameters = request.getParameterMap();
    for (Map.Entry<String, String[]> entry : parameters.entrySet()) {
        //if (entry.getKey().startsWith("question")) {
        //String[] values = entry.getValue();
        allParameters=allParameters+" "+entry.getKey()+"="+entry.getValue()[0]+";";
    }*/
    Enumeration headerNames = request.getHeaderNames();
    while (headerNames.hasMoreElements()) {
    	String key = (String) headerNames.nextElement();
    	String value = request.getHeader(key);
    	//map.put(key, value);
    	allParameters=allParameters+" "+key+"="+value+";";
    }
    
    //logger.error("DDEBUG PEDIDO CERT: "+plate+":"+verify+":"+val_mat_tot+":"+nomeReq+":"+emailReq+":"+allParameters);
    pedido.setMatricula(plate);
  	if (val_mat_tot<=0) {
  		//request.getSession().setAttribute(Captcha.NAME,null);
  		verify=false;
  	}

    String msg = null;
    response.setContentType(JSON.toString());

    if (StringUtils.isNotEmpty(plate) && verify // StringUtils.isNotEmpty(captchaImage)
    		&& StringUtils.isNotEmpty(nomeReq) && StringUtils.isNotEmpty(emailReq)) {
		  //final Captcha captcha = (Captcha) request.getSession().getAttribute(Captcha.NAME);
		  Pattern pattern = Pattern.compile(Constants.MATRICULA_REGEX);
		  Matcher matcher = pattern.matcher(plate);
		  if (!matcher.matches()) {
		    String code = "89";
		    String err = AppUtils.Internationalization.getPropertyValue("error.message"+code, (String) session.getAttribute("language"));
			  /* logger.error("DDEBUG PEDIDO CERT: "+plate+":"+err); */
			  response.getWriter().write("{\"msg\":\"" + StringEscapeUtils.escapeJavaScript("<b>E00" + code + " - </b>" + err) + "\"}");
		  	return;
		  }
		  pattern = Pattern.compile("^.+@.+(\\.[^\\.]+)+$"); 
		  matcher = pattern.matcher(emailReq);

		  if (verify && matcher.matches()) {
			//  if (captcha != null && captcha.isCorrect(captchaImage) && matcher.matches())
                    msg= Utils.validaMatriculaObtemImposto(pedido, Constants.ACTO_PEDIDO_CERTIDAO, Constants.REVENDEDOR_NENHUM, false);
		    session.setAttribute("val_mat_tot",val_mat_tot-1);
		    session.setAttribute("captcha_state","ok");
		  }
    }
    
    if (StringUtils.isNotEmpty(msg)) {

        String code = StringUtils.EMPTY;

        try {
            code = AppUtils.UI.getErrorCode(msg);
            msg = AppUtils.Internationalization.getPropertyValue(msg, (String) session.getAttribute("language"));
        } catch (IOException ioEx) {
            // quiet exception
        }

        response.getWriter().write("{\"msg\":\"" + StringEscapeUtils.escapeJavaScript("<b>" + code + "</b>" + msg) + "\"}");
        return;

    }

    response.getWriter().write(new Gson().toJson(pedido));
%>