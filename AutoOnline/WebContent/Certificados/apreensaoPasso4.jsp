<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="application.properties.Constants"%>

<% 
	VoPedidosRegisto pedido = (VoPedidosRegisto)session.getAttribute("pedido");
	VoIntervenientes interveniente = (VoIntervenientes)session.getAttribute("proprietario");
	VoIntervenientes representante = (VoIntervenientes)session.getAttribute("representante");

%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <fmt:message bundle="${content}" key="criacao.apreensaotitle" />
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1><fmt:message bundle="${content}" key="criacao.apreensaotitle" /></h1>
		<p>&nbsp;</p>
		<h2><fmt:message bundle="${content}" key="criacao.apreensaostep3" /></h2>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
		<div class="mensagem_aviso">
			<p><fmt:message bundle="${content}" key="detalhe.printmessage" /></p>
			<!-- <p><a href="../BackOffice/printApreensao.jsp" target="_blank"><strong>Imprimir Comprovativo</strong></a></p> -->
			<!--
			<p><br class="break"/>O pagamento deve ser efectuado no prazo de <%//=props.getPropertyValue("AO_DIAS_EXPIRACAO") %> dias. Se o pagamento n&atilde;o for efectuado neste prazo o pedido ser&aacute; cancelado.</p>
			<br/>
			<p>Serve como <strong>comprovativo e recibo</strong> depois de efectuado o pagamento. O talão emitido pela caixa automática faz prova de pagamento. <strong>Conserve-o.</strong>
			</p>
			 -->
			<br/>
		</div>
		<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div>
		<br/>	
        <div class="corpo_coluna">
        	<fmt:message bundle="${content}" key="pedido.numreq" /><br/>
            <span class="label"><%=pedido.getNumPedido()%></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
            <fmt:message bundle="${content}" key="pedido.datereq" /><br/>
            <span class="label"><%=Apr.date(pedido.getDataPedido())%></span>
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
		
		<%@include file="../jspf/veiculoDetailTRD.jspf"%>
				
        <div class="break"></div>
        <h3><fmt:message bundle="${content}" key="interv.proptitle" /></h3>
        
        <%@include file="../jspf/intervenienteDetailTRD.jspf"%>
        		
		<%if(representante.getNome() !=null && !(representante.getNome()).equals("")){ %>
			<h3><fmt:message bundle="${content}" key="interv.repproptitle" /></h3>
			
			<%@include file="../jspf/representanteDetailTRD.jspf"%>
	  	<%} %>
	  	
		<div class="break"></div>
		<div class="text_right">
	     	<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.exit" />"  /> <fmt:message bundle="${content}" key="geral.exit" /></a></span>	     	
		</div>
	</div>
	
	<div class="right">
		<br/>
		<div class="Heading_caixa2">
			<h2><fmt:message bundle="${content}" key="geral.steps" /></h2>
		</div>
		<div class="corpo_caixa">
			<ul class="etapas">
		  		<li><span>1</span><fmt:message bundle="${content}" key="criacao.apreensaostep1" /></li>
		  		<!-- <li><span>2</span>Envio de Documentação</li> -->
		  		<li><span>2</span><fmt:message bundle="${content}" key="criacao.apreensaostep2" /></li>
		  		<li class="etapa"><span>3</span><fmt:message bundle="${content}" key="criacao.apreensaostep3" /></li>		  		
			</ul>
		</div>
	</div>
</div>
<%@include file='footer.jsp'%>
