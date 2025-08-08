<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>

<% 
	String timestamp = "";
	if (request.getParameter("requestTimestamp") == null) {
	    timestamp = (String) request.getAttribute("requestTimestamp");
	    //System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));
	}else{
	    timestamp = (String) request.getParameter("requestTimestamp");
	    //System.out.println("foi buscar ao parameter="+request.getParameter("requestTimestamp"));
	}	

	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
	String limite=(request.getAttribute("limite")==null)?"":(String)request.getAttribute("limite");
	String extensao=(request.getAttribute("extensao")==null)?"":(String)request.getAttribute("extensao");
	
	String documentos=(request.getAttribute("documentos")==null)?"":(String)request.getAttribute("documentos");
	int validateDoc=(request.getAttribute("validateDoc")==null)?0:(Integer)request.getAttribute("validateDoc");
%>			
			
<%@include file='header.jsp'%>
<script type="text/javascript"><!--//--><![CDATA[//><!--
function validateForm(){
	if (!FormCheckGeneric(document.anexo,'fname','Ficheiro','fname'))
		return void(0);
	
	document.forms.anexo.action="CertificadosController?action=novopedidoRT3&transitorioPasso=3&requestTimestamp=" + <%= timestamp %>;
	document.forms.anexo.submit();     
	return true;
}
//--><!]]></script>
<div class="corpo">
	<div class="middle_2col">
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <fmt:message bundle="${content}" key="criacao.transitoriotitle" />
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1><fmt:message bundle="${content}" key="criacao.transitoriotitle" /></h1>
		<p>&nbsp;</p>
		<% if(!mensagemErro.equals("")){ %>
			<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
			<div class="mensagem_aviso">
			<span class="obrigatorio">
				<fmt:message bundle="${content}" key="<%=mensagemErro %>">
					<fmt:param><%=limite %></fmt:param>
					<fmt:param><%=extensao %></fmt:param>
				</fmt:message>
			</span>
			</div>
			<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br />
		<%} %>
		
		<h2>3- <fmt:message bundle="${content}" key="criacao.transitoriostep3" /></h2>
		<br/>
		<form name="anexo" method="post" enctype="multipart/form-data" onSubmit="javascript:validateForm();"> 	
			<fmt:message bundle="${content}" key="criacao.selectfile" /><span class="obrigatorio">*</span><br/>
			<label for="fileupload">&nbsp;</label>
			<input id="fileupload" type="file" size="20" maxlength="100" name="fname" /> 
			<input type="submit" value="Upload" />
		</form>
		<br class="break"/>
		<span  class="go"><fmt:message bundle="${content}" key="criacao.faqmessage" /><a href="../conteudos/faq.jsp" target="_blank"><img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />"  /></a></span>
		
		<br class="break"/><br/> 
		<h3><fmt:message bundle="${content}" key="pedido.docstitle" /></h3>
		<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
		    <th><fmt:message bundle="${content}" key="pedido.docsname" /></th>
		    <th class="text_center"><fmt:message bundle="${content}" key="pedido.docsremove" /></th>
		  </tr>
		  <%=documentos %>
		</table>
		
		<form action="CertificadosController?action=novopedidoRT4&requestTimestamp=<%= timestamp %>" method="post" name="init">
		</form>				
		
		<br class="break"/><br/>
		<div class="break"></div> 
		<div class="text_right">
			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span> 
			<span class="go"><a href="CertificadosController?action=backnovopedidoRT&destino=2&requestTimestamp=<%= timestamp %>"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.back" />"  /> <fmt:message bundle="${content}" key="geral.back" /> </a></span> 
			<span class="go">
				<span onclick="javascript:RTsubmitFormPP3('<%=validateDoc %>');" onkeypress="javascript:RTsubmitFormPP3('<%=validateDoc %>');" title="<fmt:message bundle="${content}" key="geral.continue" />"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></span>
			</span>
		</div>
	</div>
	
	<div class="right">
		<a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
		<div class="Heading_caixa2">
			<h2><fmt:message bundle="${content}" key="geral.steps" /></h2>
		</div>
		<div class="corpo_caixa">
			<ul class="etapas">
		  		<li><span>1</span><fmt:message bundle="${content}" key="criacao.transitoriostep1" /></li>
		  		<li><span>2</span><fmt:message bundle="${content}" key="criacao.transitoriostep2" /></li>
		  		<li class="etapa"><span>3</span><fmt:message bundle="${content}" key="criacao.transitoriostep3" /></li>
		  		<li><span>4</span><fmt:message bundle="${content}" key="criacao.transitoriostep4" /></li>
			  	<li><span>5</span><fmt:message bundle="${content}" key="criacao.transitoriostep5" /></li>
			</ul>
		</div>
	</div>
</div>

<%@include file='footer.jsp'%>