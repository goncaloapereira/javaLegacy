<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="application.properties.Constants"%>
<%@page import="java.util.ArrayList"%>
<%@page import="novabase.itij.autoonline.data.Distribuicao"%>

<%
	String perfil = (String)session.getAttribute("perfil");
	String acedeArquivo = (String)session.getAttribute("acedearquivo");
	String listaConservatorias = (session.getAttribute("listaConservatorias")==null)?"":(String)session.getAttribute("listaConservatorias");
	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
	ArrayList<Distribuicao> listaDistribuicaoUpload = (session.getAttribute("distribuicaoUpload")==null)?null:(ArrayList<Distribuicao>) session.getAttribute("distribuicaoUpload");
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
			<% if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; Gestão de Distribuição dos Pedidos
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
		</ul>	
		<br class="break"/>
		<form action="ConservatoriasController?action=distribuicaoPedidos" method="post" name="init" id="init" >
			<h1>Gestão de Distribuição dos Pedidos</h1>
			<div class="corpo_coluna">
				<label for="conservatoria">Conservatória<span class="obrigatorio">*</span></label>
				<br/>
				<select name="conservatoria" id="conservatoria">
					<option value="">--escolha--</option>
					<%=listaConservatorias%>
			   	</select>	
			</div>
			<br class="break"/><br/>
			<div class="corpo_coluna">   
				<span class="pesquisar">
					<span class="boldlink" onclick="javascript:formDistribuicao();" onkeypress="javascript:formDistribuicao();" title="Pesquisar">Pesquisar <img src="../includes/images/go.gif" alt="Pesquisar" /></span>
				</span>
			</div>
			<br class="break"/><br/>
			<div class="corpo_coluna">
				<div class="caixa">
					<display:table id="row" name="sessionScope.distribuicaoConservatoria" export="false" sort="list" pagesize="20" class="dados" cellpadding="1" cellspacing="0" defaultsort="1" defaultorder="ascending">
						<display:column property="tipoPedido" title="Tipo Pedido" sortable="true" sortName="tipoPedido" decorator="novabase.itij.autoonline.displaytag.TipoPedidoColumnDecorator"/>
		  				<display:column property="percentagem" title="Percentagem" sortable="true" sortName="percentagem"/>
					</display:table>
			   	</div>
			</div>
		</form>
		<br />
		<br class="break"/>
		<br />
		<h2>Exportação da Distribuição</h2>
		<p>Exportação da Distribuição dos Pedidos, em formato Excel.</p>
		<br />
		<div class="corpo_coluna">
			<span class="pesquisar">
				<a href="ConservatoriasController?action=downloadDistribuicao" title="Distribuição">Exportar <img src="../includes/images/go.gif" alt="Exportar" /> </a>	
			</span>
		</div>
		<br />
		<br class="break"/>
		<br />
		<h2>Importação da Distribuição</h2>
		<p>Importação da Distribuição dos Pedidos, em formato Excel.</p>
		<br />
		<form action="ConservatoriasController?action=uploadDistribuicao" name="anexo" method="post" enctype="multipart/form-data"> 			
			<p>Seleccionar Ficheiro</p>
			<label for="fileupload">&nbsp;</label>
			<input id="fileupload" type="file" size="20" maxlength="100" name="fname" /> 
			<input type="submit" value="Upload" />
		</form>
		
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
				
		<% if(mensagemErro.equals("") && listaDistribuicaoUpload != null && listaDistribuicaoUpload.size() > 0){ %>
			<br />
			<div class="corpo_coluna">
				<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
				<div class="mensagem_aviso">
					<span class="obrigatorio">
						O processo de upload do ficheiro contendo a nova Distribuição dos Pedidos foi terminado com sucesso.<br />Por favor, confirme a importação dos novos dados e aguarde até o processo estar concluído.
					</span>
					<br /><br />
					<span class="pesquisar">
						<a href="javascript:formUpdate();" title="Distribuição">Importar <img src="../includes/images/go_blue.gif" alt="Importar" /> </a>	
					</span>
				</div>
				<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br />
			</div>
		<% } %>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>