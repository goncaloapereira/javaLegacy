<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@page import="novabase.itij.autoonline.data.Utilizadores"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%
	String mensagemErro = (String)request.getAttribute("mensagemErro");
	Utilizadores utilizador = (Utilizadores)request.getAttribute("utilizador");
	String alteraPassword = session.getAttribute("alteraPassword")==null?"":(String)session.getAttribute("alteraPassword");
			
%>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@include file='header.jsp'%>
<form action="ConservatoriasController" method="post" name="init" >
<input type="hidden" name="action" id="action" value="usersPerfil" />
<input type="hidden" name="rparameter" value="1" />
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">voltar para: perfil do utilizador</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Perfil do Utilizador</h1>
		<p><span class="obrigatorio">*</span> campos de preenchimento obrigat&oacute;rio</p>
		<br />
		
		
		<%if(!mensagemErro.equals("") || alteraPassword.equals("true")) { %>	
							
			<% String code = "";%>
				
			<%	if (mensagemErro.contains("error.message") && !alteraPassword.equals("true")) { %>
				<div class="error">
					<span class="obrigatorio">
							
							<%if(mensagemErro.length()-13 == 2){
								code = " E0" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
							}else if(mensagemErro.length()-13 == 1){
								code = " E00" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
							}else{
								code = " E" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
							} %>
																					
							<b><%out.println(code);code = "";%>	</b> 	       		   		 		
							<fmt:message bundle="${content}" key="<%= mensagemErro %>" />
					</span>			
				</div>
					<%	}else if (alteraPassword.equals("true")) {%>
						<div class="warning">
							<span class="obrigatorio">										
								<b><%out.println(" E067 - ");%></b>  	
								<fmt:message bundle="${content}" key="error.message67" />
							</span>			
						</div>
						<%}else{%>	
						<div class="error">
							<span class="obrigatorio">											
								<b><%out.println(" E052 - ");%></b> 					
								<fmt:message bundle="${content}" key="error.message52" />
							</span>			
						</div>
						<%}%>
							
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
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" "/></div>
		<h2>Alterar Password</h2>
		<div class='mensagem_aviso_top'><img src='../includes/images/msg_top_right.gif' alt=" " /></div>
		<div class='mensagem_aviso'>
		Para alterar a password de acesso ao site Automóvel Online preencha os campos que se encontram em baixo.
		</div>
		<div class='mensagem_aviso_bottom'><img src='../includes/images/msg_bottom_right.gif' alt=" " /></div>
		<br/>
		<div class="corpo_coluna">
			<label for="password_actual">Password Actual</label><br/>
			<input name="password_actual" id="password_actual" type="password" maxlength="15" value="" />
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna"> 
			<label for="nova_password">Nova Password</label><br/>
			<input name="nova_password" id="nova_password" type="password" maxlength="15" />
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna"> 
			<label for="nova_password_conf">Confirmação de Nova Password</label><br/>
			<input name="nova_password_conf" id="nova_password_conf" type="password" maxlength="15" />
		</div>
		<br class="break"/>
		<br/>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<br/>
		<div class="text_right">
			<%if(!alteraPassword.equals("true")){ %>
			<span class="go"><a href="ConservatoriasController?action=backpedidosconsulta" title="cancelar"><img src="../includes/images/remove.gif" alt="cancelar" /> Cancelar</a></span> 
			<%	}%>
			<span class="go"><span onclick="javascript:validateAllValuesPU();" onkeypress="javascript:validateAllValuesPU();" title="continuar">Continuar <img src="../includes/images/go.gif" alt="continuar" /></span></span>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a><br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>