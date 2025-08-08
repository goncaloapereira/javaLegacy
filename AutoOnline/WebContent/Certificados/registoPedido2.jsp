<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="autoonline.certificado.Certificado"%>
<%@page import="novabase.itij.autoonline.bean.Validacoes"%>
<%@page import="java.util.ArrayList"%>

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
	ArrayList<String> errors=(request.getAttribute("errors")==null)?new ArrayList<String>():(ArrayList<String>)request.getAttribute("errors");
	String descricaoPedido = (session.getAttribute("descricaoPedido")==null)?"":(String) session.getAttribute("descricaoPedido");

	Certificado certificado = (Certificado)session.getAttribute("certificado");
	VoIntervenientes intervSujA = (VoIntervenientes) session.getAttribute("intervSujA");               
              VoIntervenientes intervSujP = (VoIntervenientes) session.getAttribute("intervSujP");
	VoIntervenientes intervSujL = (VoIntervenientes) session.getAttribute("intervSujL");
	VoIntervenientes intervSujU = (VoIntervenientes) session.getAttribute("intervSujU");
        
               Validacoes validacoes = (Validacoes) session.getAttribute("validacoes");              
              
	String valPedido = ((Validacoes) session.getAttribute("validacoes")).toStringPedido(certificado.getTipo());
	String valRepresentantes = ((Validacoes) session.getAttribute("validacoes")).toStringRepresentantes();
	String valSujeitos = ((Validacoes) session.getAttribute("validacoes")).toStringSujeitos();	
	
	String optionsA = (String) request.getAttribute("optionsA");
	String optionsP = (String) request.getAttribute("optionsP");
	String optionsL = (String) request.getAttribute("optionsL");
	String optionsU = (String) request.getAttribute("optionsU");
      
%>
<%@include file='header.jsp'%>

<form action="CertificadosController?action=novoregisto2&requestTimestamp=<%= timestamp %>" method="post" name="init">
<div class="corpo">
	<div class="middle_2col">

		<input type="hidden" name="certificadoNome" id="certificadoNome" value="<%=certificado.getNomeUtilizador() %>" />
		<input type="hidden" name="certificadoNomeEmpresa" id="certificadoNomeEmpresa" value="<%=certificado.getNomeEmpresa() %>" />
		<input type="hidden" name="certificadoEmail" id="certificadoEmail" value="<%=certificado.getEmailUtilizador() %>" />
		<input type="hidden" name="certificadoDocumento" id="certificadoDocumento" value="<%=certificado.getDocumentoUtilizador() %>" />
		<input type="hidden" name="certificadoTipo" id="certificadoTipo" value="<%=certificado.getTipo() %>" />
		<input type="hidden" name="certificadoMorada" id="certificadoMorada" value="<%=certificado.getMorada() %>" />
		<input type="hidden" name="certificadoCP4" id="certificadoCP4" value="<%=certificado.getCodigoPostal4() %>" />
		<input type="hidden" name="certificadoCP3" id="certificadoCP3" value="<%=certificado.getCodigoPostal3() %>" />
		<input type="hidden" name="certificadoLocalidade" id="certificadoLocalidade" value="<%=certificado.getLocalidade() %>" />
		<input type="hidden" name="certificadoNif" id="certificadoNif" value="<%=certificado.getNif() %>" />
		<input type="hidden" name="continuar" id="continuar" value="3" />

		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
                        &raquo; <fmt:message bundle="${content}" key="criacao.newrequest" /> <span class="request-description">(<%=descricaoPedido %>)</span> 
  		</div>
	
