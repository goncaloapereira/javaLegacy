<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="autoonline.certificado.Certificado"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>

<%  
	String timestamp = "";
	if (request.getParameter("requestTimestamp") == null) {
	    timestamp = (String) request.getAttribute("requestTimestamp");
	    //System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));
	}else{
	    timestamp = (String) request.getParameter("requestTimestamp");
	    //System.out.println("foi buscar ao parameter="+request.getParameter("requestTimestamp"));
	}

	String aux="";
	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
	String representanteValue=(String)request.getAttribute("representanteValue");
	
	Certificado certificado = (Certificado)session.getAttribute("certificado");
	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedido");
	VoIntervenientes comprador = (VoIntervenientes)session.getAttribute("comprador");
	VoIntervenientes repComprador = (VoIntervenientes)session.getAttribute("repComprador");
		
	String optionsI = (String) request.getAttribute("optionsI");
	String optionsRI = (String) request.getAttribute("optionsRI");
%>
<%@include file='header.jsp'%>
<div class="corpo">
<form action="CertificadosController?action=novopedidoRT1&requestTimestamp=<%= timestamp %>" method="post" name="init">
	<div class="middle_2col">
		<input type="hidden" name="estadoPedido" id="estadoPedido" value="<%=(pedido.getEstado()==null)?"":pedido.getEstadoApr() %>" />
		<input type="hidden" name="hidden_matricula" id="hidden_matricula" value="<%=pedido.getMatricula() %>" />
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
		<input type="hidden" name="regimeTransitorio" id="regimeTransitorio" value="S" />
		<input type="hidden" name="transitorioPasso" id="transitorioPasso" value="1" />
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
		
		<div>
			<h2><fmt:message bundle="${content}" key="interv.qualreqtitle" /> <span class="obrigatorio">*</span></h2>
			<div class="corpo_coluna">
				<fieldset class="noborderwidth1">
				<legend class="legend1"></legend>
				<input onclick="javascript:preencheReq(document.forms.init, '1', '1')" class="radio" name="qualidRequerente" type="radio" value="C" id="qualidRequerenteC" <%if(("C").equals(pedido.getQualidRev())){%>checked="checked"<%}%> />
				<label for="qualidRequerenteC"><fmt:message bundle="${content}" key="interv.buyertitle" /></label>
				<input onclick="javascript:preencheReq(document.forms.init, '1', '1')" class="radio" name="qualidRequerente" type="radio" value="V" id="qualidRequerenteV" <%if(("V").equals(pedido.getQualidRev())){%>checked="checked"<%}%> />
				<label for="qualidRequerenteV"><fmt:message bundle="${content}" key="interv.sellertitle" /></label>
				</fieldset>		
			</div>	
			<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		</div>
		
		<h2>1- <fmt:message bundle="${content}" key="criacao.transitoriostep1" /></h2>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<h3><fmt:message bundle="${content}" key="pedido.transaction" /></h3>
		<div class="corpo_coluna">
			<label for="data_negocio"><fmt:message bundle="${content}" key="pedido.datesale" /> <span class="obrigatorio">*</span></label>
			<br/>
			<input name="data_negocio" id="data_negocio" type="text" value="<%=Apr.nullToEmptyDate(pedido.getDataNegocio()) %>" maxlength="10" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
			<img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('data_negocio'),event);"/>
		</div>
		<br class="break"/><br/>
		<!-- <div class="corpo_coluna">
			<input id="urgente" name="urgente" type="checkbox" value="S" class="radio" <%//if(pedido.getUrgente().equals("S")){%>checked<%//}%> /> 
			<label for="urgente">Carácter Urgente</label>
			<div class="exemplo">NOTA: Paga o emolumento em dobro e deve levantar o certificado de matrícula na Imprensa Nacional Casa da Moeda de Lisboa</div>
		</div> 
		<br class="break"/><br/> -->
		<div class="break"></div>
		<h3><fmt:message bundle="${content}" key="vd.veiculo" /></h3>
		<div class="corpo_coluna">
			<fieldset class="noborderwidth1">
			<legend class="legend1"><fmt:message bundle="${content}" key="vd.tipo" /> <span class="obrigatorio">*</span></legend>
			<input class="radio" name="tipo" type="radio" value="A" id="tipoA" <%if(("A").equals(pedido.getTipoVeiculo())){%>checked="checked"<%}%> />
			<label for="tipoA"><fmt:message bundle="${content}" key="vd.veiculo" /></label>		
			<input class="radio" name="tipo" type="radio" value="R" id="tipoB" <%if(("R").equals(pedido.getTipoVeiculo())){%>checked="checked"<%}%> />
			<label for="tipoB"><fmt:message bundle="${content}" key="vd.reboque" /></label>
			</fieldset>	
		</div>
			<br class="break"/><br/> 
		    <div class="corpo_coluna">
				<label for="matricula"><fmt:message bundle="${content}" key="vd.matricula" /> <span class="obrigatorio">*</span></label>
				<br/>
				<input name="matricula" id="matricula" size="8" type="text" value="<%=Apr.nullToEmpty(pedido.getMatricula())%>" maxlength="8" onblur="javascript:validaMatricula('<%=Constants.ACTO_COMPRAVENDA %>','<%=Constants.REVENDEDOR_NENHUM %>',true,'<%= timestamp %>');" />
				<div class="exemplo">XX-XX-XX </div>
			</div>
			<br class="break"/><br/>
			<div class="corpo_coluna">
				 <label for="marca"><fmt:message bundle="${content}" key="vd.marca" /></label>
				 <br/>
				 <input readonly="readonly" name="marca" id="marca" type="text" value="<%=Apr.nullToEmpty(pedido.getMarca()) %>" maxlength="25" />
		    </div>
			<div class="corpo_coluna">
				 <label for="quadro"><fmt:message bundle="${content}" key="vd.quadro" /></label>
				 <br/>
				 <input readonly="readonly" name="quadro" size="25" id="quadro" type="text" value="<%=Apr.nullToEmpty(pedido.getNumQuadro()) %>" />
		 	</div>
		    <br class="break"/><br/>
			<div class="break"></div>
			<h3><fmt:message bundle="${content}" key="interv.buyertitle" /></h3>
			<% 	if(!(certificado.getTipo().equals("C") || certificado.getTipo().equals("R")) && ("C").equals(pedido.getQualidRev())){
					aux=" disabled=\"disabled\" "; 
				}
			%>
			<input id="representadoC" name="representadoC" type="checkbox" <%=aux%><%if(representanteValue.equals("Y")){%> checked="checked" <%}%> onclick="RTrepresentante(document.forms.init,'1')" value="R" class="radio" /> 
			<label for="representadoC"><fmt:message bundle="${content}" key="interv.repbuyertitledesc" /></label>
			<input id="representadoCValue" name="representadoCValue" type="hidden" value="<%=representanteValue %>" /> 
			<br class="break"/><br/>			
			<div class="corpo_coluna">
				<label for="nome_comprador"><fmt:message bundle="${content}" key="interv.name" /> <span class="obrigatorio">*</span></label>
				<br/>
				<input id="nome_comprador" name="nome_comprador" type="text" value="<%=Apr.nullToEmpty(comprador.getNome()) %>" size="45" maxlength="160" />
		    </div>
		 	<br class="break"/>
			<br/>
			<div class="corpo_coluna">
				<table>
					<tr>
						<td>
			              	<label for="num_identificacaoC"><fmt:message bundle="${content}" key="interv.idnumber" /> <span class="obrigatorio2">**</span></label>
			              	<div><input name="num_identificacaoC" id="num_identificacaoC" type="text" value="<%=Apr.nullToEmpty(comprador.getNumDocId()) %>" maxlength="15" onblur="javascript:copiaNIF('C');validaBI('tipo_documentoC','num_identificacaoC');" /></div>
						</td>
						<td>
							<fieldset class="noborderwidth1">
							<legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /> <span class="obrigatorio2">**</span></legend>
			              	<input <%if(comprador.getDocId()!=null && comprador.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipo_documentoCB" name="tipo_documentoC" type="radio" value="0" class="radio" onclick="javascript:CertidaoC();validaBI('tipo_documentoC','num_identificacaoC');" />
				       		<label for="tipo_documentoCB"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
							<input <%if(comprador.getDocId()!=null && comprador.getDocId()==Constants.DOC_PC){%>checked="checked"<%}%> id="tipo_documentoCC" name="tipo_documentoC" type="radio" value="1" class="radio" onclick="javascript:CertidaoC();" />
					        <label for="tipo_documentoCC"><fmt:message bundle="${content}" key="interv.docpcdesc" /></label>
			  				<input <%if(comprador.getDocId()!=null && comprador.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipo_documentoCO" name="tipo_documentoC" type="radio" value="3" class="radio" onclick="javascript:CertidaoC();" />
					       	<label for="tipo_documentoCO"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
			  				<select name="outroC" id="outroC" onchange="javascript:changeComboValue('init','outroC','outroDescricaoC');">
							<%=optionsI %>
							</select>
							<label for="outroC">&nbsp;</label>
							</fieldset>
						</td>
					</tr>
				</table>
            </div>
		    <br class="break"/><br/> 
		    <div id="dataEmissao_Rev" <%if(("CR").equals(pedido.getQualidRev())){%>class="hide"<%}%>>
			    <div class="corpo_coluna">
					<label for="data_emissaoC"><fmt:message bundle="${content}" key="interv.emissiondate" /></label>
					<br/>
					<input name="data_emissaoC" id="data_emissaoC" type="text" value="<%=Apr.nullToEmptyDate(comprador.getDataEmissao())%>" maxlength="10" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
					<img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('data_emissaoC'),event);"/>
				</div>
				<div class="corpo_coluna">
					<label for="entidade_emitenteC"><fmt:message bundle="${content}" key="interv.emissionentity" /></label>
					<br/>
					<input id="entidade_emitenteC" name="entidade_emitenteC" type="text" value="<%=Apr.nullToEmpty(comprador.getEntidadeEmitente()) %>" size="50" maxlength="100" />
			    </div>
			 	<br class="break"/><br/>
			</div>
		    <div class="corpo_coluna">
				 <label for="nif"><fmt:message bundle="${content}" key="interv.nifnipc" /> <span class="obrigatorio2">**</span></label>
				 <br/>
				 <input onkeypress="return ValidateInput('integer',init,'nif','Nif do Comprador',0,9,0,true,event);" name="nif" id="nif" type="text" value="<%=Apr.nullToEmpty(comprador.getNif()) %>" maxlength="9" onblur="javascript:copiaNIF('C');" />
		    </div>		 
			<br class="break"/><br/> 
			
			<div id="certidaoOnline" <%if(comprador.getDocId()!=null && comprador.getDocId()!=Constants.DOC_PC){%>class="hide"<%}%>>
				 <label for="certidao1"><fmt:message bundle="${content}" key="interv.certidaoonline" /></label>
				 <br/>
				 <input onblur="javascript:validaCertidaoComercial('certidao1','certidao2','certidao3');" onkeypress="return ValidateInput('integer',init,'certidao1','Certidão Online (parte 1)',4,4,0,true,event);" name="certidao1" id="certidao1" type="text" value="<%if(comprador.getNumCertidao()!=null) out.println(comprador.getNumCertidao().substring(0,4)); %>" maxlength="4" size="4" />
				 -
				 <label for="certidao2">&nbsp;</label>
				 <input onblur="javascript:validaCertidaoComercial('certidao1','certidao2','certidao3');" onkeypress="return ValidateInput('integer',init,'certidao2','Certidão Online (parte 2)',4,4,0,true,event);" name="certidao2" id="certidao2" type="text" value="<%if(comprador.getNumCertidao()!=null) out.println(comprador.getNumCertidao().substring(5,9)); %>" maxlength="4" size="4" />
				 -
				 <label for="certidao3">&nbsp;</label>
				 <input onblur="javascript:validaCertidaoComercial('certidao1','certidao2','certidao3');" onkeypress="return ValidateInput('integer',init,'certidao3','Certidão Online (parte 3)',4,4,0,true,event);" name="certidao3" id="certidao3" type="text" value="<%if(comprador.getNumCertidao()!=null) out.println(comprador.getNumCertidao().substring(10,14)); %>" maxlength="4" size="4" />
		    	 <br class="break"/><br/>
		    </div>		 
						
		    <div class="corpo_coluna">
				 <label for="moradaC"><fmt:message bundle="${content}" key="interv.address" /> <span class="obrigatorio2">**</span></label>
				 <br/>
				 <input id="moradaC" name="moradaC" type="text" value="<%=Apr.nullToEmpty(comprador.getMorada()) %>" size="45" maxlength="240" />
				 <div class="exemplo">Rua, Av., Lugar/N.º da porta de Lote/Andar, piso e lado</div>
		    </div>
			<br class="break"/><br/> 
		    <div class="corpo_coluna">
				 <label for="cp4C"><fmt:message bundle="${content}" key="interv.postalcode" /> <span class="obrigatorio2">**</span></label>
				 <br/>
				 <input onblur="javascript:validaCodigoPostal('localidadeC','cp4C','cp3C');" onkeypress="return ValidateInput('integer',init,'cp4C','Código Postal do Comprador',0,9,0,true,event);" name="cp4C" size="3" id="cp4C" type="text" value="<%=Apr.nullToEmpty(comprador.getCodigoPostal4()) %>" maxlength="4" />
				 -
				 <label for="cp3C">&nbsp;</label>
		         <input onblur="javascript:validaCodigoPostal('localidadeC','cp4C','cp3C');" onkeypress="return ValidateInput('integer',init,'cp3C','Código Postal do Comprador',0,9,0,true,event);" name="cp3C" size="2" id="cp3C" type="text" value="<%=Apr.nullToEmpty(comprador.getCodigoPostal3()) %>" maxlength="3" />
		    </div>		 
		    <div class="corpo_coluna">
               <label for="localidadeC"><fmt:message bundle="${content}" key="interv.city" /> <span class="obrigatorio2">**</span></label>
               <br/>
               <input name="localidadeC" id="localidadeC" type="text" value="<%=Apr.nullToEmpty(comprador.getLocalidade()) %>" maxlength="50" readonly="readonly" />
            </div>
			<br class="break"/><br/> 
		    <div class="corpo_coluna">
				 <label for="emailC"><fmt:message bundle="${content}" key="interv.email" /> <span class="obrigatorio2">***</span></label>
				 <br/>
				 <input name="emailC" id="emailC" type="text" value="<%=Apr.nullToEmpty(comprador.getEmail()) %>" maxlength="50" />
		    </div>		 
		    <div class="corpo_coluna">
               <label for="telemovelC"><fmt:message bundle="${content}" key="interv.mobilephone" /></label>
               <br/>
               <input onkeypress="return ValidateInput('integer',init,'telemovelC','Telemóvel do Comprador',0,9,0,true,event);" name="telemovelC" id="telemovelC" type="text" value="<%=Apr.nullToEmpty(comprador.getTelefone()) %>" maxlength="9" />
            </div> 
			<br class="break"/><br/> 
			<input <%if(("N").equals(comprador.getMaiorMenor())){%>checked="checked"<%} %> id="menor" class="radio" type="checkbox" name="menor" value="N" />
    		<label for="menor"><fmt:message bundle="${content}" key="interv.single" /></label>
	 		<br class="break"/><br/> 
	 		<div class="break"></div>
		 	<div id="representante" <%if(representanteValue.equals("N")){%>class="hide"<%} %>>
				<h3><fmt:message bundle="${content}" key="interv.repbuyertitle" /></h3>					
				<div class="corpo_coluna">
					 <label for="nome_representante"><fmt:message bundle="${content}" key="interv.name" /> <span class="obrigatorio">*</span></label>
					 <br/>
					 <input id="nome_representante" name="nome_representante" type="text" value="<%=Apr.nullToEmpty(repComprador.getNome()) %>" size="45" maxlength="160" />
			    </div>
				<br class="break"/><br/>
				<div class="corpo_coluna">
					<table>
						<tr>
							<td>
				              	<label for="num_identificacaoR"><fmt:message bundle="${content}" key="interv.idnumber" /> <span class="obrigatorio">*</span></label>
				              	<div><input name="num_identificacaoR" id="num_identificacaoR" type="text" value="<%=Apr.nullToEmpty(repComprador.getNumDocId()) %>" maxlength="15" onblur="javascript:validaBI('tipo_documentoR','num_identificacaoR');" /></div>
							</td>
							<td>
				              	<fieldset class="noborderwidth1">
								<legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /> <span class="obrigatorio">*</span></legend>
				              	<input <%if(repComprador.getDocId()!=null && repComprador.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipo_documentoR0" name="tipo_documentoR" type="radio" value="0" class="radio" onclick="javascript:validaBI('tipo_documentoR','num_identificacaoR');" />
					       		<label for="tipo_documentoR0"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
								<input <%if(repComprador.getDocId()!=null && repComprador.getDocId()==Constants.DOC_CEDULA_PROF ||	!certificado.getTipo().equals("C"))
										{%>checked="checked"<%}%> id="tipo_documentoR2" name="tipo_documentoR" type="radio" value="2" class="radio" />
						        <label for="tipo_documentoR2"><fmt:message bundle="${content}" key="interv.doccpdesc" /></label>
						        <input <%if(repComprador.getDocId()!=null && repComprador.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipo_documentoR3" name="tipo_documentoR" type="radio" value="3" class="radio" />
						       	<label for="tipo_documentoR3"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
				  				<select name="outroR" id="outroR" onchange="javascript:changeComboValue('init','outroR','outroDescricaoR');">
								<%=optionsRI %>
								</select>
								<label for="outroR">&nbsp;</label>								
								</fieldset>
				  			</td>
			  			</tr>
		  			</table>
	  			</div>
			    <br class="break"/><br/>
			    <div class="corpo_coluna">
					<label for="data_emissaoRC"><fmt:message bundle="${content}" key="interv.emissiondate" /></label>
					<br/>
					<input name="data_emissaoRC" id="data_emissaoRC" type="text" value="<%=Apr.nullToEmptyDate(repComprador.getDataEmissao())%>" maxlength="10" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
					<img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('data_emissaoRC'),event);"/>
				</div>
				<div class="corpo_coluna">
					<label for="entidade_emitenteRC"><fmt:message bundle="${content}" key="interv.emissionentity" /></label>
					<br/>
					<input id="entidade_emitenteRC" name="entidade_emitenteRC" type="text" value="<%=Apr.nullToEmpty(repComprador.getEntidadeEmitente()) %>" size="50" maxlength="100" />
			    </div>
			 	<br class="break"/><br/>  
				 <div class="corpo_coluna">
					 <label for="emailR"><fmt:message bundle="${content}" key="interv.email" /> <span class="obrigatorio">*</span></label>
					 <br/>
					 <input name="emailR" id="emailR" type="text" value="<%=Apr.nullToEmpty(repComprador.getEmail()) %>" maxlength="50" />
				 </div>
				 <div class="corpo_coluna">
					 <label for="telemovelR"><fmt:message bundle="${content}" key="interv.mobilephone" /></label>
					 <br/>
					 <input onkeypress="return ValidateInput('integer',init,'telemovelR','Telemóvel do Representante do Comprador',0,9,0,true,event);" name="telemovelR" id="telemovelR" type="text" value="<%=Apr.nullToEmpty(repComprador.getTelefone()) %>" maxlength="9" />
				 </div>	
				 <br class="break"/><br/>
				 <div class="break"></div>
			</div>
			<div class="text_right">
				<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span> 
				<span class="go">
					<span onclick="javascript:RTvalidatePP1();" onkeypress="javascript:RTvalidatePP1();" title="<fmt:message bundle="${content}" key="geral.continue" />"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></span>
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
				<li class="etapa"><span>1</span><fmt:message bundle="${content}" key="criacao.transitoriostep1" /></li>
				<li><span>2</span><fmt:message bundle="${content}" key="criacao.transitoriostep2" /></li>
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

	preencheReq(document.forms.init, '1', '0');
	makeReadOnlyPP1();
//--><!]]></script>
<%@include file='footer.jsp'%>