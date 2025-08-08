<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.bean.PesquisaIMS"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="java.util.List"%>

<%
	String perfil = (String)session.getAttribute("perfil");
	String acedeArquivo = (String)session.getAttribute("acedearquivo");
	String aux = "";
	
	List<PesquisaIMS> pesquisaIMS = (List<PesquisaIMS>) session.getAttribute("pesquisaIMS");
	
	String numID = (session.getAttribute("numIdentificacao")==null)?"":(String)session.getAttribute("numIdentificacao");

	
%>
<%@include file="header.jsp"%>

<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
				<a href="ConservatoriasController?action=consultaIMS">Conservatórias</a> &raquo; Consultas		
		</div>
		<h1>Pesquisa pelo campo:</h1>
		<div id="pesquisaA">
		<form action="ConservatoriasController" method="post" name="init">
			<input type="hidden" name="action" id="action" value="pedidosconsultaIMS" />
			<input type="hidden" name="perfilPesquisa" id="perfilPesquisa" value="<%=perfil%>" />
			

			<div class="corpo_coluna">
	   			<label for="numID">Nº de Identificação</label>
				<br />
				<input type="text" name="numIdentificacao" id="numIdentificacao" value="<%=Apr.nullToEmpty(numID) %>" maxlength="9" /><span class="smallerfont">&nbsp;&nbsp;&nbsp;[NIF,BI,Outro]</span>
			</div>
			<br class="break"/>
			<br class="br2" />
			
			</form>			
	   	</div>
		
		
		<div class="corpo_coluna">                      
			<span class="pesquisar">
				<span class="boldlink" onclick="checkNumIdSize()" onkeypress="checkNumIdSize()" title="Pesquisar">Pesquisar <img src="../includes/images/go.gif" alt="Pesquisar" /></span>
			</span>
		</div>			
		
		
		<br class="break"/><br/>	
		<ul class="menutab">
			<li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a></li>
			<%if(!perfil.equals(Constants.PERFIL_IMTT)){ %>
				<%if(!perfil.equals("")){ %>
					 <%//if(perfil.equals(Constants.PERFIL_ADMIN)) {%>
						<!-- <li><a href="ConservatoriasController?action=usersConsulta">Utilizadores</a></li> -->
					<%//} %> 
					<li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a></li>
					<li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a></li>
				<% } %>
				<li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a></li>
				<%if(acedeArquivo.equals("1")){ %>
					<li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a></li>
				<% }%>
				<%if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
					<li><a href="ConservatoriasController?action=administracao">Administração</a></li>
				<%} %>
				<li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a></li>
				<li class="selected">Consultas</li>
			<%} %>		
		</ul>	
		
		<br class="break"/>
		
		</br>
		<%if(pesquisaIMS!=null){ %>
		<div class="corpo_coluna">
			 
				<%="<b>Nº de Identificação: </b>" + pesquisaIMS.get(0).getNumID()%></br>
				<%="<b>NIF: </b>" + pesquisaIMS.get(0).getNif()%></br>
				<%="<b>Nome: </b>" + pesquisaIMS.get(0).getNome()%></br></br>
			 
		</div>

		<%}%>
		
		
		<div class="corpo_coluna">
		<div class="caixa">				
			
			
			<display:table excludedParams="*" id="row" name="sessionScope.pesquisaIMS" export="false" sort="list"  pagesize="20" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="descending" >
			
  				<display:column style="text-align: left" property="matricula" title="Matrícula" sortable="true" sortName="matricula" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorBackOfficeMatriculaIMS" />
  				<display:column style="text-align: left" property="propriedade" title="Propriedade" sortable="true" sortName="propriedade" decorator="novabase.itij.autoonline.displaytag.NullStringColumnDecorator"/>
  				<display:column style="text-align: left" property="encargo" title="Encargos" sortable="true" sortName="encargo" decorator="novabase.itij.autoonline.displaytag.NullStringColumnDecorator"/> 				 				
  				<display:column style="text-align: left" property="codPostal" title="CodPostal" sortable="true" sortName="codPostal" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorBackOfficeCodPostalIMS"/>
  				<display:column style="text-align: left" property="localidade" title="Localidade" sortable="true" sortName="localidade" decorator="novabase.itij.autoonline.displaytag.NullStringColumnDecorator"/>
  				<display:column style="text-align: left" property="morada" title="Morada" sortable="true" sortName="morada" decorator="novabase.itij.autoonline.displaytag.NullStringColumnDecorator"/>
			 	
			</display:table>
		</div>
		</div>
		
	
		
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>

<script type="text/javascript"><!--//--><![CDATA[//><!--

	function checkNumIdSize()
	{

	 p = document.init.numIdentificacao.value;

	 if(p.length != 9){
	 	alert("O Nº de Identificação deverá ter 9 caracteres. Se necessário introduza zeros à esquerda.");
	 	return;
	 }

	 document.forms.init.submit();
		  
	}

	function getNumID()
	{
	
	 return document.init.numIdentificacao.value;
	  
	}

	
//--><!]]></script>

<%@include file='footer.jsp'%>