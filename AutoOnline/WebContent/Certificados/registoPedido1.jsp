<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); 
response.setHeader("Cache-Control","no-cache");
response.setHeader("Pragma","no-cache");
response.setDateHeader("Expires",0);%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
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

	Certificado certificado = (Certificado) session.getAttribute("certificado");
	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedido");
	VoPedidosRegisto pedido2 = (VoPedidosRegisto) session.getAttribute("pedido2");
	VoIntervenientes intervRepA = (VoIntervenientes) session.getAttribute("intervRepA");
	VoIntervenientes intervRepP = (VoIntervenientes) session.getAttribute("intervRepP");
	VoIntervenientes intervRepL = (VoIntervenientes) session.getAttribute("intervRepL");
	
	Validacoes validacoes = (Validacoes) session.getAttribute("validacoes");
	String valPedido = validacoes.toStringPedido(certificado.getTipo());
	String valRepresentantes = validacoes.toStringRepresentantes();
	
	String optionsA = (String) request.getAttribute("optionsA");
	String optionsP = (String) request.getAttribute("optionsP");
	String optionsL = (String) request.getAttribute("optionsL");

	
%>
<%@include file='header.jsp'%>
<form action="CertificadosController?action=novoregisto1&requestTimestamp=<%= timestamp %>" method="post" name="init" id="init">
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
		<input type="hidden" name="estadoPedido" id="estadoPedido" value="<%=(pedido.getEstado()==null)?"":pedido.getEstadoApr() %>" />
		<input type="hidden" name="estadoPedido2" id="estadoPedido2" value="<%=(pedido2 == null || pedido2.getEstado()==null)?"":pedido2.getEstadoApr() %>" />
		<input type="hidden" name="continuar" id="continuar" value="2" />

		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
                        &raquo; <fmt:message bundle="${content}" key="criacao.newrequest" /> <span class="request-description">(<%=descricaoPedido %>)</span> 
  		</div>
  		
