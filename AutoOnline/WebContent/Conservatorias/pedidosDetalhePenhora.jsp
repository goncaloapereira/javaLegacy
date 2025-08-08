<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.data.*"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>

<%
	String timestamp = (String) request.getAttribute("requestTimestamp");
	//System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));

	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedidoDetalhe");
		
	// irá servir para Requerente, Sujeito Activo e Sujeito Passivo
	VoIntervenientes interveniente = null;
	
	VoEmissaoFactura factura = (VoEmissaoFactura) session.getAttribute("factura");
	
	String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
	String relatorio =(session.getAttribute("relatorio")==null)?"":(String)session.getAttribute("relatorio");
		
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController?action=alteradetalhe" method="post" name="init">
<div class="corpo">
	<div class="middle_2col">
		<input type="hidden" value="<%= timestamp %>" name="requestTimestamp" id="requestTimestamp" />
		<input type="hidden" value="1" name="formtype" />
		<input type="hidden" value="<%=pedido.getNumPedido() %>" name="numPedido" id="numPedido" />
		<input type="hidden" value="<%=pedido.getTipoPedido() %>" name="tipoPedido" id="tipoPedido" />
		<input type="hidden" value="<%=pedido.getTipoPedidoApr() %>" name="tipoPedidoApr" id="tipoPedidoApr" />
		<input type="hidden" value="<%=pedido.getEstado() %>" name="oldEstadoPedido" id="oldEstadoPedido" />
		<input type="hidden" value="" name="tipoPedidoActo2Apr" id="tipoPedidoActo2Apr" />
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			voltar para: 
			<% if (relatorio.equals("S")){ %>
				<a href="ConservatoriasController?action=backrelatorio&requestTimestamp=<%= timestamp %>">Conservatórias</a> &raquo; detalhe do pedido <%=pedido.getNumPedido() %>
			<% }else{ %>
				<a href="ConservatoriasController?action=backpedidosconsulta&requestTimestamp=<%= timestamp %>">Conservatórias</a> &raquo; detalhe do pedido <%=pedido.getNumPedido() %>
			<% } %>			
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Pedido de Penhora <%=pedido.getNumPedido()%></h1>
		<p>&nbsp;</p>
		
		<%if(perfil.equals(Constants.PERFIL_ADMIN)){ %>
			<div class="corpo_coluna">
				<label for="n_apresentacao">Nº Apresentação</label><br/>
				<input onkeypress="return ValidateInput('integer',init,'n_apresentacao','Nº Apresentação',0,5,0,true,event);" id="n_apresentacao" name="n_apresentacao" type="text" value="<%=Apr.nullToEmpty(pedido.getNumApresentacao()) %>" maxlength="5" />
			</div>			
			<div class="corpo_coluna">
		        <label for="n_conta">Nº Conta</label><br/>
		        <input onkeypress="return ValidateInput('integer',init,'n_conta','Nº Conta',0,5,0,true,event);" id="n_conta" name="n_conta" type="text" value="<%=Apr.nullToEmpty(pedido.getNumConta()) %>" maxlength="5" />
			</div>
			<div class="corpo_coluna">
		       	<label for="data_apresentacao">Data de Apresentação</label><br/>
		       	<input id="data_apresentacao" name="data_apresentacao" type="text" value="<%=Apr.nullToEmptyDatetime(pedido.getDataApresentacao()) %>" />
				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_apresentacao'),event);" />
			    <div class="exemplo">DD-MM-AAAA</div>
			</div>	
			
			<div class="corpo_coluna">
		   	 	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&requestTimestamp=<%= timestamp %>" target="_blank">visualizar comprovativo </a>
               	<br/><br/>
		   	   	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&carta=P&requestTimestamp=<%= timestamp %>" target="_blank">visualizar carta </a>
			</div>		
		<%} else { %>
			<div class="corpo_coluna">
	            Nº Apresentação<br/>
	            <span class="label"><%=Apr.value(pedido.getNumApresentacao()) %></span>
			</div>
			<div class="corpo_coluna">
             	Nº Conta<br/>
	        	<span class="label"><%=Apr.value(pedido.getNumConta()) %></span>
			</div>
			<div class="corpo_coluna">
	            Data de Apresentação<br/>
	            <span class="label"><%=Apr.datetime(pedido.getDataApresentacao()) %></span>
			</div>
			
			<%if(pedido.getEstado().equals(Constants.APRESENTADO)){ %>
				<div class="corpo_coluna">
			   	 	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&requestTimestamp=<%= timestamp %>" target="_blank">visualizar comprovativo </a>
	               	<br/><br/>
			   	   	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&carta=P&requestTimestamp=<%= timestamp %>" target="_blank">visualizar carta </a>
				</div>
			<%} else { %>
				<div class="corpo_coluna">		   	 	
	               	<br/>
			   	   	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&requestTimestamp=<%= timestamp %>" target="_blank">visualizar comprovativo </a>
			   	</div>
			<%} %>
		<%} %>			
		<br class="break" /><br/>
		
		<%if(pedido.getEstado().equals(Constants.APRESENTADO) || (perfil.equals(Constants.PERFIL_ADMIN) && (pedido.getEstado().equals(Constants.PAGO) || pedido.getEstado().equals(Constants.RECUSADO) || pedido.getEstado().equals(Constants.CONCLUIDO)))){ %>
			<div class="corpo_coluna">
				<label for="estadoPedido">Estado do Pedido<span class="obrigatorio">*</span></label><br/>
				<select name="estadoPedido" id="estadoPedido">
			   		<%if(perfil.equals(Constants.PERFIL_ADMIN)){ %>
			   			<option value="2">Pago</option>
			   		<%} %>
			   		<option <%if(pedido.getEstado().equals(Constants.APRESENTADO)){%>selected<%}%> value="9">Apresentado</option>
		   		    <option <%if(pedido.getEstado().equals(Constants.CONCLUIDO)){%>selected<%}%> value="4">Concluído</option>
		   		    <option <%if(pedido.getEstado().equals(Constants.RECUSADO)){%>selected<%}%> value="3">Recusado</option>
			   	</select>
			</div>
			<br class="break"/><br/>
			<div class="corpo_coluna">
				<label for="observacoes">Motivo</label><br/>
				<textarea onblur="stripHTML(this)" id="observacoes" name="observacoes" rows="10" cols="70" ><%=Apr.nullToEmpty(pedido.getComentarios()) %></textarea>
			</div>
			<br class="break" /><br/>
		<%} else { %>
			<div class="corpo_coluna">
	             Estado do Pedido<br/>
	             <span class="label"><%=pedido.getEstadoApr() %></span>
			</div>
			<br class="break" /><br/>
			<div class="corpo_coluna">
	            <label for="observacoes">Motivo</label><br/>
	            <textarea id="observacoes" name="observacoes" rows="10" cols="70" readonly="readonly" ><%=Apr.value(pedido.getComentarios()) %></textarea>
	        </div>
		<%} %>   
		<br class="break" /><br/>
		<div class="break"></div>
		
		<%@include file="../jspf/veiculoDetail.jspf"%>
		
        <div class="break"></div>
        <h2>Penhora </h2>
		<div class="corpo_coluna">
             Montante
             <br/>
             <span class="label"><%=Utils.formatMoneyValues(pedido.getMontantePenhora())%></span>
		</div>
		<div class="corpo_coluna">
             Nº Processo
             <br/>
             <span class="label"><%=Apr.value(pedido.getNProcesso())%></span>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
			Descrição do Tribunal
			<br/>
			<span class="label"><%=Apr.value(pedido.getDescritivoTribunal())%></span>
		</div>
		<br class="break" /><br/>
		<div class="break"></div>
		
		<h2>Dados de Pagamento </h2>
		<div class="corpo_coluna">
             Emolumento
             <br/>
             <span class="label"><%=Utils.formatMoneyValues(pedido.getValor())%> &euro;</span>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
             Redução Online
             <br/>
             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorReducao())%> &euro;</span>
		</div>
		<div class="corpo_coluna">
             Imposto do selo
             <br/>
             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorImpostoSelo())%> &euro;</span>
		</div>
		<div class="corpo_coluna">
             Custo Total
             <br/>
             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorTotal())%> &euro;</span>
		</div>
		<div class="corpo_coluna">
	    	Valor Pago
	        <br/>
	        <span class="label"><%=Utils.formatMoneyValues(pedido.getValorTotal())%> &euro;</span>
		</div>
		<br class="break" /><br/>
		<div class="break"></div>

		<h2>Requerente </h2>
