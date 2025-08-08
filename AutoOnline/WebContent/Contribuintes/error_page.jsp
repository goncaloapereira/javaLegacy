<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@include file="header.jsp"%>
<%
	String mensagem = (request.getAttribute("mensagem")==null)?"":(String)request.getAttribute("mensagem");
%>
<div class="corpo">
	<div class="middle_2col">
		<br/>
				<div class="error">
				<span class="obrigatorio">
				
					<% String code = "";
					
					if(mensagem.equals("")){ %>
					
							<b><%out.println(" E052 - ");%></b> 	
							
							<fmt:message bundle="${content}" key="error.message52" />
		
					<%	} else if (mensagem.contains("error.message")) { %>
					
							<%if(mensagem.length()-13 == 2){
								code = " E0" + mensagem.substring(13,mensagem.length()) + " - ";
							}else if(mensagem.length()-13 == 1){
								code = " E00" + mensagem.substring(13,mensagem.length()) + " - ";
							}else{
								code = " E" + mensagem.substring(13,mensagem.length()) + " - ";
							} %>
																			
							<b><%out.println(code);code = "";%>	</b> 	       		   		 		
							<fmt:message bundle="${content}" key="<%= mensagem %>" />
				
					<%	}else {
							out.println(mensagem); 
						}
					%>
									
			</span>			
		</div>
        <div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<div class="text_right">
			<span class="go"><a href="ContribuinteController?action=servicosonline"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.exit" />" /> <fmt:message bundle="${content}" key="geral.exit" /> </a></span>
		</div>
	</div>
	<div class="right">
		<a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>
