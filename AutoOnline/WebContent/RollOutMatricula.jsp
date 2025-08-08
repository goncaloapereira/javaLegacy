<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/engine.js"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/interface/Remote.js"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/util.js"></script>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%
    String forwardUrl= (request.getParameter("url")==null)?"":request.getParameter("url");
    
    String timestamp = "";
    if (request.getParameter("requestTimestamp") == null) {
        timestamp = (String) request.getAttribute("requestTimestamp");
        //System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));
    }else{
        timestamp = (String) request.getParameter("requestTimestamp");
        //System.out.println("foi buscar ao parameter="+request.getParameter("requestTimestamp"));
    }
    
	String mensagemErro=(request.getParameter("erro")==null)?"":(String)request.getParameter("erro");

    String controller = (String)request.getParameter("contr");
    if(controller == null)
        controller = "CertificadosController";
    
    
    AppProperties app = new AppProperties();
    String recaptcha_site= app.getPropertyValue("RECAPTCHA_SITE");
%>

<%@include file='header.jsp'%>

<%if(session.getAttribute("certificado")==null){ %>
<script type="text/javascript">
  function showErrorMsg() {
	  $("#errorCaptcha").show();
	  $("#g-recaptcha").hide();
  }
  var recaptcha_id;
  var recaptchaReady = function() {
		jQuery("div[id=g-recaptcha]").html("");
		recaptcha_id= grecaptcha.render("g-recaptcha",{"sitekey": "<%out.print(recaptcha_site);%>","callback":"fetchMat","error-callback":"showErrorMsg"});
  };
</script>
<%} %>

<script src="https://www.google.com/recaptcha/api.js?onload=recaptchaReady&render=explicit&hl=<%=session.getAttribute("language")%>" async defer></script>
<div id="lightbox" class="overlay">
    <img src="/AutoOnlineProd/includes/images/loader.gif"/>
