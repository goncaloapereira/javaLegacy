<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%
	String msgEliminacao = (String)request.getAttribute("msgEliminacao");
	String lista_utilizadores = (String)request.getAttribute("lista_utilizadores");
	String listaConservatorias = (session.getAttribute("listaConservatorias")==null)?"":(String)session.getAttribute("listaConservatorias");
	String perfil = (String)session.getAttribute("perfil");
			
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController" method="post" name="init" >
<input type="hidden" name="action" id="action" value="usersApaga" />
<input type="hidden" name="rparameter" value="1" />
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">voltar para: <a href="ConservatoriasController?action=usersConsulta">Conservatórias</a> &raquo; perfil do utilizador</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Perfil do Utilizador</h1>
		<p><span class="obrigatorio">*</span> campos de preenchimento obrigat&oacute;rio</p>
		
		<% if(!msgEliminacao.equals("")){ %>
				<div class='mensagem_aviso_top'><img src='../includes/images/msg_top_right.gif' alt=' ' /></div>
				<div class='mensagem_aviso'>
				<span class="obrigatorio"><%=msgEliminacao %></span>
				</div>
				<div class='mensagem_aviso_bottom'><img src='../includes/images/msg_bottom_right.gif' alt=' ' /></div>
		<%	}%>
		
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<h2>Lista de Conservatórias <span class="obrigatorio">*</span></h2>
		<div class="corpo_coluna">
			<select name="listaConservatorias" id="listaConservatorias">
			    <option value="">--escolha--</option>
	   		    <%=listaConservatorias%>
	   	    </select>	
		</div>
		<br class="break"/><br/>

		<h2>Lista de Utilizadores <span class="obrigatorio">*</span></h2>
		<div class="corpo_coluna">
			<select name="listaUtilizadores" id="listaUtilizadores">
			    <option value="">--escolha--</option>
	   		    <%=lista_utilizadores%>
	   	    </select>	
		</div>
		<br class="break"/><br/>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		
		<div class="text_right">
			<span class="go">
				<a href="ConservatoriasController?action=usersConsulta"><img src="../includes/images/remove.gif" alt="cancelar" />Cancelar </a>
			</span>
			<span class="go">
				<span onclick="javascript:validateAllValuesAU();" onkeypress="javascript:validateAllValuesAU();" title="continuar">Continuar <img src="../includes/images/go.gif" alt="continuar" /></span>
			</span>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a><br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>