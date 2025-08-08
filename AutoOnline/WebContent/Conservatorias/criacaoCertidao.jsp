<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="application.properties.*"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.ChaveAcesso"%>
<%@page import="java.util.Date"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>

<%
	String timestamp = (String) request.getAttribute("requestTimestamp");

	String perfil = (String)session.getAttribute("perfil");
	String acedeArquivo = (String)session.getAttribute("acedearquivo");
	VoPedidosRegisto pedidoCertidao = (request.getAttribute("pedidoCertidao")==null)? new VoPedidosRegisto():(VoPedidosRegisto)request.getAttribute("pedidoCertidao");
	String errorMessage = (request.getAttribute("errorMessage")==null)?"":(String)request.getAttribute("errorMessage");
	String matriculaPesquisa = (request.getAttribute("matriculaPesquisa" )== null)? "" : (String) request.getAttribute("matriculaPesquisa");

	String data_inicio = (request.getParameter("data_inicio")==null)?"":(String)request.getParameter("data_inicio");
	String data_fim = (request.getParameter("data_fim")==null)?"":(String)request.getParameter("data_fim");	
	
	ChaveAcesso chaveAcesso = (ChaveAcesso)request.getAttribute("chaveAcesso");
	
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para: Conservatórias			
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		
		<ul class="menutab">
			<li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a></li>
			<%if(!perfil.equals("")){ %>
				<li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a></li>
				<li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a></li>
			<% } %>
			<li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a></li>
			<%if(acedeArquivo.equals("1")){ %>
				<li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a></li>
			<% }%>
			<%if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)) {%>
				<li><a href="ConservatoriasController?action=administracao">Administração</a></li>
			<%} %>
			<li class="selected">Certidão</li>
			<li><a href="ConservatoriasController?action=consultaIMS">Consultas</a></li>
		</ul>
		<br class="break"/>
		<br/>
		
		<h1>Pedido da Certidão Permanente do Registo Automóvel dos Registos em Vigor</h1>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<%if(perfil.equals(Constants.PERFIL_SUPERADMIN)) {%>
			<form action="ConservatoriasController?action=estatisticaCertidaoPermanente" method="post" name="stats" id="stats" >
				<h2>Estatística</h2>
				<div class="corpo_coluna">
					<label for="data_inicio">Data do Pedido:</label>
					<br/>
					de 
					<input name="data_inicio" id="data_inicio" type="text" value="<%=data_inicio%>" maxlength="10" />
					<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_inicio'),event);" />
					<div class="exemplo">DD-MM-AAAA</div>
				</div>
				<div class="corpo_coluna">
					<br/>
					<label for="data_fim">a</label> 
					<input name="data_fim" id="data_fim" type="text" value="<%=data_fim%>" maxlength="10" />
					<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_fim'),event);" />
					<div class="exemplo">DD-MM-AAAA</div>
				</div>
		   		<br class="break"/><br/>
				<div class="corpo_coluna">                      
					<span class="pesquisar">
						<span class="boldlink" onclick="javascript:backofficeSubmitStatsPCO();" onkeypress="backofficeSubmitStatsPCO();" title="Pesquisar">Pesquisar <img src="../includes/images/go.gif" alt="Pesquisar" /></span>
					</span>
				</div>
		   		<br class="break"/><br/>
				<div class="corpo_coluna">
					<div class="caixa">
						<display:table requestURI="ConservatoriasController?action=displayEstatisticaCertidaoPermanente" id="row" name="sessionScope.estatisticaCertidoesBackoffice" export="false" sort="list" class="dados" cellpadding="1" cellspacing="0" pagesize="20" defaultsort="1" defaultorder="ascending">
							<display:column style="text-align: left" property="conservatoria" title="Conservatória" sortable="false"/>
							<display:column style="text-align: center" property="total" title="Total de Certidões" sortable="false"/>
						</display:table>
				   	</div>
				</div>
			</form>
			<br class="break"/><br/>
			<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<%} %>
		<form action="ConservatoriasController?action=pesquisarCertidaoPermanente" method="post" name="search" id="search" >
			<h2>Pesquisa de Pedidos</h2>
			<div class="corpo_coluna">
				<label for="matriculaPesquisa">Matrícula<span class="obrigatorio">*</span></label>
				<br/>
				<input type="text" name="matriculaPesquisa" id="matriculaPesquisa" value="<%= matriculaPesquisa %>"/>
	   		</div>
	   		<br class="break"/><br/>
			<div class="corpo_coluna">                      
				<span class="pesquisar">
					<span class="boldlink" onclick="javascript:backofficeSubmitSearchPCO();" onkeypress="backofficeSubmitSearchPCO();" title="Pesquisar">Pesquisar <img src="../includes/images/go.gif" alt="Pesquisar" /></span>
				</span>
			</div>
	   		<br class="break"/><br/>
			<div class="corpo_coluna">
				<div class="caixa">
					<display:table requestURI="ConservatoriasController?action=displayPesquisaCertidaoPermanente" id="row" name="sessionScope.listaChavesCertidoesBackoffice" export="false" sort="list" class="dados" cellpadding="1" cellspacing="0" defaultsort="1" pagesize="10" defaultorder="ascending">
						<display:column style="text-align: right" property="numPedido" title="Nº Pedido" sortable="false"/>
						<display:column style="text-align: center" property="criadoEm" title="Data Pedido" sortable="false" sortName="criadoEm" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
		  				<display:column style="text-align: center" property="dataInicial" title="Data Inicial Validade" sortable="false" sortName="dataInicial" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
		  				<display:column style="text-align: center" property="dataFinal" title="Data Final Validade" sortable="false" sortName="dataFinal" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
		  				<display:column style="text-align: center" property="chave" title="Código Acesso" sortable="false" sortName="chave"/>
					</display:table>
			   	</div>
			</div>
		</form>
		<br class="break"/><br/>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<form action="ConservatoriasController?action=criarCertidaoPermanente" method="post" name="init" id="init" >
			<h2>Novo Pedido</h2>
			   	<% if(!errorMessage.equals("")){
					 String code = "";
		        %>
					<div class="error">
						<span class="obrigatorio">
						
							 <%	if(errorMessage.substring(0,6).equals("error.")){
									if(errorMessage.substring(6,13).equals("message")){
										if(errorMessage.length()-13 == 2){
											code = " E0" + errorMessage.substring(13,errorMessage.length()) + " - ";
										}else if(errorMessage.length()-13 == 1){
											code = " E00" + errorMessage.substring(13,errorMessage.length()) + " - ";
										}else{
											code = " E" + errorMessage.substring(13,errorMessage.length()) + " - ";
										}
									}
								}
				       		 %>	
				       		 
				       		<b><%out.println(code);code = "";%>	</b> 	       		   		 		
							<fmt:message bundle="${content}" key="<%=errorMessage%>" />
						</span>
					</div>
				<%} %>

			<% if(chaveAcesso != null && chaveAcesso.getChave() != ""){ %>
				<h2>Pedido <%=pedidoCertidao.getNumPedido()%></h2>
				<div class="corpo_coluna">
		             <fmt:message bundle="${content}" key="pedido.numreq" />
		             <br/>
		             <span class="label"><%=Apr.value(pedidoCertidao.getNumPedido())%></span>
				</div>
				<div class="corpo_coluna">
		             <fmt:message bundle="${content}" key="pedido.datereq" />
		             <br/>
		             <span class="label"><%=Apr.datetime(pedidoCertidao.getDataPedido())%></span>
				</div>
				<div class="corpo_coluna">
					<fmt:message bundle="${content}" key="certidao.accesscode" />
					<br/>
					<span class="label"><span class="obrigatorio"><%=chaveAcesso.getChave()%></span></span>
				</div>
				<br class="break" /><br/>
			<%}%>
			<div class="corpo_coluna">
				<label for="matricula">Matrícula<span class="obrigatorio">*</span></label>
				<br/>
				<input name="matricula" id="matricula" size="8" value="<%=Apr.nullToEmpty(pedidoCertidao.getMatricula())%>" type="text" maxlength="8" 
					<% if(chaveAcesso != null && chaveAcesso.getChave() != ""){ %> readonly="readonly" <% } %> onblur="javascript:validaMatricula('<%=Constants.ACTO_COMPRAVENDA %>','<%=Constants.REVENDEDOR_NENHUM %>',false,'<%=timestamp%>');"/>
			</div>
			<div class="corpo_coluna">
				 <label for="marca">Marca</label>
				 <br/>
				 <input readonly="readonly" name="marca" id="marca" type="text" maxlength="25" value="<%=Apr.nullToEmpty(pedidoCertidao.getMarca())%>" />
		    </div>
			<div class="corpo_coluna">
				 <label for="quadro">Quadro nº</label>
				 <br/>
				 <input readonly="readonly" name="quadro" size="25" id="quadro" type="text" value="<%=Apr.nullToEmpty(pedidoCertidao.getNumQuadro())%>" />
		 	</div>
		 	<br class="break" /><br/>
			<div class="corpo_coluna">
	            <label for="motivo">Motivo<span class="obrigatorio">*</span></label><br/>
	            <textarea <% if(chaveAcesso != null && chaveAcesso.getChave() != ""){ %> readonly="readonly" <% } %> onblur="stripHTML(this)" id="motivo" name="motivo" rows="10" cols="70" ><%=StringEscapeUtils.escapeHtml(Apr.nullToEmpty(pedidoCertidao.getComentarios()))%></textarea>
	        </div>
	        <br class="break" /><br/>
			<% if(chaveAcesso != null && chaveAcesso.getChave() != ""){ %>
				<span class="go"><a href="ConservatoriasController?action=certidaoPermanente" title="novo pedido">Novo Pedido <img src="../includes/images/go.gif" alt="Continuar" /></a></span>
			<%} else {%>
	        	<span class="go"><a href="javascript:backofficeSubmitFormPCO();" title="continuar">Continuar <img src="../includes/images/go.gif" alt="Continuar" /></a></span>
			<% } %>
		</form>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>