<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.Utilizadores"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%
	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
	Utilizadores utilizador = (Utilizadores)request.getAttribute("utilizador");
	String listaConservatorias = (String)request.getAttribute("listaConservatorias");
	String conservatoriaActual = (String)request.getAttribute("conservatoriaActual");
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController" method="post" name="init" >
<input type="hidden" name="action" id="action" value="usersAlterarDadosAdmin" />
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">voltar para: <a href="ConservatoriasController?action=administracao">conservat&oacute;rias</a> &raquo; <a href="ConservatoriasController?action=usersConsulta">área de utilizadores</a> &raquo; perfil do utilizador</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Perfil do Utilizador</h1>
		<p><span class="obrigatorio">*</span> campos de preenchimento obrigat&oacute;rio</p>
		<br />
			<% if(!mensagemErro.equals("")){
					 String code = "";
		        %>
					<div class="error">
						<span class="obrigatorio">
						
							 <%	if(mensagemErro.substring(0,6).equals("error.")){
									if(mensagemErro.substring(6,13).equals("message")){
										if(mensagemErro.length()-13 == 2){
											code = " E0" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
										}else if(mensagemErro.length()-13 == 1){
											code = " E00" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
										}else{
											code = " E" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
										}
									}
								}
				       		 %>	
				       		 
				       		<b><%out.println(code);code = "";%>	</b> 	       		   		 		
							<fmt:message bundle="${content}" key="<%=mensagemErro%>" />
						</span>
					</div>
				<%} %>
		
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<h2>Dados do Utilizador</h2>
		<div class="corpo_coluna">
			Código do Utilizador<br/>
			<span class="label"><%=Apr.nullToEmpty(utilizador.getLogin()) %></span>
			<input type="hidden" name="login_utilizador" id="login_utilizador" value="<%=utilizador.getLogin() %>" />
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna"> 
			<label for="nome_utilizador">Nome do Utilizador<span class="obrigatorio2">*</span></label><br/>
			<input name="nome_utilizador" id="nome_utilizador" size="45" type="text" maxlength="160" value="<%=Apr.nullToEmpty(utilizador.getNome()) %>" />
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna"> 
			<label for="email_utilizador">Email do Utilizador</label><br/>
			<input name="email_utilizador" id="email_utilizador" size="45" type="text" maxlength="50" value="<%=Apr.nullToEmpty(utilizador.getEmail()) %>" />
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna"> 
			<fieldset class="noborderwidth1">
				<legend class="legend1">Estado do Utilizador</legend>
		     	<input id="activo" name="estado_utilizador" type="radio" value="A" class="radio" <%if(("A").equals(utilizador.getEstado())){ %>checked="checked"<%} %> />
		      	<label for="activo">Activo</label>
		     	<input id="inactivo" name="estado_utilizador" type="radio" value="I" class="radio" <%if(("I").equals(utilizador.getEstado())){ %>checked="checked"<%} %> />
		      	<label for="inactivo">Inactivo</label>
			</fieldset>
		</div>
		<br class="break"/>
		<br/>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" "/></div>
		<h2>Conservat&oacute;ria</h2>
		<div class='mensagem_aviso_top'><img src='../includes/images/msg_top_right.gif' alt=" " /></div>
		<div class='mensagem_aviso'>
			Caso pretenda alterar a Conservat&oacute;ria atribu&iacute;da e este utilizador, seleccione a nova Conservat&oacute;ria da listagem seguinte.
		</div>
		<div class='mensagem_aviso_bottom'><img src='../includes/images/msg_bottom_right.gif' alt=" " /></div>
		<br/>
		<div class="corpo_coluna">
			Conservat&oacute;ria Actual<br/>
			<span class="label"><%=Apr.nullToEmpty(conservatoriaActual) %></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
			<label for="conservatoria">Nova Conservat&oacute;ria</label>
			<br/>
			<select name="conservatoria" id="conservatoria">
				<option value="">--escolha--</option>
				<%=listaConservatorias%>
		   	</select>	
		</div>
		<br class="break"/>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<br/>
		<div class="text_right">
			<span class="go"><a href="ConservatoriasController?action=usersConsulta" title="cancelar"><img src="../includes/images/remove.gif" alt="cancelar" /> Cancelar</a></span> 
			<span class="go"><span onclick="javascript:validateAllValuesEditUser();" onkeypress="javascript:validateAllValuesEditUser();" title="continuar">Continuar <img src="../includes/images/go.gif" alt="continuar" /></span></span>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a><br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>