<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.data.Conteudo"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%
	String perfil = (String) session.getAttribute("perfil");
	String acedeArquivo = (String) session.getAttribute("acedearquivo");
	String opcao = (request.getParameter("to") == null) ? "" : (String) request.getParameter("to");
	Conteudo conteudoNoticia = (request.getAttribute("conteudoNoticia") == null) ? new Conteudo() : (Conteudo) request.getAttribute("conteudoNoticia");
%>

<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
			<% if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; 
				<a href="ConservatoriasController?action=conteudos">Conteúdos</a> &raquo; 
				<a href="ConservatoriasController?action=conteudosNoticias">Gestão de Notícias</a> 
				&raquo; <% if (opcao.equals("new")) { %>Nova<% } else if (opcao.equals("edit")) { %>Editar<% } %> Notícia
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
		<h2><% if (opcao.equals("new")) { %>Nova<% } else if (opcao.equals("edit")) { %>Editar<% } %> Notícia</h2>
		<form action="ConservatoriasController" method="post" name="init" id="init" >
			<input type="hidden" name="action" id="action" value="" />
			<input type="hidden" name="to" id="to" value="<%= opcao %>" />
			<input type="hidden" name="id" id="id" value="<%= conteudoNoticia.getId() %>" />
			<% if (opcao.equals("edit")) { %>
				<div class="corpo_coluna">
					<label for="id">ID</label><br/>
					<%= Apr.nullToEmpty(conteudoNoticia.getId())%>
				</div>
				<br class="break"/>
				<br/>
			<% } %>
			<div class="corpo_coluna">
				<label for="titulo">Título da Área <span class="obrigatorio">*</span></label><br/>
				<input id="titulo" name="titulo" type="text" value="<%=StringEscapeUtils.escapeHtml(Apr.nullToEmpty(conteudoNoticia.getTitulo()))%>" size="40" maxlength="40" />
			</div>
			<br class="break"/>
			<br/>
			<div class="corpo_coluna">
				<label for="conteudo">Conteúdo da Notícia <span class="obrigatorio">*</span></label><br/>
				<textarea onblur="stripHTML(this)" id="conteudo" name="conteudo" rows="10" cols="70" ><%=StringEscapeUtils.escapeHtml(Apr.nullToEmpty(conteudoNoticia.getCorpoConteudo()))%></textarea>
			</div>
			<br class="break"/>
			<br/>
			<div class="corpo_coluna"> 
				<fieldset class="noborderwidth1">
					<legend class="legend1">Idioma <span class="obrigatorio">*</span></legend>
			     	<input id="portugues" name="idioma" type="radio" value="pt_PT" class="radio" <%if ("pt_PT".equals(conteudoNoticia.getIdioma())) {%> checked="checked" <% } %>/>
			      	<label for="portugues">Português</label>
			     	<input id="ingles" name="idioma" type="radio" value="en_EN" class="radio" <%if ("en_EN".equals(conteudoNoticia.getIdioma())) {%> checked="checked" <% } %>/>
			      	<label for="ingles">Inglês</label>
				</fieldset>
			</div>
			<br class="break"/>
			<br/>
			<div class="corpo_coluna">
        		<label class="checkbox1">
        			<input id="activo" name="activo" value="A" type="checkbox" class="radio" <%if ("A".equals(conteudoNoticia.getEstado())) {%> checked="checked" <% } %> />
        			Activo
        		</label>
        	</div>
			<br class="break"/>
			<br/>
			<div class="corpo_coluna">
        		<label class="checkbox1">
        			<input id="validade" name="validade" value="S" type="checkbox" class="radio" <%if ("S".equals(conteudoNoticia.getValidade())) {%> checked="checked" <% } %> />
        			Válido entre as datas
        		</label>
        	</div>
        	<div class="corpo_coluna">
				<input name="dataInicialValidade" id="dataInicialValidade" type="text" value="<%= Apr.nullToEmptyDatetime(conteudoNoticia.getDataInicialValidade()) == "" ? "" :(Apr.nullToEmptyDatetime(conteudoNoticia.getDataInicialValidade())).substring(0,16)  %>" size="16" maxlength="16" />
				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('dataInicialValidade'),event);" />
				<div class="exemplo">DD-MM-AAAA HH:MM</div>
			</div>
			<div class="corpo_coluna">
			e
			</div>
			<div class="corpo_coluna"> 
				<input name="dataFinalValidade" id="dataFinalValidade" type="text" value="<%= Apr.nullToEmptyDatetime(conteudoNoticia.getDataInicialValidade()) == "" ? "" :(Apr.nullToEmptyDatetime(conteudoNoticia.getDataFinalValidade())).substring(0,16)%>" size="16" maxlength="16" />
				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('dataFinalValidade'),event);" />
				<div class="exemplo">DD-MM-AAAA HH:MM</div>
        	</div>
		</form>		
		<br class="break" /><br/>
		<div class="text_right">
			<span class="go">
				<a href="ConservatoriasController?action=conteudosNoticias" title="cancelar"><img src="../includes/images/remove.gif" alt="cancelar" /> Cancelar </a>
			</span> 
			<span class="go">
				<span onclick="javascript:validaConteudosNoticias();" onkeypress="javascript:validaConteudosNoticias();" title="continuar">Continuar <img src="../includes/images/go.gif" alt="continuar" /></span>
			</span>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%--
<script src="<%//=request.getContextPath()%>/includes/jquery-1.11.1.min.js" type="text/javascript"></script>
<script src="<%//= request.getContextPath()%>/includes/tinymce/tinymce.min.js" type="text/javascript"></script>
<script src="<%//= request.getContextPath()%>/includes/init.tinymce.js" type="text/javascript"></script>
--%>
<%@include file='footer.jsp'%>