</div>
<div class="corpo">
    <form id="shiftApplicacoes" name="shiftApplicacoes"  method="post" >
        <div class="middle_2col">
            <div class="bluestyle">
                <h3>Insira a Matrícula do pedido</h3>
     
         <% if(!mensagemErro.equals("")){ 
        	String code = "";
         %>
			<div class="error">
				<span class="obrigatorio">
				
					 <% 
					 String result = mensagemErro.substring(1, mensagemErro.length() - 1);

					 if(result.substring(0,6).equals("error.")){
							if(result.substring(6,13).equals("message")){
								if(result.length()-13 == 2){
									code = " E0" + result.substring(13,result.length()) + " - ";
								}else if(result.length()-13 == 1){
									code = " E00" + result.substring(13,result.length()) + " - ";
								}else{
									code = " E" + result.substring(13,result.length()) + " - ";
								}
							}
						}
		       		 %>			    
		       		<b><%out.println(code);code = "";%>	</b> 	       		   		 		 		        		   		 		
					<fmt:message bundle="${content}" key="<%=result %>">
					</fmt:message>
				</span>
			</div>
		<%} %>
                
                <div class="corpo_coluna">
                    
    <!--           //  <input id="encmat" name="encmat" type="hidden" />-->


                
                <%if(forwardUrl.equals("Certificados/CertificadosController?action=registoinicial1")){ %>
                
                <label for="matricula"><fmt:message bundle="${content}" key="vd.matricula" /></span></label><br />
                    <input name="matricula" id="matricula" size="8" maxlength="8" type="text" onmouseover="Tip('XX-XX-XX', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
                </div>

                <input id="url" name="url" type="hidden" value='<%= forwardUrl %>' />
                <input id="url" name="contr" type="hidden" value='<%= controller %>' />
                
                <br>
                <div class="corpo_coluna" style='width:600px;' hidden>
                	<div id="errorCaptcha" class='error' hidden>O seu browser precisa de ser actualizado para poder criar este pedido.</div>
                    <div style="float:left;" id="g-recaptcha" class="g-recaptcha" data-sitekey="<%out.print(recaptcha_site);%>" data-callback="fetchMat">
<!--                         <div id="errorCaptcha" class='error' hidden>O seu browser precisa de ser actualizado para poder criar este pedido.</div>
 -->                    </div>
                </div>
               
                <div>
<!--                    <button onclick="javascript:valMatricula();">Validar</button>-->
                    <button class="submit-lightbox" type="submit" id="continuar">Validar</button>
                </div>
                
                <br class="break">
                
                    </form>
                
                <form action="CertificadosController?action=uploadDoc" name="anexo" method="post" enctype="multipart/form-data" onsubmit="upload.disabled = true; return true;"> 	
			
					Seleccionar Ficheiro<br>
					<input id="fileupload" type="file" size="20" maxlength="100" name="fname"> 
					<input type="submit" value="Upload" id="upload" name="upload">
				</form>
		
		                <div class="text_right">
                	<% String cancelButton = request.getHeader("referer"); 
	       				if(cancelButton == null) {
	       					cancelButton = "/AutoOnlineProd";
	       				}		
	       			%>
                    <span class="go"><a href="<%= cancelButton %>"><img src="/AutoOnlineProd/includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
                </div>
            </div>
        </div>

		
<%} else { %>

<label for="matricula"><fmt:message bundle="${content}" key="vd.matricula" /><span class="obrigatorio">*</span></label><br />
                    <input name="matricula" id="matricula" size="8" maxlength="8" type="text" onmouseover="Tip('XX-XX-XX', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
                </div>

                <input id="url" name="url" type="hidden" value='<%= forwardUrl %>' />
                <input id="url" name="contr" type="hidden" value='<%= controller %>' />

                <br class="break"/><br/>
                <div class="corpo_coluna" style='width:600px;' id="captchaDiv">
               		<div id="errorCaptcha" class='error' hidden>O seu browser precisa de ser actualizado para poder criar este pedido.</div>
                    <div style="float:left;" id="g-recaptcha" class="g-recaptcha" data-sitekey="<%out.print(recaptcha_site);%>" data-callback="fetchMat">
<!--                         <div id="errorCaptcha" class='error' hidden>O seu browser precisa de ser actualizado para poder criar este pedido.</div>
 -->                    </div>
                </div>
                <br class="break"/>

                <div>
<!--                    <button onclick="javascript:valMatricula();">Validar</button>-->
                    <button class="submit-lightbox" type="submit" id="continuar">Validar</button>
                </div>
                
                <br class="break">
                
                                <div class="text_right">
                	<% String cancelButton = request.getHeader("referer"); 
	       				if(cancelButton == null) {
	       					cancelButton = "/AutoOnlineProd";
	       				}		
	       			%>
                    <span class="go"><a href="<%= cancelButton %>"><img src="/AutoOnlineProd/includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
                </div>
            </div>
        </div>
    </form>
<% } %>
</div>
     
            <% String errorMessage = (String)session.getAttribute("errorMessage");
            if(errorMessage != null){%>
            <script>setTimeout(() => {
        		alert("<fmt:message bundle="${content}" key="<%=errorMessage%>" />");
			}, 1);</script>
            <% session.setAttribute("errorMessage", null); }%>
    
<script type="text/javascript"><!--//--><![CDATA[//><!--

    $('#shiftApplicacoes').submit(function(){
    
        if(dwr.util.getValue("matricula").length < 3 ||
        		dwr.util.getValue("matricula").length > 8 ||
                dwr.util.getValue("matricula").match(/^\d{2}\-\d{2}\-[A-z]{2}$|^\d{2}\-[A-z]{2}\-\d{2}$|^[A-z]{2}\-\d{2}\-\d{2}$|^(A|AN|AV|BE|BN|BR|C|CB|E|FA|GD|H|L|LE|M|P|PT|SA|SE|VI|VC|VR|VS)\-[0-9]{1,6}$/gi) == null){
        
			alert("<fmt:message bundle="${content}" key="error.message89" />");
            javascript:jQuery('#lightbox').hide();
        }
        else {
	        var url = ("<%=controller%>?action=rollOut&url=<%= forwardUrl %>");
	        $("#shiftApplicacoes").prop('action', url);
	        $("#shiftApplicacoes").submit();
        }
        
        return false;
    
    });

//--><!]]></script>
<%@include file="../jspf/session.jspf"%> 
<%@include file='footer.jsp'%>