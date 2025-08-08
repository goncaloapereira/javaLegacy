<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ page import="autoonline.certificado.Certificado"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="application.properties.Constants"%>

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
	String representanteValue=(String)request.getAttribute("representanteValue");
	
	Certificado certificado = (Certificado)session.getAttribute("certificado");
	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedido");
	VoIntervenientes vendedor = (VoIntervenientes)session.getAttribute("vendedor");
	VoIntervenientes repVendedor = (VoIntervenientes)session.getAttribute("repVendedor");

	String optionsI = (String) request.getAttribute("optionsI");
	String optionsRI = (String) request.getAttribute("optionsRI");

%>
<%@include file='header.jsp'%>
<div class="corpo">
<form action="CertificadosController?action=novopedidoRT2&requestTimestamp=<%= timestamp %>" method="post" name="init">
	<div class="middle_2col">
		<input type="hidden" name="estadoPedido" id="estadoPedido" value="<%=(pedido.getEstado()==null)?"":pedido.getEstadoApr() %>" />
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
		<input type="hidden" name="qualidRequerente" id="qualidRequerente" value="<%=pedido.getQualidRev() %>" />
		<input type="hidden" name="transitorioPasso" id="transitorioPasso" value="2" />
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <fmt:message bundle="${content}" key="criacao.transitoriotitle" /> 
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1><fmt:message bundle="${content}" key="criacao.transitoriotitle" /></h1> 
		<p><span class="obrigatorio">*</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr" /></p>
		<p><span class="obrigatorio2">**</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr4" /></p>
		<p><span class="obrigatorio2">***</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr3" /></p>
		<p>&nbsp;</p>
		
		<% if(!mensagemErro.equals("")){ %>
			<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
			<div class="mensagem_aviso">
			<span class="obrigatorio">
				<fmt:message bundle="${content}" key="<%=mensagemErro%>" />
			</span>
			</div>
			<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br />
		<%} %>
		
		<h2>2- <fmt:message bundle="${content}" key="criacao.transitoriostep2" /></h2>
		<div id="detalhada">
			<h3><fmt:message bundle="${content}" key="interv.sellertitle" /></h3>
			<input <%if(representanteValue.equals("Y")){%>checked="checked"<%} %> id="representado" onclick="RTrepresentante(document.forms.init,'2')" name="representado" type="checkbox" value="" class="radio" /> 
			<label for="representado"><fmt:message bundle="${content}" key="interv.repsellertitledesc" /></label>
			<input id="representadoVValue" name="representadoVValue" type="hidden" value="<%=representanteValue %>" /> 
			<br class="break"/><br/>
			<div class="corpo_coluna">
            	<label for="nome_vendedor"><fmt:message bundle="${content}" key="interv.name" /> <span class="obrigatorio">*</span></label>
            	<br/>
                <input id="nome_vendedor" name="nome_vendedor" type="text" value="<%=Apr.nullToEmpty(vendedor.getNome()) %>" size="45" maxlength="160" />
            </div>
			<br class="break"/>
            <br/>
            <div class="corpo_coluna">
	            <table>
					<tr>
						<td>
			            	<label for="num_identificacaoV"><fmt:message bundle="${content}" key="interv.idnumber" /> <span class="obrigatorio2">**</span></label>
			                <div><input name="num_identificacaoV" id="num_identificacaoV" type="text" value="<%=Apr.nullToEmpty(vendedor.getNumDocId()) %>" maxlength="15" onblur="javascript:copiaNIF('V');validaBI('tipo_documentoV','num_identificacaoV');" /></div>
						</td>
						<td>
			                <fieldset class="noborderwidth1">
							<legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /> <span class="obrigatorio">*</span></legend>
			                <input <%if(vendedor.getDocId()!=null && vendedor.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipo_documentoVB" name="tipo_documentoV" type="radio" value="0" class="radio" onclick="javascript:CertidaoV();validaBI('tipo_documentoV','num_identificacaoV');" />
							<label for="tipo_documentoVB"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>                
							<input <%if(vendedor.getDocId()!=null && vendedor.getDocId()==Constants.DOC_PC){%>checked="checked"<%}%> id="tipo_documentoVC" name="tipo_documentoV" type="radio" value="1" class="radio" onclick="javascript:CertidaoV();" />
							<label for="tipo_documentoVC"><fmt:message bundle="${content}" key="interv.docpcdesc" /></label>
							<input <%if(vendedor.getDocId()!=null && vendedor.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipo_documentoVO" name="tipo_documentoV" type="radio" value="3" class="radio" onclick="javascript:CertidaoV();" />
							<label for="tipo_documentoVO"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
			  				<select name="outroV" id="outroV" onchange="javascript:changeComboValue('init','outroV','outroDescricaoV');">
							<%=optionsI%>
							</select>
							<label for="outroV">&nbsp;</label>
							<input type="hidden" id="outroDescricaoV" name="outroDescricaoV" value="<%=(vendedor.getDocId()!=null && vendedor.getDocId()==Constants.DOC_OUTRO)?vendedor.getOutroDocIdApr():"" %>" />
			            	</fieldset>
			            </td>
		            </tr>
	            </table> 
            </div>
            <br class="break"/>
            <br/>
            <div id="dataEmissao_Rev" <%if(("VR").equals(pedido.getQualidRev())){%>class="hide"<%}%>>
	            <div class="corpo_coluna">
					<label for="data_emissaoV"><fmt:message bundle="${content}" key="interv.emissiondate" /></label>
					<br/>
					<input name="data_emissaoV" id="data_emissaoV" type="text" value="<%=Apr.nullToEmptyDate(vendedor.getDataEmissao())%>" maxlength="10" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
					<img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('data_emissaoV'),event);"/>
				</div>
				<div class="corpo_coluna">
					<label for="entidade_emitenteV"><fmt:message bundle="${content}" key="interv.emissionentity" /></label>
					<br/>
					<input id="entidade_emitenteV" name="entidade_emitenteV" type="text" value="<%=Apr.nullToEmpty(vendedor.getEntidadeEmitente()) %>" size="50" maxlength="100" />
			    </div>
			 	<br class="break"/><br/>
			</div>
            <div class="corpo_coluna">
                <label for="nif"><fmt:message bundle="${content}" key="interv.nifnipc" /> <span class="obrigatorio2">**</span></label>
                <br/>
                <input onkeypress="return ValidateInput('integer',init,'nif','Nif do Vendedor',0,9,0,true,event);" name="nif" id="nif" type="text" value="<%=Apr.nullToEmpty(vendedor.getNif()) %>" maxlength="9" onblur="javascript:copiaNIF('V');" />
            </div>
            <br class="break"/>
            <br/>
            <div id="certidaoOnline" <%if(vendedor.getDocId()!=null && vendedor.getDocId()!=Constants.DOC_PC){%>class="hide"<%}%>>
				 <label for="certidao1V"><fmt:message bundle="${content}" key="interv.certidaoonline" /></label>
				 <br/>
				 <input onblur="javascript:validaCertidaoComercial('certidao1V','certidao2V','certidao3V');" onkeypress="return ValidateInput('integer',init,'certidao1V','Certidão Online (parte 1)',4,4,0,true,event);" name="certidao1V" id="certidao1V" type="text" value="<%if(vendedor.getNumCertidao()!=null) out.println(vendedor.getNumCertidao().substring(0,4)); %>" maxlength="4" size="4" />
				 -
				 <label for="certidao2V">&nbsp;</label>
				 <input onblur="javascript:validaCertidaoComercial('certidao1V','certidao2V','certidao3V');" onkeypress="return ValidateInput('integer',init,'certidao2V','Certidão Online (parte 2)',4,4,0,true,event);" name="certidao2V" id="certidao2V" type="text" value="<%if(vendedor.getNumCertidao()!=null) out.println(vendedor.getNumCertidao().substring(5,9)); %>" maxlength="4" size="4" />
				 -
				 <label for="certidao3V">&nbsp;</label>
				 <input onblur="javascript:validaCertidaoComercial('certidao1V','certidao2V','certidao3V');" onkeypress="return ValidateInput('integer',init,'certidao3V','Certidão Online (parte 3)',4,4,0,true,event);" name="certidao3V" id="certidao3V" type="text" value="<%if(vendedor.getNumCertidao()!=null) out.println(vendedor.getNumCertidao().substring(10,14)); %>" maxlength="4" size="4" />
		    	 <br class="break"/><br/>
		    </div>	
            <div class="corpo_coluna">
                <label for="moradaV"><fmt:message bundle="${content}" key="interv.address" /> <span class="obrigatorio2">**</span></label>
                <br/>
                <input id="moradaV" name="moradaV" type="text" value="<%=Apr.nullToEmpty(vendedor.getMorada()) %>" size="45" maxlength="240" />
				<div class="exemplo">Rua, Av., Lugar/N.º da porta de Lote/Andar, piso e lado</div>
            </div>
            <br class="break"/>
            <br/>
            <div class="corpo_coluna">
                <label for="cp4V"><fmt:message bundle="${content}" key="interv.postalcode" /> <span class="obrigatorio2">**</span></label>
                <br/>
                <input onblur="javascript:validaCodigoPostal('localidadeV','cp4V','cp3V');" onkeypress="return ValidateInput('integer',init,'cp4V','Código Postal do Vendedor',0,9,0,true,event);" name="cp4V" size="3" id="cp4V" type="text" value="<%=Apr.nullToEmpty(vendedor.getCodigoPostal4()) %>" maxlength="4" />
                  -
                <label for="cp3V">&nbsp;</label>
				<input onblur="javascript:validaCodigoPostal('localidadeV','cp4V','cp3V');" onkeypress="return ValidateInput('integer',init,'cp3V','Código Postal do Vendedor',0,9,0,true,event);" name="cp3V" size="2" id="cp3V" type="text" value="<%=Apr.nullToEmpty(vendedor.getCodigoPostal3()) %>" maxlength="3" />
			</div>
            <div class="corpo_coluna">
            	<label for="localidadeV"><fmt:message bundle="${content}" key="interv.city" /> <span class="obrigatorio2">**</span></label>
                <br/>
                <input name="localidadeV" id="localidadeV" type="text" value="<%=Apr.nullToEmpty(vendedor.getLocalidade()) %>" maxlength="50" />
            </div>
            <br class="break"/>
            <br/>
            <div class="corpo_coluna">
            	<label for="emailV"><fmt:message bundle="${content}" key="interv.email" /> <span class="obrigatorio2">***</span></label>
                <br/>
                <input name="emailV" id="emailV" type="text" value="<%=Apr.nullToEmpty(vendedor.getEmail()) %>" maxlength="50" />
            </div>
            <div class="corpo_coluna">
                <label for="telemovelV"><fmt:message bundle="${content}" key="interv.mobilephone" /></label>
                <br/>
                <input onkeypress="return ValidateInput('integer',init,'telemovelV','Telemóvel do Vendedor',0,9,0,true,event);" name="telemovelV" id="telemovelV" type="text" value="<%=Apr.nullToEmpty(vendedor.getTelefone()) %>" maxlength="9" />
            </div>
			<br class="break"/><br/> 
			<input <%if(("N").equals(vendedor.getMaiorMenor())){%>checked="checked"<%} %> id="menor" class="radio" type="checkbox" name="menor" value="N" />
		    <label for="menor"><fmt:message bundle="${content}" key="interv.single" /></label>
			<br class="break"/><br/>
			<div class="break"></div>
		</div>
		
		<div id="representante" <%if(representanteValue.equals("N")){%>class="hide"<%} %>>
			<h3><fmt:message bundle="${content}" key="interv.repsellertitle" /></h3>
			<%if(("C").equals(pedido.getQualidRev())){%>
				<input onclick="copiaRepresentante();" id="repAmbos" name="repAmbos" type="checkbox" value="Y" class="radio" /> 
				<label for="repAmbos"><fmt:message bundle="${content}" key="interv.samerepdesc" /></label>
				<br class="break"/><br/>
			<%}%>
			<div class="corpo_coluna">
				 <label for="nome_representante"><fmt:message bundle="${content}" key="interv.name" /> <span class="obrigatorio">*</span></label>
				 <br/>
				 <input id="nome_representante" name="nome_representante" type="text" value="<%=Apr.nullToEmpty(repVendedor.getNome()) %>" size="45" maxlength="200" />
			</div>			
			<br class="break"/><br/>
			<div class="corpo_coluna">
				<table>
					<tr>
						<td>
			              	<label for="num_identificacaoR"><fmt:message bundle="${content}" key="interv.idnumber" /> <span class="obrigatorio">*</span></label>
			              	<div><input name="num_identificacaoR" id="num_identificacaoR" type="text" value="<%=Apr.nullToEmpty(repVendedor.getNumDocId()) %>" maxlength="15" onblur="javascript:validaBI('tipo_documentoR','num_identificacaoR');" /></div>
						</td>
						<td>
			              	<fieldset class="noborderwidth1">
							<legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /> <span class="obrigatorio">*</span></legend>
			              	<input <%if(repVendedor.getDocId()!=null && repVendedor.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipo_documentoRB" name="tipo_documentoR" type="radio" value="0" class="radio" onclick="javascript:validaBI('tipo_documentoR','num_identificacaoR');" />
				       		<label for="tipo_documentoRB"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
							<input <%if(repVendedor.getDocId()!=null && repVendedor.getDocId()==Constants.DOC_CEDULA_PROF){%>checked="checked"<%}%> id="tipo_documentoRC" name="tipo_documentoR" type="radio" value="2" class="radio" />
					        <label for="tipo_documentoRC"><fmt:message bundle="${content}" key="interv.doccpdesc" /></label>
					        <input <%if(repVendedor.getDocId()!=null && repVendedor.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipo_documentoRO" name="tipo_documentoR" type="radio" value="3" class="radio" />
				            <label for="tipo_documentoRO"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
				             <select name="outroR" id="outroR" onchange="javascript:changeComboValue('init','outroR','outroDescricaoR');">
							<%=optionsRI %>
							</select>
							<label for="outroR">&nbsp;</label>
							<input type="hidden" id="outroDescricaoR" name="outroDescricaoR" value="<%=(repVendedor.getDocId()!=null && repVendedor.getDocId()==Constants.DOC_OUTRO)?repVendedor.getOutroDocIdApr():"" %>" />
			  				</fieldset>
			  			</td>
		  			</tr>
	  			</table>
  			</div>
		    <br class="break"/><br/>
		    <div class="corpo_coluna">
				<label for="data_emissaoRV"><fmt:message bundle="${content}" key="interv.emissiondate" /></label>
				<br/>
				<input name="data_emissaoRV" id="data_emissaoRV" type="text" value="<%=Apr.nullToEmptyDate(repVendedor.getDataEmissao())%>" maxlength="10" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
				<img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('data_emissaoRV'),event);"/>
			</div>
			<div class="corpo_coluna">
				<label for="entidade_emitenteRV"><fmt:message bundle="${content}" key="interv.emissionentity" /></label>
				<br/>
				<input id="entidade_emitenteRV" name="entidade_emitenteRV" type="text" value="<%=Apr.nullToEmpty(repVendedor.getEntidadeEmitente()) %>" size="50" maxlength="100" />
		    </div>
		 	<br class="break"/><br/> 
			<div class="corpo_coluna">
				 <label for="emailR"><fmt:message bundle="${content}" key="interv.email" /> <span class="obrigatorio">*</span></label>
				 <br/>
				 <input name="emailR" id="emailR" type="text" value="<%=Apr.nullToEmpty(repVendedor.getEmail()) %>" maxlength="50" />
			</div>
			<div class="corpo_coluna">
				 <label for="telemovelR"><fmt:message bundle="${content}" key="interv.mobilephone" /></label>
				 <br/>
				 <input onkeypress="return ValidateInput('integer',init,'telemovelR','Telemóvel do Representante do Vendedor',0,9,0,true,event);" name="telemovelR" id="telemovelR" type="text" value="<%=Apr.nullToEmpty(repVendedor.getTelefone()) %>" maxlength="9" />
			</div>	
			<br class="break"/><br/> 
			<div class="break"></div>
		</div>
		<br class="break"/>
		<div class="text_right">
			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
			<span class="go"><a href="CertificadosController?action=backnovopedidoRT&destino=1&requestTimestamp=<%= timestamp %>"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.back" />"  /> <fmt:message bundle="${content}" key="geral.back" /> </a></span>
			<span class="go">
				<span onclick="javascript:RTvalidatePP2();" onkeypress="javascript:RTvalidatePP2();" title="<fmt:message bundle="${content}" key="geral.continue" />"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></span>
			</span>
		</div>
	</div>
		
		
	<div class="right">
		<a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
		<div class="Heading_caixa2">
			<h2><fmt:message bundle="${content}" key="geral.steps" /></h2>
		</div>
		<div class="corpo_caixa">
			<ul class="etapas">
				<li><span>1</span><fmt:message bundle="${content}" key="criacao.transitoriostep1" /></li>
			  	<li class="etapa"><span>2</span><fmt:message bundle="${content}" key="criacao.transitoriostep2" /></li>
			  	<li><span>3</span><fmt:message bundle="${content}" key="criacao.transitoriostep3" /></li>
				<li><span>4</span><fmt:message bundle="${content}" key="criacao.transitoriostep4" /></li>
			  	<li><span>5</span><fmt:message bundle="${content}" key="criacao.transitoriostep5" /></li>
			</ul>
	  	</div>
	 </div>
</form>
</div>
<script type="text/javascript"><!--//--><![CDATA[//><!--
	//Change language for calendar
	scwLanguage = '<%= session.getAttribute("language") %>';
	
	preencheReq(document.forms.init,'2');
	makeReadOnlyPP2();
//--><!]]></script>
<%@include file='footer.jsp'%>