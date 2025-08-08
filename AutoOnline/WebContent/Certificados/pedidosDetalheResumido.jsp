<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8");
response.setHeader("Cache-Control","no-cache");
response.setHeader("Pragma","no-cache");
response.setDateHeader("Expires",0);%>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoRefMbPedido"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.data.VoSuprimentos"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%@page import="application.properties.Constants"%>
<%@page import="autoonline.certificado.Certificado"%>
<%@page import="application.properties.AppProperties"%>
<%@page import="novabase.itij.autoonline.business.BusinessCertificadoMatricula"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="novabase.itij.autoonline.data.VoSuprimentos.VoSuprimentosList"%>

<% 
	String timestamp = (String) request.getAttribute("requestTimestamp");
	//System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));

	AppProperties props = new AppProperties();
	Certificado certificado = (Certificado)session.getAttribute("certificado");

	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedido");
	VoPedidosRegisto pedido2 = (VoPedidosRegisto) session.getAttribute("pedido2");
	VoRefMbPedido refMb =  (VoRefMbPedido) session.getAttribute("refMb");
	
	// irá servir para Representante do Sujeito Activo, Passivo e Locatário
	VoIntervenientes representante = null; 
	
	String listaDocumentos = (String) request.getAttribute("listaDocumentos");
	String listaSuprimentos = (String) request.getAttribute("listaSuprimentos");
        String listaComplementos = (String) request.getAttribute("listaComplementos");
	
	String docconfirmacao=(request.getAttribute("docconfirmacao")==null)?"":(String)request.getAttribute("docconfirmacao");

	BusinessCertificadoMatricula bcm = new BusinessCertificadoMatricula();
	String estadoEmissao=(request.getAttribute("estadoEmissao")==null)?"":(String)request.getAttribute("estadoEmissao");
	String dataEmissao=(request.getAttribute("dataEmissao")==null)?"":(String)request.getAttribute("dataEmissao");
	
	String estadoPedidoApr = pedido.getEstadoAprTrd((String)session.getAttribute("language"));
	if(pedido2!=null && pedido2.getEstado()==Constants.CORRECTIVO) {
		estadoPedidoApr = pedido2.getEstadoAprTrd((String)session.getAttribute("language"));
	}
	
	boolean hasUnpresentedCorrections = false;
	if((pedido != null && pedido.getEstado()==Constants.CORRECTIVO) || 
			 (pedido2 != null && pedido2.getEstado()==Constants.CORRECTIVO)){		
                final VoSuprimentosList suprimentos = new VoSuprimentosList();           
                List<VoSuprimentos> suprimentosPedido = pedido.getPedidoToSuprimentos();
		if(suprimentosPedido!=null)
			suprimentos.addAll(suprimentosPedido); 
		if(pedido2 != null) {
			suprimentosPedido = pedido2.getPedidoToSuprimentos();
			if(suprimentosPedido!=null)
				suprimentos.addAll(suprimentosPedido); 
		}                
                for(VoPedidosRegisto suprimento : suprimentos.getSuprimentos()){
                    if (Constants.REQUERIDO == suprimento.getEstado() || Constants.PAGO == suprimento.getEstado()){
                        hasUnpresentedCorrections = true;
			break;
                    }
                }          
        }
%>
<%@include file='header.jsp'%>
<form action="CertificadosController?action=confirmaaprovacao&requestTimestamp=<%= timestamp %>&numpedido=<%=pedido.getNumPedido() %>" method="post" name="init">					
<div class="corpo">
	<div class="middle_2col">

 		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <a href="CertificadosController?action=backpedidosconsulta"><fmt:message bundle="${content}" key="consulta.title" /></a> &raquo; <fmt:message bundle="${content}" key="detalhe.title" /> <%=pedido.getNumPedido()%>
		</div>
		
