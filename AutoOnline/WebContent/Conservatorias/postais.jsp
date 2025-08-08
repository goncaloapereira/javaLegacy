<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>

<%@page import="novabase.itij.autoonline.Apr"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="application.properties.Constants"%>

<%

	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
	String localidade=(String)request.getAttribute("localidade");
	String cp4=(String)request.getAttribute("cp4");
	String cp3=(String)request.getAttribute("cp3");
	String cp4add=(String)request.getAttribute("cp4add");
	String cp3add=(String)request.getAttribute("cp3add");
	String cpalf=(String)request.getAttribute("cpalf");
	String erroAdd=(String)request.getAttribute("erroAdd");
	String sucessoAdd=(String)request.getAttribute("sucessoAdd");
	String sucessoUpdate=(String)request.getAttribute("sucessoUpdate");
	String msgSearch=Apr.nullToEmpty((String)request.getAttribute("msgSearch"));
	
	if(session.getAttribute("perfil")== null || (!(((String)session.getAttribute("perfil")).equals(Constants.PERFIL_SUPERADMIN)))){
		response.sendRedirect("pedidosConsultaCompraVenda.jsp");
	}else{
		String perfil = (String)session.getAttribute("perfil");
		String acedeArquivo = (String)session.getAttribute("acedearquivo");
	
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; Manutenção de Códigos Postais			
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
			<h1>Manutenção de Códigos Postais</h1>

		<ul class="menutab">
			<li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a></li>
			<li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a></li>
			<li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a></li>
			<%//if(perfil.equals("SA")){ %>
				<li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a></li>
			<%//} %>
			<%if(acedeArquivo.equals("1")){ %>
				<li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a></li>
			<% }%>
			<%if(perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
				<li class="selected">Administração</li>
			<% } %>
			<li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a></li>
			<li><a href="ConservatoriasController?action=consultaIMS">Consultas</a></li>
		</ul>
		
		<div class="breakline1"></div>
		
		<% if(!"Código postal alterado com sucesso.".equals(msgSearch) && !"".equals(msgSearch)){ %>
			<div class="breakline1"></div>
			<div id="msgErroTop">
				<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
				<div class="mensagem_aviso">
				<span class="obrigatorio">
					<%= msgSearch %>
				</span>
				</div>
				<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br/>
			</div>
		<%}else if ("Código postal alterado com sucesso.".equals(msgSearch)) {%>
			<div class="breakline1"></div>
			<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
			<div class="mensagem_aviso">
				<%= msgSearch %>
			</div>
			<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br/>
		<%} %>
		
		<h3>Pesquisar</h3>
		
		<form action="ConservatoriasController?action=postaissearch" name="search" id="search" method="post" > 	
		
			<label for="cp4">Código Postal:&nbsp;</label>
			<input id="cp4" type="text" size="4" maxlength="4" name="cp4" value="<%= Apr.nullToEmpty(cp4) %>"/>&nbsp;-&nbsp;<input id="cp3" type="text" size="3" maxlength="3" value="<%= Apr.nullToEmpty(cp3) %>" name="cp3" />&nbsp;
			<input type="submit" value="Pesquisar" />
		
		</form>
		
		<%if (!"".equals(localidade) && localidade != null) { %>
			<div class="breakline1"></div>
			<h3>Resultado da pesquisa:</h3>
			<form action="ConservatoriasController?action=postaisalterar" name="alterar" id="alterar" method="post" >
				Código Postal:&nbsp;<%= Apr.nullToEmpty(cp4) %>&nbsp;-&nbsp;<%= Apr.nullToEmpty(cp3) %>&nbsp;
				<input type="hidden" id="cp4alterar" name="cp4alterar" value="<%= Apr.nullToEmpty(cp4) %>" />
				<input type="hidden" id="cp3alterar" name="cp3alterar" value="<%= Apr.nullToEmpty(cp3) %>" />
				<input type="hidden" id="localidadealt" name="localidadealt" value="<%= Apr.nullToEmpty(localidade) %>" />
				<input id="cpalfalterar" type="text" size="20" maxlength="100" name="cpalfalterar" value="<%= Apr.nullToEmpty(localidade) %>"/>&nbsp;
				<input type="submit" value="Alterar" />
				<br/>
			</form>
		<%} %>
				
		<div class="break"></div>
		
		<% if(!"".equals(erroAdd) && erroAdd != null){ %>
			<div class="breakline1"></div>
			<div id="msgErroTop">
				<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
				<div class="mensagem_aviso">
				<span class="obrigatorio">
					<%= erroAdd %>
				</span>
				</div>
				<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br/>
			</div>
		<%} %>
		
		<% if(!"".equals(sucessoAdd) && sucessoAdd != null){ %>
			<div class="breakline1"></div>
				<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
				<div class="mensagem_aviso">
					<%= sucessoAdd %>
				</div>
				<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br/>
		<%} %>
		
		<h3>Adicionar</h3>
		
		<form action="ConservatoriasController?action=postaisadd" name="add" id="add" method="post" > 	
		
			<label for="cp4add">Código Postal<span class="obrigatorio">*</span>:&nbsp;</label>
			<input id="cp4add" onkeypress="return ValidateInput('integer',add,'cp4add','Código Postal',4,4,0,true,event);" type="text" size="4" maxlength="4" name="cp4add" value="<%= Apr.nullToEmpty(cp4add) %>"/>&nbsp;-&nbsp;
				<input id="cp3add" onkeypress="return ValidateInput('integer',add,'cp3add','Código Postal',3,3,0,true,event);" type="text" size="3" maxlength="3" value="<%= Apr.nullToEmpty(cp3add) %>" name="cp3add" />
			<br/><br/><label for="cpalf">Localidade<span class="obrigatorio">*</span>:&nbsp;</label>
			<input id="cpalf" type="text" size="20" maxlength="100" name="cpalf" value="<%= Apr.nullToEmpty(cpalf) %>"/>&nbsp;
			<input type="submit" value="Adicionar" />
		
		</form>
		
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>
<%
	}
%>

<script type="text/javascript" charset="utf-8">

function loadProgress() {

	alert('<%= session.getAttribute("progress") %>');
	document.getElementById('progressbar').style.display = 'block';

	while ('<%= session.getAttribute("progress") %>' != '1000') {
		var progress = '<%= session.getAttribute("progress") %>';
		document.getElementById('progressvalue').innerHtml = progress + 'registos';
		pausecomp(3000);
	}

	return true;
	
}

function pausecomp(millis) {

	var date = new Date();
	var curDate = null;
	
	do { curDate = new Date(); }
	while(curDate-date < millis);

} 

</script>