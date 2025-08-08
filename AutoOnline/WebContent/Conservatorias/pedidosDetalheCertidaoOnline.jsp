<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.data.*"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>

<%
	VoPedidosRegisto pedidoCertidao = (VoPedidosRegisto) session.getAttribute("pedidoDetalhe");
	VoIntervenientes requerente = (session.getAttribute("requerente")==null)?new VoIntervenientes():(VoIntervenientes) session.getAttribute("requerente");	
	VoRefMbPedido dadosPagamento = (pedidoCertidao.getPedidoToRefMb()==null)?new VoRefMbPedido():(VoRefMbPedido)pedidoCertidao.getPedidoToRefMb();
	ChaveAcesso chaveAcesso = (ChaveAcesso)pedidoCertidao.getPedidoToChaveAcesso();
	
	String relatorio =(session.getAttribute("relatorio")==null)?"":(String)session.getAttribute("relatorio");
	
	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");

%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			voltar para: 
			<% if (relatorio.equals("S")){ %>
				<a href="ConservatoriasController?action=backrelatorio">
			<% }else{ %>
				<a href="ConservatoriasController?action=backpedidosconsulta">
			<% } %>
			Conservatórias
			</a> &raquo; detalhe do pedido <%=pedidoCertidao.getNumPedido() %>
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Pedido de Certidão On-line <%=pedidoCertidao.getNumPedido()%></h1>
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
		<div class="corpo_coluna">
             N&ordm; Pedido
             <br/>
             <span class="label"><%=pedidoCertidao.getNumPedido()%></span>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
             Data pedido
             <br/>
             <span class="label"><%=Apr.datetime(pedidoCertidao.getDataPedido()) %></span>
		</div>
		<br class="break"/><br/>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<h2>Dados de Pagamento</h2>
		<div class="corpo_coluna">
             Entidade
             <br/>
             <span class="label"><%=Apr.nullToEmpty(dadosPagamento.getEntidade()) %></span>
		</div>
		<div class="corpo_coluna">
             Referência
             <br/>
             <span class="label"><%=Apr.nullToEmpty(dadosPagamento.getReferencia())%></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
             Valor
             <br/>
             <span class="label"><%=Utils.formatMoneyValues(dadosPagamento.getValor())%> &euro;</span>
		</div>
		<div class="corpo_coluna">
             Data Limite
             <br/>
             <span class="label"><%=Apr.date(dadosPagamento.getDataLimite())%></span>
		</div>
		<br class="break"/><br/>
		<div class="break"></div>
		<h2>Ve&iacute;culo </h2>
	    <div class="corpo_coluna">
			Matr&iacute;cula
			<br/>
			<span class="label"><%=pedidoCertidao.getMatricula()%></span>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
			 Marca
			 <br/>
			<span class="label"><%=pedidoCertidao.getMarca()%></span>
	    </div>
		<div class="corpo_coluna">
			 Quadro n&ordm;
			 <br/>
			<span class="label"><%=pedidoCertidao.getNumQuadro()%></span>
	 	</div>
	    <br class="break"/><br/>
		<div class="break"></div>
		<h2>Requerente </h2>		
		<div class="corpo_coluna">
			Nome/Firma ou Denominação
			<br/>
			<span class="label"><%=Apr.value(requerente.getNome())%></span>
	    </div>
		<br class="break"/><br/> 
	    <div class="corpo_coluna">
			 Email
			 <br/>
			 <span class="label"><%=Apr.value(requerente.getEmail())%></span>
	    </div>
	  	<br class="break"/><br/>
		<div class="break"></div>
		<h2>Chave de Acesso </h2>		
		<div class="corpo_coluna">
			<span class="label"><%=chaveAcesso.getChave()%></span>
	    </div>
		<br class="break"/><br/>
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
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%@include file='footer.jsp'%>
<%
//	}
%>