<%
     	// Requerente
		interveniente = (VoIntervenientes) session.getAttribute("requerente");
%>
        <%@include file="../jspf/intervenienteDetail.jspf"%>		
		
		<div class="break"></div>
		<h2>Factura</h2>
        <div class="corpo_coluna">
			Nome
			<br/>
			<span class="label"><%=Apr.value(factura.getNome()) %></span>
		</div>
		<br class="break"/>
		<br/> 
		<div class="corpo_coluna">
			NIF
			<br/>
			<span class="label"><%=Apr.value(factura.getNif()) %></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
			Morada
		  	<br/>
		  	<span class="label"><%=Apr.value(factura.getMorada()) %></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
			C&oacute;digo Postal
			<br/>
		  	<span class="label"><%=Apr.value(factura.getCodPostal4()) %>-<%=Apr.value(factura.getCodPostal3()) %></span>
		</div>
		<div class="corpo_coluna">
			Localidade
			<br/>
			<span class="label"><%=Apr.value(factura.getLocalidadePostal()) %></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="break"></div>
		
		<h2>Sujeito Activo</h2>
<%
     	// Sujeito Activo
     	// Fase IV
		interveniente = (VoIntervenientes) session.getAttribute("intervSujA");
%>
        <%@include file="../jspf/intervenienteDetail.jspf"%>		
		
		<div class="break"></div>
		<h2>Sujeito Passivo</h2>

