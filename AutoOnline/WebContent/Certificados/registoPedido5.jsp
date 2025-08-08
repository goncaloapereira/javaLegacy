<%@page import="novabase.itij.autoonline.bean.Validacoes"%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="application.properties.AppProperties"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoRefMbPedido"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<% 
	String timestamp = (String) request.getAttribute("requestTimestamp");
	//System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));

	AppProperties props = new AppProperties();

	String descricaoPedido = (session.getAttribute("descricaoPedido")==null)?"":(String) session.getAttribute("descricaoPedido");

	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedido");
	VoRefMbPedido refMb =  (VoRefMbPedido) session.getAttribute("refMb");
	
	// irá servir para Representante do Sujeito Activo, Passivo e Locatário
	VoIntervenientes representante = null;
	
	String listaDocumentos = (String) request.getAttribute("listaDocumentos");
	String correctivo = request.getAttribute("correctivo")==null?"":(String) request.getAttribute("correctivo");       
                
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">

		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
                        &raquo; <fmt:message bundle="${content}" key="criacao.newrequest" /> <span class="request-description">(<%=pedido.getTipoPedidoAprTrd((String)session.getAttribute("language"))%>)</span> 
  		</div>

<!-- include start --> 
	<div class="bluestyle">
    
    	<h2>5 - <fmt:message bundle="${content}" key="criacao.newrequeststep5" /></h2>
        
        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help1" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
        	<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
        </span>
        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
        
    	<h3><fmt:message bundle="${content}" key="pedido.comprovativo" /></h3>
        
		<div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
		<div class="mensagem_aviso">
        	<%if(correctivo.equals("S")){ %>
           		<fmt:message bundle="${content}" key="detalhe.message8">
					<fmt:param><%=Apr.value(pedido.getNumPedido()) %></fmt:param>
				</fmt:message>
           	<%} else {%>
           		<fmt:message bundle="${content}" key="detalhe.message9">
					<fmt:param><%=Apr.value(pedido.getNumPedido()) %></fmt:param>
					<fmt:param><%=timestamp %></fmt:param>
				</fmt:message>	            
			<%} %> 
		</div>
		<div class="mensagem_aviso_bottom"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>
        
        <div class="breakline2"></div>
                
        <%if(!Constants.TIPO_CANCELAMENTOMATRICULA.equals(pedido.getTipoPedido()) && !correctivo.equals("S")){ %>
	        
	        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help2" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
	        	<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
	        </span>
	        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
	        
	        <h3><fmt:message bundle="${content}" key="pedido.paymentdata" /></h3>
	        
	        <div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
			<div class="mensagem_aviso">
				
				<%if(Constants.PENDENTE==pedido.getEstado()){ %>
					<fmt:message bundle="${content}" key="detalhe.message10">
						<fmt:param><%=props.getPropertyValue("AO_DIAS_EXPIRACAO") %></fmt:param>
					</fmt:message>
				<%} %>
				
				<%if(Constants.REQUERIDO==pedido.getEstado() && refMb!=null){ %>
					<fmt:message bundle="${content}" key="detalhe.message11" />
					
					<br/><br/>
		        
		            <fmt:message bundle="${content}" key="detalhe.message2">
						<fmt:param><%=Apr.value(refMb.getEntidade()) %></fmt:param>
						<fmt:param><%=Apr.value(refMb.getReferencia()) %></fmt:param>
						<fmt:param><%=Utils.formatMoneyValues(refMb.getValor()) %></fmt:param>
						<fmt:param><%=Apr.date(refMb.getDataLimite()) %></fmt:param>
					</fmt:message>
				<%} %>
				
	        </div>
			<div class="mensagem_aviso_bottom"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>
		<%} %>
				
		<div class="breakline2"></div>	
			
		<%	// Representante do Sujeito Activo
			representante = (VoIntervenientes) session.getAttribute("intervRepA");
	      	if(representante!=null && representante.getNome()!=null){ %>
				<h3><fmt:message bundle="${content}" key="interv.repsatitle" /></h3>
			
				<%@include file="../jspf/representanteRegistoDetailTRD.jspf"%>
		<%} %>		
		
		<%	// Representante do Sujeito Passivo
			representante = (VoIntervenientes) session.getAttribute("intervRepP");
	      	if(representante!=null && representante.getNome()!=null){ %>
				<h3><fmt:message bundle="${content}" key="interv.repsptitle" /></h3>
			
				<%@include file="../jspf/representanteRegistoDetailTRD.jspf"%>
		<%} %>
		
		<%	// Representante do Locatario
			representante = (VoIntervenientes) session.getAttribute("intervRepL");
	      	if(representante!=null && representante.getNome()!=null){ %>
				<h3><fmt:message bundle="${content}" key="interv.repsltitle" /></h3>
			
				<%@include file="../jspf/representanteRegistoDetailTRD.jspf"%>
		<%} %>
		
        <%if(!listaDocumentos.equals("")){ %>
			<h3><fmt:message bundle="${content}" key="pedido.docstitle" /></h3>
			<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
			  <tr><th><fmt:message bundle="${content}" key="pedido.docsname" /></th></tr>
			  <%=listaDocumentos %>
			</table>
		<%} %>	
			
        <div class="breakline1"></div>
        <div class="breakdotline1"></div>

		<div class="text_right">
			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.exit" />"  /> <fmt:message bundle="${content}" key="geral.exit" /> </a></span>
		</div>
    
    </div>
<!-- include end --> 

	</div>
	<div class="right">
		<br/>
		<div class="Heading_caixa2">
	  		<h2><fmt:message bundle="${content}" key="geral.steps" /></h2>
		</div>
		<div class="corpo_caixa">
			<ul class="etapas">
		  		<li><span>1</span><fmt:message bundle="${content}" key="criacao.newrequeststep1" /></li>
		  		<li><span>2</span><fmt:message bundle="${content}" key="criacao.newrequeststep2" /></li>
                                                          <li><span>3</span><fmt:message bundle="${content}" key="criacao.newrequeststep3" /></li>
                                                         <%if(false){%>
                                                         <%if(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL.equals(pedido.getTipoPedido())){%> 
                                                                <fmt:message bundle="${content}" key="criacao.newrequeststep3.cert.matricula"/>
                                                         <%}else if(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL.equals(pedido.getTipoPedido())){%>
               
                                                         <%}else{%>
                                                                <fmt:message bundle="${content}" key="criacao.newrequeststep3" />
                                                         <%}%>
                                                         <%}%>
		  		<li><span>4</span><fmt:message bundle="${content}" key="criacao.newrequeststep4" /></li>
				<li class="etapa"><span>5</span><fmt:message bundle="${content}" key="criacao.newrequeststep5" /></li>
			</ul>
	  	</div>
	</div>
</div>
<%@include file='footer.jsp'%>