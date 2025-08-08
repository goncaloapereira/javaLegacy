<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@ page import="application.properties.*"%>
<%@ page import="novabase.itij.autoonline.Apr"%>

<%
	String perfil = (String)session.getAttribute("perfil");

	VoPedidosRegisto pedidoPesquisa = (session.getAttribute("pedidoPesquisa")==null)? new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedidoPesquisa");
	String errorMessage=(request.getAttribute("errorMessage")==null)?"":(String)request.getAttribute("errorMessage");

%>
<%@include file="header.jsp"%>

<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">voltar para: Conservatórias</div>
		<h1>Pesquisa pelos campos:</h1>
		<div id="pesquisaA">
		<form action="ConservatoriasController" method="post" name="init">
			<input type="hidden" name="action" id="action" value="gestaoarquivo" />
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
			
	   		<div class="corpo_coluna">
				<label for="matricula">Matr&iacute;cula</label>
				<br />
				<input name="matricula" id="matricula" size="8" value="<%=Apr.nullToEmpty(pedidoPesquisa.getMatricula())%>" type="text" maxlength="8" onblur="javascript:validaMatricula('<%=Constants.ACTO_PEDIDO_CERTIDAO %>','<%=Constants.REVENDEDOR_NENHUM %>',false,'gestaoArquivo');" />
				<div class="exemplo">XX-XX-XX</div>
			</div>
			<div class="corpo_coluna">
				 <label for="marca">Marca</label>
				 <br />
				 <input readonly="readonly" name="marca" id="marca" type="text" maxlength="25" value="<%=Apr.nullToEmpty(pedidoPesquisa.getMarca())%>" />
		    </div>
			<div class="corpo_coluna">
				 <label for="quadro">Quadro n&ordm;</label>
				 <br/>
				 <input readonly="readonly" name="quadro" size="25" id="quadro" type="text" value="<%=Apr.nullToEmpty(pedidoPesquisa.getNumQuadro())%>" />
		 	</div>
			<br class="break"/>
			<br class="br2" />
			<h1>Ou por:</h1>
			<div class="corpo_coluna">
	   			<label for="numPedido">Nº de Pedido</label>
				<br />
				<input type="text" name="num_pedido" id="num_pedido" value="<%=Apr.nullToEmpty(pedidoPesquisa.getNumPedido())%>" /><span class="smallerfont">&nbsp;&nbsp;&nbsp;[Caso preencha o Nº de Pedido, os restantes critérios serão ignorados]</span>
				<div class="exemplo">Nº/AAAA</div>
			</div>
		</form>		
	   	</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">                      
			<span class="pesquisar">
				<span class="boldlink" onclick="javascript:validaPesquisaGestaoArquivo();" onkeypress="javascript:validaPesquisaGestaoArquivo();" title="Pesquisar">Pesquisar <img src="../includes/images/go.gif" alt="Pesquisar" /></span>
			</span>
		</div>
		<br />
        <div class="break"></div>
        <br />
        <div class="corpo_coluna">
        	Em alternativa à pesquisa anterior, poderá listar todos os pedidos concluídos, registados há mais de 60 dias, e que se encontram sem documentos associados.
        </div>
        <br class="break"/><br/>
        <div class="corpo_coluna">                      
			<span class="pesquisar">
				<span class="boldlink" onclick="javascript:activaPesquisaEstatica();" onkeypress="javascript:activaPesquisaEstatica();" title="Pesquisar arquivo em falta">Pesquisar arquivo em falta <img src="../includes/images/go.gif" alt="Pesquisar arquivo em falta" /></span>
			</span>
		</div>
		<br class="break"/><br/>	
		<ul class="menutab">
			<!-- juntar os grupos li de forma a não apresentar espaços nas tabs -->
			<li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a>
			<%if(!perfil.equals("")){ %>
				<%//if(perfil.equals(Constants.PERFIL_ADMIN)) {%>
					<!-- <li><a href="ConservatoriasController?action=usersConsulta">Utilizadores</a></li> -->
				<%//} %>
				</li><li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a>
				</li><li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a>
			<% } %>
			</li><li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a>
			</li><li class="selected">Gestão de Arquivo
			<%if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				</li><li><a href="ConservatoriasController?action=administracao">Administração</a>
			<%} %>
			</li><li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a>
			</li><li><a href="ConservatoriasController?action=consultaIMS">Consultas</a>
			</li>
		</ul>
		
		<div class="corpo_coluna">
		<div class="caixa">
			<display:table requestURI="ConservatoriasController?action=displaytablearquivo" excludedParams="*" id="row" name="sessionScope.listaArquivo" export="false" sort="list" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorGestaoArquivo" pagesize="20" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="descending" >
				<display:column style="text-align: right" property="link" title="Nº Pedido" sortable="true" sortName="link" comparator="novabase.itij.autoonline.displaytag.LinkComparator"/>
  				<display:column style="text-align: center" property="dataPedido" title="Data Pedido" sortable="true" sortName="dataPedido"  decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
  				<display:column style="text-align: center" property="dataNegocio" title="Data Venda" sortable="true" sortName="dataNegocio"  decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
  				<display:column style="text-align: center" property="matricula" title="Matrícula" sortable="true" sortName="matricula"/>
  				<display:column style="text-align: center" property="dataArquivo" title="Data Arquivo" sortable="true" sortName="dataArquivo"  decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
  				<display:column style="text-align: right" property="tipoPedido" title="Tipo Pedido" sortable="true" sortName="tipoPedido" decorator="novabase.itij.autoonline.displaytag.TipoPedidoColumnDecorator"/>
			</display:table>
		</div>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>