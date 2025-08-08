<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.data.Utilizadores"%>
<%@page import="application.properties.Constants"%>
<%
	String perfil = (String) session.getAttribute("perfil");
	String acedeArquivo = (String) session.getAttribute("acedearquivo");
	String idFilenetFAQ = (request.getAttribute("idFilenetFAQ") == null) ? "" : (String) request.getAttribute("idFilenetFAQ");
	String nomeDocumentoFAQ = (request.getAttribute("nomeDocumentoFAQ") == null) ? "" : (String) request.getAttribute("nomeDocumentoFAQ");
	String listaDocumentos = (String) request.getAttribute("listaDocumentos");
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
			<% if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; <a href="ConservatoriasController?action=conteudos">Conteúdos</a> &raquo; Gestão de FAQs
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
		<h1>Gestão de FAQs</h1>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<h2>Lista de Documentos</h2>
		<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr><th>Ficheiro</th><th>Idioma</th><th>Tipo Documento</th><th>Data</th><th>Utilizador</th><th>Publicado</th></tr>
			<%= listaDocumentos %>
		</table>
		<br class="break"/><br/>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<h2>Novo Documento</h2>
		<form action="ConservatoriasController?action=uploadConteudosFAQs" method="post" enctype="multipart/form-data" > 
			<div class="corpo_coluna"> 
				Ficheiro <span class="obrigatorio">*</span><br/>
				<label for="fileupload">&nbsp;</label>
				<input id="fileupload" type="file" size="20" maxlength="100" name="fname" /> 
				<input type="submit" value="Upload" />
			</div>
			<br/>
			<% if(!idFilenetFAQ.equals("")){ %>
				<%if (idFilenetFAQ.equals("ERRO")){%>
					<span class="obrigatorio">Houve um problema no envio do documento. Por favor, tente de novo.</span>
				<% } else { %>
					O documento '<%=nomeDocumentoFAQ%>' foi enviado com sucesso.
				<% } %>
			<%} %>
		</form>
		<br class="break"/><br/>
		<form action="ConservatoriasController" method="post" name="init" id="init" >
			<input type="hidden" name="idFilenetFAQ" id="idFilenetFAQ" value="<%=idFilenetFAQ%>" />
			<input type="hidden" name="nomeDocumentoFAQ" id="nomeDocumentoFAQ" value="<%=nomeDocumentoFAQ%>" />
			<input type="hidden" name="action" id="action" value="" />
			<div class="corpo_coluna"> 
				<fieldset class="noborderwidth1">
					<legend class="legend1">Idioma <span class="obrigatorio">*</span></legend>
			     	<input id="portugues" name="idioma" type="radio" value="pt_PT" class="radio" />
			      	<label for="portugues">Português</label>
			     	<input id="ingles" name="idioma" type="radio" value="en_EN" class="radio" />
			      	<label for="ingles">Inglês</label>
				</fieldset>
			</div>
			<br class="break"/>
			<br/>
			<div class="corpo_coluna"> 
				<fieldset class="noborderwidth1">
					<legend class="legend1">Tipo Documento <span class="obrigatorio">*</span></legend>
			     	<input id="doc" name="tipo" type="radio" value="DOC" class="radio" />
			      	<label for="doc">DOC</label>
			     	<input id="pdf" name="tipo" type="radio" value="PDF" class="radio" />
			      	<label for="pdf">PDF</label>
				</fieldset>
				<br /><div class="exemplo">Apenas os documentos do tipo PDF são publicados no portal.</div>
			</div>
		</form>		
		<br class="break" /><br/>
		<div class="text_right">
			<span class="go">
				<a href="ConservatoriasController?action=conteudos" title="cancelar"><img src="../includes/images/remove.gif" alt="cancelar" /> Cancelar </a>
			</span> 
			<span class="go">
				<span onclick="javascript:validaConteudosFAQs();" onkeypress="javascript:validaConteudosFAQs();" title="continuar">Continuar <img src="../includes/images/go.gif" alt="continuar" /></span>
			</span>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>