<%
     	// Sujeito Passivo
     	// Fase IV
		interveniente = (VoIntervenientes) session.getAttribute("intervSujP");
%>
        <%@include file="../jspf/intervenienteDetail.jspf"%>		

		
		<div class="text_right">
			<span class="go">
				<% if (relatorio.equals("S")){ %>
					<a href="ConservatoriasController?action=backrelatorio" title="sair"><img src="../includes/images/go_back.gif" alt="sair" /> Sair </a>
				<% }else{ %>
					<a href="ConservatoriasController?action=backpedidosconsulta" title="sair"><img src="../includes/images/go_back.gif" alt="sair" /> Sair </a>
				<% } %>
			</span>
			<%if(pedido.getEstado().equals(Constants.APRESENTADO) && !perfil.equals(Constants.PERFIL_ADMIN)){ %>
				<span class="go">
					<span id="gravar" onclick="javascript:alteraEstadoPenhora(document.forms.init,'<%=pedido.getNumPedido() %>');" onkeypress="javascript:alteraEstadoPenhora(document.forms.init,'<%=pedido.getNumPedido() %>');" title="gravar">Gravar <img src="../includes/images/go.gif" alt="gravar" /></span>
				</span>
			<%}else if(perfil.equals(Constants.PERFIL_ADMIN) && (pedido.getEstado().equals(Constants.PAGO) || pedido.getEstado().equals(Constants.APRESENTADO) || pedido.getEstado().equals(Constants.RECUSADO) || pedido.getEstado().equals(Constants.CONCLUIDO))){%>
				<span class="go">
					<span id="gravar" onclick="javascript:alteraEstadoAdmin(document.forms.init);" onkeypress="javascript:alteraEstadoAdmin(document.forms.init);" title="gravar">Gravar <img src="../includes/images/go.gif" alt="gravar" /></span>
				</span>
			<%} %>
		</div>
	</div> 
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>