<!-- include start --> 
	<div class="bluestyle">
    
       	<h2>2 - <fmt:message bundle="${content}" key="criacao.newrequeststep2" /></h2>
        <p><span class="obrigatorio">*</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr" /></p>
		<p><span class="obrigatorio2">**</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr3" /></p>
		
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
					<fmt:message bundle="${content}" key="<%=mensagemErro%>" />
					
					<%for(int i =0;i <errors.size()-1; i++){%>
						<fmt:message bundle="${content}" key="<%=errors.get(i)%>" />
					<%} %>
				</span>
			</div>
		<%} %>
        
        <div id="div_sujA">
        
	        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help6" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
	        	<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
	        </span>
	        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
	        
	    	<h3><fmt:message bundle="${content}" key="interv.satitle" /></h3>
	        
	        <div class="corpo_coluna">
	            <label for="nome_sujA"><fmt:message bundle="${content}" key="interv.name" /><span class="obrigatorio">*</span></label><br />
	            <input name="nome_sujA" id="nome_sujA" size="80" value="<%=Apr.nullToEmpty(intervSujA.getNome()) %>" type="text" />
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	             <label for="nif_sujA"><fmt:message bundle="${content}" key="interv.nifnipc" /><%if(validacoes.isTransferenciaPropriedadeEspecial() && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo()) || !validacoes.isTransferenciaPropriedadeEspecial()){%><span class="obrigatorio">*</span><%}%></label><br />
	             <input name="nif_sujA" id="nif_sujA" value="<%=Apr.nullToEmpty(intervSujA.getNif()) %>" maxlength="25" type="text" onblur="javascript:copiaNIPCregisto('nif_sujA', 'numid_sujA', 'tipoid2_sujA');" onkeypress="return ValidateInput('integer',document.init,'nif_sujA','Nif do Sujeito Activo',0,9,0,true,event);" />
	        </div>
	        <div class="corpo_coluna">
	             <label for=""><fmt:message bundle="${content}" key="interv.minor" /><span class="obrigatorio">*</span></label><br />
	             <label class="checkbox1"><input <%if(("N").equals(intervSujA.getMaiorMenor())){%>checked="checked"<%} %> value="N" type="radio" name="sujeitomenor_sujA" class="radio" /><fmt:message bundle="${content}" key="interv.yes" /></label>
	        	 <label class="checkbox1"><input <%if(("M").equals(intervSujA.getMaiorMenor()) || intervSujA.getMaiorMenor()==null){%>checked="checked"<%} %> value="M" type="radio" name="sujeitomenor_sujA" class="radio" /><fmt:message bundle="${content}" key="interv.no" /></label>
	        </div>
	        
	        <div class="breakdotline1"></div>
	        
	        <div class="corpo_coluna">
				<label for="morada_sujA"><fmt:message bundle="${content}" key="interv.address" /><span class="obrigatorio">*</span></label><br />
	          	<input name="morada_sujA" id="morada_sujA" size="80" value="<%=Apr.nullToEmpty(intervSujA.getMorada()) %>" maxlength="240" type="text" />
	            <div class="exemplo"><fmt:message bundle="${content}" key="interv.addressexample" /></div>
	        </div>
	        
	        <div class="breakline1"></div>
	        
	      	<div class="corpo_coluna">
	      		<label for="codpostal4_sujA"><fmt:message bundle="${content}" key="interv.postalcode" /><span class="obrigatorio">*</span></label><br />
	          	<input size="3" name="codpostal4_sujA" id="codpostal4_sujA" value="<%=Apr.nullToEmpty(intervSujA.getCodigoPostal4()) %>" maxlength="4" type="text" 
	          		onblur="javascript:validaCodigoPostal('localidade_sujA','codpostal4_sujA','codpostal3_sujA');" onkeypress="return ValidateInput('integer',document.init,'codpostal4_sujA','Código Postal do Sujeito Activo',0,9,0,true,event);" />
				&nbsp;-
				<label for="codpostal3_sujA">&nbsp;</label>
				<input size="2" name="codpostal3_sujA" id="codpostal3_sujA" value="<%=Apr.nullToEmpty(intervSujA.getCodigoPostal3()) %>" maxlength="3" type="text" 
					onblur="javascript:validaCodigoPostal('localidade_sujA','codpostal4_sujA','codpostal3_sujA');" onkeypress="return ValidateInput('integer',document.init,'codpostal3_sujA','Código Postal do Sujeito Activo',0,9,0,true,event);" />
	        </div>
	        <div class="corpo_coluna">
	        	<label for="localidade_sujA"><fmt:message bundle="${content}" key="interv.city" /></label><br />
	            <input name="localidade_sujA" id="localidade_sujA" size="40" value="<%=Apr.nullToEmpty(intervSujA.getLocalidade()) %>" type="text" readonly="readonly" />
	        </div>
	        
	        <div class="breakdotline1"></div>
	        
	        <div class="corpo_coluna">
	            <table>
	                <tr>
	                    <td>
                                <label for="numid_sujA"><fmt:message bundle="${content}" key="interv.idnumber" /><%if(validacoes.isTransferenciaPropriedadeEspecial() && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo()) || !validacoes.isTransferenciaPropriedadeEspecial()){%><span class="obrigatorio">*</span><%}%></label>
	                        <div><input name="numid_sujA" id="numid_sujA" value="<%=Apr.nullToEmpty(intervSujA.getNumDocId()) %>" maxlength="15" type="text" onblur="javascript:validaNumId('A');" /></div>
	                    </td>
	                    <td>
	                        <fieldset class="noborderwidth1">
	                        <legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /><%if(validacoes.isTransferenciaPropriedadeEspecial() && Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo()) || !validacoes.isTransferenciaPropriedadeEspecial()){%><span class="obrigatorio">*</span><%}%></legend>
	                        <input <%if(intervSujA.getDocId()!=null && intervSujA.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipoid1_sujA" name="tipoid_sujA" value="0" class="radio" type="radio" onclick="javascript:validaNumId('A');getUnCheckedA()" />
	                        <label for="tipoid1_sujA"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
	                        <input <%if(intervSujA.getDocId()!=null && intervSujA.getDocId()==Constants.DOC_PC){%>checked="checked"<%}%> id="tipoid2_sujA" name="tipoid_sujA" value="1" class="radio" type="radio" onclick="javascript:validaNumId('A');getUnCheckedA()" />
	                        <label for="tipoid2_sujA"><fmt:message bundle="${content}" key="interv.docpcdesc" /></label>
	                        <input <%if(intervSujA.getDocId()!=null && intervSujA.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipoid3_sujA" name="tipoid_sujA" value="3" class="radio" type="radio" onclick="javascript:validaNumId('A');getCheckedA()" />
	                        <label for="tipoid3_sujA"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
	                        <select name="outroid_sujA" id="outroid_sujA" >
	                        	 <%=optionsA %>
	                        </select>
	                        </fieldset>
	                    </td>
	                </tr>
	            </table>
	        </div>
	                
	        <div class="breakline1"></div>
	        
	        <div id="certidaoonlineA" >
				 <label for="certidao1_sujA"><fmt:message bundle="${content}" key="interv.certidaoonline" /></label>
				 <br/>
				 <input name="certidao1_sujA" id="certidao1_sujA" type="text" value="<%if(intervSujA.getNumCertidao()!=null && intervSujA.getDocId()==Constants.DOC_PC) out.print(intervSujA.getNumCertidao().substring(0,4)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao1_sujA','Certidão Online',0,9,0,true,event);" />
				 -
				 <label for="certidao2_sujA">&nbsp;</label>
				 <input name="certidao2_sujA" id="certidao2_sujA" type="text" value="<%if(intervSujA.getNumCertidao()!=null && intervSujA.getDocId()==Constants.DOC_PC) out.print(intervSujA.getNumCertidao().substring(5,9)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao2_sujA','Certidão Online',0,9,0,true,event);" />
				 -
				 <label for="certidao3_sujA">&nbsp;</label>
				 <input name="certidao3_sujA" id="certidao3_sujA" type="text" value="<%if(intervSujA.getNumCertidao()!=null && intervSujA.getDocId()==Constants.DOC_PC) out.print(intervSujA.getNumCertidao().substring(10,14)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao3_sujA','Certidão Online',0,9,0,true,event);" />
		    	 <br class="break"/><br/>
		    </div>
		    
		    <div class="breakdotline1"></div>
	            
	        <div class="corpo_coluna">
                    <label for="email_sujA"><fmt:message bundle="${content}" key="interv.email" /><%if (!validacoes.isTransferenciaPropriedadeEspecial() && !validacoes.isTransferenciaPropriedadeALD()){%><span class="obrigatorio2">**</span><%}%></label><br />
	            <input name="email_sujA" id="email_sujA" size="20" value="<%=Apr.nullToEmpty(intervSujA.getEmail()) %>" type="text" maxlength="50" />
	        </div>
	        <div class="corpo_coluna">
	            <label for="telemovel_sujA"><fmt:message bundle="${content}" key="interv.mobilephone" /></label><br />
	            <input name="telemovel_sujA" id="telemovel_sujA" size="9" value="<%=Apr.nullToEmpty(intervSujA.getTelefone()) %>" type="text" maxlength="9" />
	        </div>
	                    
	        <div class="breakline2"></div>
        
        </div>
        
        <div id="div_sujP">
        
	        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help7" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
	        	<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
	        </span>
	        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
	        
	        <h3><fmt:message bundle="${content}" key="interv.sptitle" /></h3>
	        
	        <div class="corpo_coluna">
	            <label for="nome_sujP"><fmt:message bundle="${content}" key="interv.name" /><span class="obrigatorio">*</span></label><br />
	            <input name="nome_sujP" id="nome_sujP" size="80" value="<%=Apr.nullToEmpty(intervSujP.getNome()) %>" type="text" />
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	             <label for="nif_sujP"><fmt:message bundle="${content}" key="interv.nifnipc" /><span class="obrigatorio">*</span></label><br />
	             <input name="nif_sujP" id="nif_sujP" value="<%=Apr.nullToEmpty(intervSujP.getNif()) %>" maxlength="25" type="text" onblur="javascript:copiaNIPCregisto('nif_sujP', 'numid_sujP', 'tipoid2_sujP');"onkeypress="return ValidateInput('integer',document.init,'nif_sujP','Nif do Sujeito Passivo',0,9,0,true,event);" />
	        </div>
	        <div class="corpo_coluna">
	             <label for=""><fmt:message bundle="${content}" key="interv.minor" /><span class="obrigatorio">*</span></label><br />
	             <label class="checkbox1"><input <%if(("N").equals(intervSujP.getMaiorMenor())){%>checked="checked"<%} %> value="N" type="radio" name="sujeitomenor_sujP" class="radio" /><fmt:message bundle="${content}" key="interv.yes" /></label>
	        	 <label class="checkbox1"><input <%if(("M").equals(intervSujP.getMaiorMenor()) || intervSujP.getMaiorMenor()==null){%>checked="checked"<%} %> value="M" type="radio" name="sujeitomenor_sujP" class="radio" /><fmt:message bundle="${content}" key="interv.no" /></label>
	        </div>
	        
	        <div class="breakdotline1"></div>
	        
	        <div class="corpo_coluna">
				<label for="morada_sujP"><fmt:message bundle="${content}" key="interv.address" /><span class="obrigatorio">*</span></label><br />
	          	<input name="morada_sujP" id="morada_sujP" size="80" value="<%=Apr.nullToEmpty(intervSujP.getMorada()) %>" maxlength="240" type="text" />
	            <div class="exemplo"><fmt:message bundle="${content}" key="interv.addressexample" /></div>
	        </div>
	        
	        <div class="breakline1"></div>
	        
	      	<div class="corpo_coluna">
	      		<label for="codpostal4_sujP"><fmt:message bundle="${content}" key="interv.postalcode" /><span class="obrigatorio">*</span></label><br />
	          	<input size="3" id="codpostal4_sujP" name="codpostal4_sujP" value="<%=Apr.nullToEmpty(intervSujP.getCodigoPostal4()) %>" maxlength="4" type="text" 
	          		onblur="javascript:validaCodigoPostal('localidade_sujP','codpostal4_sujP','codpostal3_sujP');" onkeypress="return ValidateInput('integer',document.init,'codpostal4_sujP','Código Postal do Sujeito Passivo',0,9,0,true,event);" />
				&nbsp;-
				<label for="codpostal3_sujP">&nbsp;</label>
				<input size="2" id="codpostal3_sujP" name="codpostal3_sujP" value="<%=Apr.nullToEmpty(intervSujP.getCodigoPostal3()) %>" maxlength="3" type="text" 
					onblur="javascript:validaCodigoPostal('localidade_sujP','codpostal4_sujP','codpostal3_sujP');" onkeypress="return ValidateInput('integer',document.init,'codpostal3_sujP','Código Postal do Sujeito Passivo',0,9,0,true,event);" />
	        </div>
	        <div class="corpo_coluna">
	        	<label for="localidade_sujP"><fmt:message bundle="${content}" key="interv.city" /></label><br />
	            <input name="localidade_sujP" id="localidade_sujP" size="40" value="<%=Apr.nullToEmpty(intervSujP.getLocalidade()) %>" type="text" readonly="readonly" />
	        </div>
	        
	        <div class="breakdotline1"></div>
	        
	        <div class="corpo_coluna">
	            <table>
	                <tr>
	                    <td>
	                        <label for="numid_sujP"><fmt:message bundle="${content}" key="interv.idnumber" /><span class="obrigatorio">*</span></label>
	                        <div><input name="numid_sujP" id="numid_sujP" value="<%=Apr.nullToEmpty(intervSujP.getNumDocId()) %>" maxlength="15" type="text" onblur="javascript:validaNumId('P');" /></div>
	                    </td>
	                    <td>
	                        <fieldset class="noborderwidth1">
	                        <legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /><span class="obrigatorio">*</span></legend>
	                        <input <%if(intervSujP.getDocId()!=null && intervSujP.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipoid1_sujP" name="tipoid_sujP" value="0" class="radio" type="radio" onclick="javascript:validaNumId('P');getUnCheckedP()" />
	                        <label for="tipoid1_sujP"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
	                        <input <%if(intervSujP.getDocId()!=null && intervSujP.getDocId()==Constants.DOC_PC){%>checked="checked"<%}%> id="tipoid2_sujP" name="tipoid_sujP" value="1" class="radio" type="radio" onclick="javascript:validaNumId('P');getUnCheckedP()" />
	                        <label for="tipoid2_sujP"><fmt:message bundle="${content}" key="interv.docpcdesc" /></label>
	                        <input <%if(intervSujP.getDocId()!=null && intervSujP.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipoid3_sujP" name="tipoid_sujP" value="3" class="radio" type="radio" onclick="javascript:validaNumId('P');getCheckedP()" />
	                        <label for="tipoid3_sujP"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
	                        <select name="outroid_sujP" id="outroid_sujP" >
	                        	 <%=optionsP %>
	                        </select>
	                        </fieldset>
	                    </td>
	                </tr>
	            </table>
	        </div>
	        
			<div class="breakline1"></div>

	        <div id="certidaoonlineP" >
				 <label for="certidao1_sujP"><fmt:message bundle="${content}" key="interv.certidaoonline" /></label>
				 <br/>
				 <input name="certidao1_sujP" id="certidao1_sujP" type="text" value="<%if(intervSujP.getNumCertidao()!=null && intervSujP.getDocId()==Constants.DOC_PC) out.print(intervSujP.getNumCertidao().substring(0,4)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao1_sujP','Certidão Online',0,9,0,true,event);" />
				 -
				 <label for="certidao2_sujP">&nbsp;</label>
				 <input name="certidao2_sujP" id="certidao2_sujP" type="text" value="<%if(intervSujP.getNumCertidao()!=null && intervSujP.getDocId()==Constants.DOC_PC) out.print(intervSujP.getNumCertidao().substring(5,9)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao2_sujP','Certidão Online',0,9,0,true,event);" />
				 -
				 <label for="certidao3_sujP">&nbsp;</label>
				 <input name="certidao3_sujP" id="certidao3_sujP" type="text" value="<%if(intervSujP.getNumCertidao()!=null && intervSujP.getDocId()==Constants.DOC_PC) out.print(intervSujP.getNumCertidao().substring(10,14)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao3_sujP','Certidão Online',0,9,0,true,event);" />
		    	 <br class="break"/><br/>
		    </div>
	        
	        <div class="breakdotline1"></div>
	            
	        <div class="corpo_coluna">
	            <label for="email_sujP"><fmt:message bundle="${content}" key="interv.email" /><%if(validacoes.isTransferenciaPropriedadeEspecial() && Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){%><span class="obrigatorio">*</span><%}else{%><span class="obrigatorio2">**</span><%}%></label><br />
	            <input name="email_sujP" id="email_sujP" size="20" value="<%=Apr.nullToEmpty(intervSujP.getEmail()) %>" type="text" maxlength="50" />
	        </div>
	        <div class="corpo_coluna">
	            <label for="telemovel_sujP"><fmt:message bundle="${content}" key="interv.mobilephone" /></label><br />
	            <input name="telemovel_sujP" id="telemovel_sujP" size="9" value="<%=Apr.nullToEmpty(intervSujP.getTelefone()) %>" type="text" maxlength="9" />
	        </div>
	        
	        <div class="breakline2"></div>
        
        </div>
          
        <div id="div_sujL">
              
	        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help8" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
	        	<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
	        </span>
	        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->        
	                
	        <h3><fmt:message bundle="${content}" key="interv.sltitle" /></h3>
	        
	        <div class="corpo_coluna">
	            <label for="nome_sujL"><fmt:message bundle="${content}" key="interv.name" /><span class="obrigatorio">*</span></label><br />
	            <input name="nome_sujL" id="nome_sujL" size="80" value="<%=Apr.nullToEmpty(intervSujL.getNome()) %>" type="text" />
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	             <label for="nif_sujL"><fmt:message bundle="${content}" key="interv.nifnipc" /><span class="obrigatorio">*</span></label><br />
	             <input name="nif_sujL" id="nif_sujL" value="<%=Apr.nullToEmpty(intervSujL.getNif()) %>" maxlength="25" type="text" onblur="javascript:copiaNIPCregisto('nif_sujL', 'numid_sujL', 'tipoid2_sujL');" onkeypress="return ValidateInput('integer',document.init,'nif_sujL','Nif do Locatário',0,9,0,true,event);" />
	        </div>
	        <div class="corpo_coluna">
	             <label for=""><fmt:message bundle="${content}" key="interv.minor" /><span class="obrigatorio">*</span></label><br />
	             <label class="checkbox1"><input <%if(("N").equals(intervSujL.getMaiorMenor())){%>checked="checked"<%} %> value="N" type="radio" name="sujeitomenor_sujL" class="radio" /><fmt:message bundle="${content}" key="interv.yes" /></label>
	        	 <label class="checkbox1"><input <%if(("M").equals(intervSujL.getMaiorMenor()) || intervSujL.getMaiorMenor()==null){%>checked="checked"<%} %> value="M" type="radio" name="sujeitomenor_sujL" class="radio" /><fmt:message bundle="${content}" key="interv.no" /></label>
	        </div>
	        
	        <div class="breakdotline1"></div>
	        
	        <div class="corpo_coluna">
				<label for="morada_sujL"><fmt:message bundle="${content}" key="interv.address" /><span class="obrigatorio">*</span></label><br />
	          	<input name="morada_sujL" id="morada_sujL" size="80" value="<%=Apr.nullToEmpty(intervSujL.getMorada()) %>" maxlength="240" type="text" />
	            <div class="exemplo"><fmt:message bundle="${content}" key="interv.addressexample" /></div>
	        </div>
	        
	        <div class="breakline1"></div>
	        
	      	<div class="corpo_coluna">
	      		<label for="codpostal4_sujL"><fmt:message bundle="${content}" key="interv.postalcode" /><span class="obrigatorio">*</span></label><br />
	          	<input size="3" id="codpostal4_sujL" name="codpostal4_sujL" value="<%=Apr.nullToEmpty(intervSujL.getCodigoPostal4()) %>" maxlength="4" type="text" 
	          		onblur="javascript:validaCodigoPostal('localidade_sujL','codpostal4_sujL','codpostal3_sujL');" onkeypress="return ValidateInput('integer',document.init,'codpostal4_sujL','Código Postal do Locatário',0,9,0,true,event);" />
				&nbsp;-
				<label for="codpostal3_sujL">&nbsp;</label>
				<input size="2" id="codpostal3_sujL" name="codpostal3_sujL" value="<%=Apr.nullToEmpty(intervSujL.getCodigoPostal3()) %>" maxlength="3" type="text" 
					onblur="javascript:validaCodigoPostal('localidade_sujL','codpostal4_sujL','codpostal3_sujL');" onkeypress="return ValidateInput('integer',document.init,'codpostal3_sujL','Código Postal do Locatário',0,9,0,true,event);" />
	        </div>
	        <div class="corpo_coluna">
	        	<label for="localidade_sujL"><fmt:message bundle="${content}" key="interv.city" /></label><br />
	            <input name="localidade_sujL" id="localidade_sujL" size="40" value="<%=Apr.nullToEmpty(intervSujL.getLocalidade()) %>" type="text" readonly="readonly" />
	        </div>
	        
	        <div class="breakdotline1"></div>
	        
	        <div class="corpo_coluna">
	            <table>
	                <tr>
	                    <td>
	                        <label for="numid_sujL"><fmt:message bundle="${content}" key="interv.idnumber" /><span class="obrigatorio">*</span></label>
	                        <div><input name="numid_sujL" id="numid_sujL" value="<%=Apr.nullToEmpty(intervSujL.getNumDocId()) %>"  maxlength="15" type="text" onblur="javascript:validaNumId('L');" /></div>
	                    </td>
	                    <td>
	                        <fieldset class="noborderwidth1">
	                        <legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /><span class="obrigatorio">*</span></legend>
	                        <input <%if(intervSujL.getDocId()!=null && intervSujL.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipoid1_sujL" name="tipoid_sujL" value="0" class="radio" type="radio" onclick="javascript:validaNumId('L');" />
	                        <label for="tipoid1_sujL"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
	                        <input <%if(intervSujL.getDocId()!=null && intervSujL.getDocId()==Constants.DOC_PC){%>checked="checked"<%}%> id="tipoid2_sujL" name="tipoid_sujL" value="1" class="radio" type="radio" onclick="javascript:validaNumId('L');" />
	                        <label for="tipoid2_sujL"><fmt:message bundle="${content}" key="interv.docpcdesc" /></label>
	                        <input <%if(intervSujL.getDocId()!=null && intervSujL.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipoid3_sujL" name="tipoid_sujL" value="3" class="radio" type="radio" onclick="javascript:validaNumId('L');" />
	                        <label for="tipoid3_sujL"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
	                        <select name="outroid_sujL" id="outroid_sujL" >
	                        	 <%=optionsL %>
	                        </select>
	                        </fieldset>
	                    </td>
	                </tr>
	            </table>	            
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div id="certidaoonlineL" >
				 <label for="certidao1_sujL"><fmt:message bundle="${content}" key="interv.certidaoonline" /></label>
				 <br/>
				 <input name="certidao1_sujL" id="certidao1_sujL" type="text" value="<%if(intervSujL.getNumCertidao()!=null && intervSujL.getDocId()==Constants.DOC_PC) out.print(intervSujL.getNumCertidao().substring(0,4)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao1_sujL','Certidão Online',0,9,0,true,event);" />
				 -
				 <label for="certidao2_sujL">&nbsp;</label>
				 <input name="certidao2_sujL" id="certidao2_sujL" type="text" value="<%if(intervSujL.getNumCertidao()!=null && intervSujL.getDocId()==Constants.DOC_PC) out.print(intervSujL.getNumCertidao().substring(5,9)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao2_sujL','Certidão Online',0,9,0,true,event);" />
				 -
				 <label for="certidao3_sujL">&nbsp;</label>
				 <input name="certidao3_sujL" id="certidao3_sujL" type="text" value="<%if(intervSujL.getNumCertidao()!=null && intervSujL.getDocId()==Constants.DOC_PC) out.print(intervSujL.getNumCertidao().substring(10,14)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao3_sujL','Certidão Online',0,9,0,true,event);" />
		    	 <br class="break"/><br/>
		    </div>
	         
	        <div class="breakdotline1"></div>
	            
	        <div class="corpo_coluna">
	            <label for="email_sujL"><fmt:message bundle="${content}" key="interv.email" /><span class="obrigatorio2">**</span></label><br />
	            <input name="email_sujL" id="email_sujL" size="20" value="<%=Apr.nullToEmpty(intervSujL.getEmail()) %>" type="text" maxlength="50" />
	        </div>
	        <div class="corpo_coluna">
	            <label for="telemovel_sujL"><fmt:message bundle="${content}" key="interv.mobilephone" /></label><br />
	            <input name="telemovel_sujL" id="telemovel_sujL" size="9" value="<%=Apr.nullToEmpty(intervSujL.getTelefone()) %>" type="text" maxlength="9" />
	        </div>
	         
	        <div class="breakline2"></div>
	        
        </div>
          
        <div id="div_sujU">  
          
	        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help9" />', TITLE,'<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
	        	<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
	        </span>
	        <!--[if !IE]> ... BTN AJUDA End ... <![endif]--> 
	                
	        <h3><fmt:message bundle="${content}" key="interv.sutitle" /></h3>
	                
	        <div>
	            <label class="checkbox1"><input id="checkSujU" name="checkSujU" value="1" type="checkbox" class="radio" onclick="toggle_visibility('div_checkSujU');" <%if(intervSujU.getNome()==null){ %>checked="checked"<%} %> /><fmt:message bundle="${content}" key="interv.suconfirmation" /></label>
	        </div>
	        
	        <div id="div_checkSujU" class="hide">
	        
		        <div class="breakdotline1"></div>
		        
		        <div class="corpo_coluna">
		            <label for="nome_sujU"><fmt:message bundle="${content}" key="interv.name" /><span class="obrigatorio">*</span></label><br />
		            <input name="nome_sujU" id="nome_sujU" size="80" value="<%=Apr.nullToEmpty(intervSujU.getNome()) %>" type="text" />
		        </div>
		        
		        <div class="breakline1"></div>
		        
		        <div class="corpo_coluna">
		             <label for="nif_sujU"><fmt:message bundle="${content}" key="interv.nifnipc" /><span class="obrigatorio">*</span></label><br />
		             <input name="nif_sujU" id="nif_sujU" value="<%=Apr.nullToEmpty(intervSujU.getNif()) %>" maxlength="25" type="text" />
		        </div>
		        <div class="corpo_coluna">
		             <label for=""><fmt:message bundle="${content}" key="interv.minor" /><span class="obrigatorio">*</span></label><br />
		             <label class="checkbox1"><input <%if(("N").equals(intervSujU.getMaiorMenor())){%>checked="checked"<%} %> value="N" type="radio" name="sujeitomenor_sujU" class="radio" /><fmt:message bundle="${content}" key="interv.yes" /></label>
		        	 <label class="checkbox1"><input <%if(("M").equals(intervSujU.getMaiorMenor()) || intervSujU.getMaiorMenor()==null){%>checked="checked"<%} %> value="M" type="radio" name="sujeitomenor_sujU" class="radio" /><fmt:message bundle="${content}" key="interv.no" /></label>
		        </div>
		        
		        <div class="breakdotline1"></div>
		        
		        <div class="corpo_coluna">
					<label for="morada_sujU"><fmt:message bundle="${content}" key="interv.address" /><span class="obrigatorio">*</span></label><br />
		          	<input name="morada_sujU" id="morada_sujU" size="80" value="<%=Apr.nullToEmpty(intervSujU.getMorada()) %>" maxlength="240" type="text" />
		            <div class="exemplo"><fmt:message bundle="${content}" key="interv.addressexample" /></div>
		        </div>
		        
		        <div class="breakline1"></div>
		        
		      	<div class="corpo_coluna">
		      		<label for="codpostal4_sujU"><fmt:message bundle="${content}" key="interv.postalcode" /><span class="obrigatorio">*</span></label><br />
		          	<input size="3" id="codpostal4_sujU" name="codpostal4_sujU" value="<%=Apr.nullToEmpty(intervSujU.getCodigoPostal4()) %>" maxlength="4" type="text" 
		          		onblur="javascript:validaCodigoPostal('localidade_sujU','codpostal4_sujU','codpostal3_sujU');" onkeypress="return ValidateInput('integer',init,'codpostal4_sujU','Código Postal do Utilizador',0,9,0,true,event);" />
					&nbsp;-
					<label for="codpostal3_sujU">&nbsp;</label>
					<input size="2" id="codpostal3_sujU" name="codpostal3_sujU" value="<%=Apr.nullToEmpty(intervSujU.getCodigoPostal3()) %>" maxlength="3" type="text" 
						onblur="javascript:validaCodigoPostal('localidade_sujU','codpostal4_sujU','codpostal3_sujU');" onkeypress="return ValidateInput('integer',init,'codpostal3_sujU','Código Postal do Utilizador',0,9,0,true,event);" />
		        </div>
		        <div class="corpo_coluna">
		        	<label for="localidade_sujU"><fmt:message bundle="${content}" key="interv.city" /></label><br />
		            <input name="localidade_sujU" id="localidade_sujU" size="40" value="<%=Apr.nullToEmpty(intervSujU.getLocalidade()) %>" type="text" readonly="readonly" />
		        </div>
		        
		        <div class="breakdotline1"></div>
		        
		        <div class="corpo_coluna">
		            <table>
		                <tr>
		                    <td>
		                        <label for="numid_sujU"><fmt:message bundle="${content}" key="interv.idnumber" /><span class="obrigatorio">*</span></label>
		                        <div><input name="numid_sujU" id="numid_sujU" value="<%=Apr.nullToEmpty(intervSujU.getNumDocId()) %>" maxlength="15" type="text" onblur="javascript:validaBIregisto('tipoid1_sujU', 'numid_sujU');copiaNIFregisto('numid_sujU', 'tipoid2_sujU', 'nif_sujU');" /></div>
		                    </td>
		                    <td>
		                        <fieldset class="noborderwidth1">
		                        <legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /><span class="obrigatorio">*</span></legend>
		                        <input <%if(intervSujU.getDocId()!=null && intervSujU.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipoid1_sujU" name="tipoid_sujU" value="0" class="radio" type="radio" onclick="javascript:validaBIregisto('tipoid1_sujU', 'numid_sujU');" />
		                        <label for="tipoid1_sujU"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
		                        <input <%if(intervSujU.getDocId()!=null && intervSujU.getDocId()==Constants.DOC_PC){%>checked="checked"<%}%> id="tipoid2_sujU" name="tipoid_sujU" value="1" class="radio" type="radio" onclick="copiaNIFregisto('numid_sujU', 'tipoid2_sujU', 'nif_sujU');" />
		                        <label for="tipoid2_sujU"><fmt:message bundle="${content}" key="interv.docpcdesc" /></label>
		                        <input <%if(intervSujU.getDocId()!=null && intervSujU.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipoid3_sujU" name="tipoid_sujU" value="3" class="radio" type="radio" />
		                        <label for="tipoid3_sujU"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
		                        <select name="outroid_sujU" id="outroid_sujU" >
		                        	 <%=optionsU %>
		                        </select>
		                        </fieldset>
		                    </td>
		                </tr>
		            </table>
		        </div>
		        
		    </div>
		    
		</div>                
                
        <div class="breakline1"></div>
        <div class="breakdotline1"></div>
    
		<div class="text_right">
   			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
			<span class="go"><a href="CertificadosController?action=novoregisto1&requestTimestamp=<%= timestamp %>"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.back" />"  /> <fmt:message bundle="${content}" key="geral.back" /> </a></span>
			<span class="go"><a href="javascript:validaRegistoPedido2();" title="<fmt:message bundle="${content}" key="geral.continue" />"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></a></span>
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
		  		<li class="etapa"><span>2</span><fmt:message bundle="${content}" key="criacao.newrequeststep2" /></li>
                                                          <li><span>3</span><fmt:message bundle="${content}" key="criacao.newrequeststep3" /></li>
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

	function getUnCheckedA()
	{
	
	  document.init.outroid_sujA.disabled=true;
	  document.init.outroid_sujA.value='';
	  
	}
	
	function getCheckedA()
	{
		document.init.outroid_sujA.disabled=false;
	}
	
	function getUnCheckedP()
	{
	
	  document.init.outroid_sujP.disabled=true;
	  document.init.outroid_sujP.value='';
	  
	}
	
	function getCheckedP()
	{
		document.init.outroid_sujP.disabled=false;
	}

	p = new ValidacaoPedido(<%=valPedido %>);
	v = new ValidacaoRepresentantes(<%=valRepresentantes %>);
	i = new ValidacaoSujeitos(<%=valSujeitos %>);      
        
	setSujeitos(p, v, i);

	textFieldsDisabled();      
        
//--><!]]></script>
</form>
<%@include file='footer.jsp'%>