<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="autoonline.certificado.Certificado"%>
<%@page import="novabase.itij.autoonline.bean.Validacoes"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<% 
	String timestamp = "";
	if (request.getParameter("requestTimestamp") == null) {
	    timestamp = (String) request.getAttribute("requestTimestamp");
	    //System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));
	}else{
	    timestamp = (String) request.getParameter("requestTimestamp");
	    //System.out.println("foi buscar ao parameter="+request.getParameter("requestTimestamp"));
	}
	
	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
	String limite=(request.getAttribute("limite")==null)?"":(String)request.getAttribute("limite");
	String extensao=(request.getAttribute("extensao")==null)?"":(String)request.getAttribute("extensao");
	String descricaoPedido = (session.getAttribute("descricaoPedido")==null)?"":(String) session.getAttribute("descricaoPedido");
        
	Certificado certificado = (Certificado)session.getAttribute("certificado");
	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedido");
	VoPedidosRegisto pedido2 = (VoPedidosRegisto) session.getAttribute("pedido2");
	String documentos=(request.getAttribute("documentos")==null)?"":(String)request.getAttribute("documentos");              
	
	boolean disableCheckVendedor=(request.getAttribute("disableCheckVendedor")==null)?false:(Boolean)request.getAttribute("disableCheckVendedor");
	
	Validacoes validacoes = (Validacoes) session.getAttribute("validacoes");
	
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
	
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
                        &raquo; <fmt:message bundle="${content}" key="criacao.newrequest" /> <span class="request-description">(<%=descricaoPedido %>)</span> 
  		</div>
  		
