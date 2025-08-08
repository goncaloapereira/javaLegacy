<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="application.properties.Constants"%>
<%
	String perfil = (String) session.getAttribute("perfil");
	String acedeArquivo = (String) session.getAttribute("acedearquivo");
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
			<% if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; <a href="ConservatoriasController?action=conteudos">Conteúdos</a> &raquo; Gestão de Notícias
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
		<h1>Gestão de Notícias</h1>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<h2>Lista de Notícias</h2>
		<div class="corpo_coluna">
			<div class="caixa">
				<display:table requestURI="ConservatoriasController?action=displayConteudosNoticias" excludedParams="*" id="row" name="sessionScope.listaNoticias" export="false" sort="list" pagesize="10" class="dados" cellpadding="0" cellspacing="0" defaultorder="descending" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorConteudosNoticias" >
					<display:column style="text-align: left" property="link" title="ID" sortable="true" sortName="link" />
					<display:column style="text-align: left" property="titulo" title="Titulo da Área" sortable="false" decorator="novabase.itij.autoonline.displaytag.StringEscapeToHtmlDecorator"/>
					<display:column style="text-align: left" property="corpoConteudoApr" title="Conteúdo da Notícia" sortable="false" decorator="novabase.itij.autoonline.displaytag.StringEscapeToHtmlDecorator"/>
					<display:column style="text-align: center" property="idioma" title="Idioma" sortable="false" />
					<display:column style="text-align: center" property="criadoEm" title="Data Criação" sortable="false" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator" />	
					<display:column style="text-align: center" property="estadoApr" title="Estado" sortable="false" />
					<display:column style="text-align: center" property="validadeApr" title="Validade" sortable="false" />
					<display:column style="text-align: center" property="dataInicialValidade" title="Data Inicial" sortable="false" decorator="novabase.itij.autoonline.displaytag.DateTimeColumnDecorator"/>
					<display:column style="text-align: center" property="dataFinalValidade" title="Data Final" sortable="false" decorator="novabase.itij.autoonline.displaytag.DateTimeColumnDecorator" />	
				</display:table>
			</div>
		</div>
		<br class="break" /><br/>
		<div class="text_right">
			<span class="go">
				<a href="ConservatoriasController?action=conteudos" title="cancelar"><img src="../includes/images/remove.gif" alt="cancelar" /> Cancelar </a>
			</span> 
			<span class="go">
		<span class="go"><a href="ConservatoriasController?action=detalheConteudosNoticiasNova&to=new" title="nova notícia">Nova Notícia <img src="../includes/images/go.gif" alt="nova" /></a></span>
			</span>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>