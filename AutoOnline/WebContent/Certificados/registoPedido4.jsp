<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.bean.Validacoes"%>
<%@page import="application.properties.AppProperties"%>
<%@page import="autoonline.certificado.Certificado"%>
<%@page import="novabase.itij.autoonline.data.VoDocumentos"%>
<%@page import="java.util.List"%>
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

	AppProperties props = new AppProperties();

	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
	String descricaoPedido = (session.getAttribute("descricaoPedido")==null)?"":(String) session.getAttribute("descricaoPedido");
	Certificado certificado = (Certificado)session.getAttribute("certificado");

	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedido");
	VoPedidosRegisto pedido2 = (VoPedidosRegisto) session.getAttribute("pedido2");
        
        List<VoDocumentos> docs = (ArrayList<VoDocumentos>)session.getAttribute("docs");  
	
	//irá servir para sujeito activo, passivo, locatário e utilizador
	VoIntervenientes interveniente = null; 
	
	// irá servir para Representante do Sujeito Activo, Passivo e Locatário
	VoIntervenientes representante = null; 
		
	String listaDocumentos = (String) request.getAttribute("listaDocumentos");
	
	String actoDesc = (String) request.getAttribute("actoDesc");	
	String acto2Desc = (String) request.getAttribute("acto2Desc");	
	
	Validacoes validacoes = ((Validacoes) session.getAttribute("validacoes"));
	String valPedido = validacoes.toStringPedido("");

%>
<%@include file='header.jsp'%>
<div id="lightbox" class="overlay">
    <img src="../includes/images/loader.gif"/>
</div>
<div class="corpo">
<form action="CertificadosController?action=novoregisto5&requestTimestamp=<%= timestamp %>" method="post" name="init">
	<div class="middle_2col">

		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
                        &raquo; <fmt:message bundle="${content}" key="criacao.newrequest" /> <span class="request-description">(<%=descricaoPedido %>)</span> 
  		</div>

