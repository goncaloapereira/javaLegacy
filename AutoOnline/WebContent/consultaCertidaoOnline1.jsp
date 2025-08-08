<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="application.properties.*"%>

<%
	String recusa = request.getAttribute("recusa")==null?"":(String)request.getAttribute("recusa");
	String pedidoCertidao = request.getAttribute("pedidoCertidao")==null?"":(String)request.getAttribute("pedidoCertidao");
	String matriculaCertidao = request.getAttribute("matriculaCertidao")==null?"":(String)request.getAttribute("matriculaCertidao");
	String permissaoAcesso = request.getAttribute("permissaoAcesso")==null?"":(String)request.getAttribute("permissaoAcesso");
	AppProperties app = new AppProperties();
	String recaptcha_site= app.getPropertyValue("RECAPTCHA_SITE");
%>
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

<div class="corpo">
<form action="FrontOfficeController" method="post" name="init">
	<input type="hidden" name="action" id="action" value="dodownloadcertidao"/>
	<div class="middle_2col">
		<input type="hidden" name="flagSubmitPCO" id="flagSubmitPCO" value="" />
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" />: <a href="FrontOfficeController" title="<fmt:message bundle="${content}" key="geral.backto" />"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <fmt:message bundle="${content}" key="certidao.consultatitle" />
  		</div>
		<img src="includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1><fmt:message bundle="${content}" key="certidao.consultatitle" /></h1>
		<p>&nbsp;</p>		
		<h2><fmt:message bundle="${content}" key="certidao.insaccesscode" /> </h2>
		<div class="mensagem_aviso_top"><img src="includes/images/msg_top_right.gif" alt=" " /></div>
		<div class="mensagem_aviso">
		<p><fmt:message bundle="${content}" key="certidao.insmessagetitle1" /></p>
		<br/>
		<p><fmt:message bundle="${content}" key="certidao.insmessagetitle2" /></p>
		</div>
		<div class="mensagem_aviso_bottom"><img src="includes/images/msg_bottom_right.gif" alt=" " /></div>
		<br/>
		<div class="corpo_coluna">
<%--                 <div style="float:left;" id="g-recaptcha" class="g-recaptcha" data-sitekey="<%out.print(recaptcha_site);%>">
                    <div class='error'>O seu browser precisa de ser actualizado para poder consultar este pedido.</div>
                </div> --%>
		  
		  <!--
			<img src="Captcha.png" alt="" />
			<br/>
			<label for="captchaImage"><fmt:message bundle="${content}" key="certidao.verifycode" /><span class="obrigatorio">*</span></label>
			<br/>
			<input name="captchaImage" id="captchaImage" size="5" value="" type="text" maxlength="5" /><span class="smallerfont">&nbsp;&nbsp;&nbsp;[<fmt:message bundle="${content}" key="certidao.verifycodehint" />]</span>
			 -->
		</div>
		<br class="break"/><br/>
	    <div class="corpo_coluna">
			<h3><label for="codigo_acesso_1"><fmt:message bundle="${content}" key="certidao.accesscode" /></label></h3>
			<input name="codigo_acesso_1" id="codigo_acesso_1" value="<%=request.getAttribute("chave_1")==null?"":request.getAttribute("chave_1")%>" size="4" type="text" maxlength="4" />
			-
			<label for="codigo_acesso_2"></label>
			<input name="codigo_acesso_2" id="codigo_acesso_2" value="<%=request.getAttribute("chave_2")==null?"":request.getAttribute("chave_2")%>" size="4" type="text" maxlength="4" />
			-
			<label for="codigo_acesso_3"></label>
			<input name="codigo_acesso_3" id="codigo_acesso_3" value="<%=request.getAttribute("chave_3")==null?"":request.getAttribute("chave_3")%>" size="4" type="text" maxlength="4" />
	    </div>
	    <br class="break"/><br/>
	    <br/>
		
	    <% if(!recusa.equals("")){ 
                	String code = "";
        %>
			<div class="error">
				<span class="obrigatorio">
				
					 <%	if(recusa.substring(0,6).equals("error.")){
							if(recusa.substring(6,13).equals("message")){
								if(recusa.length()-13 == 2){
									code = " E0" + recusa.substring(13,recusa.length()) + " - ";
								}else if(recusa.length()-13 == 1){
									code = " E00" + recusa.substring(13,recusa.length()) + " - ";
								}else{
									code = " E" + recusa.substring(13,recusa.length()) + " - ";
								}
							}
						}
		       		 %>	
		       		 
		       		<b><%out.println(code);code = "";%>	</b> 	       		   		 		
					<fmt:message bundle="${content}" key="<%=recusa %>">
					<%	if(!permissaoAcesso.equals("")){%>
						<fmt:param><%=permissaoAcesso %></fmt:param>
					<%} %>
					<%	if(!pedidoCertidao.equals("")){%>
						<fmt:param><%=pedidoCertidao %></fmt:param>
					<%} %>
						<%	if(!matriculaCertidao.equals("")){%>
						<fmt:param><%=matriculaCertidao %></fmt:param>
					<%} %>
					</fmt:message>
					
				</span>
			</div>
		<%} %>
		
		
		<br/><br/>
	    <div class="text_right">
	    <% String cancelButton = request.getHeader("referer"); %>
	    <span class="go"><a href="<%= cancelButton %>" title="<fmt:message bundle="${content}" key="geral.cancel" />"><img src="includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span> <span class="go"><span onclick="javascript:validaConsulta();" onkeypress="javascript:validaConsulta();" title="<fmt:message bundle="${content}" key="geral.confirm" />"><fmt:message bundle="${content}" key="geral.confirm" /> <img src="includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.confirm" />" /></span></span>
	    </div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</form>
</div>
<%@include file='footer.jsp'%>
