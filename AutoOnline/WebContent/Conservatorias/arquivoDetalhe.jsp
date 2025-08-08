<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.Apr"%>

<%
	String timestamp = (String) request.getAttribute("requestTimestamp");
	//System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));

	if(session.getAttribute("entidade")==null){
		response.sendRedirect("login.jsp");
	}else{
		Operacoes op = new Operacoes();
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)? new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		String tipoPedido = (request.getParameter("tipoPedido")==null)?"":(String)request.getParameter("tipoPedido");
		if(!pedido.getTipoPedido().equals(tipoPedido))
			pedido = (session.getAttribute("pedido2")==null)? new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido2");
		//String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		String conservatoriaUtilizador = (session.getAttribute("entidade")==null)?"":(String)session.getAttribute("entidade");
		String nomeConservatoriaArquivo = (session.getAttribute("nomeConservatoriaArquivo")==null)?"":(String)session.getAttribute("nomeConservatoriaArquivo");
		String codConservatoriaArquivo = (session.getAttribute("codConservatoriaArquivo")==null)?"":(String)session.getAttribute("codConservatoriaArquivo");		
		String aux="";
		
%>
<%@include file="header.jsp"%>
<%@page import="application.properties.Constants"%>
<%@page import="autoonline.pedido.Operacoes"%>
<form action="ConservatoriasController?action=arquivoalteradetalhe&requestTimestamp=<%= timestamp %>" method="post" name="init">
<div class="corpo">
	<div class="middle_2col">
		<input type="hidden" value="1" name="formtype" />
		<input type="hidden" value="<%=pedido.getNumPedido() %>" name="numPedido" id="numPedido" />
		<input type="hidden" value="<%=tipoPedido %>" name="tipoPedido" id="tipoPedido" />
		<input type="hidden" value="<%=Apr.date(pedido.getDataApresentacao()) %>" name="data_apresentacao" id="data_apresentacao" />
		<input type="hidden" value="<%=codConservatoriaArquivo %>" name="conservatoria_arquivo" id="conservatoria_arquivo" />
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			voltar para: <a href="ConservatoriasController?action=backgestaoarquivo">Conservatórias</a> &raquo; detalhe do arquivo do pedido <%=pedido.getNumPedido() %>
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Pedido <%=pedido.getNumPedido()%></h1>
		<p><span class="obrigatorio">*</span> campos de preenchimento obrigat&oacute;rio</p>
		<p>&nbsp;</p>
		<h2>Dados do Pedido</h2>
		<div class="corpo_coluna">
        	<p>N&ordm; Pedido</p>
        	<span class="label"><%=pedido.getNumPedido() %></span>
        </div>
        <div class="corpo_coluna">
			<br/>
			<% if(Constants.TIPO_APREENSAO.equals(pedido.getTipoPedido()) || Constants.TIPO_PENHORA.equals(pedido.getTipoPedido()) || Constants.TIPO_TRANSITORIO.equals(pedido.getTipoPedido())){ %>
				<a href="ConservatoriasController?action=pedidoprint&requestTimestamp=<%= timestamp %>&numPedido=<%=pedido.getNumPedido() %>" target="_blank">visualizar comprovativo </a>
			<%} else {%>
				<a href="ConservatoriasController?action=verregistocomprovativo&requestTimestamp=<%= timestamp %>&numPedido=<%=pedido.getNumPedido() %>" target="_blank">visualizar comprovativo </a>
			<%}%>
		</div>
        <br class="break"/><br/>
        <div class="corpo_coluna">
        	<p>Tipo de Pedido</p>
             <span class="label"><%= pedido.getTipoPedidoApr() %></span>
        </div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
             <p>Data de Pedido</p>
             <span class="label"><%=Apr.date(pedido.getDataPedido()) %></span>
		</div>
		<div class="corpo_coluna">
             <p>Data de Apresentação</p>
             <span class="label"><%=Apr.date(pedido.getDataApresentacao()) %></span>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
             <p>Matrícula</p>
             <span class="label"><%=pedido.getMatricula() %></span>
		</div>
		<br class="break"/><br/>
		<h2>Dados do Arquivo</h2>
		<% if((pedido.getDocumentoArquivado() == 1) && !pedido.getConservatoriaArquivo().equals(conservatoriaUtilizador)){
			aux= " disabled=\"disabled\" "; 	
		}%>
		<div class="corpo_coluna">
			<label for="arquivado">Documentos arquivados<span class="obrigatorio">*</span></label>
			<br/>
			<select <%=aux%> name="arquivado" id="arquivado">
			   	<option <%if(pedido.getDocumentoArquivado() == 1){%>selected="selected"<%}%> value="1">Sim</option>
			   	<option <%if(pedido.getDocumentoArquivado() == 0){%>selected="selected"<%}%> value="0">Não</option>
			</select>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
			<label for="data_arquivo">Data de Arquivo<span class="obrigatorio">*</span></label>
			<br/>
			<input <%=aux%> name="data_arquivo" id="data_arquivo" type="text" value="<%= Apr.date(pedido.getDataArquivo()) %>" maxlength="10" onclick="scwShow(this,event);" onFocus="scwShow(this,event);" />
			<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_arquivo'),event);" />
			<div class="exemplo">DD-MM-AAAA</div>
		</div>
		<br class="break"/><br/>
		<%if(pedido.getDocumentoArquivado() == 1){%>
			<div class="corpo_coluna">
				<label for="conservatoria_arquivo">Conservatória<span class="obrigatorio">*</span></label>
				<br/>
				<select <%=aux%> name="conservatoria" id="conservatoria">
		   			<option value="<%= pedido.getConservatoriaArquivo() %>"><%= op.getNomeConservatoria(pedido.getConservatoriaArquivo()) %></option>
		   		</select>
			</div>
     		<br class="break"/><br/>
     	<%}%>
        <div class="break"></div>
		<div class="text_right">
			<span class="go"><a href="ConservatoriasController?action=backgestaoarquivo" title="sair"><img src="../includes/images/go_back.gif" alt="sair"  /> Sair </a></span>
			<% if((pedido.getDocumentoArquivado() == 0) || ((pedido.getDocumentoArquivado() == 1) && pedido.getConservatoriaArquivo().equals(conservatoriaUtilizador))){ %>
				<span class="go">
					<span onclick="javascript:alteraArquivo(document.forms.init);" onkeypress="javascript:alteraArquivo(document.forms.init);" title="gravar">Gravar <img src="../includes/images/go.gif" alt="gravar" /></span>
				</span>
			<% } %>
		</div>
	</div> 
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
</form>
<%@include file="footer.jsp"%>
<%
	}
%>