<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@page import="novabase.itij.autoonline.data.Utilizadores"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%
	String msgCriacao = (String)request.getAttribute("msgCriacao");
	Utilizadores newUtilizador = (Utilizadores)request.getAttribute("newUtilizador");
	String listaConservatoriasUser = (String)request.getAttribute("listaConservatoriasUser");
	String perfil = (String)session.getAttribute("perfil");
			
%>
<%@include file='header.jsp'%>

<%@page import="application.properties.Constants"%><form action="ConservatoriasController" method="post" name="init" >
<input type="hidden" name="action" id="action" value="usersCria" />
<input type="hidden" name="rparameter" value="1" />
<div class="corpo">
	<div class="middle_2col">		
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">voltar para: <a href="ConservatoriasController?action=usersConsulta">conservatórias</a> &raquo; perfil do utilizador</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Criar Utilizador</h1>
		<p><span class="obrigatorio">*</span> campos de preenchimento obrigat&oacute;rio</p>

		<% if(!msgCriacao.equals("")){ %>
				<div class='mensagem_aviso_top'><img src='../includes/images/msg_top_right.gif' alt=' ' /></div>
				<div class='mensagem_aviso'>
				<span class="obrigatorio"><%=msgCriacao %></span>
				</div>
				<div class='mensagem_aviso_bottom'><img src='../includes/images/msg_bottom_right.gif' alt=' ' /></div>
		<%	}%>

		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		
		<div class="corpo_coluna">
			<label for="codigoConserv">Lista de Conservatórias<span class="obrigatorio">*</span></label><br/>
			<select name="codigoConserv" id="codigoConserv">
			    <%=listaConservatoriasUser%>
	   	    </select>	
		</div>
		<br class="break"/><br/>		
		<%if(perfil.equals(Constants.PERFIL_SUPERADMIN)) { %>	
			<div class="corpo_coluna">
				<label for="perfilUser">Perfil do Utilizador<span class="obrigatorio">*</span></label><br/>
				<select name="perfilUser" id="perfilUser">
				    <option value="">Utilizador</option>
					<option  value="A">Administrador</option>
		   	    </select>	
			</div>
			<br class="break"/><br/>
		<% } %>

		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		
		<h2>Dados do Utilizador</h2>
		<div class="corpo_coluna">
			<label for="codigo_utilizador">Código de Utilizador<span class="obrigatorio">*</span></label><br/>
			<input name="codigo_utilizador" id="codigo_utilizador" type="text" maxlength="15" value="<%=Apr.nullToEmpty(newUtilizador.getLogin()) %>" />
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna"> 
			<label for="nome_utilizador">Nome do Utilizador<span class="obrigatorio">*</span></label><br/>
			<input name="nome_utilizador" id="nome_utilizador" size="45" type="text" maxlength="160" value="<%=Apr.nullToEmpty(newUtilizador.getNome()) %>" />
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna"> 
			<label for="email_utilizador">Email do Utilizador</label><br/>
			<input name="email_utilizador" id="email_utilizador" size="45" type="text" maxlength="50" value="<%=Apr.nullToEmpty(newUtilizador.getEmail()) %>" />
		</div>
		<br class="break"/><br/>
		
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		
		<h2>Password</h2>
		<div class="corpo_coluna"> 
			<label for="nova_password">Password<span class="obrigatorio">*</span></label><br/>
			<input name="nova_password" id="nova_password" type="password" maxlength="15" />
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna"> 
			<label for="nova_password_conf">Confirmação de Password<span class="obrigatorio">*</span></label><br/>
			<input name="nova_password_conf" id="nova_password_conf" type="password" maxlength="15" />
		</div>
		<br class="break"/><br/>
		
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		
		<div class="text_right">
			<span class="go">
				<a href="ConservatoriasController?action=usersConsulta" title="cancelar"><img src="../includes/images/remove.gif" alt="cancelar" /> Cancelar </a>
			</span> 
			<span class="go">
				<span onclick="javascript:validateAllValuesNU();" onkeypress="javascript:validateAllValuesNU();" title="continuar">Continuar <img src="../includes/images/go.gif" alt="continuar" /></span>
			</span>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a><br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>