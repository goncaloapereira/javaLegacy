<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
	<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="ContribuintesController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="ContribuintesController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a> 
			 &raquo; <fmt:message bundle="${content}" key="consulta.title" />
		</div>

	<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
	<h1><fmt:message bundle="${content}" key="consulta.pedidostitle" /></h1>
	<ul class="menutab">
	  	<li class="selected"><fmt:message bundle="${content}" key="consulta.requests" /></li>
	</ul>
	 
	<div class="caixa">
		<display:table requestURI="ContribuintesController?action=displaytable" excludedParams="*" id="row" name="sessionScope.listaTotal" export="false" sort="list" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorContribuintes" pagesize="20" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="descending" >
			<display:column style="text-align: center" title="" sortable="false">
				<span class="plainlink" onclick="ConservatoriaPopupSecure('<%=((VoPedidosRegisto)pageContext.getAttribute("row")).getNumPedido()%>','<%=((VoPedidosRegisto)pageContext.getAttribute("row")).getCodConservatoria()%>', event);"				
										onkeypress="ConservatoriaPopupSecure('<%=((VoPedidosRegisto)pageContext.getAttribute("row")).getNumPedido()%>','<%=((VoPedidosRegisto)pageContext.getAttribute("row")).getCodConservatoria()%>', event);" title="<fmt:message bundle="${content}" key="pedido.popupdesc" />"><img src="../includes/images/interrogacao.gif" alt="<fmt:message bundle="${content}" key="pedido.popupdesc" />" /></span>
			</display:column>
			<display:column style="text-align: right" property="link" title="pedido.numreq" sortable="true" sortName="link" comparator="novabase.itij.autoonline.displaytag.LinkComparator"/>
			<display:column style="text-align: center" property="dataPedido" title="pedido.datereq" sortable="true" sortName="dataPedido" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
			<display:column style="text-align: right" property="estado" title="pedido.state" sortable="true" sortName="estado" decorator="novabase.itij.autoonline.displaytag.EstadoPedidoColumnDecorator"/>
			<display:column style="text-align: center" property="matricula" title="vd.matricula" sortable="true" sortName="matricula"/>
			<display:column style="text-align: right" property="marca" title="vd.marca" sortable="true" sortName="marca"/> 
		</display:table>
	</div>
	</div>
	<div class="right">
		<a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>