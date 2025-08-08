<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@ page language="java" session="true" %>
<%@page import="application.properties.*"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%  

	VoPedidosRegisto pedidoCertidao = (session.getAttribute("pedido")==null)? new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
	session.setAttribute("pedido", null);
	VoIntervenientes requerente = (request.getAttribute("requerente")==null)? new VoIntervenientes():(VoIntervenientes)request.getAttribute("requerente");
	
	String errorMessage = (String)request.getAttribute("errorMessage");
	
	AppProperties app = new AppProperties();
	String recaptcha_site= app.getPropertyValue("RECAPTCHA_SITE");
	
%>
<% session.setAttribute("captcha_state",null); %>

<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@include file='header.jsp'%>

<script type="text/javascript">
  var recaptcha_id;
  var recaptchaReady = function() {
		jQuery("div[id=g-recaptcha]").html("");
		recaptcha_id= grecaptcha.render("g-recaptcha",{"sitekey": "<%out.print(recaptcha_site);%>",callback:"fetchMat"});
  };
</script>

<script src="https://www.google.com/recaptcha/api.js?onload=recaptchaReady&render=explicit&hl=<%=session.getAttribute("language")%>" async defer></script>

<div id="lightbox" class="overlay">
    <img src="includes/images/loader.gif"/>
</div>
<div class="corpo">
    <form name="certidao1" action="FrontOfficeController" method="post" name="init">
        <input type="hidden" name="action" value="dopedidocertidao" id="action"/>
        <input type="hidden" name="lang" value="<%=session.getAttribute("language")%>"/>
        <div class="middle_2col">
            <a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
            <div class="path">
                <fmt:message bundle="${content}" key="geral.backto" /> <a href="FrontOfficeController" title="<fmt:message bundle="${content}" key="geral.homepage" />"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <fmt:message bundle="${content}" key="certidao.title" />
            </div>
            <img src="includes/images/spacer.gif" width="369px" height="1px" alt=" " />
            <h1><fmt:message bundle="${content}" key="certidao.title" /></h1>
            <p><span class="obrigatorio">*</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr" /></p>
            <p>&nbsp;</p>
            <%-- Error Message --%>
            <div class="error" <%if(errorMessage == null){%>style="display: none;"<%}%>>
                <span class="obrigatorio" id="messageError">                    
                    <%	
                    if(errorMessage != null){
                            String code = "";
                            if(errorMessage.substring(0,6).equals("error.")){
                                   if(errorMessage.substring(6,13).equals("message")){
                                           if(errorMessage.length()-13 == 2){
                                                   code = " E0" + errorMessage.substring(13,errorMessage.length()) + " - ";
                                           }else if(errorMessage.length()-13 == 1){
                                                   code = " E00" + errorMessage.substring(13,errorMessage.length()) + " - ";
                                           }else{
                                                   code = " E" + errorMessage.substring(13,errorMessage.length()) + " - ";
                                           }
                                   }
                           }
                    %>	

                        <b><%out.println(code);code = "";%>	</b> 	       		   		 		
                        <fmt:message bundle="${content}" key="<%=errorMessage%>" />

                    <%}%>
                </span>
            </div>
            <%-- </Error Message --%>
            <h2><fmt:message bundle="${content}" key="certidao.subheader" /></h2>
            <div class="break"><img src="includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
            <h3><fmt:message bundle="${content}" key="vd.veiculo" /></h3>
            <div class="corpo_coluna js-plate">
                <label for="matricula"><fmt:message bundle="${content}" key="vd.matricula" /><span class="obrigatorio">*</span></label>
                <br/>
                <input name="matricula" id="matricula" size="8" type="text" maxlength="8" value="<%=StringEscapeUtils.escapeHtml(Apr.nullToEmpty(pedidoCertidao.getMatricula()))%>"/>				
                <div class="exemplo">XX-XX-XX</div>
            </div>
            <br class="break"/><br/>
            <div class="corpo_coluna">
                <label for="marca"><fmt:message bundle="${content}" key="vd.marca" /></label>
                <br/>
                <input readonly="readonly" name="marca" id="marca" type="text" maxlength="25" value="<%=StringEscapeUtils.escapeHtml(Apr.nullToEmpty(pedidoCertidao.getMarca()))%>"/>
            </div>
            <div class="corpo_coluna">
                <label for="quadro"><fmt:message bundle="${content}" key="vd.quadro" /></label>
                <br/>
                <input readonly="readonly" name="quadro" size="25" id="quadro" type="text" value="<%=StringEscapeUtils.escapeHtml(Apr.nullToEmpty(pedidoCertidao.getNumQuadro()))%>"/>
            </div>
            <br class="break"/><br/>
            <div class="break"></div>
            <h3><fmt:message bundle="${content}" key="certidao.requerente" /> </h3>		
            <div class="corpo_coluna">
                <label for="nome_requerente"><fmt:message bundle="${content}" key="geral.nome" /><span class="obrigatorio">*</span></label>
                <br/>
                <input id="nome_requerente" name="nome_requerente" type="text" value="<%=StringEscapeUtils.escapeHtml(Apr.nullToEmpty(requerente.getNome()))%>" size="45" maxlength="160" />
            </div>
            <br class="break"/><br/> 
            <div class="corpo_coluna">
                <label for="email_requerente"><fmt:message bundle="${content}" key="geral.email" /> <span class="obrigatorio">*</span></label>
                <br/>
                <input name="email_requerente" id="email_requerente" type="text" value="<%=StringEscapeUtils.escapeHtml(Apr.nullToEmpty(requerente.getEmail()))%>" maxlength="50" />
            </div>
            <br class="break"/><br/>
            <div class="corpo_coluna" style='width:600px;'>
<%--                 <div style="float:left;" id="g-recaptcha" class="g-recaptcha" data-sitekey="<%out.print(recaptcha_site);%>" data-callback="fetchMat">
                    <div class='error'>O seu browser precisa de ser actualizado para poder criar este pedido.</div>
								</div> --%>
            </div>
            <br class="break"/><br/>
            <div class="break"></div>
            <div class="text_right">
                <%--- cancel ---%>
                <span class="go">
                    <a href="FrontOfficeController" title="<fmt:message bundle="${content}" key="geral.cancel" />">
                        <img src="includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> 
                        <fmt:message bundle="${content}" key="geral.cancel" />
                    </a>
                </span> 
                <%-- go on --%>    
                <span class="go">
                    <span id="continuar" title="<fmt:message bundle="${content}" key="geral.continue" />" class="submit-lightbox">
                        <label><fmt:message bundle="${content}" key="geral.continue" /></label>
                        <img src="includes/images/go.gif" alt="continuar"  />
                    </span>
                </span>
                <br class="break"/><br/>
            </div>
        </div>
        <div class="right">
            <a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
            <br/>
            <div class="Heading_caixa2"><h2><fmt:message bundle="${content}" key="geral.steps" /> </h2></div>
            <div class="corpo_caixa">
                <ul class="etapas">
                    <li class="etapa"><span>1</span><fmt:message bundle="${content}" key="certidao.step1" /> </li>
                    <li><span>2</span><fmt:message bundle="${content}" key="certidao.step2" /></li>
                </ul>
            </div>
        </div>
    </form>
</div>
<%@include file='footer.jsp'%>