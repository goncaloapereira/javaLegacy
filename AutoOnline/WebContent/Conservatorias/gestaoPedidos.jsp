<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.data.Utilizadores"%>
<%@page import="application.properties.Constants"%>
<%
	String perfil = (String)session.getAttribute("perfil");
	String acedeArquivo = (String)session.getAttribute("acedearquivo");
	String dataInicio = request.getAttribute("dataInicio")==null?"":(String)request.getAttribute("dataInicio");
	String dataFim = request.getAttribute("dataFim")==null?"":(String)request.getAttribute("dataFim");
	String report = (String)request.getAttribute("report");
%>
<%@include file='header.jsp'%>
<script type="text/javascript">
	function corrigePedidosLoteAMA() {
		document.getElementById("btnCorrigePedidosLoteAMA").onclick = function(){};
		document.getElementById("btnCorrigePedidosLoteAMA").onkeypress = function(){};
		document.forms.lotesAMA.action="ConservatoriasController?action=gestaoPedidosAtrasoAmaAdmin";
		document.forms.lotesAMA.submit();
	}
</script>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
			<% if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; Gestão de Pedidos 
			<% } else {%>
				Conservatórias
			<%} %>				
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		
		<ul class="menutab">
			<li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a></li>
			<li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a></li>
			<li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a></li>
			<li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a></li>
			<%if(acedeArquivo.equals("1")){ %>
				<li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a></li>
			<% }%>
			<%if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)) {%>
				<li class="selected">Administração</li>
			<%} %>
			<li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a></li>
			<li><a href="ConservatoriasController?action=consultaIMS">Consultas</a></li>
		</ul>
		<br class="break"/>
		<br/>
		<h1>Gestão de Pedidos</h1>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<h2>Correcção de Pedidos por Atraso nos Lotes da AMA</h2>
		<div id="atrasoAMA">
			<form action="ConservatoriasController" method="post" name="lotesAMA" id="lotesAMA">
		   		<div class="corpo_coluna_field">
					<label for="data_inicio">Alterar pedidos desde:</label>
					<br/>
					<input name="data_inicio" id="data_inicio" type="text" value="<%=dataInicio%>" maxlength="10" />
					<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_inicio'),event);" />
					<div class="exemplo">DD-MM-AAAA</div>
				</div><br/>
				<div class="corpo_coluna_field">
					<label for="data_fim">Nova data limite de pagamento:</label>
					<br />
					<input name="data_fim" id="data_fim" type="text" value="<%=dataFim%>" maxlength="10" />
					<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_fim'),event);" />
					<div class="exemplo">DD-MM-AAAA</div>
				</div>
				<br class="break"/>
				<br class="br2" />

				<div class="corpo_coluna">                      
					<span class="pesquisar">
						<span class="boldlink" id="btnCorrigePedidosLoteAMA" name="btnCorrigePedidosLoteAMA"
							  onclick="javascript:corrigePedidosLoteAMA();" 
							  onkeypress="javascript:corrigePedidosLoteAMA();" title="Corrigir">Corrigir 
							  <img src="../includes/images/go.gif" alt="Corrigir" />
						</span>
					</span>
				</div>
				<br class="br2" />
				<% if(report != null){ %><div class="info"><%=report%></div><%} %>
			</form>			
	   	</div>
		<br class="break"/><br/>


	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>