<!-- include start --> 
	<div class="bluestyle">
   
    	<h2><fmt:message bundle="${content}" key="pedido.comprovativopaymentdata" /></h2>
        
        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help1" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()"><img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" /></span>
        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
        
    	<h3><fmt:message bundle="${content}" key="pedido.comprovativo" /></h3>
        
		<div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
		<div class="mensagem_aviso">
            <fmt:message bundle="${content}" key="detalhe.message1">
		        <fmt:param><%=Apr.value(pedido.getNumPedido()) %></fmt:param>
		        <fmt:param><%=estadoPedidoApr %></fmt:param>
		        <fmt:param><%=timestamp %></fmt:param>
		        <fmt:param><%=pedido.getNumPedido() %></fmt:param>
			</fmt:message>   
			
			<% if (bcm.mostrarEstadoOrdemEmissao(pedido, (VoIntervenientes) session.getAttribute("intervRepA"))){ %>
				<br/><br/>
				
			<% if (!estadoEmissao.contains("error.message")) { %>
				<fmt:message bundle="${content}" key="<%=estadoEmissao %>">
					<fmt:param><%=dataEmissao %></fmt:param>
				</fmt:message>
					
				<%}else {%>
		
				<div class="error">
					<span class="obrigatorio">		
						<% String code = "";
								
								if(estadoEmissao.equals("")){ %>
								
										<b><%out.println(" E052 - ");%></b> 	
										
										<fmt:message bundle="${content}" key="error.message52" />
					
								<%	} else if (estadoEmissao.contains("error.message")) { %>
								
										<%if(estadoEmissao.length()-13 == 2){
											code = " E0" + estadoEmissao.substring(13,estadoEmissao.length()) + " - ";
										}else if(estadoEmissao.length()-13 == 1){
											code = " E00" + estadoEmissao.substring(13,estadoEmissao.length()) + " - ";
										}else{
											code = " E" + estadoEmissao.substring(13,estadoEmissao.length()) + " - ";
										} %>
																						
										<b><%out.println(code);code = "";%>	</b> 	       		   		 		
										<fmt:message bundle="${content}" key="<%= estadoEmissao %>" />
							
								<%	}else {
									out.println(estadoEmissao); 
									}
								%>
								<br/><br/>
					</span>			
				</div>
				<%}%>

			<% } %>         
		</div>
		<div class="mensagem_aviso_bottom"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>
        
        <div class="breakline2"></div>
        
        <%if(pedido.getEstado()==Constants.REQUERIDO && refMb!=null && refMb.getIdReferencia()!=null){ %>
	        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help2" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()"><img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" /></span>
	        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
	        
	        <h3><fmt:message bundle="${content}" key="pedido.paymentdata" /></h3>
	        
	        <div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
			<div class="mensagem_aviso">
	            <fmt:message bundle="${content}" key="detalhe.message2">
					<fmt:param><%=Apr.value(refMb.getEntidade()) %></fmt:param>
					<fmt:param><%=Apr.value(refMb.getReferencia()) %></fmt:param>
					<fmt:param><%=Utils.formatMoneyValues(refMb.getValor()) %></fmt:param>
					<fmt:param><%=Apr.date(refMb.getDataLimite()) %></fmt:param>
				</fmt:message>	            
	        </div>
			<div class="mensagem_aviso_bottom"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>
		<%} %>
		
		<%if(pedido.getEstado()!=Constants.PENDENTE && (pedido.getEstado()!=Constants.REQUERIDO)){ %>
			<div class="breakline2"></div>
	        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help5" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()"><img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" /></span>
	        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
	        
	        <h3><fmt:message bundle="${content}" key="pedido.registeroffice" /></h3>
	        
	        <div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
			<div class="mensagem_aviso">
	            <%=Apr.value(pedido.getPedidoToConservatorias().getNome()) %>     
	        </div>
			<div class="mensagem_aviso_bottom"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>
			<div class="breakline2"></div>
		<%} %>
		
		<%if(pedido.getEstado()==Constants.PENDENTE){ %>
			<!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help3" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()"><img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" /></span>
	        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->

			<h3><fmt:message bundle="${content}" key="detalhe.aprovetitle" /></h3>
	        
	        <div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
			<div class="mensagem_aviso">
	            <%if(docconfirmacao.equals("S")){ %>
	            	<label class="checkbox1"><input id="checkAprova" name="checkAprova" type="checkbox" class="radio" /></label>
            		<fmt:message bundle="${content}" key="detalhe.message3">
						<fmt:param><%=Apr.date(pedido.getDataNegocio()) %></fmt:param>
					</fmt:message>
	            	  	
	            	<%if(Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo()) && !Constants.TIPO_TRANSMISSAODOACAO.equals(pedido.getTipoPedido()) && !Constants.TIPO_TRANSMISSAOFUSAO.equals(pedido.getTipoPedido())){ %>
		            	<br/><br/>
			      		<label class="checkbox1"><input id="checkTribunal" name="checkTribunal" type="checkbox" class="radio" /></label> 
			      		<fmt:message bundle="${content}" key="detalhe.message4">
							<fmt:param><%=props.getPropertyValue("AO_URL_CASA") %></fmt:param>
							<fmt:param><%=props.getPropertyValue("AO_URL_REGULAMENTO") %></fmt:param>
						</fmt:message>	
				    <%} %>  
			                 
	            <%} else { %>
	            	<fmt:message bundle="${content}" key="detalhe.message5" />
	             <%} %>
		    </div>
			<div class="mensagem_aviso_bottom"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>
		<%} %>	
		
		<%if((pedido.getEstado()==Constants.CORRECTIVO) || 
			 (pedido2 != null && pedido2.getEstado()==Constants.CORRECTIVO)){ 
			 String motivo;
			 if(pedido.getEstado()==Constants.CORRECTIVO){
				 motivo = pedido.getComentarios();
				 if(pedido2 != null && pedido2.getEstado()==Constants.CORRECTIVO) {
					 motivo += "<br/>" + pedido2.getComentarios();
				 }
			 } else {
				 motivo = pedido2.getComentarios();
			 }
			 %>

			<!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help4" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()"><img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" /></span>
	        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->

			<h3><fmt:message bundle="${content}" key="detalhe.correctiontitle" /></h3>
	        
	        <%if (hasUnpresentedCorrections) {%>
	        <div class="warning">
	        	<fmt:message bundle="${content}" key="detalhe.correctionunpaid" />
			</div>
			<%}%>
	        
	        <div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
			<div class="mensagem_aviso">
	            
	            <fmt:message bundle="${content}" key="detalhe.message6">
					<fmt:param><%=Apr.value(motivo)%></fmt:param>
				</fmt:message>
				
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
		<div class="breakline2"></div>	
			<h3><fmt:message bundle="${content}" key="pedido.docstitle" /></h3>
			<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
			  <tr><th><fmt:message bundle="${content}" key="pedido.docsname" /></th></tr>
			  <%=listaDocumentos %>
			</table>
	        <div class="breakline1"></div>
		<%} %>	
			
        <%if(!listaSuprimentos.equals("")){ %>
			<div class="breakline2"></div>	
			<h3><fmt:message bundle="${content}" key="pedido.correctionReqs" /></h3>
			<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
			  <tr>
			  	<th style="text-align:left;white-space:nowrap;width:15%;/*padding-right: 1em;*/">
			  		<fmt:message bundle="${content}" key="pedido.numreq" />
			  	</th>
			  	<th style="text-align:left;white-space:nowrap;width:15%;/*padding-right: 1em;*/"/>
			  		<fmt:message bundle="${content}" key="pedido.datereq" />
			  	</th>
			  	<th style="text-align:left;white-space:nowrap;width:40%;/*padding-right: 1em;*/">
			  		<fmt:message bundle="${content}" key="pedido.motive" />
			  	</th>
			  	<th style="text-align:left;white-space:nowrap;width:15%;/*padding-right: 1em;*/">
			  		<fmt:message bundle="${content}" key="pedido.state" />
			  	</th>
			  	<th style="width:15%"></th>
			  </tr>
			  <%=listaSuprimentos %>
			</table>
	        <div class="breakline1"></div>
		<%} %>	
                
                
                 <%if(!listaComplementos.equals("")){ %>
			<div class="breakline2"></div>	
			<h3><fmt:message bundle="${content}" key="pedido.cmps" /></h3>
			<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
			  <tr>
			  	<th style="text-align:left;white-space:nowrap;width:15%;/*padding-right: 1em;*/">
			  		<fmt:message bundle="${content}" key="pedido.numreq" />
			  	</th>
			  	<th style="text-align:left;white-space:nowrap;width:15%;/*padding-right: 1em;*/">
			  		<fmt:message bundle="${content}" key="pedido.datereq" />
			  	</th>
			  	<th style="text-align:left;white-space:nowrap;width:40%;/*padding-right: 1em;*/">
			  		<fmt:message bundle="${content}" key="pedido.motive" />
			  	</th>
			  	<th style="text-align:left;white-space:nowrap;width:15%;/*padding-right: 1em;*/">
			  		<fmt:message bundle="${content}" key="pedido.state" />
			  	</th>
			  	<th style="width:15%"></th>
			  </tr>
			  <%=listaComplementos %>
			</table>
	        <div class="breakline1"></div>
		<%} %>	


        <div class="breakdotline1"></div>


		<div class="text_right">
			<span class="go"><a href="CertificadosController?action=backpedidosconsulta"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.exit" />"  /><fmt:message bundle="${content}" key="geral.exit" /></a></span>
			<%if(docconfirmacao.equals("S") && (pedido.getEstado()!=Constants.CORRECTIVO) && 
					(pedido2==null || pedido2.getEstado()!=Constants.CORRECTIVO)){ %>
				<span class="go">
					<span id="continuar" onclick="javascript:aprovaPedidoRegisto();" onkeypress="javascript:aprovaPedidoRegisto();" title="<fmt:message bundle="${content}" key="geral.save" />"><fmt:message bundle="${content}" key="geral.save" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.save" />" /></span>
				</span>
			<%} %>
			<%if(((pedido != null && pedido.getEstado()==Constants.CORRECTIVO) || 
					 (pedido2 != null && pedido2.getEstado()==Constants.CORRECTIVO))
				&&!hasUnpresentedCorrections) { %>
				<span class="go"><a href="CertificadosController?action=editacorrectivo&numPedido=<%= pedido.getNumPedido() %>&requestTimestamp=<%= timestamp %>"><fmt:message bundle="${content}" key="geral.edit" /><img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.edit" />" /></a></span>
			<%}%>
		</div>
    
    </div>
<!-- include end --> 

	</div>
	<div class="right">
		<a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>