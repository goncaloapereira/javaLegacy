<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="application.properties.Constants"%>

<% 
	String timestamp = "";
	if (request.getParameter("requestTimestamp") == null) {
        timestamp = (String) request.getAttribute("requestTimestamp");
        //System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));
	}else{
        timestamp = (String) request.getParameter("requestTimestamp");
        //System.out.println("foi buscar ao parameter="+request.getParameter("requestTimestamp"));
	}

	VoPedidosRegisto pedido = (VoPedidosRegisto)session.getAttribute("pedido");
	VoIntervenientes interveniente = (VoIntervenientes)session.getAttribute("proprietario");
	VoIntervenientes representante = (VoIntervenientes)session.getAttribute("representante");
	
%>
<%@include file='header.jsp'%>
<div class="corpo">
<form action="CertificadosController?action=novopedidoAp4&requestTimestamp=<%= timestamp %>" method="post" name="init">
	<div class="middle_2col">
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <fmt:message bundle="${content}" key="criacao.apreensaotitle" />
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1><fmt:message bundle="${content}" key="criacao.apreensaotitle" /></h1>
		<p>&nbsp;</p>
		<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
		<div class="mensagem_aviso">
			<span class="obrigatorio">
				<fmt:message bundle="${content}" key="criacao.apreensaowarning1">
					<fmt:param><%=pedido.getMatricula() %></fmt:param>
				</fmt:message>
			</span>
		</div>
		<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br />
		
		<h2>2- <fmt:message bundle="${content}" key="criacao.apreensaostep2" /></h2>
		<!-- <h3>Valor Pagamento</h3>
		<div class="corpo_coluna">
             Emolumento
             <br/>
             <span class="label"><%//=pedido.getValorApr()%> &euro;</span>
		</div>		
		<br class="break"/><br/>
        <div class="break"></div>
         -->  
                  
		<%@include file="../jspf/veiculoDetailTRD.jspf"%>
				
        <div class="break"></div>
        <h3><fmt:message bundle="${content}" key="interv.proptitle" /></h3>
       
		<%@include file="../jspf/intervenienteDetailTRD.jspf"%>
        		
		<%if(representante.getNome() !=null && !(representante.getNome()).equals("")){ %>
			<h3><fmt:message bundle="${content}" key="interv.repproptitle" /></h3>
			
			<%@include file="../jspf/representanteDetailTRD.jspf"%>
	  	<%} %>
	  	
		<div class="break"></div>
		<div class="text_right">
	     	<span class="go"><a href="CertificadosController?action=recusapedidoAp&requestTimestamp=<%= timestamp %>"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
	     	<span class="go"><a href="CertificadosController?action=novopedidoAp&requestTimestamp=<%= timestamp %>"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.back" />"  /> <fmt:message bundle="${content}" key="geral.back" /> </a></span> 
			<span class="go">
				<span id="continuar" onclick="javascript:submitFormPA3();" onkeypress="javascript:submitFormPA3();" title="<fmt:message bundle="${content}" key="geral.continue" />"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></span>
			</span>		
		</div>
	</div>
	
	<div class="right">
		<br/>
		<div class="Heading_caixa2">
			<h2><fmt:message bundle="${content}" key="geral.steps" /></h2>
		</div>
		<div class="corpo_caixa">
			<ul class="etapas">
		  		<li><span>1</span><fmt:message bundle="${content}" key="criacao.apreensaostep1" /></li>
		  		<!-- <li><span>2</span>Envio de Documentação</li> -->
		  		<li class="etapa"><span>2</span><fmt:message bundle="${content}" key="criacao.apreensaostep2" /></li>
		  		<li><span>3</span><fmt:message bundle="${content}" key="criacao.apreensaostep3" /></li>		  		
			</ul>
		</div>
	</div>
</form>
</div>
<%@include file='footer.jsp'%>
