<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="application.properties.AppProperties"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.data.VoRefMbPedido"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>

<% 
	AppProperties props = new AppProperties();	

	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedido");
	
	//irá servir para comprador, vendedor e utilizador
	VoIntervenientes interveniente = null; 
	
	// irá servir para Representante do Comprador e Representante do Vendedor
	VoIntervenientes representante = null; 
	
	VoRefMbPedido refMb =  (VoRefMbPedido) session.getAttribute("refMb");
		
	String listaDocumentos = (String) request.getAttribute("listaDocumentos");
	String correctivo = request.getAttribute("correctivo")==null?"":(String) request.getAttribute("correctivo");

%>
<%@include file='header.jsp'%>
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
		<h2>5- <fmt:message bundle="${content}" key="criacao.transitoriostep5" /></h2>
		<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
		<div class="mensagem_aviso">
			<%if(correctivo.equals("S")){ %>
           		<fmt:message bundle="${content}" key="detalhe.message8">
					<fmt:param><%=Apr.value(pedido.getNumPedido()) %></fmt:param>
				</fmt:message>
           	<%} else {%>
				<p><fmt:message bundle="${content}" key="detalhe.printmessage" /></p>
				<!-- <p><a href="CertificadosController?action=pedidoprint" target="_blank"><strong>Imprimir</strong></a></p> -->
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
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.numreq" /><br/>
             <span class="label"><%=pedido.getNumPedido()%></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.datereq" /><br/>
             <span class="label"><%=Apr.date(pedido.getDataPedido())%></span>
		</div>
		<br class="break"/><br/>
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
        <div class="break"></div>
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
		<h3><fmt:message bundle="${content}" key="pedido.transaction" /></h3>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.datesale" /><br/>
             <span class="label"><%=Apr.date(pedido.getDataNegocio())%></span>
		</div>
		<br class="break"/>
		<br/>
		<!--  <div class="corpo_coluna">
             Carácter Urgente
             <br/>
             <span class="label"><%//=pedido.getUrgente(true)%></span>
		</div>
		<br class="break"/>
		<br/> -->
		<div class="break"></div>
		
		<%@include file="../jspf/veiculoDetailTRD.jspf"%>

        <div class="break"></div>
        <h2><fmt:message bundle="${content}" key="interv.buyertitle" /></h2>
        
<%
     	// Comprador
		interveniente = (VoIntervenientes) session.getAttribute("comprador");
%>
        <%@include file="../jspf/intervenienteDetailTRD.jspf"%>

<%
     	// Representante Comprador
		representante = (VoIntervenientes) session.getAttribute("repComprador");
%>
        <%if(representante !=null){ %>
			<h2><fmt:message bundle="${content}" key="interv.repbuyertitle" /></h2>
			
			<%@include file="../jspf/representanteDetailTRD.jspf"%>
		<%} %>
		
		<div class="break"></div>
		<h2><fmt:message bundle="${content}" key="interv.sellertitle" /></h2>
<%
     	// Vendedor
		interveniente = (VoIntervenientes) session.getAttribute("vendedor");
%>
        <%@include file="../jspf/intervenienteDetailTRD.jspf"%>
        
<%
     	// Representante Vendedor
		representante = (VoIntervenientes) session.getAttribute("repVendedor");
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
		<%} %>	
	
		<div class="break"></div>
		<div class="text_right">
			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.exit" />"  /> <fmt:message bundle="${content}" key="geral.exit" /></a></span>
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
		  		<li><span>3</span><fmt:message bundle="${content}" key="criacao.transitoriostep3" /></li>
		  		<li><span>4</span><fmt:message bundle="${content}" key="criacao.transitoriostep4" /></li>
		  		<li class="etapa"><span>5</span><fmt:message bundle="${content}" key="criacao.transitoriostep5" /></li>
			</ul>
		</div>
	</div>
</div>
<%@include file='footer.jsp'%>