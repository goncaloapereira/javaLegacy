<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ page import="novabase.itij.autoonline.bean.PesquisaAvancada"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.displaytag.LoteApreensaoExport"%>
<%@page import="application.properties.Constants"%>

<%
	String perfil = (String)session.getAttribute("perfil");
	String acedeArquivo = (String)session.getAttribute("acedearquivo");
	String aux = "";
	
	PesquisaAvancada pesquisa = (PesquisaAvancada) session.getAttribute("pesquisa");
%>
<%@include file="header.jsp"%>

<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">voltar para: Conservatórias</div>
		<h1>Pesquisa pelos campos:</h1>
		<div id="pesquisaA">
		<form action="ConservatoriasController" method="post" name="init">
			<input type="hidden" name="action" id="action" value="pedidosconsulta" />
			<input type="hidden" name="perfilPesquisa" id="perfilPesquisa" value="<%=perfil%>" />
			<div class="corpo_coluna">
				<label for="tipoPedido">Tipo do Pedido</label>
				<br/>
				<select name="tipoPedido" id="tipoPedido" onchange="javascript:pesquisaDefaultAll('11','conserv');">
					<%if(perfil != null && perfil.equals(Constants.PERFIL_IMTT)){ %>
						
						<option <%if(pesquisa.getTipo().equals(Constants.TIPO_APREENSAO)){%>selected<%}%> value="<%=Constants.TIPO_APREENSAO%>"><%=Constants.TIPO_APREENSAO_DESC%></option>
										
					<%} else {%>
						<option <%if(pesquisa.getTipo().equals(Constants.TIPO_SEGUNDAVIAMATRICULA)){%>selected<%}%> value="<%=Constants.TIPO_SEGUNDAVIAMATRICULA%>"><%=Constants.TIPO_SEGUNDAVIAMATRICULA_DESC%></option>
						<option <%if(pesquisa.getTipo().equals(Constants.TIPO_ALTERACAONOME_MORADA)){%>selected<%}%> value="<%=Constants.TIPO_ALTERACAONOME_MORADA%>"><%=Constants.TIPO_ALTERACAONOME_MORADA_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_ALTERACAOLOCACAO)){%>selected<%}%> value="<%=Constants.TIPO_ALTERACAOLOCACAO%>"><%=Constants.TIPO_ALTERACAOLOCACAO_DESC%></option>
						<option <%if(pesquisa.getTipo().equals(Constants.TIPO_APREENSAO)){%>selected<%}%> value="<%=Constants.TIPO_APREENSAO%>"><%=Constants.TIPO_APREENSAO_DESC%></option>
						<option <%if(pesquisa.getTipo().equals(Constants.TIPO_CANCELAMENTOHIPOTECA)){%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOHIPOTECA%>"><%=Constants.TIPO_CANCELAMENTOHIPOTECA_DESC%></option>
						<option <%if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA%>"><%=Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA_DESC%></option>
						<option <%if(pesquisa.getTipo().equals(Constants.TIPO_CANCELAMENTOPENHORA)){%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOPENHORA%>"><%=Constants.TIPO_CANCELAMENTOPENHORA_DESC%></option>
						<option <%if(pesquisa.getTipo().equals(Constants.TIPO_CANCELAMENTOMATRICULA)){%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOMATRICULA%>"><%=Constants.TIPO_CANCELAMENTOMATRICULA_DESC%></option>
						<option <%if(pesquisa.getTipo().equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO)){%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOREGISTOACCAO%>"><%=Constants.TIPO_CANCELAMENTOREGISTOACCAO_DESC%></option>
						<%if(perfil != null && perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
							<option <%if(pesquisa.getTipo().equals(Constants.TIPO_CERTIDAOONLINE)){%>selected<%}%> value="<%=Constants.TIPO_CERTIDAOONLINE%>"><%=Constants.TIPO_CERTIDAOONLINE_DESC%></option>		
						<%} %>                                                                                      
						<option <%if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA%>"><%=Constants.TIPO_COMPRAVENDA_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_RESERVA)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_RESERVA%>"><%=Constants.TIPO_COMPRAVENDA_RESERVA_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_TRANSITORIO)){%>selected<%}%> value="<%=Constants.TIPO_TRANSITORIO%>"><%=Constants.TIPO_TRANSITORIO_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA%>"><%=Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_LOCACAO)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_LOCACAO%>"><%=Constants.TIPO_COMPRAVENDA_LOCACAO_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_HIPOTECAJUDICIAL)){%>selected<%}%> value="<%=Constants.TIPO_HIPOTECAJUDICIAL%>"><%=Constants.TIPO_HIPOTECAJUDICIAL_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_HIPOTECALEGAL)){%>selected<%}%> value="<%=Constants.TIPO_HIPOTECALEGAL%>"><%=Constants.TIPO_HIPOTECALEGAL_DESC%></option>			   		
			   	   		<option <%if(pesquisa.getTipo().equals(Constants.TIPO_HIPOTECAVOLUNTARIA)){%>selected<%}%> value="<%=Constants.TIPO_HIPOTECAVOLUNTARIA%>"><%=Constants.TIPO_HIPOTECAVOLUNTARIA_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_EXTINCAOLOCACAO)){%>selected<%}%> value="<%=Constants.TIPO_EXTINCAOLOCACAO%>"><%=Constants.TIPO_EXTINCAOLOCACAO_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO%>"><%=Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_EXTINCAORESERVA)){%>selected<%}%> value="<%=Constants.TIPO_EXTINCAORESERVA%>"><%=Constants.TIPO_EXTINCAORESERVA_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA%>"><%=Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_LOCACAO)){%>selected<%}%> value="<%=Constants.TIPO_LOCACAO%>"><%=Constants.TIPO_LOCACAO_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_PENHORA)){%>selected<%}%> value="<%=Constants.TIPO_PENHORA%>"><%=Constants.TIPO_PENHORA_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL)){%>selected<%}%> value="<%=Constants.TIPO_CERTIFICADOMATRICULAESPECIAL%>">Procedimento Especial - Certificado de Matrícula</option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL%>">Procedimento Especial - Registo de Transferência de Propriedade</option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_ALDESPECIAL)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_ALDESPECIAL%>">Registo de Transferência de Propriedade no Fim de Locação Financeira ou ALD, requerido pelo vendedor</option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_REGISTOACCAO)){%>selected<%}%> value="<%=Constants.TIPO_REGISTOACCAO%>"><%=Constants.TIPO_REGISTOACCAO_DESC%></option>	
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_DECISAOJUDICIAL)){%>selected<%}%> value="<%=Constants.TIPO_DECISAOJUDICIAL%>"><%=Constants.TIPO_DECISAOJUDICIAL_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_REGISTOINICIAL)){%>selected<%}%> value="<%=Constants.TIPO_REGISTOINICIAL%>"><%=Constants.TIPO_REGISTOINICIAL_DESC%></option>		   	   		    
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR%>"><%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO%>"><%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC%></option>
		   	   			<option <%if(pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAODOACAO)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAODOACAO%>"><%=Constants.TIPO_TRANSMISSAODOACAO_DESC%></option>	
			   	   		<option <%if(pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAOFUSAO)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOFUSAO%>"><%=Constants.TIPO_TRANSMISSAOFUSAO_DESC%></option>	
			   	   		<option <%if(pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO%>"><%=Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC%></option>
			   	   		<option <%if(pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOPARTILHAHERANCA%>"><%=Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC%></option>	
			   	   		<option <%if(pesquisa.getTipo().equals(Constants.TIPO_SUPRIMENTO)){%>selected<%}%> value="<%=Constants.TIPO_SUPRIMENTO%>"><%=Constants.TIPO_SUPRIMENTO_DESC%></option>	
		   	   			<option <%if(pesquisa.getTipo().equals(Constants.TIPO_CMP)){%>selected<%}%> value="<%=Constants.TIPO_CMP%>"><%=Constants.TIPO_CMP_DESC%></option>
                                                <option <%if(pesquisa.getTipo().equals(Constants.TIPO_TODOS)){%>selected<%}%> value="<%=Constants.TIPO_TODOS%>"><%=Constants.TIPO_TODOS%></option>
		   	   		<%} %>		   		     		    
			   	</select>	
			</div>
			<br class="break"/><br/>
	   		<div class="corpo_coluna">
	   		
				<%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("-1")){ aux=" disabled=\"disabled\"";}}%>
				<fieldset class="noborder">
					<legend class="legend1">Estado do Pedido</legend>
					<table>
					<tr>
						<td>
							<input class="radio" name="estadosPedido" type="checkbox" value="0" id="estadosPendentes" <%=aux%> <%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("0")){%>checked="checked"<%}}%> />
							<label for="estadosPendentes">Pendente</label>
						</td><td>
							<input class="radio" name="estadosPedido" type="checkbox" value="1" id="estadosRequeridos" <%=aux%> <%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("1")){%>checked="checked"<%}}%> />
							<label for="estadosRequeridos">Requerido</label>
						</td><td>
							<input class="radio" name="estadosPedido" type="checkbox" value="2" id="estadosPagos" <%=aux%> <%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("2")){%>checked="checked"<%}}%> />
							<label for="estadosPagos">Pago</label>
						</td><td>
							<input class="radio" name="estadosPedido" type="checkbox" value="9" id="estadosApresentados" <%=aux%> <%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("9")){%>checked="checked"<%}}%> />
							<label for="estadosApresentados">Apresentado</label>
						</td><td>
							<input class="radio" name="estadosPedido" type="checkbox" value="3" id="estadosRecusados" <%=aux%> <%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("3")){%>checked="checked"<%}}%> />
							<label for="estadosRecusados">Recusado</label>
						</td>
					</tr>
					<tr>
						<td>
							<input class="radio" name="estadosPedido" type="checkbox" value="4" id="estadosConcluidos" <%=aux%> <%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("4")){%>checked="checked"<%}}%> />
							<label for="estadosConcluidos">Concluído</label>							
						</td><td>
							<input class="radio" name="estadosPedido" type="checkbox" value="5" id="estadosCancelados" <%=aux%> <%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("5")){%>checked="checked"<%}}%> />
							<label for="estadosCancelados">Cancelado</label>							
						</td><td>
							<input class="radio" name="estadosPedido" type="checkbox" value="6" id="estadosArquivados" <%=aux%> <%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("6")){%>checked="checked"<%}}%> />
							<label for="estadosArquivados">Arquivado</label>
						</td><td>
							<input class="radio" name="estadosPedido" type="checkbox" value="7" id="estadosCorrectivos" <%=aux%> <%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("7")){%>checked="checked"<%}}%> />
							<label for="estadosCorrectivos">Correctivo</label>
						</td><td>
							<input class="radio" name="estadosPedido" type="checkbox" value="8" id="estadosNotificados" <%=aux%> <%for(int i=0;i<pesquisa.getEstados().length;i++){if(pesquisa.getEstados()[i].equals("8")){%>checked="checked"<%}}%> />
							<label for="estadosNotificados">Notificado</label>
						</td><td>
							<input onclick="pesquisaTodosEstados('conserv');" class="radio" name="estadosPedido" type="checkbox" value="-1" id="estadosTodos" <%if(!aux.equals("")){%>checked="checked"<%}%> />
							<label for="estadosTodos">Todos</label>
						</td>
					</tr>
					</table>
				</fieldset>
				
		   	</div>
	   		<br class="break"/><br/>
	   		<div class="corpo_coluna_field">
				<label for="matricula">Matrícula</label>
				<br/>
				<input type="text" name="matricula" id="matricula" value="<%=pesquisa.getMatricula()%>" />
	   		</div>
	   		<div class="corpo_coluna_field">
				<label for="data_inicio">Data de Pedido posterior a:</label>
				<br/>
				<input name="data_inicio" id="data_inicio" type="text" value="<%=pesquisa.getData_inicio() %>" maxlength="10" />
				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_inicio'),event);" />
				<div class="exemplo">DD-MM-AAAA</div>
			</div>
			<div class="corpo_coluna_field">
				<label for="data_fim">Data de Pedido anterior a:</label>
				<br />
				<input name="data_fim" id="data_fim" type="text" value="<%=pesquisa.getData_fim() %>" maxlength="10" />
				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_fim'),event);" />
				<div class="exemplo">DD-MM-AAAA</div>
			</div>
			<br class="break"/>
			<br class="br2" />
			<h1>Ou por:</h1>
			<div class="corpo_coluna">
	   			<label for="numPedido">Nº de Pedido</label>
				<br />
				<input type="text" name="numPedido" id="numPedido" value="<%=pesquisa.getNumPedido()%>" /><span class="smallerfont">&nbsp;&nbsp;&nbsp;[Caso preencha o Nº de Pedido, os restantes critérios serão ignorados]</span>
				<div class="exemplo">Nº/AAAA</div>
			</div>
			<br class="break"/>
			<br class="br2" />
			
			<%if(perfil != null && perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
			
			<h1>Ou por:</h1>
			<div class="corpo_coluna">
	   			<label for="referencia">Referência MB</label>
	   			<br />
				<input type="text" name="referencia" id="referencia" value="<%=pesquisa.getReferencia()%>" />
			</div>
				<div class="corpo_coluna">
	   			<label for="entidade">Entidade</label>
	   			<br />
				<input type="text" name="entidade" id="entidade" value="<%=pesquisa.getEntidade()%>" />
			</div>
			<% } %>
			
			</form>			
	   	</div>
		<br class="break"/><br/>
		
		
		<%if(perfil != null && perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
		<div class="corpo_coluna">                      
			<span class="pesquisar">
				<span class="boldlink" onclick="javascript:validaPesquisa();" onkeypress="javascript:validaPesquisa();" title="Pesquisar">Pesquisar <img src="../includes/images/go.gif" alt="Pesquisar" /></span>
			</span>
		</div>
		
		<%}else{ %>
		
		<div class="corpo_coluna">                      
			<span class="pesquisar">
				<span class="boldlink" onclick="javascript:validaPesquisaFO();" onkeypress="javascript:validaPesquisaFO();" title="Pesquisar">Pesquisar <img src="../includes/images/go.gif" alt="Pesquisar" /></span>
			</span>
		</div>
				
		<% } %>
		
		
		<%if(perfil != null && perfil.equals(Constants.PERFIL_IMTT)){ %>
			<span class="smallerfont">[Apenas estão disponíveis os pedidos após 01-01-2009]</span>
		<% } %>
		<br class="break"/><br/>	
		<ul class="menutab">
			<!-- juntar os grupos li de forma a não apresentar espaços nas tabs -->
			<li class="selected">Pedidos
			<%if(perfil != null && !perfil.equals(Constants.PERFIL_IMTT)){ %>
				<%if(!perfil.equals("")){ %>
					 <%//if(perfil.equals(Constants.PERFIL_ADMIN)) {%>
						<!-- <li><a href="ConservatoriasController?action=usersConsulta">Utilizadores</a></li> -->
					<%//} %> 
					</li><li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a>
					</li><li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a>
				<% } %>
				</li><li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a>
				<%if(acedeArquivo.equals("1")){ %>
					</li><li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a>
				<% }%>
                                                          </li><li><a href="ConservatoriasController?action=backgestaonotificacoes" title="Notificações - Procedimento Especial Compra e Venda">Gestão de Notificações</a>  
				<%if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
					</li><li><a href="ConservatoriasController?action=administracao">Administração</a>
				<%} %>
				</li><li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a>
				</li><li><a href="ConservatoriasController?action=consultaIMS">Consultas</a>
			<%} %>
			</li>
		</ul>
		
		<div class="corpo_coluna">
		<div class="caixa">
			<display:table requestURI="ConservatoriasController?action=displaytable" excludedParams="*" id="row" name="sessionScope.listaTotal" export="<%= pesquisa.getTipo().equals(Constants.TIPO_APREENSAO)?true:false %>" sort="list" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorBackOffice" pagesize="20" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="descending" >
				
				<%if(pesquisa.getTipo().equals(Constants.TIPO_APREENSAO)){ 
					if(perfil != null) { %>
					<display:setProperty name="export.apreensaopdf" value='<%=((pesquisa.getEstados().length!=1 || !pesquisa.getEstados()[0].equals("1")) && perfil.equals(""))?"false":"true" %>' />
					<display:setProperty name="export.excel" value="false" />
					<!-- Variavel utilizada para indicar se o estado deve ou não ser actualizado para concluído -->
					<display:setProperty name="export.apreensaopdf.include_header" value='<%= (perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_IMTT))?"false":"true" %>' />
					<display:setProperty name="export.amount" value="page" />
					<display:setProperty name="export.apreensaopdf.filename" value="<%=LoteApreensaoExport.getFilename()%>" />
				<%} }%>
							
				<display:column style="text-align: center" title="" sortable="false">
					<%if(perfil != null && perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
						<span class="plainlink" onclick="ConservatoriaPopup('<%=((VoPedidosRegisto)pageContext.getAttribute("row")).getNumPedido()%>','<%=((VoPedidosRegisto)pageContext.getAttribute("row")).getCodConservatoria()%>', event);" 
												onkeypress="ConservatoriaPopup('<%=((VoPedidosRegisto)pageContext.getAttribute("row")).getNumPedido()%>','<%=((VoPedidosRegisto)pageContext.getAttribute("row")).getCodConservatoria()%>', event);" title="Informação adicional sobre o pedido"><img src="../includes/images/interrogacao.gif" alt="Informação adicional sobre o pedido" /></span>
					<%} %>
				</display:column>
				<display:column style="text-align: right" property="link" title="Nº Pedido" sortable="true" sortName="link" comparator="novabase.itij.autoonline.displaytag.LinkComparator"/>
  				<display:column style="text-align: center" property="dataPedido" title="Data Pedido" sortable="true" sortName="dataPedido"  decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
  				<display:column style="text-align: center" property="dataPagamento" title="Data Pagamento" sortable="true" sortName="dataPagamento"  decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
  				<display:column style="text-align: right" property="estado" title="Estado" sortable="true" sortName="estado" decorator="novabase.itij.autoonline.displaytag.EstadoPedidoColumnDecorator"/>
  				<display:column style="text-align: center" property="matricula" title="Matrícula" sortable="true" sortName="matricula"/>
  				<display:column style="text-align: right" property="numApresentacao" title="Nº Apresentação" sortable="true" sortName="numApresentacao" decorator="novabase.itij.autoonline.displaytag.NullStringColumnDecorator"/>
  				<%if(pesquisa.getTipo().equals(Constants.TIPO_TODOS) || !pesquisa.getNumPedido().equals("")){ %>
  					<display:column style="text-align: right" property="tipoPedido" title="Tipo Pedido" sortable="true" sortName="tipoPedido" decorator="novabase.itij.autoonline.displaytag.TipoPedidoColumnDecorator"/>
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
<script type="text/javascript"><!--//--><![CDATA[//><!--
	pesquisaDisableEstados();
//--><!]]></script>
<%@include file='footer.jsp'%>