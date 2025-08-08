<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.data.VoRefMbPedido"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%  
	VoRefMbPedido refMb =  (VoRefMbPedido) session.getAttribute("refMb");

	VoIntervenientes interveniente = null;
	VoIntervenientes representante = null;
		
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <fmt:message bundle="${content}" key="criacao.newrequest" /> <strong>(<fmt:message bundle="${content}" key="pedido.pregistoinicial" />)</strong>
  		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
							
		<h2>4- <fmt:message bundle="${content}" key="criacao.registoinicialstep4" /></h2>
		<div class="breakline1"></div>        	
       	
       	<h3><fmt:message bundle="${content}" key="pedido.paymentdata" /></h3>
	        
        <div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
		<div class="mensagem_aviso">
			
			<fmt:message bundle="${content}" key="detalhe.message11" /><br/><br/>
	        
	        <fmt:message bundle="${content}" key="detalhe.message2">
				<fmt:param><%=Apr.value(refMb.getEntidade()) %></fmt:param>
				<fmt:param><%=Apr.value(refMb.getReferencia()) %></fmt:param>
				<fmt:param><%=Utils.formatMoneyValues(refMb.getValor()) %></fmt:param>
				<fmt:param><%=Apr.date(refMb.getDataLimite()) %></fmt:param>
			</fmt:message>
            			
        </div>
		<div class="mensagem_aviso_bottom"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>
			
		<div class="caixa">		
		<display:table excludedParams="*" id="row" name="sessionScope.listaPedidos" export="false" sort="list" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="descending" >
			<display:column style="text-align: center" property="numPedido" titleKey="pedido.numreq" sortable="true" sortName="numPedido"/>
			<display:column style="text-align: center" property="matricula" titleKey="vd.matricula" sortable="true" sortName="matricula"/>
			<display:column style="text-align: right" property="marca" titleKey="vd.marca" sortable="true" sortName="marca"/>
			<display:column style="text-align: center" property="dataNegocio" titleKey="pedido.date" sortable="true" sortName="dataNegocio" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
			<display:column style="text-align: right" property="valor" titleKey="pedido.value" sortable="true" sortName="valor"/>
			<display:column style="text-align: right" property="valorImpostoSelo" titleKey="pedido.tax2" sortable="true" sortName="valorImpostoSelo" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
			<display:column style="text-align: right" property="valorAgravamento" titleKey="pedido.aggravation" sortable="true" sortName="valorAgravamento" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
			<display:column style="text-align: right" property="valorReducao" titleKey="pedido.reduction" sortable="true" sortName="valorReducao" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
			<display:column style="text-align: right" property="valorTotal" titleKey="pedido.totalcost" sortable="true" sortName="valorTotal" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
			
			<display:setProperty name="paging.banner.onepage" value="" />
		</display:table>
		</div>	
	    
	    <div class="breakdotline1"></div>
	    <div class="breakline1"></div>
	    
	    <%	// Sujeito Activo
			interveniente = (VoIntervenientes) session.getAttribute("intervSujA");
	      	if(interveniente!=null && interveniente.getNome()!=null){ %>
				<h3><fmt:message bundle="${content}" key="interv.satitle" /></h3>
			
				<%@include file="../jspf/intervenienteRegistoDetailTRD.jspf"%>
		<%} %>
		
		<%	// Representante do Sujeito Activo
			representante = (VoIntervenientes) session.getAttribute("intervRepA");
	      	if(representante!=null && representante.getNome()!=null){ %>
				<h3><fmt:message bundle="${content}" key="interv.repsatitle" /></h3>
			
				<%@include file="../jspf/representanteRegistoDetailTRD.jspf"%>
		<%} %>
		
		<div class="breakdotline1"></div>
	    <div class="breakline1"></div>
	    
		<div class="text_right">
			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.exit" />"  /> <fmt:message bundle="${content}" key="geral.exit" /></a></span>
		</div>    
	</div>
	
	<div class="right">
		<br/>
		<div class="Heading_caixa2">
	  		<h2><fmt:message bundle="${content}" key="geral.steps" /></h2>
		</div>
		<div class="corpo_caixa">
			<ul class="etapas">
				<li><span>1</span><fmt:message bundle="${content}" key="criacao.registoinicialstep1" /></li>
		  		<li><span>2</span><fmt:message bundle="${content}" key="criacao.registoinicialstep2" /></li>
		  		<li><span>3</span><fmt:message bundle="${content}" key="criacao.registoinicialstep3" /></li>
		  		<li class="etapa"><span>4</span><fmt:message bundle="${content}" key="criacao.registoinicialstep4" /></li>
			</ul>
	  	</div>
	</div>
</div>
<%@include file='footer.jsp'%>