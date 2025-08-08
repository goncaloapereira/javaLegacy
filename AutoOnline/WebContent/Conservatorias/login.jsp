<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8"); %>
<%
    String mensagem = (request.getAttribute("errorMessage") == null) ? "" : (String) request.getAttribute("errorMessage");
    String alteraPassword = (request.getAttribute("alteraPassword") == null) ? "" : (String) request.getAttribute("alteraPassword");
%>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>

<%@include file="header.jsp"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<script type="text/javascript"><!--//--><![CDATA[//><!--
function validateuser(form) {

        if (!FormCheckGeneric(form, 'captchaImage', 'C\363digo de Verifica\347\343o', 'captchaImage')) {
            return void(0);
        }

        if (!FormCheckGeneric(form, 'login', 'Username', 'login'))
            return void(0);

        if (!FormCheckGeneric(form, 'password', 'Password', 'password'))
            return void(0);

        form.submit();
        return true;
    }
//--><!]]></script>
<div class="corpo">
    <form action="ConservatoriasController" method="post" name="login">
        <input type="hidden" value="dologin" name="action" />
        <input type="hidden" value="1" name="formtype" />
        <div class="middle_2col">
            <a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
            <div class="path">
                voltar para: <a href="../homepage.jsp">página inicial</a>
            </div>
            <img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
            <h1>Acesso ao BackOffice</h1>
            <p><span class="obrigatorio">*</span> 
                Campos de preenchimento obrigatório<br /><br /> 
            </p>


            <%if (!mensagem.equals("") || !alteraPassword.equals("")) { %>	

            <div class="error">
                <span class="obrigatorio">

                    <% String code = "";%>

                    <%	if (mensagem.contains("error.message")) { %>

                    <%if (mensagem.length() - 13 == 2) {
                            code = " E0" + mensagem.substring(13, mensagem.length()) + " - ";
                        } else if (mensagem.length() - 13 == 1) {
                            code = " E00" + mensagem.substring(13, mensagem.length()) + " - ";
                        } else {
                            code = " E" + mensagem.substring(13, mensagem.length()) + " - ";
                        } %>

                    <b><%out.println(code);
                        code = "";%>	</b> 	       		   		 		
                        <fmt:message bundle="${content}" key="<%= mensagem%>" />

                    <%	} else if (!alteraPassword.equals("")) {
                        out.println(alteraPassword);
                    } else {%>												
                    <b><%out.println(" E052 - ");%></b> 					
                    <fmt:message bundle="${content}" key="error.message52" />
                    <%}%>



                </span>			
            </div>

            <%}%>

            <div class="corpo_coluna">
                <img src="Captcha.png" alt="" /><a title="Gerar Novo Código de Verificação" style="cursor:pointer;" onclick="javascript:location.reload();"><img src="../includes/images/arrow_refresh.png" style="margin-left:1em;"/></a>
                <br/>
                <label for="captchaImage">Código de Verificação<span class="obrigatorio">*</span></label>
                <br/>
                <input name="captchaImage" id="captchaImage" size="5" value="" type="text" maxlength="5" /><span class="smallerfont">&nbsp;&nbsp;&nbsp;[Escreva os caracteres que vê na imagem para validação do Username e Password]</span>
            </div>	
            <br class="break"/><br/>	
            <label for="login">Username<span class="obrigatorio">*</span></label>
            <br />
            <input id="login" type="text" name="login" value="<%=Apr.nullToEmpty(request.getAttribute("loginValue"))%>" />
            <br />
            <br/>
            <label for="password">Password<span class="obrigatorio">*</span></label>
            <br />
            <input id="password" type="password" name="password" value="<%=Apr.nullToEmpty(request.getAttribute("passwordValue"))%>" />
            <span class="go">
                <span onclick="javascript:validateuser(document.forms.login);" onkeypress="javascript:validateuser(document.forms.login);" title="ok"><img src="../includes/images/go.gif" alt="ok" /></span>
            </span>
        </div>
        <div class="right">
            <a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
            <br/>
        </div>
    </form>
</div>
<%@include file='footer.jsp'%>