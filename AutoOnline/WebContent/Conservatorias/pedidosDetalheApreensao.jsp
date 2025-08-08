<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.data.*"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="application.properties.Constants"%>

<%
	String timestamp = (String) request.getAttribute("requestTimestamp");
	
	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedidoDetalhe");
			
	VoIntervenientes interveniente = (VoIntervenientes) session.getAttribute("proprietario");
	VoIntervenientes representante = (VoIntervenientes) session.getAttribute("representante");
	String relatorio =(session.getAttribute("relatorio")==null)?"":(String)session.getAttribute("relatorio");
	
	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			voltar para:
			<% if (relatorio.equals("S")){ %>
				<a href="ConservatoriasController?action=backrelatorio">
			<% }else{ %>
				<a href="ConservatoriasController?action=backpedidosconsulta">
			<% } %>
			Conservatórias
			</a> &raquo; detalhe do pedido <%=pedido.getNumPedido()%><!-- InstanceEndEditable -->
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Detalhe do Pedido <%=pedido.getNumPedido() %></h1>
		<p>&nbsp;</p>
			<% if(!mensagemErro.equals("")){
					 String code = "";
					 int initpos = 0;
					 int finalpos = 0;
					 String msg = "";
					 
		        %>
					<div class="warning">
						<span class="obrigatorio">
						
							<b><%out.println("  ");%></b> 	
							<fmt:message bundle="${content}" key="error.message69" />
				       		 
				       		<%for(int i =0;i <mensagemErro.length(); i++){				       			
				       			
				       			if(mensagemErro.charAt(i) == '|'){				       		
				       				
				       				finalpos = i;
				       				msg = mensagemErro.substring(initpos,finalpos);%>
				       				
				       			
						       		<%	if(msg.substring(0,6).equals("error.")){
											if(msg.substring(6,13).equals("message")){
												if(msg.length()-13 == 2){
													code = " E0" + msg.substring(13,msg.length()) + " ";
												}else if(mensagemErro.length()-13 == 1){
													code = " E00" + msg.substring(13,msg.length()) + " ";
												}else{
													code = " E" + msg.substring(13,msg.length()) + " ";
												}
											}
										}
						       		 %>	
				       			
				       				<b><%out.println(code);code = "";%>	</b> 
									<fmt:message bundle="${content}" key="<%=msg%>" />
								
									<%initpos = finalpos+1;%>
									
								<%} %>
							<%} %>
						</span>
					</div>
							
			<%} %>
		<br/>
		<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
		<div class="mensagem_aviso">
			<p>Por Favor, imprima esta página de modo a guardar a informação nela contida. </p>
			<p><a href="ConservatoriasController?action=pedidoprint&requestTimestamp=<%= timestamp %>&numPedido=<%=pedido.getNumPedido() %>" target="_blank"><strong>Imprimir Comprovativo</strong></a></p>			
		</div>
		<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div>
		<br/>
		<h2>Situação do Pedido</h2>
		<div class="corpo_coluna">
             Estado do Pedido
             <br/>
             <span class="label"><%=pedido.getEstadoApr() %></span>
		</div>
		<br class="break"/><br/>		
        <div class="corpo_coluna">
             N&ordm; Pedido
             <br/>
             <span class="label"><%=pedido.getNumPedido()%></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
             Data Pedido
             <br/>
             <span class="label"><%=Apr.datetime(pedido.getDataPedido())%></span>
		</div>
		<!--
		<br class="break"/><br/>
		<h3>Dados de Pagamento</h3>
		<div class="corpo_coluna">
             Entidade
             <br/>
             <span class="label"><%//=dadosPagamento.getEntidade()%></span>
        </div>
		<div class="corpo_coluna">
             Referência
             <br/>
             <span class="label"><%//=dadosPagamento.getReferencia()%></span>
        </div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
             Valor
             <br/>
             <span class="label"><%//=dadosPagamento.getValorApr()%> &euro;</span>
        </div>
		<div class="corpo_coluna">
             Data Limite
             <br/>
             <span class="label"><%//=dadosPagamento.getDataLimiteApr()%></span>
        </div>
        -->
		<br class="break"/><br/>
		<div class="break"></div>
		
		<%@include file="../jspf/veiculoDetail.jspf"%>
        
        <div class="break"></div>
        <h3>Proprietário </h3>
 
        <%@include file="../jspf/intervenienteDetail.jspf"%>
        
		
		<%if(representante.getNome() !=null && !(representante.getNome()).equals("")){ %>
			<h3>Representante do Proprietário </h3>
			
			<%@include file="../jspf/representanteDetail.jspf"%>
	  	<%} %>
		<div class="break"></div>
		<div class="text_right">
	     	<span class="go">
		     	<% if (relatorio.equals("S")){ %>
					<a href="ConservatoriasController?action=backrelatorio" title="sair">
				<% }else{ %>
					<a href="ConservatoriasController?action=backpedidosconsulta" title="sair">
				<% } %>
		     	<img src="../includes/images/go_back.gif" alt="sair" /> Sair </a>
	     	</span>	     	
		</div>
	</div>
	
	<div class="right">
		<a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>		
	</div>
</div>
<%@include file='footer.jsp'%>
