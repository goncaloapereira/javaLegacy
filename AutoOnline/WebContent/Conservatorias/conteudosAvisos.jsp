<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.data.Conteudo"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%
	String perfil = (String) session.getAttribute("perfil");
	String acedeArquivo = (String) session.getAttribute("acedearquivo");
	Conteudo conteudoAvisoPT = (request.getAttribute("conteudoAvisoPT") == null) ? new Conteudo() : (Conteudo) request.getAttribute("conteudoAvisoPT");
	Conteudo conteudoAvisoEN = (request.getAttribute("conteudoAvisoEN") == null) ? new Conteudo() : (Conteudo) request.getAttribute("conteudoAvisoEN");
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
			<% if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; <a href="ConservatoriasController?action=conteudos">Conteúdos</a> &raquo; Gestão de Avisos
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
		<form action="ConservatoriasController?action=updateConteudosAvisos" method="post" name="init" id="init" >
			<h1>Gestão de Avisos</h1>
			<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
			<h2>Aviso em Português</h2>
			<div class="corpo_coluna">
				<label for="conteudoPT">Conteúdo do Aviso <span class="obrigatorio">*</span></label><br/>
				<textarea onblur="stripHTML(this)" id="conteudoPT" name="conteudoPT" rows="10" cols="70" ><%= Apr.nullToEmpty(conteudoAvisoPT.getCorpoConteudo())%></textarea>
			</div>
			<br class="break"/><br/>
			<h2>Aviso em Inglês</h2>
			<div class="corpo_coluna">
				<label for="conteudoEN">Conteúdo do Aviso <span class="obrigatorio">*</span></label><br/>
				<textarea onblur="stripHTML(this)" id="conteudoEN" name="conteudoEN" rows="10" cols="70" ><%= Apr.nullToEmpty(conteudoAvisoEN.getCorpoConteudo())%></textarea>
			</div>
			<br class="break"/>
			<br/>
			<div class="corpo_coluna">
        		<label class="checkbox1">
        			<input id="activo" name="activo" value="A" type="checkbox" class="radio" <%if ("A".equals(conteudoAvisoPT.getEstado())) {%> checked="checked" <% } %> />
        			Activo
        		</label>
        	</div>
			<br class="break"/>
			<br/>
			<div class="corpo_coluna">
        		<label class="checkbox1">
        			<input id="validade" name="validade" value="S" type="checkbox" class="radio" <%if ("S".equals(conteudoAvisoPT.getValidade())) {%> checked="checked" <% } %> />
        			Válido entre as datas
        		</label>
        	</div>
        	<div class="corpo_coluna">
				<input name="dataInicialValidade" id="dataInicialValidade" type="text" value="<%= Apr.nullToEmptyDatetime(conteudoAvisoPT.getDataInicialValidade()) == "" ? "" :(Apr.nullToEmptyDatetime(conteudoAvisoPT.getDataInicialValidade())).substring(0,16)%>" size="16" maxlength="16" />
				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('dataInicialValidade'),event);" />
				<div class="exemplo">DD-MM-AAAA HH:MM</div>
			</div>
			<div class="corpo_coluna">
			e
			</div>
			<div class="corpo_coluna"> 
				<input name="dataFinalValidade" id="dataFinalValidade" type="text" value="<%= Apr.nullToEmptyDatetime(conteudoAvisoPT.getDataInicialValidade()) == "" ? "" :(Apr.nullToEmptyDatetime(conteudoAvisoPT.getDataFinalValidade())).substring(0,16)%>" size="16" maxlength="16" />
				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('dataFinalValidade'),event);" />
				<div class="exemplo">DD-MM-AAAA HH:MM</div>
        	</div>
		</form>			
		<br class="break" /><br/>
		<div class="text_right">
			<span class="go">
				<a href="ConservatoriasController?action=conteudos" title="cancelar"><img src="../includes/images/remove.gif" alt="cancelar" /> Cancelar </a>
			</span> 
			<span class="go">
				<span onclick="javascript:validaConteudosAvisos();" onkeypress="javascript:validaConteudosAvisos();" title="continuar">Continuar <img src="../includes/images/go.gif" alt="continuar" /></span>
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