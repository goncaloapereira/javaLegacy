<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %> 
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.Apr"%>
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

	String stringValorTotal = (String)request.getAttribute("stringValorTotal");
	VoIntervenientes interveniente = null;
	VoIntervenientes representante = null;
	
%>
<%@include file='header.jsp'%>
<div class="corpo">
<form action="CertificadosController?action=registoinicial4&requestTimestamp=<%= timestamp %>" method="post" name="init">
	<div class="middle_2col">
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <fmt:message bundle="${content}" key="criacao.newrequest" /> <strong>(<fmt:message bundle="${content}" key="pedido.pregistoinicial" />)</strong>
  		</div>
  		
<!-- include start --> 
	<div class="bluestyle">
			
		<h2>3- <fmt:message bundle="${content}" key="criacao.registoinicialstep3" /></h2>
		<div class="breakline1"></div>        	
       			
	   	<% if(!mensagemErro.equals("")){
			 String code = "";
        %>
			<div class="error">
				<span class="obrigatorio">
				
					 <%	if(mensagemErro.substring(0,6).equals("error.")){
							if(mensagemErro.substring(6,13).equals("message")){
								if(mensagemErro.length()-13 == 2){
									code = " E0" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
								}else if(mensagemErro.length()-13 == 1){
									code = " E00" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
								}else{
									code = " E" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
								}
							}
						}
		       		 %>	
		       		 
		       		<b><%out.println(code);code = "";%>	</b> 	       		   		 		
					<fmt:message bundle="${content}" key="<%=mensagemErro%>" />
				</span>
			</div>
		<%} %>
				
		<%String link = "CertificadosController?action=displayInicial3&continuar=3&requestTimestamp="+timestamp;%>
				
		<div class="caixa">		
		<display:table requestURI="<%= link %>" excludedParams="*" id="row" name="sessionScope.listaPedidos" export="false" pagesize="<%=Constants.LIMITE_MATRICULAS %>" sort="list" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="descending" >
			<display:column style="text-align: center" property="matricula" titleKey="vd.matricula" sortable="true" sortName="matricula"/>
			<display:column style="text-align: right" property="marca" titleKey="vd.marca" sortable="true" sortName="marca"/>
			<display:column style="text-align: center" property="dataNegocio" titleKey="pedido.date" sortable="true" sortName="dataNegocio" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
			<display:column style="text-align: right" property="valor" titleKey="pedido.value" sortable="true" sortName="valor" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
			<display:column style="text-align: right" property="valorImpostoSelo" titleKey="pedido.tax2" sortable="true" sortName="valorImpostoSelo" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
			<display:column style="text-align: right" property="valorAgravamento" titleKey="pedido.aggravation" sortable="true" sortName="valorAgravamento" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
			<display:column style="text-align: right" property="valorReducao" titleKey="pedido.reduction" sortable="true" sortName="valorReducao" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
			<display:column style="text-align: right" property="valorTotal" titleKey="pedido.totalcost" sortable="true" sortName="valorTotal" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
			
			<display:setProperty name="paging.banner.onepage" value="" />
			<display:setProperty name="paging.banner.one_item_found" value="<%=stringValorTotal %>" />
			<display:setProperty name="paging.banner.all_items_found" value="<%=stringValorTotal %>" />
			<display:setProperty name="paging.banner.some_items_found" value="<%=stringValorTotal %>" />			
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
   			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
			<span class="go"><a href="CertificadosController?action=registoinicial2&requestTimestamp=<%= timestamp %>"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.back" />"  /> <fmt:message bundle="${content}" key="geral.back" /> </a></span>
  			<span class="go">
				<span id="continuar" onclick="javascript:submitFormRI3();" onkeypress="javascript:submitFormRI3();" title="<fmt:message bundle="${content}" key="geral.continue" />"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></span>
			</span>	
   		
   		</div>
   	</div>
<!-- include end -->     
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
		  		<li class="etapa"><span>3</span><fmt:message bundle="${content}" key="criacao.registoinicialstep3" /></li>
		  		<li><span>4</span><fmt:message bundle="${content}" key="criacao.registoinicialstep4" /></li>
			</ul>
	  	</div>
	</div>
</form>
</div>
<%@include file='footer.jsp'%>