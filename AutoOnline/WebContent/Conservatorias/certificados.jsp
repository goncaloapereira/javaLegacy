<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ page import="java.util.ArrayList"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.data.VoCertificados"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="application.properties.Constants"%>
<link href="../includes/styles.css" rel="stylesheet" type="text/css" />

<%

	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
	String numdocumento1=(request.getParameter("numdocumento1")==null)?"":(String)request.getParameter("numdocumento1");
	String numdocumento2=(request.getParameter("numdocumento2")==null)?"":(String)request.getParameter("numdocumento2");
	String tipodocumento1=(request.getParameter("tipodocumento1")==null)?"":(String)request.getParameter("tipodocumento1");
	String tipodocumentocombo1=(request.getParameter("tipodocumentocombo1")==null)?"":(String)request.getParameter("tipodocumentocombo1");
	String sucesso=(request.getParameter("sucesso")==null)?"":(String)request.getParameter("sucesso");

	
	ArrayList<VoCertificados> listaCertificados = (ArrayList<VoCertificados>) session.getAttribute("listaCertificados");
	String registosalterados =(session.getAttribute("registosalterados")==null)?"":(String)session.getAttribute("registosalterados");	
	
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
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; Gestão de Certificados			
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
			<h1>Gestão de Certificados</h1>

		<ul class="menutab">
			<!-- juntar os grupos li de forma a não apresentar espaços nas tabs -->
			<li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a>
			</li><li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a>
			</li><li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a>
			<%//if(perfil.equals("SA")){ %>
				</li><li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a>
			<%//} %>
			<%if(acedeArquivo.equals("1")){ %>
				</li><li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a>
			<% }%>
			<%if(perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
				</li><li class="selected">Administração
			<% } %>
			</li><li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a>
			</li><li><a href="ConservatoriasController?action=consultaIMS">Consultas</a>
			</li>
		</ul>
		
		<div class="breakline1"></div>
		<div class="breakline1"></div>
		
		<h3>Pesquisar</h3>
		
		<form action="ConservatoriasController?action=documentossearch" name="search" id="search" method="post" > 	
		

		   	 <div class="break"></div>
		   	  	 
    	   	 <div class="breakline1"></div>
		
			<label for="numdocumento1">Número do Documento de Identificação a </label> <b> Substituir:</b>
			<div class="breakline1"></div>
			<input id="numdocumento1" type="text" size="15" maxlength="15" name="numdocumento1" value="<%= Apr.nullToEmpty(numdocumento1) %>"/>&nbsp;
			<div class="breakline1"></div>
			<div class="breakline1"></div>
			
			
			<%if(sucesso.equals("")){%>
			
				<%if(listaCertificados != null && listaCertificados.size() > 0){%>
				
					<% if(listaCertificados.get(0).getNumDocumento().equalsIgnoreCase(numdocumento1)){%>
					
						<b> Nome: </b><%=listaCertificados.get(0).getNome()%> 
						<div class="breakline1"></div>
						<b> NºDocumento: </b><%=numdocumento1%>
					
					<%}else{%>
					<div class="obrigatorio"><p> Não foi encontrado nenhum certificado com as características seleccionadas.</p></div>		
					<%}%>
				<%}else if(listaCertificados != null) {%>
					<div class="obrigatorio"><p> Não foi encontrado nenhum certificado com as características seleccionadas.</p></div>		
				<%}%>
			<%}%>
				
		   	<div class="break"></div>
		   	 
		   	<b> Novo </b><label for="numdocumento2">Número do Documento de Identificação: </label> 
		   	<div class="breakline1"></div>
			<input id="numdocumento2" type="text" size="15" maxlength="15" name="numdocumento2" value="<%= Apr.nullToEmpty(numdocumento2) %>"/>&nbsp;
			<div class="breakline1"></div>
			
			<%if(sucesso.equals("")){%>
				<%if(listaCertificados != null && listaCertificados.size() > 0){%>
				
					<% if(listaCertificados.get(0).getNumDocumento().equalsIgnoreCase(numdocumento2)){%>
					
						<b> Nome: </b><%=listaCertificados.get(0).getNome()%> 
						<div class="breakline1"></div>
						<b> NºDocumento: </b><%=numdocumento2%>
	
					<%}else if(listaCertificados.size() > 1 && listaCertificados.get(1).getNumDocumento().equalsIgnoreCase(numdocumento2)){%>
						<b> Nome: </b><%=listaCertificados.get(1).getNome()%> 
						<div class="breakline1"></div>
						<b> NºDocumento: </b><%=numdocumento2%>	
					<%}else{%>
						<div class="obrigatorio"><p> Não foi encontrado nenhum certificado com as características seleccionadas.</p></div>		
					<%}%>
				<%}else if(listaCertificados != null) {%>
					<div class="obrigatorio"><p> Não foi encontrado nenhum certificado com as características seleccionadas.</p></div>		
				<%}%>
			<%}%>
		   	 		   	 
		<div class="break"></div>
		
		<label for="numdocumento1">Tipo de certificado:</label>	
			<div class="breakline1"></div>
			 
			<select name="tipodocumentocombo1" id="tipodocumentocombo1">
					<option selected="selected">Seleccione</option>
					<option <% if(Constants.TIPO_CERT_ADVOGADO_DESC.equals(tipodocumentocombo1)){%> selected = "selected"<%}%>><%=Constants.TIPO_CERT_ADVOGADO_DESC%></option>
					<option <% if(Constants.TIPO_CERT_NOTARIO_DESC.equals(tipodocumentocombo1)){%> selected = "selected"<%}%>><%=Constants.TIPO_CERT_NOTARIO_DESC%></option>
					<option <% if(Constants.TIPO_CERT_REVENDEDOR_DESC.equals(tipodocumentocombo1)){%> selected = "selected"<%}%>><%=Constants.TIPO_CERT_REVENDEDOR_DESC%></option>
					<option <% if(Constants.TIPO_CERT_SOLICITADOR_DESC.equals(tipodocumentocombo1)){%> selected = "selected"<%}%>><%=Constants.TIPO_CERT_SOLICITADOR_DESC%></option>		
		   	 </select>&nbsp;&nbsp;

		<input type="submit" value="Pesquisar" />&nbsp;&nbsp; 
		<div class="break"></div>
		
		</form>		
		
		<form action="ConservatoriasController?action=documentosalterar" name="alterar" id="alterar" method="post" > 	
			<% if(listaCertificados != null){%>
				<% if(listaCertificados.size() > 1 && sucesso.equals("")){%>
				<input type="submit" value="Alterar" />
				<%}else if(sucesso.equals("1")){%>		
				<div class="success">Número de Documento <b><%=listaCertificados.get(0).getNumDocumento()%></b> alterado para <b><%=listaCertificados.get(1).getNumDocumento()%></b> com <b> Sucesso</b>. <b><br></br><%=registosalterados%></b> Registo(s) Alterado(s).</div>
				<%}%>
			<%}%>
		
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
