<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="application.properties.Constants"%>
<%
	String perfil = (String)session.getAttribute("perfil");
	String acedeArquivo = (String)session.getAttribute("acedearquivo");
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController" method="post" name="init" id="init" >
<input type="hidden" name="action" id="action" value="usersConsulta" />
<input type="hidden" name="codigoUser" id="codigoUser" value="" />
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">voltar para: Conservatórias</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />		
		
		<ul class="menutab">
			<!-- juntar os grupos li de forma a não apresentar espaços nas tabs -->
			<li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a>
			</li><li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a>
			</li><li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a>
			</li><li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a>
			<%if(acedeArquivo.equals("1")){ %>
				</li><li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a>
			<% }%>
			</li><li class="selected">Administração
			</li><li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a>
			</li><li><a href="ConservatoriasController?action=consultaIMS">Consultas</a>
			</li>
		</ul>	
		<br class="break"/>
		<br/>
		
		<h1>Administração</h1>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<h2><a href="ConservatoriasController?action=usersConsulta">Área de Utilizadores</a><span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h2>
		<% if (Constants.PERFIL_SUPERADMIN.equals(perfil)) { %>
			<h2><a href="ConservatoriasController?action=distribuicaoPedidos">Gestão de Distribuição dos Pedidos</a><span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h2>
		<%} %>
  		<h2><a href="ConservatoriasController?action=manutencaoConservatorias">Manutenção de Conservatórias</a><span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h2>
		<% if (Constants.PERFIL_SUPERADMIN.equals(perfil)) { %>
			<h2><a href="ConservatoriasController?action=postais">Manutenção de Códigos Postais</a><span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h2>
			<h2><a href="ConservatoriasController?action=conteudos">Conteúdos</a><span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h2>
			<h2><a href="ConservatoriasController?action=certificados">Gestão de Certificados</a><span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h2>
		<%} %>
		
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>