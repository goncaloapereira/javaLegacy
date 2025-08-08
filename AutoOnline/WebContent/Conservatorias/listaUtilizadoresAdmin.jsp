<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.data.Utilizadores"%>
<%@page import="application.properties.Constants"%>
<%
	String perfil = (String)session.getAttribute("perfil");
	String acedeArquivo = (String)session.getAttribute("acedearquivo");
	String listaConservatoriasUser = (String)session.getAttribute("listaConservatoriasUser");
	
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController" method="post" name="init" id="init" >
<input type="hidden" name="action" id="action" value="usersConsulta" />
<input type="hidden" name="codigoUser" id="codigoUser" value="" />
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
			<% if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; Área de Utilizadores
			<% } else {%>
				Conservatórias
			<%} %>				
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		
		<h1>Lista de Conservatórias</h1>
		<div class="corpo_coluna">
			<select name="codigoConserv" id="codigoConserv">
			    <%=listaConservatoriasUser%>
	   	    </select>	
		</div>
		<br class="break"/>
		<br/>
		<h4><a href="javascript:document.forms.init.submit();">Listar Utilizadores</a><span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h4>  
		<br/>
		<h4><a href="javascript:linkToPost('init','usersCria')">Criar Utilizador</a><span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h4>
		<br/>
		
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
		<div class="corpo_coluna">
			<div class="caixa">
				<display:table id="row" name="sessionScope.listaUtilizadoresP" export="false" sort="list" pagesize="20" class="dados" cellpadding="1" cellspacing="0" defaultsort="1" defaultorder="ascending" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorUsersListBackOffice">
					<% if(perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
						<display:column property="link" title="Código Utilizador" sortable="true" sortName="link"/>
					<%} else {%>
						<display:column property="login" title="Código Utilizador" sortable="true" sortName="login"/>
					<%} %>
	  				<display:column property="nome" title="Nome" sortable="true" sortName="nome"/>
	  				<display:column property="email" title="Email" sortable="true" sortName="email" decorator="novabase.itij.autoonline.displaytag.NullStringColumnDecorator"/>
					<% if(perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
						<display:column property="perfil" title="Perfil" sortable="true" sortName="nome" decorator="novabase.itij.autoonline.displaytag.PerfilColumnDecorator"/>
					<%} %>
					<% if(perfil.equals(Constants.PERFIL_ADMIN)){ %>			
					<display:column style="text-align: center" title="Eliminar Utilizador" sortable="false">
						<span class="go">
							<span onclick="javascript:validateAllValuesAU('<%=((Utilizadores)pageContext.getAttribute("row")).getLogin()%>');" onkeypress="javascript:validateAllValuesAU('<%=((Utilizadores)pageContext.getAttribute("row")).getLogin()%>');" >
								<img src="../includes/images/remove.gif" alt="Eliminar" />
							</span>
						</span>						
					</display:column>
					<%} %>
					<display:column style="text-align: center" title="Reset Password" sortable="false">
						<span class="go">
							<span onclick="javascript:validateResetPassword('<%=((Utilizadores)pageContext.getAttribute("row")).getLogin()%>');" onkeypress="javascript:validateResetPassword('<%=((Utilizadores)pageContext.getAttribute("row")).getLogin()%>');" >
								<img src="../includes/images/go.gif" alt="Reset" />
							</span>
						</span>						
					</display:column>
					<% if(perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
						<display:column style="text-align: center" title="Tornar Administrador" sortable="false">
							<span class="go">
							<% if(!Constants.PERFIL_ADMIN.equals(((Utilizadores)pageContext.getAttribute("row")).getPerfil()) &&
									"A".equals(((Utilizadores)pageContext.getAttribute("row")).getEstado())){ %>
								<span onclick="javascript:validateTornarAdministrador('<%=((Utilizadores)pageContext.getAttribute("row")).getLogin()%>');" onkeypress="javascript:validateTornarAdministrador('<%=((Utilizadores)pageContext.getAttribute("row")).getLogin()%>');" >
									<img src="../includes/images/admin_icon.gif" alt="Administrador" />
								</span>
							<%} %>
							</span>						
						</display:column>
					<%} %>
				</display:table>
		   	</div>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>