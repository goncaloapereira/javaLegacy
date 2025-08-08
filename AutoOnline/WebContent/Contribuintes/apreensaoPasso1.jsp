<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.bean.NifUser"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="application.properties.Constants"%>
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
	NifUser nifUser = (NifUser) session.getAttribute("NifUser");
	
	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedido");
	VoIntervenientes proprietario = (VoIntervenientes)session.getAttribute("proprietario");
		
	String optionsP = (String) request.getAttribute("optionsP");		
%>
<%@include file='header.jsp'%>
<div class="corpo">
<form action="ContribuintesController?action=novopedidoAp&requestTimestamp=<%= timestamp %>" method="post" name="init">
	<div class="middle_2col">
		<div class="hide">
			<input id="confirmacao" name="confirmacao" type="checkbox" checked="checked" />
		</div>
                             <input type="hidden" name="certificadoNome" id="certificadoNome" value="<%=StringEscapeUtils.escapeHtml(nifUser.getUserName())%>" />
		<input type="hidden" name="certificadoNif" id="certificadoNif" value="<%=nifUser.getNif() %>" />
		<input type="hidden" name="apreensaoPasso" id="apreensaoPasso" value="1" />
		<input type="hidden" name="nifPedido" id="nifPedido" value="0" />
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="ContribuintesController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="ContribuintesController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <fmt:message bundle="${content}" key="criacao.apreensaotitle" />
  		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1><fmt:message bundle="${content}" key="criacao.apreensaotitle" /></h1>
		<p><span class="obrigatorio">*</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr" /></p>
		<p><span class="obrigatorio2">**</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr2" /></p>
		<p><span class="obrigatorio2">***</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr3" /></p>
		<p>&nbsp;</p>
				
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
				</span>
			</div>
		<%} %> 
				
		<h2>1- <fmt:message bundle="${content}" key="criacao.apreensaostep1" /></h2>
		<div class="break"><img src="../includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<h3><fmt:message bundle="${content}" key="vd.veiculo" /></h3>
		<div class="corpo_coluna">
			<fieldset class="noborderwidth1">
			<legend class="legend1"><fmt:message bundle="${content}" key="vd.tipo" /><span class="obrigatorio">*</span></legend>
			<input class="radio" name="tipo" type="radio" value="A" id="tipoA" <%if(("A").equals(pedido.getTipoVeiculo())){%>checked="checked"<%}%> />
			<label for="tipoA"><fmt:message bundle="${content}" key="vd.veiculo" /></label>
			<input class="radio" name="tipo" type="radio" value="R" id="tipoR" <%if(("R").equals(pedido.getTipoVeiculo())){%>checked="checked"<%}%> />
			<label for="tipoR"><fmt:message bundle="${content}" key="vd.reboque" /></label>	
			</fieldset>	
		</div>
		<br class="break"/><br/> 
	    <div class="corpo_coluna">
			<label for="matricula"><fmt:message bundle="${content}" key="vd.matricula" /><span class="obrigatorio">*</span></label>
			<br/>
			<input name="matricula" id="matricula" size="8" type="text" value="<%=Apr.nullToEmpty(pedido.getMatricula())%>" maxlength="8" onblur="javascript:validaMatricula('<%=Constants.ACTO_PEDIDO_CERTIDAO %>','<%=Constants.REVENDEDOR_NENHUM %>',false,'<%= timestamp %>');" />
			<div class="exemplo">XX-XX-XX</div>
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
		<h3><fmt:message bundle="${content}" key="interv.proptitle" /></h3>
		<div class="corpo_coluna">
			<label for="nome_proprietario"><fmt:message bundle="${content}" key="interv.name" /> <span class="obrigatorio">*</span></label>
			<br/>
			<input disabled="disabled" id="nome_proprietario" name="nome_proprietario" type="text" value="<%=Apr.nullToEmpty(StringEscapeUtils.escapeHtml(proprietario.getNome()))%>" size="45" maxlength="160" />
	    </div>
	 	<br class="break"/>
		<br/>
		<div class="corpo_coluna">
			<table>
				<tr>
					<td>
		              	<label for="num_identificacaoP"><fmt:message bundle="${content}" key="interv.idnumber" /> <span class="obrigatorio">*</span></label>
		              	<div><input name="num_identificacaoP" id="num_identificacaoP" type="text" value="<%=Apr.nullToEmpty(proprietario.getNumDocId()) %>" maxlength="15" onblur="javascript:validaBI('tipo_documentoP','num_identificacaoP');" /></div>
					</td>
					<td>
						<fieldset class="noborderwidth1">
						<legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /> <span class="obrigatorio">*</span></legend>
		              	<input <%if(proprietario.getDocId()!=null && proprietario.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipo_documentoPB" name="tipo_documentoP" type="radio" value="0" class="radio" onblur="javascript:validaBI('tipo_documentoP','num_identificacaoP');" />
			       		<label for="tipo_documentoPB"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
						<input disabled="disabled" id="tipo_documentoPC" name="tipo_documentoP" type="radio" value="1" class="radio"  />
				        <label for="tipo_documentoPC"><fmt:message bundle="${content}" key="interv.docpcdesc" /></label>
		  				<input <%if(proprietario.getDocId()!=null && proprietario.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipo_documentoPO" name="tipo_documentoP" type="radio" value="3" class="radio"  />
				       	<label for="tipo_documentoPO"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
		  				<label for="outroP">&nbsp;</label>
		  				<select name="outroP" id="outroP" onchange="javascript:changeComboValue('init','outroP','outroDescricaoP');">
		  				<%=optionsP %>
						</select>
						<input type="hidden" id="outroDescricaoP" name="outroDescricaoP" value="<%=proprietario.getOutroDocId()==null?"":proprietario.getOutroDocIdApr() %>" />
						</fieldset>
		            </td>
	            </tr>
            </table>
        </div>
        <br class="break"/><br/> 
	    <div id="dataEmissao">
		    <div class="corpo_coluna">
				<label for="data_emissaoP"><fmt:message bundle="${content}" key="interv.emissiondate" /></label>
				<br/>
				<input name="data_emissaoP" id="data_emissaoP" type="text" value="<%=Apr.nullToEmptyDate(proprietario.getDataEmissao())%>" maxlength="10" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
				<img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('data_emissaoP'),event);"/>
			</div>
			<div class="corpo_coluna">
				<label for="entidade_emitenteP"><fmt:message bundle="${content}" key="interv.emissionentity" /></label>
				<br/>
				<input id="entidade_emitenteP" name="entidade_emitenteP" type="text" value="<%=Apr.nullToEmpty(proprietario.getEntidadeEmitente()) %>" size="50" maxlength="100" />
		    </div>
		 	<br class="break"/><br/>
		</div>
	    <div class="corpo_coluna">
			 <label for="nif"><fmt:message bundle="${content}" key="interv.nifnipc" /> <span class="obrigatorio">*</span></label>
			 <br/>
			 <input disabled="disabled" onkeypress="javascript:ValidateInput('integer',init,'nif','Nif do Comprador',0,9,0,true);" name="nif" id="nif" type="text" value="<%=Apr.nullToEmpty(proprietario.getNif()) %>" maxlength="9" />
	    </div>
	    <br class="break"/><br/> 
		<div class="corpo_coluna">
			 <label for="moradaP"><fmt:message bundle="${content}" key="interv.address" /> <span class="obrigatorio">*</span></label>
			 <br/>
			 <input id="moradaP" name="moradaP" type="text" value="<%=Apr.nullToEmpty(proprietario.getMorada()) %>" size="45" maxlength="240" />
			 <div class="exemplo"><fmt:message bundle="${content}" key="interv.addressexample" /></div>
	    </div>
		<br class="break"/><br/> 
	    <div class="corpo_coluna">
			 <label for="cp4P"><fmt:message bundle="${content}" key="interv.postalcode" /> <span class="obrigatorio">*</span></label>
			 <br/>
			 <input onblur="javascript:validaCodigoPostal('localidadeP','cp4P','cp3P');" onkeypress="javascript:ValidateInput('integer',init,'cp4P','Código Postal do Comprador',0,9,0,true);" name="cp4P" size="3" id="cp4P" type="text" value="<%=Apr.nullToEmpty(proprietario.getCodigoPostal4()) %>" maxlength="4" />
			 -
			 <label for="cp3P">&nbsp;</label>
	         <input onblur="javascript:validaCodigoPostal('localidadeP','cp4P','cp3P');" onkeypress="javascript:ValidateInput('integer',init,'cp3P','Código Postal do Comprador',0,9,0,true);" name="cp3P" size="2" id="cp3P" type="text" value="<%=Apr.nullToEmpty(proprietario.getCodigoPostal3()) %>" maxlength="3" />
	    </div>
	    <div class="corpo_coluna">
              <label for="localidadeP"><fmt:message bundle="${content}" key="interv.city" /> <span class="obrigatorio">*</span></label>
              <br/>
              <input name="localidadeP" id="localidadeP" type="text" value="<%=Apr.nullToEmpty(proprietario.getLocalidade()) %>" maxlength="50" />
           </div>
		<br class="break"/><br/> 
	    <div class="corpo_coluna">
			 <label for="emailP"><fmt:message bundle="${content}" key="interv.email" /> <span class="obrigatorio">*</span></label>
			 <br/>
			 <input name="emailP" id="emailP" type="text" value="<%=Apr.nullToEmpty(proprietario.getEmail()) %>" maxlength="50" />
	    </div>		 
	    <br class="break"/><br/> 
 		<div class="break"></div>	    
				 
		<div class="text_right">
   			<span class="go"><a href="ContribuintesController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
   			<span class="go">
			<span onclick="javascript:submitFormPA();" onkeypress="javascript:submitFormPA();" title="<fmt:message bundle="${content}" key="geral.continue" />"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></span>
			</span>
   </div>    
	</div>
	<div class="right">
		<br/>
		<div class="Heading_caixa2">
	  		<h2><fmt:message bundle="${content}" key="geral.steps" /></h2>
		</div>
		<div class="corpo_caixa">
			<ul class="etapas">
		  		<li class="etapa"><span>1</span><fmt:message bundle="${content}" key="criacao.apreensaostep1" /></li>
		  		<!-- <li><span>2</span>Envio de Documentação</li> -->
		  		<li><span>2</span><fmt:message bundle="${content}" key="criacao.apreensaostep2" /></li>
		  		<li><span>3</span><fmt:message bundle="${content}" key="criacao.apreensaostep3" /></li>
			</ul>
	  	</div>
	</div>
</form>
</div>
<script type="text/javascript"><!--//--><![CDATA[//><!--
	//Change language for calendar
	scwLanguage = '<%= session.getAttribute("language") %>';
//--><!]]></script>
<%@include file='footer.jsp'%>