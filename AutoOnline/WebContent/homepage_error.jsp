<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%
	String mensagem = (String)request.getAttribute("mensagem");
	if(mensagem==null){
		mensagem = (String)session.getAttribute("mensagem");
	}
%>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@include file="header.jsp"%>
<div class="corpo">
	<div class="middle_2col">
		<br/>
		<div class="obrigatorio" >
				
			<p>Por motivos de manutenção técnica os serviços do Automóvel Online encontram-se temporariamente indisponíveis. Agradecemos a sua compreensão.</p>
					
		</div>
		<div class="break"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>