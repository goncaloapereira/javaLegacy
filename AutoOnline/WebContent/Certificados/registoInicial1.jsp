<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="application.properties.Constants"%> 
<%@page import="autoonline.certificado.Certificado"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="java.util.ArrayList"%>
<%@page import="novabase.itij.autoonline.dwr.Remote"%>
<%@page import="java.net.URLEncoder"%>
<%  
    String timestamp = "";
    if (request.getParameter("requestTimestamp") == null) {
        timestamp = (String) request.getAttribute("requestTimestamp");
    }else{
        timestamp = (String) request.getParameter("requestTimestamp");
    }

    AppProperties props = new AppProperties();

    String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
    ArrayList<String> errors=(request.getAttribute("errors")==null)?new ArrayList<String>():(ArrayList<String>)request.getAttribute("errors");
    Certificado certificado = (Certificado)session.getAttribute("certificado");
    
	ArrayList<String> matriculas = (ArrayList<String>)session.getAttribute("mats");
    String mats = (String)request.getParameter("mats");

    VoIntervenientes intervSujA = (VoIntervenientes) session.getAttribute("intervSujA");
    VoIntervenientes intervRepA = (VoIntervenientes) session.getAttribute("intervRepA");

    String optionsSujA = (String) request.getAttribute("optionsSujA");
    String optionsRepA = (String) request.getAttribute("optionsRepA");

%>
<%@include file='header.jsp'%>
<% if(mats == null) { %>
	<form action="CertificadosController?action=registoinicial1&requestTimestamp=<%= timestamp%>" method="post" name="init">
<%} else {  %>
	<form action="CertificadosController?action=registoinicial1&requestTimestamp=<%= timestamp%>&mats=<%=URLEncoder.encode(mats, "UTF-8")%>" method="post" name="init">
<% }%>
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
		<input type="hidden" name="continuar" id="continuar" value="2" />
		
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <fmt:message bundle="${content}" key="criacao.newrequest" /> <strong>(<fmt:message bundle="${content}" key="pedido.pregistoinicial" />)</strong>
  		</div>
		
