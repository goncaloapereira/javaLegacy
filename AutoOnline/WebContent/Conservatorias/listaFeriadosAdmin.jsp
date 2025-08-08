<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.data.Feriados"%>
<%@page import="application.properties.Constants"%>
<%
	String perfil = (String)session.getAttribute("perfil");
	String acedeArquivo = (String)session.getAttribute("acedearquivo");
	String descConservatoria = (session.getAttribute("cescolhida")==null)?"":(String)session.getAttribute("cescolhida");
	
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController" method="post" name="init" id="init" >
<input type="hidden" name="action" id="action" value="eliminaInactivacao" />
<input type="hidden" name="idFeriado" id="idFeriado"  value=""/>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
			<% if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; Manutenção de Conservatórias  &raquo; Listar Períodos de Inactividade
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
		
		<div class="breakline1"></div>
		<div class="breakline1"></div>
		
		<h1>Lista de Feriados</h1>
		<div class="corpo_coluna">
			
			  <b>  <%=descConservatoria%> </b>
	   	   
		</div>
		<div class="breakline1"></div>
		<div class="breakSmall"></div>

		<div class="corpo_coluna">
			<div class="caixaEstatica">
				<display:table id="row" name="sessionScope.feriados" export="false" sort="list" pagesize="20" class="dados" cellpadding="1" cellspacing="0" defaultsort="1" defaultorder="ascending" >
	  			    <display:column style="text-align: center" property="feriado" title="Data Inactivação" sortable="false" />	
	  				<display:column style="text-align: center" property="criadoEm" title="Data Criação" sortable="false" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
	  				<display:column style="text-align: center" property="motivo" title="Motivo da Inactivação" sortable="false" />
					<display:column style="text-align: center" title="Eliminar" sortable="false">
					 	<span class="go">
							<span onclick="javascript:eliminarFeriado('<%=((Feriados)pageContext.getAttribute("row")).getId()%>');" onkeypress="javascript:eliminarFeriado('<%=((Feriados)pageContext.getAttribute("row")).getId()%>');" >
								<img src="../includes/images/remove.gif" alt="Eliminar" />
							</span>
						</span>					
					</display:column>
				</display:table>

		   	</div>
		   	<div class="breakline1"></div>
		   		<div class="text_right">
					<span class="go">
						<a href="ConservatoriasController?action=manutencaoConservatorias" title="voltar"><img src="../includes/images/remove.gif" alt="voltar" /> Voltar </a>
					</span> 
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