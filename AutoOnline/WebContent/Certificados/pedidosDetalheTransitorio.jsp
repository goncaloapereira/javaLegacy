<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="application.properties.AppProperties"%>
<%@page import="novabase.itij.autoonline.data.*"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%
	String timestamp = (String) request.getAttribute("requestTimestamp");
	
	AppProperties props = new AppProperties();
	
	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedidoDetalhe");
	VoRefMbPedido refMb =  (VoRefMbPedido) session.getAttribute("refMb");
	VoIntervenientes interveniente = null; 
	VoIntervenientes representante = null; 
		
	String origempedido = (request.getAttribute("origempedido")==null)?"":(String)request.getAttribute("origempedido");
	String listaDocumentos = (String) session.getAttribute("listaDocumentos");
	
%>
<%@include file='header.jsp'%>
<form action="CertificadosController?action=editapedido&requestTimestamp=<%= timestamp %>" method="post" name="init">
<div class="corpo">
	<div class="middle_2col">
		<input type="hidden" value="1" name="formtype" id="formtype" />
		<input type="hidden" value="<%=pedido.getNumPedido() %>" name="numPedido" id="numPedido" />
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <a href="CertificadosController?action=backpedidosconsulta"><fmt:message bundle="${content}" key="consulta.title" /></a> &raquo; <fmt:message bundle="${content}" key="detalhe.title" /> <%=pedido.getNumPedido()%>
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1><fmt:message bundle="${content}" key="detalhe.title" /> <%=pedido.getNumPedido() %></h1>
		<p>&nbsp;</p>
		<%if(origempedido.equals("C")){ %>
			<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
			<div class="mensagem_aviso">
				<p><fmt:message bundle="${content}" key="detalhe.printmessage" /></p>
				<p><a href="CertificadosController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&requestTimestamp=<%= timestamp %>" target="_blank"><strong><fmt:message bundle="${content}" key="detalhe.print" /></strong></a></p>
				<%if(pedido.getEstado().equals(Constants.REQUERIDO)){ %>
					<br class="break"/>
					<p>
						<fmt:message bundle="${content}" key="detalhe.paymentmessage1">
							<fmt:param><%=props.getPropertyValue("AO_DIAS_EXPIRACAO") %></fmt:param>
					   	</fmt:message>
					</p>
				<%} %>
			</div>
			<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div>
			<br/>
		<%} %>
		<h2><fmt:message bundle="${content}" key="detalhe.situation" /></h2>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.state" /><br/>
             <span class="label"><%=pedido.getEstadoApr() %></span>
		<%if(pedido.getEstado().equals(Constants.REQUERIDO)){ %>
			<div class="obrigatorio" ><fmt:message bundle="${content}" key="detalhe.paymentmessage2" /></div>	
		<%} %>			
		</div>
		<br class="break" /><br/>
		<%if(pedido.getComentarios()!=null){ %>
			<div class="corpo_coluna">
	            <label for="observacoes"><fmt:message bundle="${content}" key="pedido.motive" /></label><br/>
	            <textarea id="observacoes" name="observacoes" rows="10" cols="70" readonly="readonly" ><%=Apr.value(pedido.getComentarios()) %></textarea>
	        </div>
	        <br class="break" /><br/>
		<%} %>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.numreq" /><br/>
             <span class="label"><%=pedido.getNumPedido()%></span>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.datereq" /><br/>
             <span class="label"><%=Apr.date(pedido.getDataPedido())%></span>
		</div>
		<%if(!("S").equals(pedido.getConfirmacaoOnline())){ %>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.dateaprove" /><br/>
             <span class="label"><%=Apr.date(pedido.getDataConfirmacao())%></span>
		</div>
		<%} %>		
		<br class="break"/><br/>
		<div class="break"></div>
		<%if(refMb!=null){ %>
			<h3><fmt:message bundle="${content}" key="pedido.paymentdata" /></h3>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.entity" /><br/>
	             <span class="label"><%=Apr.value(refMb.getEntidade())%></span>
			</div>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.ref" /><br/>
	             <span class="label"><%=Apr.value(refMb.getReferencia())%></span>
			</div>
			<br class="break"/><br/>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.value" /><br/>
	             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorTotal())%> &euro;</span>
			</div>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.limitdate" /><br/>
	             <span class="label"><%=Apr.date(refMb.getDataLimite())%></span>
			</div>
			<br class="break"/><br/>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.valuepayed" /><br/>
	             <span class="label"><%=Utils.formatMoneyValues(refMb.getValorPago())%> &euro;</span>
			</div>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.datepay" /><br/>
	             <span class="label"><%=Apr.date(refMb.getDataPagamento())%></span>
			</div>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.datepub" /><br/>
	             <span class="label"><%=Apr.date(pedido.getDataPublicacao())%></span>
			</div>
			<br class="break"/><br/>
			<div class="break"></div>
		<%} %>	
		<h3><fmt:message bundle="${content}" key="pedido.valuepayeddesc" /></h3>
		<div class="corpo_coluna">
            <fmt:message bundle="${content}" key="pedido.fee" /><br/>
            <span class="label"><%=Utils.formatMoneyValues(pedido.getValor())%> &euro;</span>
		</div>
		<div class="corpo_coluna">
            <fmt:message bundle="${content}" key="pedido.aggravation" /><br/>
            <span class="label"><%=Utils.formatMoneyValues(pedido.getValorAgravamento())%> &euro;</span>
		</div>
		<!-- <div class="corpo_coluna">
             Urgência
             <br/>
             <span class="label"><%//=pedido.getValorUrgente(true)%> &euro;</span>
		</div> -->
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
            <fmt:message bundle="${content}" key="pedido.onlinereduction" /><br/>
            <span class="label"><%=Utils.formatMoneyValues(pedido.getValorReducao())%> &euro;</span>
		</div>
		<div class="corpo_coluna">
        	<fmt:message bundle="${content}" key="pedido.tax" /><br/>
            <span class="label"><%=Utils.formatMoneyValues(pedido.getValorImpostoSelo())%> &euro;</span>
		</div>
		<div class="corpo_coluna">
            <fmt:message bundle="${content}" key="pedido.totalcost" /><br/>
            <span class="label"><%=Utils.formatMoneyValues(pedido.getValorTotal())%> &euro;</span>
		</div>
		<br class="break"/><br/>
		<div class="break"></div>
		<%if(pedido.getDataAcerto()!=null){%>
			<h3><fmt:message bundle="${content}" key="pedido.acerto" /></h3>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.date" /><br/>
	             <span class="label"><%=Apr.date(pedido.getDataAcerto()) %></span>
			</div>
			<div class="corpo_coluna" >
	             <fmt:message bundle="${content}" key="pedido.description2" /><br/>
	             <span class="label"><%=Apr.value(pedido.getDescricaoAcerto()) %></span>
			</div>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.value" /><br/>
	             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorAcerto()) %> &euro;</span>
			</div>
			<br class="break"/><br/>
			<div class="break"></div>
		<%} %>
		<h3><fmt:message bundle="${content}" key="pedido.transaction" /></h3>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.datesale" /><br/>
             <span class="label"><%=Apr.date(pedido.getDataNegocio())%></span>
		</div>
		<br class="break"/>
		<br/>
		<!-- <div class="corpo_coluna">
             Carácter Urgente
             <br/>
             <span class="label"><%//=pedido.getUrgente(true)%></span>
		</div>
		<br class="break"/>
		<br/> -->		
		<div class="break"></div>
		
		<%@include file="../jspf/veiculoDetailTRD.jspf"%>
        
        <%	// Comprador
			interveniente = (VoIntervenientes) session.getAttribute("intervSujA");
		%>
		<%if(interveniente !=null && interveniente.getNome()!=null){ %>
	        <div class="break"></div>
	        <h2><fmt:message bundle="${content}" key="interv.buyertitle" /></h2>
		
        	<%@include file="../jspf/intervenienteDetailTRD.jspf"%>
		<%} %>

		<% 	// Representante Comprador
			representante = (VoIntervenientes) session.getAttribute("intervRepA");
		%>
		<%if(representante !=null){ %>
			<h2><fmt:message bundle="${content}" key="interv.repbuyertitle" /></h2>
			
			<%@include file="../jspf/representanteDetailTRD.jspf"%>
			
	  	<%} %>
	  	
		<%	// Vendedor
			interveniente = (VoIntervenientes) session.getAttribute("intervSujP");
		%>
		<%if(interveniente !=null && interveniente.getNome()!=null){ %>
	        <div class="break"></div>
			<h2><fmt:message bundle="${content}" key="interv.sellertitle" /></h2>
		
        	<%@include file="../jspf/intervenienteDetailTRD.jspf"%>
		<%} %>

		<%	// Representante Vendedor
			representante = (VoIntervenientes) session.getAttribute("intervRepP");
		%>
		<%if(representante != null){ %>
			<h2><fmt:message bundle="${content}" key="interv.repsellertitle" /></h2>
			
			<%@include file="../jspf/representanteDetailTRD.jspf"%>			
	  	<%} %>
	  	
		<%if(!listaDocumentos.equals("")){ %>
			<div class="break"></div>
			<h3><fmt:message bundle="${content}" key="pedido.docstitle" /></h3>
			<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
			  <tr><th><fmt:message bundle="${content}" key="pedido.docsname" /></th></tr>
			  <%=listaDocumentos %>
			</table>
			<br class="break"/><br/>
		<%} %>	
		<div class="break"></div>
		<div class="text_right">
			<span class="go"><a href="CertificadosController?action=backpedidosconsulta"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.exit" />"  /> <fmt:message bundle="${content}" key="geral.exit" /></a></span>
			<%if(pedido.getEstado() == Constants.CORRECTIVO){ %>
				<span class="go"><a href="CertificadosController?action=editacorrectivoRT&requestTimestamp=<%= timestamp %>"><fmt:message bundle="${content}" key="geral.edit" /><img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.edit" />" /></a></span>
			<%} %>
		</div>
	</div>
	<div class="right">
		<a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>