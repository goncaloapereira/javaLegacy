<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@page import="application.properties.Constants"%>

<%
	if(session.getAttribute("perfil")==null || !(((String)session.getAttribute("perfil")).equals("SA") || ((String)session.getAttribute("perfil")).equals("A"))){
		response.sendRedirect("pedidosConsultaCompraVenda.jsp");
	}else{
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		String listaConservatorias = (session.getAttribute("listaConservatorias")==null)?"":(String)session.getAttribute("listaConservatorias");
		
		String conserv = (request.getParameter("conservatoria")==null)?"":(String)request.getParameter("conservatoria");
		String tipoPedido = (request.getParameter("tipoPedido")==null)?"":(String)request.getParameter("tipoPedido");
		String data_inicio = (request.getParameter("data_inicio")==null)?"":(String)request.getParameter("data_inicio");
		String data_fim = (request.getParameter("data_fim")==null)?"":(String)request.getParameter("data_fim");	
		String acedeArquivo = (String)session.getAttribute("acedearquivo");
		
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController" method="post" name="init">
<input type="hidden" name="action" id="action" value="stats" />
<input type="hidden" name="tipo" id="tipo" value="E" />
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">voltar para: Conservatórias</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Conservatórias</h1>
		<div class="corpo_coluna">
			<label for="conservatoria">Conservatória<span class="obrigatorio">*</span></label>
			<br/>
			<select name="conservatoria" id="conservatoria" <%if(perfil.equals("A")){ %>disabled="disabled"<%} %>>
				<option value="">--escolha--</option>
				<%=listaConservatorias%>
				<option <%if(conserv.equals("Todas")){%>selected<%}%> value="Todas">Todas</option>
		   	</select>	
		</div>
		<br/>
		<br class="break"/><br/>
		<div class="corpo_coluna">
			<label for="data_inicio">Data do Pedido: <span class="obrigatorio">*</span></label>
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
			<label for="tipoPedido">Tipo do Pedido<span class="obrigatorio">*</span></label>
			<br/>
			<select name="tipoPedido" id="tipoPedido">
				<option <%if(tipoPedido.equals(Constants.TIPO_SEGUNDAVIAMATRICULA)){%>selected<%}%> value="<%=Constants.TIPO_SEGUNDAVIAMATRICULA%>"><%=Constants.TIPO_SEGUNDAVIAMATRICULA_DESC%></option>
				<option <%if(tipoPedido.equals(Constants.TIPO_ALTERACAONOME_MORADA)){%>selected<%}%> value="<%=Constants.TIPO_ALTERACAONOME_MORADA%>"><%=Constants.TIPO_ALTERACAONOME_MORADA_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_ALTERACAOLOCACAO)){%>selected<%}%> value="<%=Constants.TIPO_ALTERACAOLOCACAO%>"><%=Constants.TIPO_ALTERACAOLOCACAO_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_APREENSAO)){%>selected<%}%> value="<%=Constants.TIPO_APREENSAO%>"><%=Constants.TIPO_APREENSAO_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_CANCELAMENTOHIPOTECA)){%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOHIPOTECA%>"><%=Constants.TIPO_CANCELAMENTOHIPOTECA_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_CANCELAMENTOPENHORA)){%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOPENHORA%>"><%=Constants.TIPO_CANCELAMENTOPENHORA_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_CANCELAMENTOMATRICULA)){%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOMATRICULA%>"><%=Constants.TIPO_CANCELAMENTOMATRICULA_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO)){%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOREGISTOACCAO%>"><%=Constants.TIPO_CANCELAMENTOREGISTOACCAO_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_COMPRAVENDA)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA%>"><%=Constants.TIPO_COMPRAVENDA_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_TRANSITORIO)){%>selected<%}%> value="<%=Constants.TIPO_TRANSITORIO%>"><%=Constants.TIPO_TRANSITORIO_DESC%></option>
	   	   		<option <%if(tipoPedido.equals(Constants.TIPO_HIPOTECAJUDICIAL)){%>selected<%}%> value="<%=Constants.TIPO_HIPOTECAJUDICIAL%>"><%=Constants.TIPO_HIPOTECAJUDICIAL_DESC%></option>
	   	   		<option <%if(tipoPedido.equals(Constants.TIPO_HIPOTECALEGAL)){%>selected<%}%> value="<%=Constants.TIPO_HIPOTECALEGAL%>"><%=Constants.TIPO_HIPOTECALEGAL_DESC%></option>
	   	   		<option <%if(tipoPedido.equals(Constants.TIPO_HIPOTECAVOLUNTARIA)){%>selected<%}%> value="<%=Constants.TIPO_HIPOTECAVOLUNTARIA%>"><%=Constants.TIPO_HIPOTECAVOLUNTARIA_DESC%></option>  		    
                                <option <%if(tipoPedido.equals(Constants.TIPO_EXTINCAOLOCACAO)){%>selected<%}%> value="<%=Constants.TIPO_EXTINCAOLOCACAO%>"><%=Constants.TIPO_EXTINCAOLOCACAO_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_EXTINCAORESERVA)){%>selected<%}%> value="<%=Constants.TIPO_EXTINCAORESERVA%>"><%=Constants.TIPO_EXTINCAORESERVA_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_LOCACAO)){%>selected<%}%> value="<%=Constants.TIPO_LOCACAO%>"><%=Constants.TIPO_LOCACAO_DESC%></option>
				<option <%if(tipoPedido.equals(Constants.TIPO_PENHORA)){%>selected<%}%> value="<%=Constants.TIPO_PENHORA%>"><%=Constants.TIPO_PENHORA_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL)){%>selected<%}%> value="<%=Constants.TIPO_CERTIFICADOMATRICULAESPECIAL%>">Procedimento Especial - Certificado de Matrícula</option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL%>">Procedimento Especial - Registo de Transferência de Propriedade</option>                       
        			<option <%if(tipoPedido.equals(Constants.TIPO_COMPRAVENDA_ALDESPECIAL)){%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_ALDESPECIAL%>">Registo de Transferência de Propriedade no Fim de Locação Financeira ou ALD, requerido pelo vendedor</option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_REGISTOACCAO)){%>selected<%}%> value="<%=Constants.TIPO_REGISTOACCAO%>"><%=Constants.TIPO_REGISTOACCAO_DESC%></option>
				<option <%if(tipoPedido.equals(Constants.TIPO_DECISAOJUDICIAL)){%>selected<%}%> value="<%=Constants.TIPO_DECISAOJUDICIAL%>"><%=Constants.TIPO_DECISAOJUDICIAL_DESC%></option>
				<option <%if(tipoPedido.equals(Constants.TIPO_REGISTOINICIAL)){%>selected<%}%> value="<%=Constants.TIPO_REGISTOINICIAL%>"><%=Constants.TIPO_REGISTOINICIAL_DESC%></option>
				<option <%if(tipoPedido.equals(Constants.TIPO_RESERVA)){%>selected<%}%> value="<%=Constants.TIPO_RESERVA%>"><%=Constants.TIPO_RESERVA_DESC%></option>
				<option <%if(tipoPedido.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR%>"><%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO%>"><%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_TRANSMISSAODOACAO)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAODOACAO%>"><%=Constants.TIPO_TRANSMISSAODOACAO_DESC%></option>	
	   	   		<option <%if(tipoPedido.equals(Constants.TIPO_TRANSMISSAOFUSAO)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOFUSAO%>"><%=Constants.TIPO_TRANSMISSAOFUSAO_DESC%></option>
	   	   		<option <%if(tipoPedido.equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO%>"><%=Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA)){%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOPARTILHAHERANCA%>"><%=Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC%></option>
                                <option <%if(tipoPedido.equals(Constants.TIPO_TODOS)){%>selected<%}%> value="<%=Constants.TIPO_TODOS%>"><%=Constants.TIPO_TODOS%></option>
		   	</select>	
		</div>
		
		<div class="corpo_coluna">
			<br/>
			<span class="plainlink2" onclick="javascript:formEstatistica();" onkeypress="javascript:formEstatistica();" title="Pesquisar">Pesquisar</span>
			<%if(session.getAttribute("tabelaEstatistica")!=null && !((String)session.getAttribute("tabelaEstatistica")).equals("")){ %>
				<a href="ConservatoriasController?action=download&tipo=estatistica" title="Relatório">Relatório</a>
			<%}%>
		</div>
		<br class="break"/><br/>		
		
		<ul class="menutab">
			<!-- juntar os grupos li de forma a não apresentar espaços nas tabs -->
			<li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a>
			</li><li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a>
			</li><li class="selected">Estatística
			</li><li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a>
			<%if(acedeArquivo.equals("1")){ %>
				</li><li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a>
			<% }%>
			<%if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				</li><li><a href="ConservatoriasController?action=administracao">Administração</a>
			<%} %>
			</li><li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a>
			</li><li><a href="ConservatoriasController?action=consultaIMS">Consultas</a>
			</li>
		</ul>
		
		<div class="corpo_coluna">
			<div class="caixa">
				<table width="100%" border="0" cellspacing="0" cellpadding="0" class="dados">
					<tr>
						<th>Totais</th>
						<th>Pedidos</th>
						<th>Apresentações</th>
						<th>Apresentações Pendentes</th>
						<th>Recusas</th>
						<th>Rejeições</th>
						<th>Cancelados</th>
						<th>Registos Concluidos</th>
						<th>Tempo médio registo</th>
						<th>Qualidade requerente</th>
					</tr>
					<%=(session.getAttribute("tabelaEstatistica") == null)?"":(String)session.getAttribute("tabelaEstatistica") %>
				</table>
				<% if (session.getAttribute("tabelaEstatistica") == null){ %> Não foram encontrados registos. <%} %>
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
<%
	}
%>