<!-- include start --> 
	<div class="bluestyle">
            
               <h2>3 - <fmt:message bundle="${content}" key="criacao.newrequeststep3"/></h2> 
               
               <%if(false){%>
               <%if(validacoes.isCertificadoMatriculaEspecial()){%> 
                    <h2>3 - <fmt:message bundle="${content}" key="criacao.newrequeststep3.cert.matricula"/></h2>
               <%}else if(validacoes.isTransferenciaPropriedadeEspecial()){%>
               
               <%}else{%>
                    <h2>3 - <fmt:message bundle="${content}" key="criacao.newrequeststep3"/></h2>
               <%}%> 
               <%}%>
                          
          <p><span class="obrigatorio">*</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr" /></p>
        
        <div class="breakline1"></div>
        
        <% if(!mensagemErro.equals("")){ 
        	String code = "";
         %>

			<div class="error">
				<span class="obrigatorio">
				
					 <%	if(mensagemErro.substring(0,6).equals("error.")){
							if(mensagemErro.substring(6,13).equals("message")){
								if(mensagemErro.length()-13 == 2){
									code = " E0" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
								}else if(mensagemErro.length()-13 == 1){
									code = " E00" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
								}else{
									code = " E" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
								}
							}
						}
		       		 %>			       		 
		       		<b><%out.println(code);code = "";%>	</b> 	       		   		 		
					<fmt:message bundle="${content}" key="<%=mensagemErro %>">
						<fmt:param><%=limite %></fmt:param>
						<fmt:param><%=StringEscapeUtils.escapeHtml(extensao)%></fmt:param>
					</fmt:message>
				</span>
			</div>
			
			
		<%} %>
                
                
                <form action="CertificadosController?action=novoregisto3&requestTimestamp=<%= timestamp%>" method="post" name="init" id="init" >
                    
                    <input type="hidden" name="continuar" id="continuar" value="4" />
                    <input type="hidden" name="estadoPedido" id="estadoPedido" value="<%=(pedido.getEstado() == null) ? "" : pedido.getEstadoApr()%>" />
                    <input type="hidden" name="estadoPedido2" id="estadoPedido2" value="<%=(pedido2 == null || pedido2.getEstado() == null) ? "" : pedido2.getEstadoApr()%>" />

                    <div <%if (!validacoes.isCompravenda() && !validacoes.isTransmissaoDoacao() && !validacoes.isTransmissaoFusao() && !validacoes.isTransferenciaPropriedadeEspecial() && !validacoes.isTransferenciaPropriedadeALD()) {%>class="hide"<%} %>>

                        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
                        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help10" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
                            <img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
                        </span>
                        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->

                        <h3><fmt:message bundle="${content}" key="criacao.newrequesttitle2" /></h3>



                        <div class="corpo_coluna">
                            <fieldset class="noborderwidth1">
                                <legend class="legend1"></legend>
                                
                                <%-- Sem Aprovacao Online--%>
                                <input onclick="javascript:document.getElementById('aprovacaoonlinehidden').value='S';" id="aprovacaoOnlineS" name="aprovacaoOnline" type="radio" value="S" class="radio" <%if (("S").equals(pedido.getConfirmacaoOnline()) || validacoes.isTransferenciaPropriedadeEspecial() || validacoes.isTransferenciaPropriedadeALD()) { %>checked="checked"<%} %>  <%if(validacoes.isTransferenciaPropriedadeEspecial() || validacoes.isTransferenciaPropriedadeALD()){%>disabled<%}%>/>
                                <label for="aprovacaoOnlineS"><fmt:message bundle="${content}" key="pedido.field31" /><%if(!validacoes.isTransferenciaPropriedadeEspecial() && !validacoes.isTransferenciaPropriedadeALD()){%><span class="obrigatorio">*</span><%}%></label>
                                
                                <%-- Com Aprovacao Online --%>
                                <%if(!validacoes.isTransferenciaPropriedadeEspecial() && !validacoes.isTransferenciaPropriedadeALD()){%>        
                                <div class="breakdotline1"></div>

                                <input onclick="javascript:document.getElementById('aprovacaoonlinehidden').value='V';" id="aprovacaoOnlineV" name="aprovacaoOnline" type="radio" value="V" class="radio" <%if (("V").equals(pedido.getConfirmacaoOnline())) { %>checked="checked"<%} %> <%if (disableCheckVendedor) { %>disabled="disabled"<%} %>/>
                                <label for="aprovacaoOnlineV"><fmt:message bundle="${content}" key="pedido.field32" /><span class="obrigatorio">*</span></label>
                                <%}%>
                                
                            </fieldset>
                        </div>
                            
                        <%-- tipo aprovacao --%>    
                        <%if(!validacoes.isTransferenciaPropriedadeEspecial() && !validacoes.isTransferenciaPropriedadeALD()){%>    
                        <div class="breakline2"></div>
                        <div id="tipoRep">
                            <fieldset class="noborderwidth1">
                                <legend class="legend1"><fmt:message bundle="${content}" key="pedido.field33" />:</legend>
                                <input onclick="javascript:document.getElementById('tipoconfirmacaohidden').value='C';" id="tipoRC" name="tipoR" type="radio" value="C" class="radio" <%if (("C").equals(pedido.getTipoConfirmacao())) { %>checked="checked"<%} %> <%if (disableCheckVendedor || validacoes.isRepP()) { %>disabled="disabled"<%} %> />
                                <label for="tipoRC"><fmt:message bundle="${content}" key="interv.citizen" /></label>
                                <input onclick="javascript:document.getElementById('tipoconfirmacaohidden').value='A';" id="tipoRA" name="tipoR" type="radio" value="A" class="radio" <%if (("A").equals(pedido.getTipoConfirmacao())) { %>checked="checked"<%} %> <%if (disableCheckVendedor) { %>disabled="disabled"<%} %> />
                                <label for="tipoRA"><fmt:message bundle="${content}" key="interv.lawyer" /></label>
                                <input onclick="javascript:document.getElementById('tipoconfirmacaohidden').value='S';" id="tipoRS" name="tipoR" type="radio" value="S" class="radio" <%if (("S").equals(pedido.getTipoConfirmacao())) { %>checked="checked"<%} %> <%if (disableCheckVendedor) { %>disabled="disabled"<%} %> />
                                <label for="tipoRS"><fmt:message bundle="${content}" key="interv.solicitor" /></label>
                                <input onclick="javascript:document.getElementById('tipoconfirmacaohidden').value='N';" id="tipoRN" name="tipoR" type="radio" value="N" class="radio" <%if (("N").equals(pedido.getTipoConfirmacao())) { %>checked="checked"<%} %> <%if (disableCheckVendedor) { %>disabled="disabled"<%} %> />
                                <label for="tipoRN"><fmt:message bundle="${content}" key="interv.notary" /></label>
                                <input onclick="javascript:document.getElementById('tipoconfirmacaohidden').value='R';" id="tipoRR" name="tipoR" type="radio" value="R" class="radio" <%if (("R").equals(pedido.getTipoConfirmacao())) { %>checked="checked"<%} %> <%if (disableCheckVendedor || (validacoes.isCompravenda() && (validacoes.isExtincaoLocacao() || validacoes.isExtincaoReserva()))) { %>disabled="disabled"<%} %> />
                                <label for="tipoRR"><fmt:message bundle="${content}" key="interv.reseller" /></label>
                            </fieldset>
                        </div>
                        <%}%>    


                    </div>

                    <div class="breakline2"></div>

                    <%-- certificado matricula especial  [start] --%>
                    <%if(false){%>
                    <div <%if (!validacoes.isCertificadoMatriculaEspecial()) {%>class="hide"<%}%> >

                        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
                        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help12" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
                            <img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
                        </span>
                        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->

                        <h3><fmt:message bundle="${content}" key="criacao.newrequesttitle4" /></h3>

                        <div class="content-fill">

                            <div class="corpo_coluna justify">
                                <input type="checkbox" class="radio" name="veiculoOwner" id="veiculoOwner" <%if (pedido.isVeiculoOwner()){%>checked<%}%> /> 
                                <label for="veiculoOwner"><fmt:message bundle="${content}" key="pedido.field34" /><span class="obrigatorio">*</span></label>
                            </div>

                            <div class="breakline2"></div>

                            <div class="corpo_coluna justify">
                                <input type="checkbox" class="radio" name="declaranteIdoneidade" id="declaranteIdoneidade" <%if (pedido.isRequerenteIdoneidade()){%>checked<%}%> /> 
                                <label for="declaranteIdoneidade"><fmt:message bundle="${content}" key="pedido.field35" /><span class="obrigatorio">*</span></label>
                            </div>

                        </div>

                        <div class="breakline2"></div>

                    </div>
                    <%}%>
                    <%-- certificado matricula especial  [end] --%>
                    
                </form>
        
        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help11" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
        	<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
        </span>
        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
        
        <%-- Upload Ficheiros --%>
        <h3><fmt:message bundle="${content}" key="criacao.newrequesttitle3" /></h3>
        
		<br/>
		
		<form name="anexo" id="anexo" method="post" enctype="multipart/form-data" > 	
			<input type="hidden" name="aprovacaoonlinehidden" id="aprovacaoonlinehidden" value="" />
			<input type="hidden" name="tipoconfirmacaohidden" id="tipoconfirmacaohidden" value="" />
                        
                                           <fmt:message bundle="${content}" key="criacao.selectfile" />
                                           <%                                           
                                           /*if(validacoes.isTransferenciaPropriedadeEspecial() ? Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo()) : 
                                                   validacoes.isCertificadoMatriculaEspecial() ? !Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo()) : true){
                                           */                                               
                                           if (validacoes.isTransferenciaPropriedadeEspecial() || validacoes.isCertificadoMatriculaEspecial() ? 
                                                   Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())  : true) {                                                
                                           %>
                                                   <span class="obrigatorio">*</span>
                                            <%}%>
                                            <br/>
			<label for="fileupload">&nbsp;</label>
			<input id="fileupload" type="file" size="20" maxlength="100" name="fname" /> 
                                           <input type="submit" value="Upload" id="upload" />
		</form>
		
		<br class="break"/>
		<span  class="go"><fmt:message bundle="${content}" key="criacao.faqmessage" /><a href="CertificadosController?action=faq" target="_blank"><img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="header.faqs" />" /> </a></span>
		
		<br class="break"/><br/> 
		<h3><fmt:message bundle="${content}" key="pedido.docstitle" /></h3>
		<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
		    <th><fmt:message bundle="${content}" key="pedido.docsname" /></th>
		    <th class="text_center"><fmt:message bundle="${content}" key="pedido.docsremove" /></th>
		  </tr>
		  <%=documentos %>
		</table>
		       
        <div class="breakline1"></div>
        <div class="breakdotline1"></div>
    
		<div class="text_right">
   			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
			<span class="go"><a href="CertificadosController?action=novoregisto2&requestTimestamp=<%= timestamp %>"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.back" />"  /> <fmt:message bundle="${content}" key="geral.back" /> </a></span>
			<span class="go"><a id="continue" href="javascript:validaRegistoPedido3();" title="<fmt:message bundle="${content}" key="geral.continue" />"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></a></span>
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
                                                          <li class="etapa"><span>3</span><fmt:message bundle="${content}" key="criacao.newrequeststep3" /></li>
                                                          <%if(false){%>
                                                          <%if(validacoes.isCertificadoMatriculaEspecial()){%> 
                                                                <fmt:message bundle="${content}" key="criacao.newrequeststep3.cert.matricula"/>
                                                          <%}else if(validacoes.isTransferenciaPropriedadeEspecial()){%>
               
                                                         <%}else{%>
                                                                <fmt:message bundle="${content}" key="criacao.newrequeststep3" />
                                                         <%}%>                                     
                                                         <%}%>	      
				<li><span>4</span><fmt:message bundle="${content}" key="criacao.newrequeststep4" /></li>
				<li><span>5</span><fmt:message bundle="${content}" key="criacao.newrequeststep5" /></li>
			</ul>
	  	</div>
	</div>
</div>
<script type="text/javascript"><!--//--><![CDATA[//><!--
	makeAllReadOnlyExceptSubmit3();
	
//--><!]]></script>
<%@include file='footer.jsp'%>
<script type="text/javascript">
   <!--
   jQuery("input#upload").click(function(e){
        //e.preventDefault();
        jQuery("#continue").prop('href','#');
        jQuery("form[name=anexo]").prop('action','CertificadosController?action=novoregisto3&uploaddoc=S&requestTimestamp='+<%=timestamp%>);//.submit();        
    });
    //-->
</script>