<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%> 
<%@page import="novabase.itij.autoonline.data.VoRefMbPedido"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%@page import="novabase.itij.autoonline.web.cmd.PedidoDetalheCommand"%>
<%@page import="org.apache.log4j.Logger"%>
<%
	String timestamp = (String) request.getAttribute("requestTimestamp");
	
	Logger logger = Logger.getLogger(PedidoDetalheCommand.class);
	
	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedidoDetalhe");
	VoRefMbPedido refMb =  (VoRefMbPedido) session.getAttribute("refMb");
	VoIntervenientes interveniente = new VoIntervenientes(); 
	VoIntervenientes representante = new VoIntervenientes(); 
		
	String listaDocumentos = (String) session.getAttribute("listaDocumentos");
	String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
	String dataActual=(request.getAttribute("dataActual")==null)?"":(String)request.getAttribute("dataActual");
	String relatorio =(session.getAttribute("relatorio")==null)?"":(String)session.getAttribute("relatorio");
	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController?action=alteradetalhe" method="post" name="init">
<div class="corpo">
	<div class="middle_2col">
		<input type="hidden" value="<%= timestamp %>" name="requestTimestamp" id="requestTimestamp" />
		<input type="hidden" value="1" name="formtype" />
		<input type="hidden" value="<%=pedido.getTipoPedido() %>" name="tipoPedido" id="tipoPedido" />
		<input type="hidden" value="<%=pedido.getNumPedido() %>" name="numPedido" id="numPedido" />
		<input type="hidden" value="<%=pedido.getEstado() %>" name="hiddenEstado" id="hiddenEstado" />
		<input type="hidden" value="<%=Apr.date(pedido.getDataPublicacao()) %>" name="data_publicacao" id="data_publicacao" />
		<input type="hidden" value="<%=dataActual %>" name="data_actual" id="data_actual" />
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			voltar para: 
			<% if (relatorio.equals("S")){ %>
				<a href="ConservatoriasController?action=backrelatorio">Conservatórias</a> &raquo; detalhe do pedido <%=pedido.getNumPedido() %>
			<% }else{ %>
				<a href="ConservatoriasController?action=backpedidosconsulta">Conservatórias</a> &raquo; detalhe do pedido <%=pedido.getNumPedido() %>
			<% } %>			
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Pedido <%=pedido.getNumPedido()%></h1>
		<p>&nbsp;</p>
		<% if(!mensagemErro.equals("")){ %>
			<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
			<div class="mensagem_aviso">
				<span class="obrigatorio">
					Atenção, este pedido apresenta dados inconsistentes:<br /><br />
					<%=mensagemErro %>
				</span>
			</div>
			<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br />
		<%} %>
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
  				<div class="exemplo">DD-MM-AAAA HH:MI:SS</div>
			</div>	
			<br class="break"/><br/>
			<div class="corpo_coluna">
  				<label for="data_notificacao">Data de Notificação</label><br/>
  				<input id="data_notificacao" name="data_notificacao" type="text" value="<%=Apr.nullToEmptyDate(pedido.getDataNotificacao()) %>" />
  				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_notificacao'),event);" />
  				<div class="exemplo">DD-MM-AAAA</div>
			</div>
			<div class="corpo_coluna">
		   	 	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&requestTimestamp=<%= timestamp %>" target="_blank">visualizar comprovativo </a>
	              	<br/><br/>
		   	   	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&carta=N&requestTimestamp=<%= timestamp %>" target="_blank">visualizar carta </a>
		   	</div>
			
			<br class="break"/><br/>
			
			<div class="corpo_coluna">
				<label for="estadoPedido">Estado do Pedido<span class="obrigatorio">*</span></label><br/>
				<select name="estadoPedido" id="estadoPedido">
			   		<option value="2">Pago</option>
			   		<option <%if(pedido.getEstado() == Constants.APRESENTADO){%>selected<%}%> value="9">Apresentado</option>
			   		<option <%if(pedido.getEstado() == Constants.CORRECTIVO){%>selected<%}%> value="7">Correctivo</option>
			   		<option <%if(pedido.getEstado() == Constants.NOTIFICADO){%>selected<%}%> value="8">Notificado</option>
		   		    <option <%if(pedido.getEstado() == Constants.CONCLUIDO){%>selected<%}%> value="4">Concluído</option>
		   		    <option <%if(pedido.getEstado() == Constants.RECUSADO){%>selected<%}%> value="3">Recusado</option>			   		    	   		    
			   	</select>
			</div>
			
			<br class="break"/><br/>
			
			<div class="corpo_coluna">
				<label for="observacoes">Motivo</label>
				<br/>
				<textarea onblur="stripHTML(this)" id="observacoes" name="observacoes" rows="10" cols="70" ><%=Apr.nullToEmpty(pedido.getComentarios()) %></textarea>
			</div>
			
			<br class="break" /><br/>
		
		<%} else { %>
		
			<div class="corpo_coluna" >
               Nº Apresentação<br/>
               <span class="label"><%=Apr.value(pedido.getNumApresentacao()) %></span>
               <input type="hidden" value="<%=(pedido.getNumApresentacao()==null)?"":pedido.getNumApresentacao() %>" name="n_apresentacao" id="n_apresentacao" />
		     </div>
			<div class="corpo_coluna">
				Nº Conta<br/>
			    <span class="label"><%=Apr.value(pedido.getNumConta()) %></span>
			    <input type="hidden" value="<%=(pedido.getNumConta()==null)?"":pedido.getNumConta() %>" name="n_conta" id="n_conta" />
			</div>
			<div class="corpo_coluna">
			    Data de Apresentação<br/>
			    <span class="label"><%=Apr.date(pedido.getDataApresentacao()) %></span>
			    <input type="hidden" value="<%=(pedido.getDataApresentacao()==null)?"":Apr.datetime(pedido.getDataApresentacao()) %>" name="data_apresentacao" id="data_apresentacao" />
			</div>
			<%if(pedido.getEstado().equals(Constants.APRESENTADO)){ %>
				<div class="corpo_coluna">
           			<label for="data_notificacao">Data Envio de Notificação</label><br/>
           			<input id="data_notificacao" name="data_notificacao" type="text" value="<%=Apr.nullToEmptyDate(pedido.getDataNotificacao()) %>" />
  					<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_notificacao'),event);" />
  					<div class="exemplo">DD-MM-AAAA</div>
				</div>	
				<div class="corpo_coluna">
			   	 	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&requestTimestamp=<%= timestamp %>" target="_blank">visualizar comprovativo </a>
		              	<br/><br/>
			   	   	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&carta=N&requestTimestamp=<%= timestamp %>" target="_blank">visualizar carta </a>
			   	</div>
			   	
				<br class="break"/><br/>
				
				<div class="corpo_coluna">
					<label for="estadoPedido">Estado do Pedido<span class="obrigatorio">*</span></label><br/>
					<select name="estadoPedido" id="estadoPedido">
				   		<option value="9">Apresentado</option>
				   		<option <%if(pedido.getEstado() == Constants.CORRECTIVO){%>selected<%}%> value="7">Correctivo</option>
				   		<option <%if(pedido.getEstado() == Constants.NOTIFICADO){%>selected<%}%> value="8">Notificado</option>
			   		    <option <%if(pedido.getEstado() == Constants.CONCLUIDO){%>selected<%}%> value="4">Concluído</option>
			   		    <option <%if(pedido.getEstado() == Constants.RECUSADO){%>selected<%}%> value="3">Recusado</option>		   		    
				   	</select>
				</div>
				
				<br class="break"/><br/>
				
				<div class="corpo_coluna">
					<label for="observacoes">Motivo</label>
					<br/>
					<textarea onblur="stripHTML(this)" id="observacoes" name="observacoes" rows="10" cols="70" ><%=Apr.nullToEmpty(pedido.getComentarios()) %></textarea>
				</div>
				
				<br class="break" /><br/>
			<%} else { %>
				<div class="corpo_coluna">
		        	Data de Notificação<br/> 
		        	<span class="label"><%=Apr.datetime(pedido.getDataNotificacao()) %></span>
		        	<input type="hidden" value="<%=Apr.nullToEmptyDate(pedido.getDataNotificacao()) %>" name="data_notificacao" id="data_notificacao" />
				</div>
				<div class="corpo_coluna">
			   	 	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&requestTimestamp=<%= timestamp %>" target="_blank">visualizar comprovativo </a>
		              	<br/><br/>
			   	   	<a href="ConservatoriasController?action=pedidoprint&numPedido=<%=pedido.getNumPedido() %>&carta=N&requestTimestamp=<%= timestamp %>" target="_blank">visualizar carta </a>
			   	</div>
				
				<br class="break"/><br/>
				
				<%if(pedido.getEstado().equals(Constants.NOTIFICADO)){ %>
					<div class="corpo_coluna">
						<label for="estadoPedido">Estado do Pedido<span class="obrigatorio">*</span></label><br/>
						<select name="estadoPedido" id="estadoPedido">
					   		<option value="8">Notificado</option>
				   		    <option <%if(pedido.getEstado() == Constants.CONCLUIDO){%>selected<%}%> value="4">Concluído</option>
				   		    <option <%if(pedido.getEstado() == Constants.RECUSADO){%>selected<%}%> value="3">Recusado</option>		   		    
					   	</select>
					</div>
					
					<br class="break"/><br/>
					
					<div class="corpo_coluna">
						<label for="observacoes">Motivo</label>
						<br/>
						<textarea onblur="stripHTML(this)" id="observacoes" name="observacoes" rows="10" cols="70" ><%=Apr.nullToEmpty(pedido.getComentarios()) %></textarea>
					</div>
					
					<br class="break" /><br/>
				<%} else { %>
					<div class="corpo_coluna">
						<label for="estadoPedido">Estado do Pedido</label><br/>
						<span class="label"><%=pedido.getEstadoApr() %></span>
					</div>
					
					<br class="break" /><br/>
					
					<div class="corpo_coluna">
			            <label for="observacoes">Motivo</label><br/>
			            <textarea id="observacoes" name="observacoes" rows="10" cols="70" readonly="readonly" ><%=Apr.value(pedido.getComentarios()) %></textarea>
					</div>
			        
			        <br class="break" /><br/>
				<%} %>				
			<%} %>
						
		<%} %>
		
		<div class="corpo_coluna">
        	<p>N&ordm; Pedido</p>
        </div>
        <br/>
		<div class="corpo_coluna label">
        <p><%=pedido.getNumPedido() %></p>
        </div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
             Data de Pedido
             <br/>
             <span class="label"><%=Apr.datetime(pedido.getDataPedido()) %></span>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
             Data de Pagamento
             <br/>
             <span class="label"><%=Apr.datetime(refMb.getDataPagamento())%></span>
		</div>
		<div class="corpo_coluna">
             Data de Publicação
             <br/>
             <span class="label"><%=Apr.datetime(pedido.getDataPublicacao())%></span>
		</div>
		<br class="break"/><br/>
		<div class="break"></div>
		<h2>Valor Pagamento</h2>
		<div class="corpo_coluna">
             Emolumento
             <br/>
             <span class="label"><%=Utils.formatMoneyValues(pedido.getValor())%> &euro;</span>
		</div>
		<div class="corpo_coluna">
             Agravamento
             <br/>
             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorAgravamento())%> &euro;</span>
		</div>
		<!-- <div class="corpo_coluna">
             Urgência
             <br/>
             <span class="label"><%//=pedido.getValorUrgente(true)%> &euro;</span>
		</div> -->
		<br class="break"/>
		<br/>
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
	        <span class="label"><%=Utils.formatMoneyValues(refMb.getValorPago())%> &euro;</span>
	        <input type="hidden" id="valor_pago" name="valor_pago" value="<%=Utils.formatMoneyValues(refMb.getValorPago())%>" />
		</div>
		<br class="break"/><br/>
		<div class="break"></div>
		<h2>Acerto</h2>
		<%if(!(pedido.getEstado().equals(Constants.NOTIFICADO) || pedido.getEstado().equals(Constants.APRESENTADO))){ %>
			<div class="corpo_coluna">
	             Data
	             <br/>
	             <span class="label"><%=Apr.date(pedido.getDataAcerto()) %></span>
			</div>
			<div class="corpo_coluna" >
	             Descrição
	             <br/>
	             <span class="label"><%=Apr.value(pedido.getDescricaoAcerto()) %></span>
			</div>
			<div class="corpo_coluna">
	             Valor
	             <br/>
	             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorAcerto()) %> &euro;</span>
			</div>
			<br class="break"/><br/>
			<div class="break"></div>
		<%}else{ %>
			<div class="corpo_coluna">
	             Data
	             <br/>
	             <span class="label"><%=Apr.date(pedido.getDataAcerto()) %></span>
			</div>
			<div class="corpo_coluna" >
	             Descrição
	             <br/>
	             <input id="descricao_acerto" name="descricao_acerto" type="text" value="<%=Apr.nullToEmpty(pedido.getDescricaoAcerto()) %>" size="45" maxlength="160" />
			</div>
			<div class="corpo_coluna">
	             Valor
	             <br/>
	             <input onkeypress="return ValidateInput('decimal',init,'valor_acerto','Valor do Acerto',0,15,2,true,event);" id="valor_acerto" name="valor_acerto" type="text" value="<%=Utils.formatMoneyValues(pedido.getValorAcerto()) %>" maxlength="15" />
			</div>
			<br class="break"/><br/>
			<div class="break"></div>
		<%} %>
		<h2>Transacção </h2>
		<div class="corpo_coluna">
             Data de Venda
             <br/>
             <span class="label"><%=Apr.date(pedido.getDataNegocio())%></span> 
		</div>
		<br class="break"/>
		<br/>
		<!-- <div class="corpo_coluna">
             Carácter Urgente
             <br/>
             <span class="label"><%//=pedido.getUrgente(true)%></span>
		</div>
		<br class="break"/>
		<br/> -->
		<div class="break"></div>
		
		<h2>Dados do Veículo</h2>
		
		<%@include file="../jspf/veiculoDetail.jspf"%>
                
		<% 	// Comprador
			interveniente = (VoIntervenientes) session.getAttribute("intervSujA");
		%>
		<%if(interveniente !=null && interveniente.getNome()!=null){ %>
        	<div class="break"></div>
       		<h2>Comprador</h2>
			
			<%@include file="../jspf/intervenienteDetail.jspf"%>
		<%}%>

		<%	// Representante Comprador
			representante = (VoIntervenientes) session.getAttribute("intervRepA");
		%>	
		<%if(representante !=null && representante.getNome()!=null){ %>
			<h2>Representante do Comprador </h2>
			
			<%@include file="../jspf/representanteDetail.jspf"%>
						
	  	<%} %>
	  	
		<%	// Vendedor
			interveniente = (VoIntervenientes) session.getAttribute("intervSujP");
		%>
		<% if(interveniente !=null && interveniente.getNome()!=null){ %>
        	<div class="break"></div>
			<h2>Vendedor </h2>
        	
        	<%@include file="../jspf/intervenienteDetail.jspf"%>
		<% }%>
		
		<% 	// Representante Vendedor
			representante = (VoIntervenientes) session.getAttribute("intervRepP");
		%> 
		<%if(representante !=null && representante.getNome()!=null){ %>
			<h2>Representante do Vendedor </h2>
			
			<%@include file="../jspf/representanteDetail.jspf"%>			
	  	<%} %>

		<%if(!listaDocumentos.equals("")){ %>
			<div class="break"></div>
			<h2>Documentos Anexados</h2>
			<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
			  <tr><th>Nome </th></tr>
			  <%=listaDocumentos %>
			</table>
			<br class="break"/><br/>
		<%} %>	

		<div class="break"></div>
		<div class="text_right">
			<span class="go">
				<% if (relatorio.equals("S")){ %>
					<a href="ConservatoriasController?action=backrelatorio" title="sair"><img src="../includes/images/go_back.gif" alt="sair" /> Sair </a>
				<% }else{ %>
					<a href="ConservatoriasController?action=backpedidosconsulta" title="sair"><img src="../includes/images/go_back.gif" alt="sair" /> Sair </a>
				<% } %>	
			</span>
			<%if((pedido.getEstado().equals(Constants.APRESENTADO) || pedido.getEstado().equals(Constants.NOTIFICADO)) && !perfil.equals(Constants.PERFIL_ADMIN) && !perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
				<span class="go">
					<span onclick="javascript:alteraEstadoRT(document.forms.init);" onkeypress="javascript:alteraEstadoRT(document.forms.init);" title="gravar">Gravar <img src="../includes/images/go.gif" alt="gravar" /></span>
				</span>
			<%}else if(perfil.equals(Constants.PERFIL_ADMIN) && (pedido.getEstado().equals(Constants.PAGO) || pedido.getEstado().equals(Constants.CORRECTIVO) || (pedido.getEstado()==Constants.RECUSADO) || (pedido.getEstado()==Constants.CONCLUIDO) || (pedido.getEstado()==Constants.NOTIFICADO) || (pedido.getEstado()==Constants.APRESENTADO))){%>
				<span class="go">
					<span onclick="javascript:alteraEstadoRTAdmin(document.forms.init);" onkeypress="javascript:alteraEstadoRTAdmin(document.forms.init);" title="gravar">Gravar <img src="../includes/images/go.gif" alt="gravar" /></span>				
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