<!-- include start --> 
	<div class="bluestyle">
    
    	<h2>1 - <fmt:message bundle="${content}" key="criacao.newrequeststep1" /></h2>
        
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
        
        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help1" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
        	<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
        </span>
        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
        
    	<h3><fmt:message bundle="${content}" key="vd.veiculo" /></h3>
        
        <div class="corpo_coluna">
            <label for="matricula"><fmt:message bundle="${content}" key="vd.matricula" /><span class="obrigatorio">*</span></label><br />
            <input name="matricula" id="matricula" size="8" value="<%=Apr.nullToEmpty(pedido.getMatricula())%>" maxlength="8" type="text" onmouseover="Tip('XX-XX-XX', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" 
            	onblur="javascript:validaMatricula('<%=Constants.ACTO_COMPRAVENDA %>','<%=Constants.REVENDEDOR_NENHUM %>',false,'<%= timestamp %>');"/>
        </div>
        <div class="corpo_coluna">
             <label for="marca"><fmt:message bundle="${content}" key="vd.marca" /></label><br />
             <input readonly="readonly" name="marca" id="marca" value="<%=Apr.nullToEmpty(pedido.getMarca())%>" maxlength="25" type="text" />
        </div>
        <br class="break" /><br />
        <div class="corpo_coluna">
             <label for="quadro"><fmt:message bundle="${content}" key="vd.quadro" /></label><br />
             <input readonly="readonly" name="quadro" size="25" id="quadro" value="<%=Apr.nullToEmpty(pedido.getNumQuadro())%>" type="text" />
        </div>
        <div class="corpo_coluna">
             <label for="quotap"><fmt:message bundle="${content}" key="pedido.quotaparte" /></label><br />
             <input name="quotap" size="8" id="quotap" value="" type="text" disabled />
        </div>
        
		<br class="break" /><br />
        
        <div class="corpo_coluna">
             <label for="datanegocio"><fmt:message bundle="${content}" key="pedido.datesale" />
                 <% if(validacoes.isTransmissaoDoacao() || validacoes.isTransmissaoPartilhaHeranca() || 
            	       validacoes.isTransmissaoPartilhaDivorcio() || validacoes.isCompravenda() || 
            	       validacoes.isTransmissaoLocador() || validacoes.isTransmissaoLocatario() || 
            	       validacoes.isAlteracaoLocacao() || validacoes.isAlteracaoNomeMorada()) { %>
            	   <span class="obrigatorio">*</span>
           	     <%} %>
           	 </label><br />
             <input name="datanegocio" size="15" id="datanegocio" value="<%=Apr.nullToEmptyDate(pedido.getDataNegocio())%>" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" disabled />
             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('datanegocio'),event);" />
        </div>
        
        <div class="corpo_coluna">
             <label for="datacontrato"><fmt:message bundle="${content}" key="pedido.contratdate" /><% if(validacoes.isLocacao()) { %><span class="obrigatorio">*</span><%} %></label><br />
             <input name="datacontrato" size="15" id="datacontrato" value="<%=Apr.nullToEmptyDate(pedido.getDataContrato())%>" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" disabled />
             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('datacontrato'),event);"/>
        </div>
        
        <div class="breakline2"></div>
        
        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help2" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
        	<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
        </span>
        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
        
        <h3><fmt:message bundle="${content}" key="criacao.newrequesttitle1" /></h3>
        
        <div id="divPedido1">
            
            <input id="" name="" onclick="" value="" class="radio" type="checkbox" disabled />
            <label for=""><fmt:message bundle="${content}" key="pedido.field1" /></label>
        
        	<div class="breakdotline1"></div>
        	
        </div>
               
	    <div id="divPedido2">    
	        
	        <div>
	            <input id="checkCompraVenda" name="checkCompraVenda" onclick="" value="1" type="checkbox" class="radio" disabled />
	            <label for="checkCompraVenda"><fmt:message bundle="${content}" key="pedido.field2" /></label>
	        </div>
	        <div>
	            <input id="checkReserva" name="checkReserva" onclick="" value="1" type="checkbox" class="radio" disabled />
	            <label for="checkReserva"><fmt:message bundle="${content}" key="pedido.field3" /></label>
	        </div>
	            
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	             <label for="quantia_reserva"><fmt:message bundle="${content}" key="pedido.field4" /></label><br />
	             <input name="quantia_reserva" size="15" id="quantia_reserva" value="<%=Apr.nullToEmpty(pedido.getQuantiaReserva()).replace(".",",")%>" type="text" onmouseover="Tip('NNNNNNN,NN', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" disabled 
	             	onkeypress="return ValidateInput('decimal',document.init,'quantia_reserva','Quantia da Reserva de Propriedade',0,15,2,true,event);" />
	             <strong class="bolditem">&euro;</strong>
	        </div>
	        <div class="corpo_coluna">
	             <label for="clausulapenal_reserva"><fmt:message bundle="${content}" key="pedido.field5" /></label><br />
	             <input name="clausulapenal_reserva" size="15" id="clausulapenal_reserva" value="<%=Apr.nullToEmpty(pedido.getClausulapenalReserva()).replace(".",",")%>" type="text" onmouseover="Tip('NNNNNNN,NN', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" 
	             	disabled onkeypress="return ValidateInput('decimal',document.init,'clausulapenal_reserva','Cláusula Penal da Reserva de Propriedade',0,15,2,true,event);" />
	        	 <strong class="bolditem">&euro;</strong>
			</div>
	        <br />
	        <div class="corpo_coluna">
	            <input id="checkRentacar" name="checkRentacar" onclick="" value="1" type="checkbox" class="radio" disabled <%if(pedido.getRentacar()!=null && ("S").equals(pedido.getRentacar())){ %>checked<%} %> />
	            <label for="checkRentacar"><fmt:message bundle="${content}" key="pedido.field6" /></label>
	        </div>
	    
        	<div class="breakdotline1"></div>
                    
		</div>
        
        <div id="divPedido3"> 
	        
	        <div>
	            <input id="checkOutrasCausas" name="checkOutrasCausas" onclick="" value="" type="checkbox" class="radio" disabled />
	            <label for="checkOutrasCausas"><fmt:message bundle="${content}" key="pedido.field7" /></label>
	        </div>
	        <div class="corpo_coluna padd1">
	            <label for="outrasCausas"><fmt:message bundle="${content}" key="pedido.field8" />:</label>
	            <input name="outrasCausas" size="100" id="outrasCausas" 
	            	value="<%if(validacoes.isTransmissaoDoacao()){out.println(Constants.TIPO_TRANSMISSAODOACAO_DESC);} 
	            				else if(validacoes.isTransmissaoPartilhaHeranca()){out.println(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC);} 
	            				else if(validacoes.isTransmissaoPartilhaDivorcio()){out.println(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC);}
	            				else if(validacoes.isTransmissaoFusao()){out.println(Constants.TIPO_TRANSMISSAOFUSAO_DESC);}
	            			%>" 
	            	type="text" disabled />
	        </div>
	    
        	<div class="breakdotline1"></div>
        
	    </div>
        
        <div id="divPedido4"> 
	        
	        <div>
	            <input id="checkLocacao" name="checkLocacao" onclick="" value="1" type="checkbox" class="radio" disabled />
	            <label for="checkLocacao"><fmt:message bundle="${content}" key="pedido.field9" /></label>
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	             <label for="datainicio_locacao"><fmt:message bundle="${content}" key="pedido.field10" /></label><br />
	             <input name="datainicio_locacao" size="15" id="datainicio_locacao" value="<%=Apr.nullToEmptyDate(pedido.getDataInicioLocacao())%>" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" disabled />
	             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('datainicio_locacao'),event);" />
	        </div>
	        <div class="corpo_coluna">
	             <label for="datafim_locacao"><fmt:message bundle="${content}" key="pedido.field11" /></label><br />
	             <input name="datafim_locacao" size="15" id="datafim_locacao" value="<%=Apr.nullToEmptyDate(pedido.getDataFimLocacao())%>" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" disabled />
	             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('datafim_locacao'),event);" />        
			</div>
        	
        	<div class="breakdotline1"></div>
        
        </div>
        
        <div id="divPedido5"> 
	        <!-- Fase IV -->
	        <div class="corpo_coluna">
	            <input id="checkHipoteca" name="checkHipoteca" onclick="" value="1" type="checkbox" class="radio" disabled />
	            <label for="checkHipoteca"><fmt:message bundle="${content}" key="pedido.field12" /></label>
	        </div>
	        <div class="corpo_coluna">
	            <input id="" name="" onclick="" value="" type="checkbox" class="radio" disabled />
	            <label for=""><fmt:message bundle="${content}" key="pedido.field13" /></label>
	        </div>
	        <div class="corpo_coluna">
	            <input id="" name="" onclick="" value="" type="checkbox" class="radio" disabled />
	            <label for=""><fmt:message bundle="${content}" key="pedido.field14" /></label>
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	             <label for="quantiaHPA"><fmt:message bundle="${content}" key="pedido.field4" /></label><br />
	             <input name="quantiaHPA" size="15" id="quantiaHPA" value="<%=Apr.nullToEmpty(pedido.getQuantiaHpa()).replace(".",",")%>" type="text" onmouseover="Tip('NNNNNNN,NN', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" disabled 
	             	onkeypress="return ValidateInput('decimal',document.init,'quantiaHPA','Quantia da Hipoteca, Penhora ou Arresto',0,15,2,true,event);" />
	             <strong class="bolditem">&euro;</strong>
	        </div>
	        <div class="corpo_coluna">
	             <label for="tribunalHPA"><fmt:message bundle="${content}" key="pedido.field15" /></label><br />
	             <input name="tribunalHPA" size="65" id="tribunalHPA" value="<%=Apr.nullToEmpty(pedido.getDescritivoTribunal())%>" type="text" disabled />
	        </div>
        
        	<div class="breakdotline1"></div>
        
        </div>
        
        <div id="divPedido6">
	        
	        <div class="corpo_coluna">
	            <input id="" name="" onclick="" value="" type="checkbox" class="radio" disabled />
	            <label for=""><fmt:message bundle="${content}" key="pedido.field16" /></label>
	        </div>
	        <div class="corpo_coluna">
	            <input id="checkConversaoRegisto" name="checkConversaoRegisto" onclick="" value="1" type="checkbox" class="radio" disabled />
	            <label for="checkConversaoRegisto"><fmt:message bundle="${content}" key="pedido.field17" /></label>
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	             <label for="numordem_conversao"><fmt:message bundle="${content}" key="pedido.field18" /></label><br />
	             <input maxlength="5" name="numordem_conversao" size="15" id="numordem_conversao" value="" type="text" disabled onkeypress="return ValidateInput('integer',document.init,'numordem_conversao','Nº ordem de Conversão de registo',0,9,0,true,event);" />
	        </div>
	        <div class="corpo_coluna">
	             <label for="dataapresentacao_conversao"><fmt:message bundle="${content}" key="pedido.date" /></label><br />
	             <input name="dataapresentacao_conversao" size="15" id="dataapresentacao_conversao" value="" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" disabled />
	             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('dataapresentacao_conversao'),event);" />
	        </div>
        
        	<div class="breakdotline1"></div>
       
        </div>
         
        <div id="divPedido7">
	        
	        <div class="corpo_coluna">
	            <input id="" name="" onclick="" value="" type="checkbox" class="radio" disabled />
	            <label for=""><fmt:message bundle="${content}" key="pedido.field19" /></label>
	        </div>
	        <div class="corpo_coluna">
	            <input id="checkAccao" name="checkAccao" onclick="" value="" type="checkbox" class="radio" disabled />
	            <label for="checkAccao"><fmt:message bundle="${content}" key="pedido.field20" /></label>
	        </div>
	                
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	             <label for="dataAA"><fmt:message bundle="${content}" key="pedido.date" /></label><br />
	             <input name="dataAA" size="15" id="dataAA" value="<%=Apr.nullToEmptyDate(pedido.getDataAa())%>" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" disabled />
	             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('dataAA'),event);" />        </div>
	        <div class="corpo_coluna">
	             <label for="tribunalAA"><fmt:message bundle="${content}" key="pedido.field15" /></label><br />
	             <input name="tribunalAA" size="65" id="tribunalAA" value="<%=Apr.nullToEmpty(pedido.getDescritivoTribunal())%>" type="text" disabled />
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	            <input id="checkOutro" name="checkOutro" onclick="" value="1" type="checkbox" class="radio" disabled />
	            <label for="checkOutro"><fmt:message bundle="${content}" key="pedido.field21" /></label>
	        </div>
	        <div class="corpo_coluna">
	            <label for=""><fmt:message bundle="${content}" key="pedido.field8" />:</label>
	            <input class="inlineinputbox1" name="" size="45" id="" value="<%if(validacoes.isTransmissaoLocatario() || validacoes.isTransmissaoLocador() || validacoes.isAlteracaoLocacao() || validacoes.isCancelamentoMatricula() || validacoes.isDecisaoJudicial()){out.println(pedido.getTipoPedidoApr());}%>" type="text" disabled />
	        </div>
	        <div class="corpo_coluna">
	             <label for="numordem_outro"><fmt:message bundle="${content}" key="pedido.field18" />:</label>
	             <input maxlength="5" name="numordem_outro" size="5" id="numordem_outro" value="<%if(validacoes.isTransmissaoLocatario() || validacoes.isAlteracaoLocacao()){out.println(Apr.nullToEmpty(pedido.getNumApresentacaoRegisto()));}%>" type="text" disabled onkeypress="return ValidateInput('integer',document.init,'numordem_outro','Nº ordem',0,9,0,true,event);" />
	        </div>
	        <div class="corpo_coluna">
	             <label for="dataapresentacao_outro"><fmt:message bundle="${content}" key="pedido.date" />:</label>
	             <input name="dataapresentacao_outro" size="15" id="dataapresentacao_outro" value="<%if(validacoes.isTransmissaoLocatario() || validacoes.isAlteracaoLocacao()){out.println(Apr.nullToEmptyDate(pedido.getDataApresentacaoRegisto()));}%>" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" disabled />
	             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('dataapresentacao_outro'),event);" />
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	            <input id="" name="" onclick="" value="" type="checkbox" class="radio" disabled />
	            <label for=""><fmt:message bundle="${content}" key="pedido.field22" /></label>
	        </div>
	        
        	<div class="breakdotline1"></div>
         
	    </div>    
	   
        <div id="divPedido8">
	        <!-- Fase IV -->
	        <div class="corpo_coluna">
	            <input id="checkExtincao" name="checkExtincao" onclick="" value="1" type="checkbox" class="radio" disabled />
	            <label for="checkExtincao"><fmt:message bundle="${content}" key="pedido.field23" /></label>
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna">
	             <label for="qual_extincao"><fmt:message bundle="${content}" key="pedido.field24" /></label><br />
	             <input name="qual_extincao" size="40" id="qual_extincao" 
	             value="<%
	             	if((!validacoes.isCompravenda()) && (validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()))
	             	{
	             		out.println(Apr.nullToEmpty(pedido.getTipoPedidoApr()));
	             	}
	             	else if (validacoes.isCompravenda())
	             	{
	     				if (validacoes.isExtincaoReserva())
	     				{
	     					%><fmt:message bundle="${content}" key="pedido.pextincaoreserva" /><%
	     				}
	     				if (validacoes.isExtincaoLocacao())
	     				{
	     					%><fmt:message bundle="${content}" key="pedido.pextincaolocacao" /><%
	     				}
	     				if (validacoes.isCancelamentoHipoteca())
	     				{
	     					%><fmt:message bundle="${content}" key="pedido.pcancelamentohipoteca" /><%
	     				}
	             	}
	             %>" type="text" disabled />
	        </div>
	        <div class="corpo_coluna">
	             <label for="numordem_extincao"><fmt:message bundle="${content}" key="pedido.field18" /></label><br />
	             <input maxlength="5" name="numordem_extincao" size="15" id="numordem_extincao" value="<%if(validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){out.print(Apr.nullToEmpty(pedido.getNumApresentacaoRegisto()));}%>" type="text" disabled 
	             	onkeypress="return ValidateInput('integer',document.init,'numordem_extincao','Nº ordem de Extinção de registo',0,9,0,true,event);" />
	        </div>
	        <div class="corpo_coluna">
	             <label for="dataapresentacao_extincao"><fmt:message bundle="${content}" key="pedido.date" /></label><br />
	             <input name="dataapresentacao_extincao" size="15" id="dataapresentacao_extincao" value="<%if(validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){out.print(Apr.nullToEmptyDate(pedido.getDataApresentacaoRegisto()));}%>" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" disabled />
	             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('dataapresentacao_extincao'),event);" />
	        </div>
	    
        	<div class="breakdotline1"></div>
        
	    </div>
        
        <div id="divPedido9">
	        
	        <div class="corpo_coluna">
	            <input id="checkAlteracaoMorada" name="checkAlteracaoMorada"  onclick="" value="1" type="checkbox" class="radio" <%if(validacoes.isAlteracaoMorada()){%>checked="checked"<%} %> disabled />
	            <label for="checkAlteracaoMorada"><fmt:message bundle="${content}" key="pedido.field25" /></label>
	        </div>
	            
	        <div class="breakdotline1"></div>
	        
	        <div class="corpo_coluna">
	            <input id="checkAlteracaoNome" name="checkAlteracaoNome" onclick="" value="1" type="checkbox" class="radio" <%if(validacoes.isAlteracaoNome()){%>checked="checked"<%} %>disabled />
	            <label for="checkAlteracaoNome"><fmt:message bundle="${content}" key="pedido.field26" /></label>
	        </div>
	        
	        <div class="breakline1"></div>
	        
	        <div class="corpo_coluna padd1">
	            <label for="nome_anterior"><fmt:message bundle="${content}" key="pedido.field27" />:</label>
	            <input name="nome_anterior" size="65" id="nome_anterior" value="<%=Apr.nullToEmpty(pedido.getNomeAnterior())%>" type="text" class="inlineinputbox1" disabled />
	        </div>
	    
        	<div class="breakdotline1"></div>
        
	    </div>
        
        <div id="divPedido10">
	        <!-- Fase IV -->
	        <div class="corpo_coluna">
	            <input id="checkSegundaViaMatricula" name="checkSegundaViaMatricula" onclick="" value="" type="checkbox" class="radio" disabled />
	            <label for="checkSegundaViaMatricula"><fmt:message bundle="${content}" key="pedido.field28" /></label>
	        </div>
	        <div class="corpo_coluna">
	            <label class="checkbox1"><input <%if(("D").equals(pedido.getMotivoSegundaVia())){%>checked="checked"<%} %> value="D" type="radio" name="checkMotivoSegundaVia" class="radio" /><fmt:message bundle="${content}" key="pedido.field29" /></label>
	        	<label class="checkbox1"><input <%if(("E").equals(pedido.getMotivoSegundaVia())){%>checked="checked"<%} %> value="E" type="radio" name="checkMotivoSegundaVia" class="radio" /><fmt:message bundle="${content}" key="pedido.field30" /></label>
	        </div>	 
	    	
	    	<div class="breakdotline1"></div>
        
	    </div>
                
        <%-- certificado matricula - procedimento especial --%>        
       <div id="divPedido11" class="field-line">
                     <div class="corpo_coluna">
	            <input id="checkCertificadoMatriculaEspecial" name="checkCertificadoMatriculaEspecial" onclick="" value="" type="checkbox" class="radio" disabled />
	            <label for="checkCertificadoMatriculaEspecial"><fmt:message bundle="${content}" key="pedido.pcertificadomatriculaespecial" /></label>
	        </div>
       </div>     
                
       <%-- transferencia propriedade especial  --%>
       <div id="divPedido12" class="field-line">
           <div class="corpo_coluna">
              <input id="checkTransferenciaPropriedadeEspecial" name="checkTransferenciaPropriedadeEspecial" onclick="" value="" type="checkbox" class="radio" disabled />
	      <label for="checkTransferenciaPropriedadeEspecial"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeespecial" /></label>
           </div>
       </div>
           
        <div id="divPedido13" class="field-line">
            <div class="corpo_coluna">
                <input id="checkTransferenciaPropriedadeALD" name="checkTransferenciaPropriedadeALD" onclick="" value="" type="checkbox" class="radio" disabled />
                <label for="checkTransferenciaPropriedadeALD"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeald" /></label>    
            </div>
        </div>
        
        <div class="breakline2"></div>
                
        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
   		<span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help3" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, true, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)">
   			<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
   		</span>
  		<!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
       
       	<h3><fmt:message bundle="${content}" key="interv.repsatitle" /></h3>
         
        <div class="corpo_coluna">
        	<label class="checkbox1"><input id="checkRepSujA" name="checkRepSujA" value="1" type="checkbox" class="radio" onclick="toggle_visibility('RepSujActivo');" /><fmt:message bundle="${content}" key="interv.repsatitledesc" /></label>
        </div>
        
        <div id="RepSujActivo" class="hide">
        
        	<div class="breakdotline1"></div>
        	<div class="breakline1"></div>           
            
            <div class="corpo_coluna">
	            <label class="checkbox1"><input id="checkConfirmoSujA" name="checkConfirmoSujA" value="1" type="checkbox" class="radio" onclick="javascript:preencheRepresentante('A',true);textFieldsDisabled();" /><fmt:message bundle="${content}" key="interv.repsaconfirmation" /></label>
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
                            <input <%if(intervRepA.getDocId()!=null && intervRepA.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipoid1_repA" name="tipoid_repA" value="0" class="radio" type="radio" onclick="getUnCheckedRA()"/>
                            <label for="tipoid1_repA"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
                            <input <%if(intervRepA.getDocId()!=null && intervRepA.getDocId()==Constants.DOC_CEDULA_PROF){%>checked="checked"<%}%> id="tipoid2_repA" name="tipoid_repA" value="2" class="radio" type="radio" onclick="getUnCheckedRA()"/>
                            <label for="tipoid2_repA"><fmt:message bundle="${content}" key="interv.doccpdesc" /></label>
                            <input <%if(intervRepA.getDocId()!=null && intervRepA.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipoid3_repA" name="tipoid_repA" value="3" class="radio" type="radio" onclick="getCheckedRA()"/>
                            <label for="tipoid3_repA"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
                            <select name="outroid_repA" id="outroid_repA" >
                                <%=optionsA %>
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
        
        <div class="breakline2"></div>
        
        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
    	<span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help4" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
    		<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
    	</span>
    	<!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
        
        <h3><fmt:message bundle="${content}" key="interv.repsptitle" /></h3>
        
        <div>
        	<label class="checkbox1"><input id="checkRepSujP" name="checkRepSujP" value="1" type="checkbox" class="radio" onclick="toggle_visibility('RepSujPassivo');" /><fmt:message bundle="${content}" key="interv.repsptitledesc" /></label>
        </div>
        
        <div id="RepSujPassivo" class="hide">
                	
			<div class="breakdotline1"></div>
        	<div class="breakline1"></div>                	
                	           
            <div class="corpo_coluna">
	            <label class="checkbox1"><input id="checkConfirmoSujP" name="checkConfirmoSujP" value="1" type="checkbox" class="radio" onclick="javascript:preencheRepresentante('P', true);textFieldsDisabled();" /><fmt:message bundle="${content}" key="interv.repspconfirmation" /></label>
	        </div>
	        
	        <div class="breakline2"></div>
            
            <div class="corpo_coluna">
                <label for="nome_repP"><fmt:message bundle="${content}" key="interv.name" /><span class="obrigatorio">*</span></label><br />
                <input name="nome_repP" id="nome_repP" size="80" value="<%=Apr.nullToEmpty(intervRepP.getNome()) %>" type="text" />
            </div>
            
            <div class="breakdotline1"></div>
            
            <div class="corpo_coluna">
                <table>
                    <tr>
                        <td>
                            <label for="numid_repP"><fmt:message bundle="${content}" key="interv.idnumber" /><span class="obrigatorio">*</span></label>
                            <div><input name="numid_repP" id="numid_repP" value="<%=Apr.nullToEmpty(intervRepP.getNumDocId()) %>" maxlength="15" type="text" /></div>
                        </td>
                        <td>
                            <fieldset class="noborderwidth1">
                            <legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /><span class="obrigatorio">*</span></legend>
                            <input <%if(intervRepP.getDocId()!=null && intervRepP.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipoid1_repP" name="tipoid_repP" value="0" class="radio" type="radio" onclick="getUnCheckedRP()"/>
                            <label for="tipoid1_repP"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
                            <input <%if(intervRepP.getDocId()!=null && intervRepP.getDocId()==Constants.DOC_CEDULA_PROF){%>checked="checked"<%}%> id="tipoid2_repP" name="tipoid_repP" value="2" class="radio" type="radio" onclick="getUnCheckedRP()"/>
                            <label for="tipoid2_repP"><fmt:message bundle="${content}" key="interv.doccpdesc" /></label>
                            <input <%if(intervRepP.getDocId()!=null && intervRepP.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipoid3_repP" name="tipoid_repP" value="3" class="radio" type="radio" onclick="getCheckedRP()"/>
                            <label for="tipoid3_repP"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
                            <select name="outroid_repP" id="outroid_repP" >
                               <%=optionsP %>
                            </select>
                            </fieldset>
                        </td>
                    </tr>
                </table>
            </div>
            
            <div class="corpo_coluna">
	             <label for="DataEmissao_repP"><fmt:message bundle="${content}" key="interv.emissiondate" /></label><br />
	             <input name="DataEmissao_repP" size="15" id="DataEmissao_repP" value="<%=Apr.nullToEmptyDate(intervRepP.getDataEmissao()) %>" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
	             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('DataEmissao_repP'),event);" />
	        </div>
	        <div class="corpo_coluna">
                <label for="entidade_repP"><fmt:message bundle="${content}" key="interv.emissionentity" /></label><br />
                <input name="entidade_repP" id="entidade_repP" size="50" value="<%=Apr.nullToEmpty(intervRepP.getEntidadeEmitente()) %>" type="text" />
            </div>
            
            <div class="breakdotline1"></div>
            
            <div class="corpo_coluna">
                <label for="email_repP"><fmt:message bundle="${content}" key="interv.email" /><span class="obrigatorio">*</span></label><br />
                <input name="email_repP" id="email_repP" size="20" value="<%=Apr.nullToEmpty(intervRepP.getEmail()) %>" type="text" maxlength="50" />
            </div>
            <div class="corpo_coluna">
                <label for="telemovel_repP"><fmt:message bundle="${content}" key="interv.mobilephone" /></label><br />
                <input name="telemovel_repP" id="telemovel_repP" size="9" value="<%=Apr.nullToEmpty(intervRepP.getTelefone()) %>" type="text" maxlength="9" />
            </div>
            
        </div>
        
        <div class="breakline2"></div>
        
        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
    	<span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help5" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
    		<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
    	</span>
    	<!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
        
        <h3><fmt:message bundle="${content}" key="interv.repsltitle" /></h3>
        
        <div>
        	<label class="checkbox1"><input id="checkRepL" name="checkRepL" value="1" type="checkbox" class="radio" onclick="toggle_visibility('RepLocatario');" /><fmt:message bundle="${content}" key="interv.repsltitledesc" /></label>
        </div>
        
        <div id="RepLocatario" class="hide">
                	
			<div class="breakdotline1"></div>
        	<div class="breakline1"></div>                	
                	           
            <div class="corpo_coluna">
	            <label class="checkbox1"><input id="checkConfirmoSujL" name="checkConfirmoSujL" value="1" type="checkbox" class="radio" onclick="javascript:preencheRepresentante('L', true);textFieldsDisabled();" /><fmt:message bundle="${content}" key="interv.repslconfirmation" /></label>
	        </div>
	        
	        <div class="breakline2"></div>
            
            <div class="corpo_coluna">
                <label for="nome_repL"><fmt:message bundle="${content}" key="interv.name" /><span class="obrigatorio">*</span></label><br />
                <input name="nome_repL" id="nome_repL" size="80" value="<%=Apr.nullToEmpty(intervRepL.getNome()) %>" type="text" />
            </div>
            
            <div class="breakdotline1"></div>
            
            <div class="corpo_coluna">
                <table>
                    <tr>
                        <td>
                            <label for="numid_repL"><fmt:message bundle="${content}" key="interv.idnumber" /><span class="obrigatorio">*</span></label>
                            <div><input name="numid_repL" id="numid_repL" value="<%=Apr.nullToEmpty(intervRepL.getNumDocId()) %>" maxlength="15" type="text" /></div>
                        </td>
                        <td>
                            <fieldset class="noborderwidth1">
                            <legend class="legend1"><fmt:message bundle="${content}" key="interv.iddoc" /><span class="obrigatorio">*</span></legend>
                            <input <%if(intervRepL.getDocId()!=null && intervRepL.getDocId()==Constants.DOC_BI){%>checked="checked"<%}%> id="tipoid1_repL" name="tipoid_repL" value="0" class="radio" type="radio" />
                            <label for="tipoid1_repL"><fmt:message bundle="${content}" key="interv.docbidesc" /></label>
                            <input <%if(intervRepL.getDocId()!=null && intervRepL.getDocId()==Constants.DOC_CEDULA_PROF){%>checked="checked"<%}%> id="tipoid2_repL" name="tipoid_repL" value="2" class="radio" type="radio" />
                            <label for="tipoid2_repL"><fmt:message bundle="${content}" key="interv.doccpdesc" /></label>
                            <input <%if(intervRepL.getDocId()!=null && intervRepL.getDocId()==Constants.DOC_OUTRO){%>checked="checked"<%}%> id="tipoid3_repL" name="tipoid_repL" value="3" class="radio" type="radio" />
                            <label for="tipoid3_repL"><fmt:message bundle="${content}" key="interv.docoutrodesc" /></label>
                            <select name="outroid_repL" id="outroid_repL" onchange="" >
                               <%=optionsL %>
                            </select>
                            </fieldset>
                        </td>
                    </tr>
                </table>
            </div>
            
            <div class="corpo_coluna">
	             <label for="DataEmissao_repL"><fmt:message bundle="${content}" key="interv.emissiondate" /></label><br />
	             <input name="DataEmissao_repL" size="15" id="DataEmissao_repL" value="<%=Apr.nullToEmptyDate(intervRepL.getDataEmissao()) %>" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
	             <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('DataEmissao_repL'),event);" />
	        </div>
	        <div class="corpo_coluna">
                <label for="entidade_repL"><fmt:message bundle="${content}" key="interv.emissionentity" /></label><br />
                <input name="entidade_repL" id="entidade_repL" size="50" value="<%=Apr.nullToEmpty(intervRepL.getEntidadeEmitente()) %>" type="text" />
            </div>
            
            <div class="breakdotline1"></div>
            
            <div class="corpo_coluna">
                <label for="email_repL"><fmt:message bundle="${content}" key="interv.email" /><span class="obrigatorio">*</span></label><br />
                <input name="email_repL" id="email_repL" size="20" value="<%=Apr.nullToEmpty(intervRepL.getEmail()) %>" type="text" maxlength="50" />
            </div>
            <div class="corpo_coluna">
                <label for="telemovel_repL"><fmt:message bundle="${content}" key="interv.mobilephone" /></label><br />
                <input name="telemovel_repL" id="telemovel_repL" size="9" value="<%=Apr.nullToEmpty(intervRepL.getTelefone()) %>" type="text" maxlength="9" />
            </div>
            
        </div>
        
        <div class="breakline1"></div>
        <div class="breakdotline1"></div>
    
		<div class="text_right">
   			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
			<span class="go"><a href="javascript:validaRegistoPedido1();" title="continuar"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></a></span>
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
		  		<li class="etapa"><span>1</span><fmt:message bundle="${content}" key="criacao.newrequeststep1" /></li>
		  		<li><span>2</span><fmt:message bundle="${content}" key="criacao.newrequeststep2" /></li>
                                                          <li><span>3</span> <fmt:message bundle="${content}" key="criacao.newrequeststep3" /></li>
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

	function getUnCheckedRA()
	{

	  document.init.outroid_repA.disabled=true;
	  document.init.outroid_repA.value='';
	  
	}

	function getCheckedRA()
	{
  	document.init.outroid_repA.disabled=false;
	}

	function getUnCheckedRP()
	{

	  document.init.outroid_repP.disabled=true;
	  document.init.outroid_repP.value='';
	  
	}

	function getCheckedRP()
	{
  	document.init.outroid_repP.disabled=false;
	}
	

	//Change language for calendar
	scwLanguage = '<%= session.getAttribute("language") %>';

	p = new ValidacaoPedido(<%=valPedido %>);
	v = new ValidacaoRepresentantes(<%=valRepresentantes %>);
		
	setPedido(p, v);
	setRepresentantes(v);

	textFieldsDisabled();
	
	makeAllReadOnlyExceptSubmit1();
	
//        $( document ).ready(function() {
//            if($('#matricula').val() != "" && $('#matricula').val().length == 8){
//                validaMatricula('<%=Constants.TIPO_COMPRAVENDA %>','<%=Constants.REVENDEDOR_NENHUM %>',false,'<%= timestamp %>');
//                $('#matricula').attr('readonly', true);
//                $('#matricula').attr('disabled', true);
//                $('#marca').attr('disabled', true);
//                $('#quadro').attr('disabled', true);
//            }
//        });
//--><!]]></script>
</form>
<%@include file='footer.jsp'%>