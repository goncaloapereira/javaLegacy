<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@page import="novabase.itij.autoonline.data.Conservatoria"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="application.properties.Constants"%>
<%
	String msgCriacao = (String)request.getAttribute("msgCriacao");
	Conservatoria novaConservatoria = (Conservatoria)request.getAttribute("novaConservatoria");
	String feriadoCons = (String)request.getAttribute("feriadoCons");
	String localidadeCons = (String)request.getAttribute("localidadeCons");
	String perfil = (String)session.getAttribute("perfil");
			
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController" method="post" name="init" >
<input type="hidden" name="action" id="action" value="criarConservatoria" />
<input type="hidden" name="rparameter" value="1" />
<div class="corpo">
	<div class="middle_2col">		
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">voltar para: <a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; 
			<a href="ConservatoriasController?action=manutencaoConservatorias">manutenção de conservatórias</a> &raquo; criar conservatória</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Criar Conservatória</h1>
		
		<% if(msgCriacao!=null && !"".equals(msgCriacao)){ %>
				<div class='mensagem_aviso_top'><img src='../includes/images/msg_top_right.gif' alt=' ' /></div>
				<div class='mensagem_aviso'>
				<span class="obrigatorio"><%=msgCriacao %></span>
				</div>
				<div class='mensagem_aviso_bottom'><img src='../includes/images/msg_bottom_right.gif' alt=' ' /></div>
		<%	}%>

		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		
		<h2>Dados da Conservatória</h2>
		<div class="corpo_coluna">
			<label for="codigoCons">Código:<span class="obrigatorio">*</span></label><br/>
			<input name="codigoCons" id="codigoCons" size="7" type="text" maxlength="7" value="<%=Apr.nullToEmpty(novaConservatoria.getCodigo()) %>" 
				onkeypress="return ValidateInput('integer',document.init,'codigoCons','Código da Conservatória',0,7,0,true,event);"/>
			<br/>(este código terá de ser igual ao código no IMS para esta Conservatória)
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna"> 
			<label for="nomeCons">Nome:<span class="obrigatorio">*</span></label><br/>
			<input name="nomeCons" id="nomeCons" size="100" type="text" maxlength="160" value="<%=Apr.nullToEmpty(novaConservatoria.getNome()) %>" />
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna"> 
			<label for="localidadeCons">Localidade:<span class="obrigatorio">*</span></label><br/>
			<input name="localidadeCons" id="localidadeCons" size="50" type="text" maxlength="50" value="<%=Apr.nullToEmpty(localidadeCons) %>" />
		</div>
		<br class="break"/><br/>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<div class="corpo_coluna"> 
			<label for="arquivoCons">Arquivo:<span class="obrigatorio">*</span></label><br/>
			<input class="radio" name="arquivoCons" type="radio" value="0" id="arquivoConsN" 
				<%if(novaConservatoria.getArquivo()==null || novaConservatoria.getArquivo()==0){%>checked="checked"<%}%> />
			<label for="arquivoConsN">Não</label>
			<input class="radio" name="arquivoCons" type="radio" value="1" id="arquivoConsS" 
				<%if(novaConservatoria.getArquivo()!=null && novaConservatoria.getArquivo()==1){%>checked="checked"<%}%> />
			<label for="arquivoConsS">Sim</label>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna"> 
			<label for="feriadoCons">Feriado Local:<span class="obrigatorio">*</span></label><br/>
			<input type="text" name="feriadoCons" value="<%=Apr.nullToEmpty(feriadoCons) %>" id="feriadoCons" maxlength="5" size="5" 
				onmouseover="Tip('dd-mm', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()"></input>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna"> 
			<label for="nifCons">NIF:<span class="obrigatorio">*</span></label><br/>
			<input name="nifCons" id="nifCons" size="9" type="text" maxlength="9" value="<%=Apr.nullToEmpty(novaConservatoria.getNif()) %>" 
				onkeypress="return ValidateInput('integer',document.init,'nifCons','Nif',0,9,0,true,event);"/>
		</div>
		<br class="break"/><br/>		
		<div class="corpo_coluna"> 
			<label for="emailCons">Email:<span class="obrigatorio">*</span></label><br/>
			<input name="emailCons" id="emailCons" size="35" type="text" maxlength="50" value="<%=Apr.nullToEmpty(novaConservatoria.getEmail()) %>" />
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna"> 
			<label for="moradaCons">Morada:<span class="obrigatorio">*</span></label><br/>
			<input name="moradaCons" id="moradaCons" size="50" type="text" maxlength="300" value="<%=Apr.nullToEmpty(novaConservatoria.getMorada()) %>" />
		</div>
		<br class="break"/><br/>
				
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		
		<div class="text_right">
			<span class="go">
				<a href="ConservatoriasController?action=manutencaoConservatorias" title="cancelar"><img src="../includes/images/remove.gif" alt="cancelar" /> Cancelar </a>
			</span> 
			<span class="go">
				<span onclick="javascript:validaCriacaoConservatoria();" onkeypress="javascript:validaCriacaoConservatoria();" title="continuar">Continuar <img src="../includes/images/go.gif" alt="continuar" /></span>
			</span>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a><br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>