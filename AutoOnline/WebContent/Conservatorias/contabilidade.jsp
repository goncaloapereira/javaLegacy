<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ page import="novabase.itij.autoonline.bean.PesquisaAvancada"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%

	if(session.getAttribute("perfil")==null){
		response.sendRedirect("pedidosConsultaCompraVenda.jsp");
	}else{	
		String perfil = (String)session.getAttribute("perfil");
		String data_inicio = (session.getAttribute("pesquisaContabilidade")==null)?"":((PesquisaAvancada)session.getAttribute("pesquisaContabilidade")).getData_inicio();
		String data_fim = (session.getAttribute("pesquisaContabilidade")==null)?"":((PesquisaAvancada)session.getAttribute("pesquisaContabilidade")).getData_fim();	
		String acedeArquivo = (String)session.getAttribute("acedearquivo");
		
		String listaConservatorias = (session.getAttribute("listaConservatorias")==null)?"":(String)session.getAttribute("listaConservatorias");
		String listaAlertas = (session.getAttribute("alerta_pedidos")==null)?"":(String)session.getAttribute("alerta_pedidos");
		
				
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController" method="post" name="init">
<input type="hidden" name="action" id="action" value="stats" />
<input type="hidden" name="tipo" id="tipo" value="C" />
<div class="corpo">
	<div class="middle_2col">
		<input type="hidden" name="submitP" id="submitP" value="" />
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">voltar para: Conservatórias</div>
		<h1>Pesquisa pelos campos:</h1>
		<div id="pesquisaA">
			<div class="corpo_coluna">
				<label for="conservatoria">Conservatória<span class="obrigatorio">*</span></label>
				<br/>
				<select name="conservatoria" id="conservatoria">
					<option value="">--escolha--</option>
					<%=listaConservatorias%>
			   	</select>	
			</div>
			<br/>
			<br class="break"/><br/>
			<div class="corpo_coluna">
				<label for="data_inicio">Data de Publicação posterior a:</label>
				<br/>
				<input name="data_inicio" id="data_inicio" type="text" value="<%=data_inicio %>" maxlength="16" />
				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_inicio'),event);" />
				<div class="exemplo">DD-MM-AAAA HH:MM</div>
			</div>
			<div class="corpo_coluna">
				<label for="data_fim">Data de Publicação anterior a:</label>
				<br/>
				<input name="data_fim" id="data_fim" type="text" value="<%=data_fim %>" maxlength="16">
				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_fim'),event);" />
				<div class="exemplo">DD-MM-AAAA HH:MM</div>
			</div>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">   
			<span class="pesquisar">
				<span class="boldlink" onclick="javascript:formContabilidade();" onkeypress="javascript:formContabilidade();" title="Pesquisar">Pesquisar <img src="../includes/images/go.gif" alt="Pesquisar" /></span>
			</span>
		</div>
		<br class="break"/><br/>	
		<ul class="menutab">
			<!-- juntar os grupos li de forma a não apresentar espaços nas tabs -->
			<li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a>
			<%if(!perfil.equals("")){ %>
				</li><li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a>
				</li><li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a>
			<% } %>
			</li><li class="selected">Contabilidade
			<%if(acedeArquivo.equals("1")){ %>
				</li></li><li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a>
			<% }%>	
			<%if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				</li></li><li><a href="ConservatoriasController?action=administracao">Administração</a>
			<%} %>
			</li><li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a>
			</li><li><a href="ConservatoriasController?action=consultaIMS">Consultas</a>
			</li>
		</ul>
		
		<div class="corpo_coluna">
		
			<div class="caixa" >
				<% if(!listaAlertas.equals("")){%>
					<div class="error">
						<span class="obrigatorio">					
							<b><%out.println(" E073 - ");%></b> 								
							<fmt:message bundle="${content}" key="error.message73" />
							<b><%out.println(listaAlertas);%></b> 
						</span>
					</div>
				<%} %>
				
				
				<%if(session.getAttribute("listaTotalContabilidade")!=null){ %>
					<a href="ConservatoriasController?action=download&tipo=contabilidade" title="Relatório">Lista de Resultados em formato Excel </a>
				<%}else{%>
					Não foram encontrados registos.
				<%} %>
			</div>			
		</div>
	
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>
<%
	}
%>
