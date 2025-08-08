<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%
	String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
	String perfilDesc = (request.getAttribute("perfilDesc")==null)?"":(String)request.getAttribute("perfilDesc");
	
	String pedidosCASA = (request.getAttribute("pedidosCASA")==null)?"":(String)request.getAttribute("pedidosCASA");
	String pedidosCASAadesao = (request.getAttribute("pedidosCASAadesao")==null)?"":(String)request.getAttribute("pedidosCASAadesao");
	Integer percentagemCASAadesao = (request.getAttribute("percentagemCASAadesao")==null)?0:(Integer)request.getAttribute("percentagemCASAadesao");
	
	String data_inicio = (request.getParameter("data_inicio")==null)?"":(String)request.getParameter("data_inicio");
	String data_fim = (request.getParameter("data_fim")==null)?"":(String)request.getParameter("data_fim");	
		
%>
<%@include file='header.jsp'%>
<%@page import="application.properties.Constants"%>
<form action="ConservatoriasController" method="post" name="init">
<input type="hidden" name="action" id="action" value="statsCASA" />
<input type="hidden" name="pesquisa" id="pesquisa" value="1" />
<input type="hidden" name="numPedido" id="numPedido" value="" />
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">voltar para: <%=perfilDesc %></div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1><%=perfilDesc %></h1>
		
		Data do Pedido 
		<div class="corpo_coluna">
			<label for="data_inicio">posterior a:</label><br/>			
			<input name="data_inicio" id="data_inicio" type="text" value="<%=data_inicio%>" maxlength="10" />
			<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_inicio'),event);" />
			<div class="exemplo">DD-MM-AAAA</div>
		</div>
		<div class="corpo_coluna">
			<label for="data_fim">anterior a:</label><br/> 
			<input name="data_fim" id="data_fim" type="text" value="<%=data_fim%>" maxlength="10" />
			<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_fim'),event);" />
			<div class="exemplo">DD-MM-AAAA</div>
		</div>
		
		<br class="break"/><br/>
			
		<div class="corpo_coluna">                      
			<span class="pesquisar">
				<span class="boldlink" onclick="javascript:validaPesquisa();" onkeypress="javascript:validaPesquisa();" title="Pesquisar">Pesquisar <img src="../includes/images/go.gif" alt="Pesquisar" /></span>
			</span>
		</div>
		
		<br class="break"/><br/>
		
		<%if(!pedidosCASA.equals("")){ %>
			<strong>Nº total de actos de registo de Compra e Venda:</strong>&nbsp;<%=pedidosCASA %> 
			<br/>
			<strong>Nº de actos de registo de Compra e Venda com adesão ao CASA:</strong>&nbsp;<%=pedidosCASAadesao %>&nbsp;&nbsp;(<%=percentagemCASAadesao %>%) 
					
			<br class="break"/><br/>
		<%} %>				
		
		<%if(perfil.equals(Constants.PERFIL_CASA)){ %>
			<ul class="menutab">
				<li class="selected">Pedidos</li>	
			</ul>
			
			<div class="corpo_coluna">
				<div class="caixa">
					<display:table requestURI="ConservatoriasController?action=displaytable" excludedParams="*" id="row" name="sessionScope.listaCASAadesao" export="true" sort="list" decorator="novabase.itij.autoonline.displaytag.CASATableDecorator" pagesize="20" class="dados" cellpadding="0" cellspacing="2" defaultsort="1" defaultorder="descending" >
						<display:setProperty name="export.excel" value="true" />
						
						<display:column style="text-align: right" property="numPedido" title="Nº Pedido" sortable="true" sortName="numPedido" comparator="novabase.itij.autoonline.displaytag.LinkComparator"/>
		  				<display:column style="text-align: left" property="nomecomprador" title="Nome Comprador" sortable="true" sortName="nomecomprador" />
		  				<display:column style="text-align: left" property="emailcomprador" title="Email Comprador" sortable="true" sortName="emailcomprador" />
		  				<display:column style="text-align: left" property="nomevendedor" title="Nome Vendedor" sortable="true" sortName="nomevendedor" />
		  				<display:column style="text-align: left" property="emailvendedor" title="Email Vendedor" sortable="true" sortName="emailvendedor" />
					</display:table>
				</div>
			</div>
		<%} %>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>