<!-- include start --> 
	<div class="bluestyle">
				
		<h2>1- <fmt:message bundle="${content}" key="criacao.registoinicialstep1" /></h2>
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
					
					<%for(int i =0;i <errors.size(); i++){%>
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
	             <label for="nif_sujA"><fmt:message bundle="${content}" key="interv.nifnipc" /><span class="obrigatorio">*</span></label><br />
	             <input name="nif_sujA" id="nif_sujA" value="<%=Apr.nullToEmpty(intervSujA.getNif()) %>" maxlength="25" type="text" onblur="javascript:copiaNIPCregisto('nif_sujA', 'numid_sujA', 'tipoid2_sujA');"onkeypress="return ValidateInput('integer',document.init,'nif_sujA','Nif do Sujeito Activo',0,9,0,true,event);" />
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
	                        <label for="numid_sujA"><fmt:message bundle="${content}" key="interv.idnumber" /><span class="obrigatorio">*</span></label>
	                        <div><input name="numid_sujA" id="numid_sujA" value="<%=Apr.nullToEmpty(intervSujA.getNumDocId()) %>" maxlength="15" type="text" onblur="javascript:validaNumId('A');" /></div>
	                    </td>
	                    <td>
	                        <fieldset class="noborderwidth1">
	                        <legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /><span class="obrigatorio">*</span></legend>
	                        <input <%if(intervSujA.getDocId()!=null && intervSujA.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipoid1_sujA" name="tipoid_sujA" value="0" class="radio" type="radio" onclick="javascript:validaNumId('A');" />
	                        <label for="tipoid1_sujA"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
	                        <input <%if(intervSujA.getDocId()!=null && intervSujA.getDocId()==Constants.DOC_PC){%>checked="checked"<%}%> id="tipoid2_sujA" name="tipoid_sujA" value="1" class="radio" type="radio" onclick="javascript:validaNumId('A');" />
	                        <label for="tipoid2_sujA"><fmt:message bundle="${content}" key="interv.docpcdesc" /></label>
	                        <input <%if(intervSujA.getDocId()!=null && intervSujA.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipoid3_sujA" name="tipoid_sujA" value="3" class="radio" type="radio" onclick="javascript:validaNumId('A');" />
	                        <label for="tipoid3_sujA"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
	                        <select name="outroid_sujA" id="outroid_sujA" >
	                        	 <%=optionsSujA %>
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
				 <input name="certidao1_sujA" id="certidao1_sujA" type="text" value="<%if(intervSujA.getNumCertidao()!=null) out.println(intervSujA.getNumCertidao().substring(0,4)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao1_sujA','Certidão Online',0,9,0,true,event);" />
				 -
				 <label for="certidao2_sujA">&nbsp;</label>
				 <input name="certidao2_sujA" id="certidao2_sujA" type="text" value="<%if(intervSujA.getNumCertidao()!=null) out.println(intervSujA.getNumCertidao().substring(5,9)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao2_sujA','Certidão Online',0,9,0,true,event);" />
				 -
				 <label for="certidao3_sujA">&nbsp;</label>
				 <input name="certidao3_sujA" id="certidao3_sujA" type="text" value="<%if(intervSujA.getNumCertidao()!=null) out.println(intervSujA.getNumCertidao().substring(10,14)); %>" maxlength="4" size="4" onkeypress="return ValidateInput('integer',document.init,'certidao3_sujA','Certidão Online',0,9,0,true,event);" />
		    	 <br class="break"/><br/>
		    </div>
		    
		    <div class="breakdotline1"></div>
	            
	        <div class="corpo_coluna">
	            <label for="email_sujA"><fmt:message bundle="${content}" key="interv.email" /><span class="obrigatorio2">**</span></label><br />
	            <input name="email_sujA" id="email_sujA" size="20" value="<%=Apr.nullToEmpty(intervSujA.getEmail()) %>" type="text" maxlength="50" />
	        </div>
	        <div class="corpo_coluna">
	            <label for="telemovel_sujA"><fmt:message bundle="${content}" key="interv.mobilephone" /></label><br />
	            <input name="telemovel_sujA" id="telemovel_sujA" size="9" value="<%=Apr.nullToEmpty(intervSujA.getTelefone()) %>" type="text" maxlength="9" />
	        </div>
	                    
	    </div>
		
		
		<div class="breakline2"></div>
           
        <div id="div_repA" class="hide">   
                
	        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
	   		<span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help3" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, true, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)">
	   			<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
	   		</span>
	  		<!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
	       
	       	<h3><fmt:message bundle="${content}" key="interv.repsatitle" /></h3>
	       	
	       	<div class="corpo_coluna">
		       	<label class="checkbox1"><input id="checkRepSujA" name="checkRepSujA" value="1" type="checkbox" class="radio" disabled="disabled" checked="checked" /><fmt:message bundle="${content}" key="interv.repsatitledesc" /></label>
		    </div>
	        
        	<div class="breakdotline1"></div>
        	<div class="breakline1"></div> 
        	
        	<div class="corpo_coluna">
	            <label class="checkbox1"><input id="checkConfirmoSujA" name="checkConfirmoSujA" value="1" type="checkbox" class="radio" disabled="disabled" checked="checked" /><fmt:message bundle="${content}" key="interv.repsaconfirmation" /></label>
	        </div>
            
            <div class="breakline2"></div>          
            
            <div class="corpo_coluna">
                <label for="nome_repA"><fmt:message bundle="${content}" key="interv.name" /><span class="obrigatorio">*</span></label><br />
                <input name="nome_repA" id="nome_repA" size="80" value="<%=Apr.nullToEmpty(intervRepA.getNome()) %>" type="text" />
            </div>
            
            <div class="breakdotline1"></div>
                        
            <div class="corpo_coluna">
                <table>
                    <tr>
                        <td>
                            <label for="numid_repA"><fmt:message bundle="${content}" key="interv.idnumber" /><span class="obrigatorio">*</span></label>
                            <div><input name="numid_repA" id="numid_repA" value="<%=Apr.nullToEmpty(intervRepA.getNumDocId()) %>" maxlength="15" type="text" /></div>
                        </td>
                        <td>
                            <fieldset class="noborderwidth1">
                            <legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /><span class="obrigatorio">*</span></legend>
                            <input <%if(intervRepA.getDocId()!=null && intervRepA.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipoid1_repA" name="tipoid_repA" value="0" class="radio" type="radio" />
                            <label for="tipoid1_repA"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
                            <input <%if(intervRepA.getDocId()!=null && intervRepA.getDocId()==Constants.DOC_CEDULA_PROF){%>checked="checked"<%}%> id="tipoid2_repA" name="tipoid_repA" value="2" class="radio" type="radio" />
                            <label for="tipoid2_repA"><fmt:message bundle="${content}" key="interv.doccpdesc" /></label>
                            <input <%if(intervRepA.getDocId()!=null && intervRepA.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipoid3_repA" name="tipoid_repA" value="3" class="radio" type="radio" />
                            <label for="tipoid3_repA"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
                            <select name="outroid_repA" id="outroid_repA" >
                                <%=optionsRepA %>
                            </select>
                            </fieldset>
                        </td>
                    </tr>
                </table>
            </div>
            
            <div class="breakline1"></div>
            
            <div class="corpo_coluna">
	             <label for="DataEmissao_repA"><fmt:message bundle="${content}" key="interv.emissiondate" /></label><br />
	             <input name="DataEmissao_repA" size="15" id="DataEmissao_repA" value="<%=Apr.nullToEmptyDate(intervRepA.getDataEmissao()) %>" type="text" />
	             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('DataEmissao_repA'),event);" />
	        </div>
	        <div class="corpo_coluna">
                <label for="entidade_repA"><fmt:message bundle="${content}" key="interv.emissionentity" /></label><br />
                <input name="entidade_repA" id="entidade_repA" size="50" value="<%=Apr.nullToEmpty(intervRepA.getEntidadeEmitente()) %>" type="text" />
            </div>
            
            <div class="breakdotline1"></div>
            
            <div class="corpo_coluna">
                <label for="email_repA"><fmt:message bundle="${content}" key="interv.email" /><span class="obrigatorio">*</span></label><br />
                <input name="email_repA" id="email_repA" size="20" value="<%=Apr.nullToEmpty(intervRepA.getEmail()) %>" type="text" maxlength="50" />
            </div>
            <div class="corpo_coluna">
                <label for="telemovel_repA"><fmt:message bundle="${content}" key="interv.mobilephone" /></label><br />
                <input name="telemovel_repA" id="telemovel_repA" size="9" value="<%=Apr.nullToEmpty(intervRepA.getTelefone()) %>" type="text" maxlength="9" />
            </div>

		</div>		
		
		<div class="breakline1"></div>
        <div class="breakdotline1"></div>
		
		<div class="text_right">
   			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
   			<span class="go"><a href="javascript:validaEmail();"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></a></span>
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
		  		<li class="etapa"><span>1</span><fmt:message bundle="${content}" key="criacao.registoinicialstep1" /></li>
		  		<li><span>2</span><fmt:message bundle="${content}" key="criacao.registoinicialstep2" /></li>
		  		<li><span>3</span><fmt:message bundle="${content}" key="criacao.registoinicialstep3" /></li>
		  		<li><span>4</span><fmt:message bundle="${content}" key="criacao.registoinicialstep4" /></li>
			</ul>
	  	</div>
	</div>
</div>
<script type="text/javascript"><!--//--><![CDATA[//><!--	
	//Change language for calendar
	scwLanguage = '<%= session.getAttribute("language") %>';

	preencheIntervenientes();	
//--><!]]></script>
</form>
<%@include file='footer.jsp'%>