<!-- include start --> 
	<div class="bluestyle">
    
    	<h2>4 - <fmt:message bundle="${content}" key="criacao.newrequeststep4" /></h2>
        
        <%if(validacoes.isTransferenciaPropriedadeEspecial() || validacoes.isCertificadoMatriculaEspecial() /*|| validacoes.isTransferenciaPropriedadeALD()*/){%>
            <p class="field-line-medium"><span class="obrigatorio">*</span> <fmt:message bundle="${content}" key="geral.preenchimentoobr" /></p>
        <%}%> 
    	
    	<div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
		<div class="mensagem_aviso">
        	<%if(pedido2 == null? 
    				pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado() :
    					(pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado()) && 
    					(pedido2.getEstado()==null || Constants.CORRECTIVO!=pedido2.getEstado())){%>
        		<span class="obrigatorio"><fmt:message bundle="${content}" key="criacao.warning1" /></span><br />
        	<%} %>
        	<strong><fmt:message bundle="${content}" key="criacao.warning2" /></strong>
        </div>
		<div class="mensagem_aviso_bottom"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div><br />
    	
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
        
        <%if(!validacoes.isCancelamentoMatricula() && 
        		(pedido2 == null? 
        				pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado() :
        				(pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado()) && 
        				(pedido2.getEstado()==null || Constants.CORRECTIVO!=pedido2.getEstado()))){ %>
	        <h3><fmt:message bundle="${content}" key="pedido.valuepayeddesc" /></h3>
			
			<div class="corpo_coluna">
	        	<strong><fmt:message bundle="${content}" key="pedido.act" /> <%=actoDesc %></strong>
	        </div>	
	        <br/>	
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.fee" /><br/>
	             <span class="label"><%=Utils.formatMoneyValues(pedido.getValor()) %> &euro;</span>
			</div>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.aggravation" /><br/>
	             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorAgravamento()) %> &euro;</span>
			</div>
			<br class="break"/>
			<br/>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.onlinereduction" /><br/>
	             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorReducao()) %> &euro;</span>
			</div>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.tax" /><br/>
	             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorImpostoSelo()) %> &euro;</span>
			</div>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.totalcost" /><br/>
	             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorTotal()) %> &euro;</span>
			</div>
			
			<%if(pedido2.getValorTotal()!=null){ %>
				<div class="breakdotline1"></div>
				
				<div class="corpo_coluna">
		        	<strong><fmt:message bundle="${content}" key="pedido.act" /> <%=acto2Desc %></strong>
		        </div>	
		        <br/>
				<div class="corpo_coluna">
		             <fmt:message bundle="${content}" key="pedido.fee" /><br/>
		             <span class="label"><%=Utils.formatMoneyValues(pedido2.getValor()) %> &euro;</span>
				</div>
				<div class="corpo_coluna">
		             <fmt:message bundle="${content}" key="pedido.aggravation" /><br/>
		             <span class="label"><%=Utils.formatMoneyValues(pedido2.getValorAgravamento()) %> &euro;</span>
				</div>
				<br class="break"/>
				<br/>
				<div class="corpo_coluna">
		             <fmt:message bundle="${content}" key="pedido.onlinereduction" /><br/>
		             <span class="label"><%=Utils.formatMoneyValues(pedido2.getValorReducao()) %> &euro;</span>
				</div>
				<div class="corpo_coluna">
		            <fmt:message bundle="${content}" key="pedido.tax" /><br/>
	            	<span class="label"><%=Utils.formatMoneyValues(pedido2.getValorImpostoSelo()) %> &euro;</span>
				</div>
				<div class="corpo_coluna">
		             <fmt:message bundle="${content}" key="pedido.totalcost" /><br/>
		             <span class="label"><%=Utils.formatMoneyValues(pedido2.getValorTotal()) %> &euro;</span>
				</div>
			<%} %>
			
			<div class="breakline2"></div>
		<%} %>
			
        <h3><fmt:message bundle="${content}" key="vd.veiculo" /></h3>        
        <div class="corpo_coluna">
			<fmt:message bundle="${content}" key="vd.matricula" /><br />
        	<span class="label"><%=Apr.value(pedido.getMatricula()) %></span>
        </div>
      	<div class="corpo_coluna">
      		<fmt:message bundle="${content}" key="vd.marca" /><br />
        	<span class="label"><%=Apr.value(pedido.getMarca()) %></span>
        </div>
        <div class="corpo_coluna">
			<fmt:message bundle="${content}" key="pedido.quotaparte" /><br />
          	<span class="label">----</span>
        </div>
       	<div class="corpo_coluna">
			<fmt:message bundle="${content}" key="vd.quadro" /><br />
          	<span class="label"><%=Apr.value(pedido.getNumQuadro()) %></span>
        </div>
        
        <div class="breakline2"></div>
                
		<%if(validacoes.isCompravenda() || validacoes.isLocacao()){ %>
	        <h3><fmt:message bundle="${content}" key="pedido.transaction" /></h3>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.datesale" /><br/>
	             <span class="label"><%=Apr.date(pedido.getDataNegocio()) %></span>
			</div>
			<div class="corpo_coluna">
	             <fmt:message bundle="${content}" key="pedido.contratdate" /><br/>
	             <span class="label"><%=Apr.date(pedido.getDataContrato()) %></span>
			</div>
			
			<div class="breakline2"></div>
		<%} %>
        
        <h3><fmt:message bundle="${content}" key="criacao.newrequesttitle1" /></h3>
      	
      	<div id="divPedido1">
	      	
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field1" /></label>
	        </div>
	        
	        <br class="breakline1" /><br />
	    
	    </div>
	    
	    <div id="divPedido2">
        
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isCompravenda()){%>checked="checked"<%}%> disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field2" /></label>
	        </div>
	        <br class="breakline1" />
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isReserva()){%>checked="checked"<%}%> disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field3" /></label>
	        </div>
	        <br class="break" />
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field4" /><br />
	          	<span class="label"><%=Apr.money(pedido.getQuantiaReserva()) %> &euro;</span>
	        </div>
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field5" /><br />
	          	<span class="label"><%=Apr.money(pedido.getClausulapenalReserva()) %> &euro;</span>
	        </div>
	        <div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(("S").equals(pedido.getRentacar())){%>checked="checked"<%}%> disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field6" /></label>
	        </div>
	        
	        <br class="break" /><br />
	        
	    </div>
	    
	    <div id="divPedido3">
        
	      	<div class="corpo_coluna">
				<label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isTransmissaoDoacao() || validacoes.isTransmissaoPartilhaHeranca() || validacoes.isTransmissaoPartilhaDivorcio() || validacoes.isTransmissaoFusao()){%>checked="checked"<%}%> disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field7" /></label>
	        </div>
	        
	        <br class="breakline1" />
	        
	        <div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field8" />:
	          	<span class="label">
	          		<%if(validacoes.isTransmissaoDoacao()){out.println(Constants.TIPO_TRANSMISSAODOACAO_DESC);} 
	          			else if(validacoes.isTransmissaoPartilhaHeranca()){out.println(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC);} 
	          			else if(validacoes.isTransmissaoPartilhaDivorcio()){out.println(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC);}
	          			else if(validacoes.isTransmissaoFusao()){out.println(Constants.TIPO_TRANSMISSAOFUSAO_DESC);}
	          		%></span>
	        </div>
	        
	        <br class="break" /><br />
	        
	    </div>
	    
	    <div id="divPedido4">
        
	      	<div class="corpo_coluna">
				<label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isLocacao()){%>checked="checked"<%}%> disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field9" /></label>
	        </div>
	        
	        <br class="breakline1" />
	        
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field10" /><br />
	          	<span class="label"><%=Apr.date(pedido.getDataInicioLocacao()) %></span>
	        </div>
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field11" /> <br />
	          	<span class="label"><%=Apr.date(pedido.getDataFimLocacao()) %></span>
	        </div>
	        
	        <br class="break" /><br />
	        
	    </div>
	    
	    <div id="divPedido5">
        
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isHipotecaLegal() || validacoes.isHipotecaJudicial()|| validacoes.isHipotecaVoluntaria()){%>checked="checked"<%}%> disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field12" /></label>
	        </div>
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field13" /></label>
	        </div>
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field14" /></label>
	        </div>
	        <br class="breakline1" />
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field4" /><br />
	          	<span class="label"><%=Apr.money(pedido.getQuantiaHpa()) %> &euro;</span>
	        </div>
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field15" /><br />
	          	<span class="label"><%=Apr.value(pedido.getDescritivoTribunal()) %></span>
	        </div>
	        
	        <br class="break" /><br />
	    
	    </div>
	    
	    <div id="divPedido6">
        
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field16" /></label>
	        </div>
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field17" /></label>
	        </div>
	        <br class="breakline1" />
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field18" /><br />
	          	<span class="label">----</span>
	        </div>
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.date" /><br />
	          	<span class="label">----</span>
	        </div>
	        
	        <br class="break" /><br />
	        
	    </div>
	    
	    <div id="divPedido7">
        
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field19" /></label>
	        </div>
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isRegistoAccao()){%>checked="checked"<%}%>disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field20" /></label>
	        </div>
	        <br class="breakline1" />
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.date" /><br />
	          	<span class="label"><%=Apr.date(pedido.getDataAa()) %></span>
	        </div>
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field15" /><br />
	          	<span class="label"><%=Apr.value(pedido.getDescritivoTribunal()) %></span>
	        </div>
	        
	        <br class="break" /><br />
	        
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isTransmissaoLocatario() || validacoes.isTransmissaoLocador() || validacoes.isAlteracaoLocacao() || validacoes.isCancelamentoMatricula() || validacoes.isDecisaoJudicial()){%>checked="checked"<%}%> disabled="disabled" />
					<fmt:message bundle="${content}" key="pedido.field21" />
				</label><br />
	          	<span class="label"><%if(validacoes.isTransmissaoLocatario() || validacoes.isTransmissaoLocador() || validacoes.isAlteracaoLocacao() || validacoes.isCancelamentoMatricula() || validacoes.isDecisaoJudicial()){out.println(pedido.getTipoPedidoApr());}else{%>----<%} %></span>
	        </div>
	        <div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field18" /><br />
	          	<span class="label"><%if(validacoes.isTransmissaoLocatario() || validacoes.isAlteracaoLocacao()){out.println(Apr.value(pedido.getNumApresentacaoRegisto()));}else{%>----<%} %></span>
	        </div>
	        <div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.date" /><br />
	          	<span class="label"><%if(validacoes.isTransmissaoLocatario() || validacoes.isAlteracaoLocacao()){out.println(Apr.date(pedido.getDataApresentacaoRegisto()));}else{%>----<%} %></span>
	        </div>		    
		    
		    <br class="break" /><br />        
        	    		    
		    <div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field22" /></label>
	        </div>
	        
	        <br class="breakline1" />
	        
	    </div>
        
        <div id="divPedido8">
	        
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){%>checked="checked"<%}%> disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field23" /></label>
	        </div>
	        <br class="breakline1" />
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field24" /><br />
	          	<span class="label"><%if(validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){out.println(Apr.nullToEmpty(pedido.getTipoPedidoApr()));}else{%>----<%} %></span>
	        </div>
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field18" /><br />
	          	<span class="label"><%if(validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){out.println(Apr.value(pedido.getNumApresentacaoRegisto()));}else{%>----<%} %></span>
	        </div>
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.date" /><br />
	          	<span class="label"><%if(validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){out.println(Apr.date(pedido.getDataApresentacaoRegisto()));}else{%>----<%} %></span>
	        </div>
	        
	        <br class="break" /><br />
	    
	    </div>
	    
	    <div id="divPedido9">
        
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isAlteracaoMorada()){%>checked="checked"<%}%> disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field25" /></label>
	        </div>
	        <br class="breakline1" />
	      	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isAlteracaoNome()){%>checked="checked"<%}%> disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field26" /></label>
	        </div>
	        <br class="breakline1" />
	      	<div class="corpo_coluna">
				<fmt:message bundle="${content}" key="pedido.field27" /><br />
	          	<span class="label"><%=Apr.value(pedido.getNomeAnterior()) %></span>
	        </div>
	        
	        <br class="break" /><br />
	        
	    </div>
	    
	    <div id="divPedido10">
	        
	        <div class="corpo_coluna">
	            <label class="checkbox1"><input type="checkbox" class="radio" <%if(validacoes.isSegundaViaMatricula()){%>checked="checked"<%}%> disabled="disabled" /><fmt:message bundle="${content}" key="pedido.field28" /></label>
	        </div>
	        <div class="corpo_coluna">
	            <label class="checkbox1"><input <%if(("D").equals(pedido.getMotivoSegundaVia())){%>checked="checked"<%} %> value="D" type="radio" name="checkMotivoSegundaVia" class="radio" disabled="disabled"/><fmt:message bundle="${content}" key="pedido.field29" /></label>
	        	<label class="checkbox1"><input <%if(("E").equals(pedido.getMotivoSegundaVia())){%>checked="checked"<%} %> value="E" type="radio" name="checkMotivoSegundaVia" class="radio" disabled="disabled"/><fmt:message bundle="${content}" key="pedido.field30" /></label>
	        </div>	 
	        
	    </div>
                
            <div id="divPedido11">                    
                <div class="corpo_coluna" class="field-line">                         
	            <input id="checkCertificadoMatriculaEspecial" name="checkCertificadoMatriculaEspecial" onclick="" value="" type="checkbox" class="radio" disabled checked/>
	            <label for="checkCertificadoMatriculaEspecial"><fmt:message bundle="${content}" key="pedido.pcertificadomatriculaespecial" /></label>                         
	        </div>
            </div>
                
            <%-- transferencia propriedade especial  --%>
            <div id="divPedido12" class="field-line">
                <div class="corpo_coluna">
                    <input id="checkTransferenciaPropriedadeEspecial" name="checkTransferenciaPropriedadeEspecial" onclick="" value="" type="checkbox" class="radio" disabled checked/>
                    <label for="checkTransferenciaPropriedadeEspecial"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeespecial" /></label>
                </div>
            </div>
                
            <%-- transferencia propriedade ALD --%>
            <div id="divPedido13" class="field-line">
                <div class="corpo_coluna">
                    <input id="checkTransferenciaPropriedadeALD" name="checkTransferenciaPropriedadeALD" onclick="" value="" type="checkbox" class="radio" disabled checked/>
                    <label for="checkTransferenciaPropriedadeALD"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeald" /></label>
                </div>
            </div>
        
        <div class="breakline2"></div>
		
		<%	// Sujeito Activo
			interveniente = (VoIntervenientes) session.getAttribute("intervSujA");
	      	if(interveniente!=null && interveniente.getNome()!=null){ %>
				<h3><fmt:message bundle="${content}" key="interv.satitle" /></h3>
			
				<%@include file="../jspf/intervenienteRegistoDetailTRD.jspf"%>
		<%} %>		
		
		<%	// Sujeito Passivo
			interveniente = (VoIntervenientes) session.getAttribute("intervSujP");
	      	if(interveniente!=null && interveniente.getNome()!=null){ %>
				<h3><fmt:message bundle="${content}" key="interv.sptitle" /></h3>
			
				<%@include file="../jspf/intervenienteRegistoDetailTRD.jspf"%>
		<%} %>
		
		<%	// Locatario
			interveniente = (VoIntervenientes) session.getAttribute("intervSujL");
	      	if(interveniente!=null && interveniente.getNome()!=null){ %>
				<h3><fmt:message bundle="${content}" key="interv.sltitle" /></h3>
			
				<%@include file="../jspf/intervenienteRegistoDetailTRD.jspf"%>
		<%} %>
		
		<%	// Utilizador
			interveniente = (VoIntervenientes) session.getAttribute("intervSujU");
	      	if(interveniente!=null && interveniente.getNome()!=null && !interveniente.isRemover()){ %>
				<h3><fmt:message bundle="${content}" key="interv.sutitle" /></h3>
			
				<%@include file="../jspf/intervenienteRegistoDetailTRD.jspf"%>
		<%} %>		
        
        <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
        <span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="criacao.help12" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()">
        	<img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" />
        </span>
        <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->
                
        <h3><fmt:message bundle="${content}" key="criacao.newrequesttitle4" /></h3>
        
        <%-- celebracao contrato --%>
        <div class="corpo_coluna">
      		<label class="checkbox1 <%if(validacoes.isCertificadoMatriculaEspecial() || validacoes.isTransferenciaPropriedadeEspecial()){%>enabled<%}%>">
                        <input type="checkbox" class="radio" name="hasContrato"
      			<%if(((validacoes.isCompravenda() || validacoes.isTransmissaoDoacao() || validacoes.isTransmissaoFusao() || validacoes.isTransferenciaPropriedadeALD()) && 
      				(("S").equals(pedido.getConfirmacaoOnline()) || 
      					(validacoes.isRepA() && validacoes.isRepP() && validacoes.isRepAcert() && validacoes.isRepPcert()))) || pedido.isCelebracaoContrato()){%>checked="checked"<%}%> 
      			<%if(!validacoes.isTransferenciaPropriedadeEspecial()){%>disabled="disabled"<%}%> />
      			<fmt:message bundle="${content}" key="detalhe.message3">
					<fmt:param><%=Apr.date(pedido.getDataNegocio()) %></fmt:param>
				</fmt:message>
			</label>
                                            <%if(validacoes.isTransferenciaPropriedadeEspecial() /*|| validacoes.isTransferenciaPropriedadeALD()*/){%><span class="obrigatorio">*</span><%}%>
        </div>                        
        
        <%-- sancoes penais aplicaveis --%>
        <%if(!(validacoes.isCertificadoMatriculaEspecial() || validacoes.isTransferenciaPropriedadeEspecial())){%>
        <br class="break" /><br />
        <div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(Constants.TIPO_SEGUNDAVIAMATRICULA.equals(pedido.getTipoPedido()) && ("E").equals(pedido.getMotivoSegundaVia())){%>checked="checked"<%}%> disabled="disabled" />
      			<fmt:message bundle="${content}" key="detalhe.message7" />
      		</label>
        </div>
        <%}%>
        
        <%-- procedimentos especiais --%>
        <%if (validacoes.isTransferenciaPropriedadeEspecial() || validacoes.isCertificadoMatriculaEspecial() || validacoes.isTransferenciaPropriedadeALD()){%>
        
        <input type="hidden" name="checkDeclararations"/>
        
        <%-- compra/venda - procedimento especial --%>
        <%if(validacoes.isTransferenciaPropriedadeEspecial()){%>                         
                    <br class="break" /><br />
                    <div class="corpo_coluna justify" style="margin-bottom:1em;"> 
                        <input type="checkbox" class="radio" name="noDocs" id="noDocs" <%if(pedido.isNoTrasmissaoPropriedade()){%>checked<%}%> <%if(Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo()) || !docs.isEmpty()){%>disabled<%}%> /> 
                        <label for="noDocs" <%if(!Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo()) && docs.isEmpty()){%>class="enabled"<%}%> ><fmt:message bundle="${content}" key="pedido.field36" /><%if(!Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo()) && docs.isEmpty()){%><span class="obrigatorio">*</span><%}%></label>
                    </div>
                    <br class="break" />
                    <div class="corpo_coluna justify">                        
                        <input type="checkbox" class="radio" name="requerenteIdoneidade" id="requerenteIdoneidade" <%if(pedido.isRequerenteIdoneidade()){%>checked<%}%>/> 
                        <label for="requerenteIdoneidade" class="enabled"><fmt:message bundle="${content}" key="pedido.field37" /><span class="obrigatorio">*</span></label>
                    </div>                       
        <%}%>
        
        <%-- certificado matricula - procedimento especial --%>
        <%if(validacoes.isCertificadoMatriculaEspecial()){%>
        <br class="break" /><br />
        <div class="corpo_coluna justify" style="margin-bottom:1em">
                <input type="checkbox" class="radio" name="veiculoOwner" id="veiculoOwner" <%if(pedido.isVeiculoOwner()){%>checked<%}%> /> 
                <label for="veiculoOwner" class="enabled"><fmt:message bundle="${content}" key="pedido.field34" /><span class="obrigatorio">*</span></label>
        </div>
        <br class="break" />
        <div class="corpo_coluna justify">
                <input type="checkbox" class="radio" name="declaranteIdoneidade" id="declaranteIdoneidade"  <%if(pedido.isRequerenteIdoneidade()){%>checked<%}%> /> 
                <label for="declaranteIdoneidade" class="enabled"><fmt:message bundle="${content}" key="pedido.field38" /><span class="obrigatorio">*</span></label>
        </div>        
        <%}%>
        
        <%-- tranferencia propriedade ALD --%>
        <%if(validacoes.isTransferenciaPropriedadeALD()){%>
        <br class="break" /><br />
        <div class="corpo_coluna justify" style="margin-bottom:1em">
                <input type="checkbox" class="radio" name="sellerAproved" id="sellerAproved" disabled/> 
                <label for="sellerAproved"><fmt:message bundle="${content}" key="detalhe.message12" /></label>
        </div>
        <%}
        
        }%>       
        
              <%-- tribunal arbitral --%>      
      	<%if(validacoes.isCompravenda() && !Constants.TIPO_COMPRAVENDA_RESERVA.equals(pedido.getTipoPedido())){
      		if(Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo()) && pedido.getTipoConfirmacao()!=null && pedido.getTipoConfirmacao().equals(Constants.TIPO_CERT_CIDADAO)){ 
      	%>
		       <br class="break" /><br />	
                                    <div class="corpo_coluna">
		      		<label class="checkbox1"><input id="checkTribunal" name="checkTribunal" type="checkbox" class="radio" /></label>
	      			<fmt:message bundle="${content}" key="detalhe.message4">
						<fmt:param><%=props.getPropertyValue("AO_URL_CASA") %></fmt:param>
						<fmt:param><%=props.getPropertyValue("AO_URL_REGULAMENTO") %></fmt:param>
					</fmt:message>					
		        </div>
	    <%	}
      	}	
      	%>
        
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
   			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />"  /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
			<span class="go"><a href="CertificadosController?action=novoregisto3&requestTimestamp=<%= timestamp %>"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.back" />"  /> <fmt:message bundle="${content}" key="geral.back" /> </a></span>
			<span class="go"><span id="continuar" class="submit-lightbox" onclick="javascript:submitFormPedido();" onkeypress="javascript:submitFormPedido();" title="<fmt:message bundle="${content}" key="geral.confirm" />"><fmt:message bundle="${content}" key="geral.confirm" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.confirm" />" /></span></span>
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
                                                          <%if(validacoes.isCertificadoMatriculaEspecial()){%> 
                                                                <fmt:message bundle="${content}" key="criacao.newrequeststep3.cert.matricula"/>
                                                          <%}else if(validacoes.isTransferenciaPropriedadeEspecial()){%>
               
                                                         <%}else{%>
                                                                <fmt:message bundle="${content}" key="criacao.newrequeststep3" />
                                                         <%}%>                                     
		  		<%}%>  
				<li class="etapa"><span>4</span><fmt:message bundle="${content}" key="criacao.newrequeststep4" /></li>
				<li><span>5</span><fmt:message bundle="${content}" key="criacao.newrequeststep5" /></li>
			</ul>
	  	</div>
	</div>
</form>
</div>
<script type="text/javascript"><!--//--><![CDATA[//><!--
	p = new ValidacaoPedido(<%=valPedido %>);
		
	escondeDivsPedido(p);
	
//--><!]]></script>
<%@include file='footer.jsp'%>