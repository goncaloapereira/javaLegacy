<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Logout</h1>
		<p>&nbsp;</p>
		<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
		<div class="mensagem_aviso">
		Logout efectuado com sucesso<br /><br />
		Para sua segurança deverá <span class="obrigatorio"><span class="plainlink" onclick="window.close();" onkeypress="window.close();">fechar a janela do explorador (browser).</span></span>
		</div>
		<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br />
	</div>
	<div class="right">
		<a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>
<%

%>

