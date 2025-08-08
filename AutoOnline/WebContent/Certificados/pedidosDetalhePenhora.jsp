<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.*"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%@page import="application.properties.Constants"%>

<%
	String timestamp = (String) request.getAttribute("requestTimestamp");

	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedidoDetalhe");
	
	// irá servir para Requerente, Sujeito Activo e Sujeito Passivo
	VoIntervenientes interveniente = null;
	
	VoEmissaoFactura factura = (VoEmissaoFactura) session.getAttribute("factura");
	
	VoRefMbPedido refMb =  (VoRefMbPedido) session.getAttribute("refMb");
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <a href="CertificadosController?action=backpedidosconsulta"><fmt:message bundle="${content}" key="consulta.title" /></a> &raquo; <fmt:message bundle="${content}" key="detalhe.title" /> <%=pedido.getNumPedido()%>
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1><fmt:message bundle="${content}" key="detalhe.title" /> <%=pedido.getNumPedido()%></h1>
		<p>&nbsp;</p>
		<div class="bluestyle">
		<%if( pedido.getEstado() == Constants.REQUERIDO && refMb != null && refMb.getIdReferencia() != null ){ %>
	        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help2" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()"><img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" /></span>
	        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
	        <h3><fmt:message bundle="${content}" key="pedido.paymentdata" /></h3>
	        <div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
			<div class="mensagem_aviso">
	            <fmt:message bundle="${content}" key="detalhe.message2">
					<fmt:param><%=Apr.value(refMb.getEntidade()) %></fmt:param>
					<fmt:param><%=Apr.value(refMb.getReferencia()) %></fmt:param>
					<fmt:param><%=Utils.formatMoneyValues(refMb.getValor()) %></fmt:param>
					<fmt:param><%=Apr.date(refMb.getDataLimite()) %></fmt:param>
				</fmt:message>	            
	        </div>
			<div class="mensagem_aviso_bottom"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>
		<%}%>
		<% if ( refMb != null && refMb.getIdReferencia() != null ){ %>
			<div>
				<a href="CertificadosController?action=verregistocomprovativo&requestTimestamp=<%= timestamp %>&numPedido=<%=pedido.getNumPedido() %>" target="_blank">
					<fmt:message bundle="${content}" key="consulta.viewproof" />
				</a>
			</div>
		<%} %>
		</div>
		<div class="break"></div>
		<h2><fmt:message bundle="${content}" key="detalhe.situation" /></h2>
		<div class="breakline2"></div>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.state" /><br/>
             <span class="label"><%=pedido.getEstadoApr() %></span>
		</div>
		<div class="corpo_coluna" >
			<fmt:message bundle="${content}" key="pedido.numpresentation" /><br/>
		    <span class="label"><%=Apr.value(pedido.getNumApresentacao()) %></span>
		</div>
		<div class="corpo_coluna">
			<fmt:message bundle="${content}" key="pedido.numacount" /><br/>
		    <span class="label"><%=Apr.value(pedido.getNumConta()) %></span>
		</div>
		
		<br class="break" /><br/>
        <div class="corpo_coluna">
            <fmt:message bundle="${content}" key="pedido.motive" /><br/>
            <textarea id="observacoes" name="observacoes" rows="10" cols="70" readonly="readonly" ><%=Apr.value(pedido.getComentarios()) %></textarea>
        </div>
        <br class="break" /><br/>
		<div class="break"></div>
		
		<%@include file="../jspf/veiculoDetailTRD.jspf"%>
		
        <div class="break"></div>
        <h2><fmt:message bundle="${content}" key="pedido.ppenhora" /><br/></h2>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.amount" /><br/>
             <span class="label"><%=Utils.formatMoneyValues(pedido.getMontantePenhora())%></span>
		</div>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.numprocess" /><br/>
             <span class="label"><%=Apr.value(pedido.getNProcesso())%></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.nopayment" /><br/>
             <span class="label"><%=pedido.getIsencaoPagamentoApr()%></span>
		</div>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.ref" /><br/>
             <span class="label"><%=Apr.value(pedido.getReferenciaPagamento())%></span>
		</div>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.datepay" /><br/>
             <span class="label"><%=Apr.date(pedido.getDataPagamento())%></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
			<fmt:message bundle="${content}" key="pedido.description" /><br/>
			<span class="label"><%=Apr.value(pedido.getDescritivoTribunal())%></span>
		</div>
		<br class="break" /><br/>
		<div class="break"></div>

		<h2><fmt:message bundle="${content}" key="interv.reqtitle" /></h2>
<%
     	// Requerente
		interveniente = (VoIntervenientes) session.getAttribute("requerente");
%>
        <%@include file="../jspf/intervenienteDetailTRD.jspf"%>		
		
		<div class="break"></div>
		<h2><fmt:message bundle="${content}" key="interv.factura" /></h2>
        <div class="corpo_coluna">
			<fmt:message bundle="${content}" key="interv.namefact" /><br/>
			<span class="label"><%=Apr.value(factura.getNome()) %></span>
		</div>
		<br class="break"/>
		<br/> 
		<div class="corpo_coluna">
			<fmt:message bundle="${content}" key="interv.niffact" /><br/>
			<span class="label"><%=Apr.value(factura.getNif()) %></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
			<fmt:message bundle="${content}" key="interv.addressfact" /><br/>
		  	<span class="label"><%=Apr.value(factura.getMorada()) %></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
			<fmt:message bundle="${content}" key="interv.postalcode" /><br/>
		  	<span class="label"><%=Apr.value(factura.getCodPostal4()) %>-<%=Apr.value(factura.getCodPostal3()) %></span>
		</div>
		<div class="corpo_coluna">
			<fmt:message bundle="${content}" key="interv.city" /><br/>
			<span class="label"><%=Apr.value(factura.getLocalidadePostal()) %></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="break"></div>
		
		<h2><fmt:message bundle="${content}" key="interv.satitle2" /></h2>
<%
     	// Sujeito Activo
		interveniente = (VoIntervenientes) session.getAttribute("intervSujA");
%>
        <%@include file="../jspf/intervenienteDetailTRD.jspf"%>		
		
		<div class="break"></div>
		<h2><fmt:message bundle="${content}" key="interv.sptitle2" /></h2>

<%
     	// Sujeito Passivo
		interveniente = (VoIntervenientes) session.getAttribute("intervSujP");
%>
        <%@include file="../jspf/intervenienteDetailTRD.jspf"%>		

		
		<div class="text_right">
			<span class="go"><a href="CertificadosController?action=backpedidosconsulta"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.exit" />" /> <fmt:message bundle="${content}" key="geral.exit" /></a></span>
		</div>
	</div> 
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>