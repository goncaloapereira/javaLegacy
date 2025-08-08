<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); 
response.setHeader("Cache-Control","no-cache");
response.setHeader("Pragma","no-cache");
response.setDateHeader("Expires",0);%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoSuprimentos"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%> 
<%@page import="novabase.itij.autoonline.data.VoRefMbPedido"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%@page import="novabase.itij.autoonline.business.BusinessCertificadoMatricula"%>
<%@page import="novabase.itij.autoonline.bean.Validacoes"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.utils.AppUtils.Enumerations"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="novabase.itij.autoonline.data.VoSuprimentos.JsComplemento"%>

<%
	String timestamp = (String) request.getAttribute("requestTimestamp");
	
	VoPedidosRegisto pedido = (VoPedidosRegisto) session.getAttribute("pedido");
	VoPedidosRegisto pedidoActo2 = (VoPedidosRegisto) session.getAttribute("pedido2");
	VoPedidosRegisto pedidoBase = null;
	VoPedidosRegisto pedidoSuprimento = pedido.getUltimoSuprimento();
	VoPedidosRegisto pedidoSuprimentoActo2 = (pedidoActo2==null?null:pedidoActo2.getUltimoSuprimento());
	VoRefMbPedido refMb =  (VoRefMbPedido) session.getAttribute("refMb");
	String listaDocumentos = (String) request.getAttribute("listaDocumentos");
	VoIntervenientes interveniente = null; 
	VoIntervenientes representante = null; 
		
	String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
	String dataActual=(request.getAttribute("dataActual")==null)?"":(String)request.getAttribute("dataActual");
	String relatorio =(session.getAttribute("relatorio")==null)?"":(String)session.getAttribute("relatorio");
        
        // cmp
        final JsComplemento jsComplemento = Enumerations.contains(request.getAttributeNames(), "jsComplemento") 
                ? ((JsComplemento) request.getAttribute("jsComplemento")) 
                : new JsComplemento(); 
        
        final JsComplemento jsComplemento2 = Enumerations.contains(request.getAttributeNames(), "jsComplemento2") 
                ? ((JsComplemento) request.getAttribute("jsComplemento2")) 
                : new JsComplemento(); 
        
        String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
        final String errorMsg = StringUtils.defaultString((String)request.getAttribute("errorMsg"));
	
	BusinessCertificadoMatricula bcm = new BusinessCertificadoMatricula();
	String estadoEmissao=(request.getAttribute("estadoEmissao")==null)?"":(String)request.getAttribute("estadoEmissao");
%>
<%@include file="header.jsp"%>

<div id="lightbox" class="overlay">
    <img src="../includes/images/loader.gif"/>
</div>
<form action="ConservatoriasController?action=alteradetalhe" method="post" name="init" id="pedidoDetalhe">
<div class="corpo">
	<div class="middle_2col">
		<input type="hidden" value="<%= timestamp %>" name="requestTimestamp" id="requestTimestamp" />
		<input type="hidden" value="1" name="formtype" />
		<input type="hidden" value="<%=pedido.getNumPedido() %>" name="numPedido" id="numPedido" />	
		<input type="hidden" value="<%=pedido.getTipoPedido() %>" name="tipoPedido" id="tipoPedido" />
		<input type="hidden" value="<%=Apr.nullToEmpty(pedidoActo2==null?null:pedidoActo2.getTipoPedido()) %>" name="tipoPedidoActo2" id="tipoPedidoActo2" />	
		<input type="hidden" value="<%=pedido.getTipoPedidoApr() %>" name="tipoPedidoApr" id="tipoPedidoApr" />
		<input type="hidden" value="<%=Apr.nullToEmpty(pedidoActo2==null?null:pedidoActo2.getTipoPedidoApr()) %>" name="tipoPedidoActo2Apr" id="tipoPedidoActo2Apr" />
		<input type="hidden" value="<%=pedido.getEstado() %>" name="oldEstadoPedido" id="oldEstadoPedido" />
		<input type="hidden" value="<%=Apr.nullToEmpty(pedidoActo2==null?null:pedidoActo2.getEstado()) %>" name="oldEstadoPedidoActo2" id="oldEstadoPedidoActo2" />		
		<input type="hidden" value="<%=Apr.date(pedido.getDataPublicacao()) %>" name="data_publicacao" id="data_publicacao" />
		<input type="hidden" value="<%=dataActual %>" name="data_actual" id="data_actual" />
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			voltar para:
				<% if (relatorio.equals("S")){ %>
					<a href="ConservatoriasController?action=backrelatorio">Conservatórias</a>
				<% }else{ %>
					<a href="ConservatoriasController?action=backpedidosconsulta">Conservatórias</a>
				<% } %>
				&raquo; detalhe do pedido <%=pedido.getNumPedido() %>
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Pedido <%=pedido.getNumPedido()%></h1>
		<%if ((pedido.getEstado().equals(Constants.APRESENTADO) && 
			  	(Constants.USER_ACTUALIZA_PAGAMENTOS.equals(pedido.getAlteradoPor()) ||
			  	(Constants.USER_CONCLUI_SUPRIMENTOS.equals(pedido.getAlteradoPor())))) ||
			  (pedidoActo2 != null && pedidoActo2.getEstado().equals(Constants.APRESENTADO) && 
			  	(Constants.USER_ACTUALIZA_PAGAMENTOS.equals(pedidoActo2.getAlteradoPor()) ||
			  	(Constants.USER_CONCLUI_SUPRIMENTOS.equals(pedidoActo2.getAlteradoPor())))))
		{%>
	        <div class="warning">
	        	O pedido passou automaticamente para o estado Apresentado, dado que o utente não 
	        	supriu as deficiências detectadas, ao fim do prazo estipulado. 
			</div>
        <%} %>			   
		<div class="corpo_coluna">
			<br/>
			<a href="ConservatoriasController?action=verregistocomprovativo&requestTimestamp=<%= timestamp %>&numPedido=<%=pedido.getNumPedido() %>" target="_blank">visualizar comprovativo </a>
			<% if (bcm.mostrarEstadoOrdemEmissao(pedido, (VoIntervenientes) session.getAttribute("intervRepA"))){ %>
				<br/><br/>
				
				<% if (!estadoEmissao.contains("error.message")) { %>
					<%=estadoEmissao%>
					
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
					</span>			
				</div>
				<%}%>

							
			<% } %>
	   	</div>
	   	<br class="break" /><br/>
		<p>&nbsp;</p>
			<% if(!mensagemErro.equals("")){
					 String code = "";
					 int initpos = 0;
					 int finalpos = 0;
					 String msg = "";
					 
		        %>
					<div class="warning">
						<span class="obrigatorio">
						
							<b><%out.println("  ");%></b> 	
							<fmt:message bundle="${content}" key="error.message69" />
				       		 
				       		<%for(int i =0;i <mensagemErro.length(); i++){				       			
				       			
				       			if(mensagemErro.charAt(i) == '|'){				       		
				       				
				       				finalpos = i;
				       				msg = mensagemErro.substring(initpos,finalpos);%>
				       				
				       			
						       		<%	if(msg.substring(0,6).equals("error.")){
											if(msg.substring(6,13).equals("message")){
												if(msg.length()-13 == 2){
													code = " E0" + msg.substring(13,msg.length()) + " ";
												}else if(mensagemErro.length()-13 == 1){
													code = " E00" + msg.substring(13,msg.length()) + " ";
												}else{
													code = " E" + msg.substring(13,msg.length()) + " ";
												}
											}
										}
						       		 %>	
				       			
				       				<b><%out.println(code);code = "";%>	</b> 
									<fmt:message bundle="${content}" key="<%=msg%>" />
								
									<%initpos = finalpos+1;%>
									
								<%} %>
							<%} %>
						</span>
					</div>
							
			<%} %>
                        
                        <%if (errorMsg.length() > 0) {%>
                        <div class="error">
				<span class="obrigatorio">
                                    <b>
                                        <%=errorMsg%>
                                    </b> 	
		       		 </span>
			</div>
                        <%}%>
                        
                        <%-- Success Message --%>
                        <%if (Enumerations.contains(request.getAttributeNames(), "goodMessage")) {%>                            
                            <div class="goodMessage" style="padding:1.3em">
                                <%=request.getAttribute("goodMessage")%>
                            </div>                        
                        <%}%>
                        
		
<!-- PEDIDO 1 -->
		<h2 class="request-desc">Ato de <%=pedido.getTipoPedidoApr()%>
		<%if(Constants.TIPO_SUPRIMENTO.equals(pedido.getTipoPedido()) || Constants.TIPO_CMP.equals(pedido.getTipoPedido())) {
			VoSuprimentos suprimento = pedido.getSuprimentoToSuprimentoPedido();
			if(suprimento != null) {
				pedidoBase = suprimento.getPedidoFromSuprimentoPedidos();
				if(pedidoBase != null) { %> 
					do Pedido <%=pedidoBase.getNumPedido()%>
				<%}
			}
		}%></h2>
		
		<%if(Constants.TIPO_SUPRIMENTO.equals(pedido.getTipoPedido()) || Constants.TIPO_CMP.equals(pedido.getTipoPedido())) { 
			if(pedidoBase != null) { %>
				<a href="ConservatoriasController?action=verregistocomprovativo&requestTimestamp=<%= timestamp %>&numPedido=<%=pedidoBase.getNumPedido()%>" target="_blank">
					visualizar pedido original
				</a>
				<br/><br/>
			<%}
		}%>
		
		<%if(perfil.equals(Constants.PERFIL_ADMIN) && pedido.isEstadoEditavelAdmin()){ %>
			<div class="corpo_coluna">
				<label for="n_apresentacao">Nº Apresentação</label><br/>
                                <input onkeypress="return ValidateInput('integer',init,'n_apresentacao','Nº Apresentação',0,5,0,true,event);" id="n_apresentacao" name="n_apresentacao" type="text" value="<%=Apr.nullToEmpty(pedido.getNumApresentacao()) %>" maxlength="5" class="not-cmp"/>
			</div>
			<div class="corpo_coluna">
		        <label for="n_conta">Nº Conta</label><br/>
		        <input onkeypress="return ValidateInput('integer',init,'n_conta','Nº Conta',0,5,0,true,event);" id="n_conta" name="n_conta" type="text" value="<%=Apr.nullToEmpty(pedido.getNumConta()) %>" maxlength="5" class="not-cmp"/>
			</div>
			<div class="corpo_coluna">
		       	<label for="data_apresentacao">Data de Apresentação</label><br/>
		       	<input id="data_apresentacao" name="data_apresentacao" type="text" value="<%=Apr.nullToEmptyDatetime(pedido.getDataApresentacao()) %>" class="not-cmp"/>
				<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_apresentacao'),event);" />
			    <div class="exemplo">DD-MM-AAAA HH:MI:SS</div>
			</div>			
		<%} else { %>
			<div class="corpo_coluna">
	            Nº Apresentação<br/>
	            <span class="label"><%=Apr.value(pedido.getNumApresentacao()) %></span>
			</div>
			<div class="corpo_coluna">
             	Nº Conta<br/>
	        	<span class="label"><%=Apr.value(pedido.getNumConta()) %></span>
			</div>
			<div class="corpo_coluna">
	            Data de Apresentação<br/>
	            <span class="label"><%=Apr.datetime(pedido.getDataApresentacao()) %></span>
			</div>
		<%} %>			
		<br class="break" /><br/>
                
                
                
                
                
		
		<%if((!perfil.equals(Constants.PERFIL_ADMIN) && !pedido.isEstadoEditavel()) 
				|| (perfil.equals(Constants.PERFIL_ADMIN) && !pedido.isEstadoEditavelAdmin())
				|| (pedido.getTipoPedido().equals(Constants.TIPO_SUPRIMENTO))){ %>
                                <div class="corpo_coluna">
                                    Estado do Pedido<br/>
                                    <span class="label"><%=pedido.getEstadoApr()%></span>
                                    <input type="hidden" value="<%=pedido.getEstado()%>" name="estadoPedido" id="estadoPedido" />
                                </div>	
                                <br class="break" /><br/>
                                
                                
                                    <%--<div class="break"></div>
                                    <h2>Complemento de Preparo</h2>--%>                                
                                    <%--
                                    <div class="corpo_coluna cmp">
                                        <label for="cmp_artigo">Artigo</label><br/>
                                        <input id="cmp_artigo" name="cmp_artigo" type="text" value="" size="45" maxlength="160" />
                                    </div>
                                    --%>
                                    <%--<div class="corpo_coluna">
                                        <label>Valor</label><br/>
                                        <span class="label"><%=Utils.formatMoneyValues(pedido.getValor())%></span>
                                    </div>
                                    <br class="break" /><br/>--%>
                                
                                
                                <div class="corpo_coluna">
                                    <label for="observacoes">Motivo</label><br/>
                                    <textarea id="observacoes" name="observacoes" rows="10" cols="70" readonly="readonly" ><%=Apr.value(Apr.substringComment(pedido))%></textarea>
                                </div>
		<%} else { %>
	        <%if (pedido.getEstado().equals(Constants.CORRECTIVO) && pedidoSuprimento != null && 
	    			(pedidoSuprimento.getEstado()!=Constants.CANCELADO || 
	    					pedidoSuprimento.getEstado()!=Constants.RECUSADO ||
	    					pedidoSuprimento.getEstado()!=Constants.CONCLUIDO)) {%>
		        <div class="warning">
		        	O estado do pedido não pode ser alterado até que o suprimento
		        	<a href="#lista_suprimentos"><%=pedidoSuprimento.getNumPedido()%></a>
		        	seja corrigido pelo utente ou seja cancelado automaticamente nos termos legais.
				</div>
				<div class="corpo_coluna">
	            	Estado do Pedido<br/>
	            	<span class="label"><%=pedido.getEstadoApr() %></span>
	            	<input type="hidden" value="<%=pedido.getEstado() %>" name="estadoPedido" id="estadoPedido" />
				</div>
				<br class="break" /><br/>                                
                                
                                 <%-- CMP --%>                                 
                                <div class="cmp-form">
                                    <div class="break"></div>
                                    <h2>Complemento de Preparo</h2>                                
                                    <div class="corpo_coluna cmp">
                                        <label for="cmp_artigo">Artigo</label><br/>
                                        <input id="cmp_artigo" name="cmp_artigo" type="text" value="" size="45" maxlength="50" class="cmp-input-string"/>
                                        <div class="exemplo">Exemplo: art.25º, nº1.8 RERN</div>
                                    </div>
                                    <div class="corpo_coluna" style="margin-left:1em;">                                        
                                        <label for="cmp_valor">Valor</label><br/>                                        
                                        <input  id="cmp_valor" name="cmp_valor" type="text" maxlength="7" size="8" value="0,00" class="numeric"
                                                onkeypress="return ValidateInput('decimal',init,'cmp_valor','Valor',0,7,2,true,event);"
                                                onmouseover="Tip('X,XX', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()"/> €                                        
                                    </div>
                                    <br class="break" /><br/>
                                </div>                                
                                <%-- /CMP --%>                                
                                
				<div class="corpo_coluna">
		            <label for="observacoes">Motivo</label><br/>
		            <textarea id="observacoes" name="observacoes" rows="10" cols="70" readonly="readonly" class="cmp-input-string"><%=Apr.value(Apr.substringComment(pedido)) %></textarea>
		        </div>
			<%} else { %>
				<div class="corpo_coluna">
					<label for="estadoPedido">Estado do Pedido<span class="obrigatorio">*</span></label><br/>
					<select name="estadoPedido" id="estadoPedido" class="request-status not-cmp">
						<%=Utils.optionsEstadosConservatorias(pedido, perfil) %>
			   		</select>
				</div>
				<br class="break" /><br/>
                                
                                <%-- CMP --%>                                
                                <div class="cmp-form">
                                    <div class="break"></div>
                                    <h2>Complemento de Preparo</h2>                                
                                    <div class="corpo_coluna cmp">
                                        <label for="cmp_artigo">Artigo</label><br/>
                                        <input id="cmp_artigo" name="cmp_artigo" type="text" value="" size="45" maxlength="50" class="cmp-input-string"/>
                                        <div class="exemplo">Exemplo: art.25º, nº1.8 RERN</div>
                                    </div>
                                    <div class="corpo_coluna" style="margin-left:1em;">                                        
                                        <label for="cmp_valor">Valor</label><br/>                                        
                                        <input  id="cmp_valor" name="cmp_valor" type="text" maxlength="7" size="8" value="0,00" class="numeric"
                                                onkeypress="return ValidateInput('decimal',init,'cmp_valor','Valor',0,7,2,true,event);"                                                  
                                                onmouseover="Tip('X,XX', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()"/> €                                        
                                    </div>
                                    <br class="break" /><br/>
                                </div>                                
                                <%-- /CMP --%>
                                
				<div class="corpo_coluna">
					<label for="observacoes">Motivo</label><br/>
					<textarea onblur="stripHTML(this)" id="observacoes" name="observacoes" rows="10" cols="70" class="cmp-input-string" <%=Constants.TIPO_CMP.equals(pedido.getTipoPedido()) ? "readonly" : ""%>><%=Apr.nullToEmpty(Apr.substringComment(pedido)) %></textarea><br/>
					<strong>Todas as alterações proferidas no conteúdo da caixa "Motivo" serão sempre visualizadas
					pelo utente, quer por email, quer por consulta do pedido.</strong>
				</div>
			<%} %>			   
		<%} %>
                
                
             
                
                
		
		<br class="break" /><br/>	
		
<!-- PEDIDO 2 -->
		<% if (pedidoActo2!=null && pedidoActo2.getTipoPedido()!=null) { %>
			<div class="break"></div>
                        <h2 class="request-desc2">Ato de <%=pedidoActo2.getTipoPedidoApr()%></h2>
						
			<%if(perfil.equals(Constants.PERFIL_ADMIN) && pedidoActo2.isEstadoEditavelAdmin()){ %>
				<% if(!pedidoActo2.getTipoPedido().equals(Constants.TIPO_RESERVA)){ %>
				   	 <div class="corpo_coluna">
		                <label for="n_apresentacaoActo2">Nº Apresentação</label><br/>
		                <input onkeypress="return ValidateInput('integer',init,'n_apresentacaoActo2','Nº Apresentação',0,5,0,true,event);" id="n_apresentacaoActo2" name="n_apresentacaoActo2" type="text" value="<%=Apr.nullToEmpty(pedidoActo2.getNumApresentacao()) %>" maxlength="5" class="not-cmp"/>
				     </div>
			   	<%} %>
				<div class="corpo_coluna">
					<label for="n_contaActo2">Nº Conta</label><br/>
				    <input onkeypress="return ValidateInput('integer',init,'n_contaActo2','Nº Conta',0,5,0,true,event);" id="n_contaActo2" name="n_contaActo2" type="text" value="<%=Apr.nullToEmpty(pedidoActo2.getNumConta()) %>" maxlength="5" class="not-cmp"/>
				</div>
		     	<% if(!pedidoActo2.getTipoPedido().equals(Constants.TIPO_RESERVA)){ %>
					<div class="corpo_coluna">
			        	<label for="data_apresentacaoActo2">Data de Apresentação</label><br/>
			            <input id="data_apresentacaoActo2" name="data_apresentacaoActo2" type="text" value="<%=Apr.nullToEmptyDatetime(pedidoActo2.getDataApresentacao()) %>" class="not-cmp"/>
					    <img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_apresentacaoActo2'),event);" />
					    <div class="exemplo">DD-MM-AAAA HH:MI:SS</div>
				    </div>
				<%} else { %>
					<input type="hidden" value="<%=Apr.nullToEmptyDatetime(pedidoActo2.getDataApresentacao()) %>" name="data_apresentacaoActo2" id="data_apresentacaoActo2" />
				<%} %>				
			
			<%} else { %>
				<% if(!pedidoActo2.getTipoPedido().equals(Constants.TIPO_RESERVA)){ %>
					<div class="corpo_coluna" >
			            Nº Apresentação<br/>
			            <span class="label"><%=Apr.value(pedidoActo2.getNumApresentacao()) %></span>
					</div>
				<%} %>
				<div class="corpo_coluna">
					Nº Conta<br/>
					<span class="label"><%=Apr.value(pedidoActo2.getNumConta()) %></span>
				</div>
				<div class="corpo_coluna">
					Data de Apresentação<br/>
					<span class="label"><%=Apr.datetime(pedidoActo2.getDataApresentacao()) %></span>
				</div>
			<%} %>
		    
		    <br class="break" /><br/>
		     
			<%if((!perfil.equals(Constants.PERFIL_ADMIN) && !pedidoActo2.isEstadoEditavel())
					|| (perfil.equals(Constants.PERFIL_ADMIN) && !pedidoActo2.isEstadoEditavelAdmin())
					|| (pedidoActo2.getTipoPedido().equals(Constants.TIPO_SUPRIMENTO))){ %>
				<div class="corpo_coluna">
		        	Estado do Pedido<br/>
	             	<span class="label"><%=pedidoActo2.getEstadoApr() %></span>
	             	<input type="hidden" value="<%=pedidoActo2.getEstado() %>" name="estadoPedidoActo2" id="estadoPedidoActo2"/>
				</div>
				<br class="break" /><br/>
				<div class="corpo_coluna">
		            <label for="observacoesActo2">Motivo</label><br/>
		            <textarea id="observacoesActo2" name="observacoesActo2" rows="10" cols="70" readonly="readonly" class="not-cmp"><%=Apr.value(pedidoActo2.getComentarios()) %></textarea>
		        </div>
			<%} else { %>
		        <%if (pedidoActo2.getEstado().equals(Constants.CORRECTIVO) && pedidoSuprimentoActo2 != null && 
		    			(pedidoSuprimentoActo2.getEstado()!=Constants.CANCELADO || 
		    					pedidoSuprimentoActo2.getEstado()!=Constants.RECUSADO ||
		    					pedidoSuprimentoActo2.getEstado()!=Constants.CONCLUIDO)) {%>
                                                        <div class="warning">
                                                            O estado do pedido não pode ser alterado até que o suprimento
                                                            <a href="#lista_suprimentos"><%=pedidoSuprimentoActo2.getNumPedido()%></a>
                                                            seja corrigido pelo utente ou seja cancelado automaticamente nos termos legais.
                                                        </div>
                                                        <div class="corpo_coluna">
                                                            Estado do Pedido<br/>
                                                            <span class="label"><%=pedidoActo2.getEstadoApr()%></span>
                                                            <input type="hidden" value="<%=pedidoActo2.getEstado()%>" name="estadoPedidoActo2" id="estadoPedidoActo2" />
                                                        </div>
                                                        <br class="break" /><br/>
                                                        
                                                        
                                                        <%-- CMP Pedido Composto --%>                                                        
                                                       <div class="cmp-form cmp-form-compound">
                                                           <div class="break"></div>
                                                           <h2>Complemento de Preparo</h2>                                                           
                                                           <div class="corpo_coluna cmp">
                                                               <label for="cmp_artigo2">Artigo</label><br/>
                                                               <input id="cmp_artigo2" name="cmp_artigo2" type="text" value="" size="45" maxlength="50" class="cmp-input-string"/>
                                                               <div class="exemplo">Exemplo: art.25º, nº1.8 RERN</div>
                                                           </div>
                                                           <div class="corpo_coluna" style="margin-left:1em;">                                        
                                                               <label for="cmp_valor2">Valor</label><br/>                                                               
                                                               <input  id="cmp_valor2" name="cmp_valor2" type="text" maxlength="7" size="8" value="0,00" class="numeric"
                                                                       onkeypress="return ValidateInput('decimal',init,'cmp_valor2','Valor',0,7,2,true,event);"
                                                                       onmouseover="Tip('X,XX', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()"/>                                                                  
                                                           </div>
                                                           <br class="break" /><br/>
                                                       </div>                                                       
                                                       <%-- /CMP Pedido Composto --%>
                                                        
                                                        
                                                        <div class="corpo_coluna">
                                                            <label for="observacoesActo2">Motivo</label><br/>
                                                            <textarea id="observacoesActo2" name="observacoesActo2" rows="10" cols="70" readonly="readonly"><%=Apr.value(pedidoActo2.getComentarios())%></textarea>
                                                        </div>
				<%} else { %>
					<%if (pedidoActo2.getEstado().equals(Constants.APRESENTADO) && !Apr.nullToEmpty(pedidoActo2.getComentarios()).equals("")) {%>
			        <%} %>			   
					<div class="corpo_coluna">
						<label for="estadoPedidoActo2">Estado do Pedido<span class="obrigatorio">*</span></label><br/>
						<select name="estadoPedidoActo2" id="estadoPedidoActo2" class="request-status not-cmp">
							<%=Utils.optionsEstadosConservatorias(pedidoActo2, perfil) %>
				   		</select>
					</div>
                                                <br class="break" /><br/>
                                                
                                                <%-- CMP Pedido Composto --%>                                                
                                                <div class="cmp-form cmp-form-compound">
                                                    <div class="break"></div>
                                                    <h2>Complemento de Preparo</h2>                                
                                                    <div class="corpo_coluna cmp">
                                                        <label for="cmp_artigo2">Artigo</label><br/>
                                                        <input id="cmp_artigo2" name="cmp_artigo2" type="text" value="" size="45" maxlength="50" class="cmp-input-string"/>
                                                        <div class="exemplo">Exemplo: art.25º, nº1.8 RERN</div>
                                                    </div>
                                                    <div class="corpo_coluna" style="margin-left:1em;">                                        
                                                        <label for="cmp_valor2">Valor</label><br/>                                                        
                                                        <input  id="cmp_valor2" name="cmp_valor2" type="text" maxlength="15" size="8" value="0,00" class="numeric"
                                                                onkeypress="return ValidateInput('decimal',init,'cmp_valor2','Valor',0,7,2,true,event);"
                                                                onmouseover="Tip('X,XX', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()"/>                                                        
                                                    </div>
                                                    <br class="break" /><br/>
                                                </div>                                                
                                                <%-- /CMP Pedido Composto --%>
                                                
                                                
					
					<div class="corpo_coluna">
						<label for="observacoesActo2">Motivo</label><br/>
						<textarea onblur="stripHTML(this)" id="observacoesActo2" name="observacoesActo2" rows="10" cols="70" class="cmp-input-string"><%=Apr.nullToEmpty(pedidoActo2.getComentarios()) %></textarea><br/>
						<strong>Todas as alterações proferidas no conteúdo da caixa "Motivo" serão sempre visualizadas
						pelo utente, quer por email, quer por consulta do pedido.</strong>
					</div>
			   	<%} %>			   
			<%} %>
			
			<br class="break" /><br/>
		<%} %>
			
<!-- COMUM -->	
		<div class="corpo_coluna">
        	N&ordm; Pedido
        </div>
        <br/>
		<div class="corpo_coluna label">
        	<%=pedido.getNumPedido() %>
        </div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
             Data de Pedido<br/>
             <span class="label"><%=Apr.datetime(pedido.getDataPedido()) %></span>
		</div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
             Data de Pagamento<br/>
             <span class="label"><%= Apr.datetime(refMb.getDataPagamento()) %></span>
		</div>
		<div class="corpo_coluna">
             Data de Publicação<br/>
             <span class="label"><%=Apr.datetime(pedido.getDataPublicacao())%></span>
		</div>
		<br class="break"/><br/>
		
		<!-- Pagamento -->
		<%@include file="../jspf/pagamentoDetail.jspf"%>
		
		<!-- Pagamento de Suprimento -->
		<%@include file="../jspf/pagamentoSuprimentoDetail.jspf"%>
                
                <!-- Pagamento de Complementos -->
		<%@include file="../jspf/pagamentoComplementoDetail.jspf"%>
		
		<div class="break"></div>
		<h2>Acerto</h2>
		<%if(pedido.isEstadoEditavel() || (pedidoActo2 != null && pedidoActo2.getEstado() != null && pedidoActo2.isEstadoEditavel())){ %>
			<div class="corpo_coluna">
	             Data<br/>
	             <span class="label"><%=Apr.date(pedido.getDataAcerto()) %></span>
			</div>
			<div class="corpo_coluna" >
	             <label for="descricao_acerto">Descrição</label><br/>
	             <input id="descricao_acerto" name="descricao_acerto" type="text" value="<%=Apr.nullToEmpty(pedido.getDescricaoAcerto()) %>" size="45" maxlength="160" class="not-cmp"/>
			</div>
			<div class="corpo_coluna">
	             <label for="valor_acerto">Valor</label><br/>
                     <input onkeypress="return ValidateInput('decimal',init,'valor_acerto','Valor do Acerto',0,15,2,true,event);" id="valor_acerto" name="valor_acerto" type="text" value="<%=Utils.formatMoneyValues(pedido.getValorAcerto()) %>" maxlength="15" class="not-cmp"/>
			</div>
		<%}else{ %>
			<div class="corpo_coluna">
	             Data<br/>
	             <span class="label"><%=Apr.date(pedido.getDataAcerto()) %></span>
			</div>
			<div class="corpo_coluna" >
	             Descrição<br/>
	             <span class="label"><%=Apr.value(pedido.getDescricaoAcerto()) %></span>
			</div>
			<div class="corpo_coluna">
	             Valor<br/>
	             <span class="label"><%=Utils.formatMoneyValues(pedido.getValorAcerto()) %> &euro;</span>
	             <input type="hidden" value="<%=pedido.getValorAcerto() %>" name="valor_acerto" id="valor_acerto" />
			</div>
		<%} %>
		<br class="break"/><br/>
		<%if(session.getAttribute("intervRepA") != null || session.getAttribute("intervRepL") != null || session.getAttribute("intervRepP") != null){ %>
        	<div class="break"></div>
        <%}%>
<%
     	// Representante Sujeito Activo/Comprador
		representante = (VoIntervenientes) session.getAttribute("intervRepA");
%>
		<%if(representante !=null && representante.getNome()!=null){ %>
			<h2>Representante do Sujeito Activo</h2>
			
			<%@include file="../jspf/representanteDetail.jspf"%>
			
	  	<%} %>
<%
     	// Representante do Locatario
		representante = (VoIntervenientes) session.getAttribute("intervRepL");
%>        
		<%if(representante != null && representante.getNome()!=null){ %>
			<h2>Representante do Outro Interveniente</h2>
			
			<%@include file="../jspf/representanteDetail.jspf"%>
				
		<%}%>				        
<%
     	// Representante Sujeito Passivo/Vendedor
		representante = (VoIntervenientes) session.getAttribute("intervRepP");
%>        
		<%if(representante != null && representante.getNome()!=null){ %>
			<h2>Representante do Sujeito Passivo</h2>
			
			<%@include file="../jspf/representanteDetail.jspf"%>
			
	  	<%} %>
		<div class="break"></div>
		<h2>Aprovação Online </h2>
		<div class="corpo_coluna">
  			Tipo
  			<br/>
  			<span class="label"><%=pedido.getConfirmacaoOnlineApr() %></span>
  		</div>
		<br class="break"/>
		<br/>
		<%if(pedido.getTipoConfirmacao() != null && !Apr.nullToEmpty(pedido.getTipoConfirmacao()).equals("")){ %>
		<div class="corpo_coluna">
			Na qualidade de:
		 	<br/>
		  	<span class="label"><%=pedido.getTipoConfirmacaoApr() %></span>
		</div>
		<br class="break"/><br/>
		<%} %>
	
		<%if(!listaDocumentos.equals("")){ %>
			<div class="break"></div>
			<h2>Documentos Anexados</h2>
			<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
			  <tr><th>Nome </th></tr>
			  <%=listaDocumentos %>
			</table>
			<br class="break"/><br/>
		<%} %>	
		<div class="break"></div>
		<div class="text_right">
			<span class="go">
				<% if (relatorio.equals("S")){ %>
					<a href="ConservatoriasController?action=backrelatorio" title="sair"><img src="../includes/images/go_back.gif" alt="sair"  /> Sair </a>
				<% }else{ %>
					<a href="ConservatoriasController?action=backpedidosconsulta" title="sair"><img src="../includes/images/go_back.gif" alt="sair"  /> Sair </a>
				<% } %>				
			</span>
			<%if(!perfil.equals(Constants.PERFIL_ADMIN) && !perfil.equals(Constants.PERFIL_SUPERADMIN) && 
				(pedido.isEstadoEditavel() || (pedidoActo2 != null && pedidoActo2.getEstado() != null && pedidoActo2.isEstadoEditavel())) ||
				(pedido.getTipoPedido().equals(Constants.TIPO_CANCELAMENTOMATRICULA) && pedido.getEstado().equals(Constants.REQUERIDO))) { %>
				
				<span class="go">
					<% if (pedidoActo2!=null && pedidoActo2.getTipoPedido()!=null) { %>
						<span id="gravar" onclick="javascript:alteraEstadoPedidoComposto(document.forms.init);" onkeypress="javascript:alteraEstadoPedidoComposto(document.forms.init);" title="gravar">
							Gravar<img src="../includes/images/go.gif" alt="gravar" />
						</span>
					<%}else{%>
						<span id="gravar" onclick="javascript:alteraEstado(document.forms.init);" onkeypress="javascript:alteraEstado(document.forms.init);" title="gravar">
							Gravar<img src="../includes/images/go.gif" alt="gravar" />
						</span>
					<%}%>
				</span>
								
			<%}else if(perfil.equals(Constants.PERFIL_ADMIN) && 
					(pedido.isEstadoEditavelAdmin() || (pedidoActo2 != null && pedidoActo2.getEstado() != null && pedidoActo2.isEstadoEditavelAdmin())) ||
					(pedido.getTipoPedido().equals(Constants.TIPO_CANCELAMENTOMATRICULA) && pedido.getEstado().equals(Constants.REQUERIDO))){%>
				
				<span class="go">
					<span id="gravar" onclick="javascript:alteraEstadoAdmin(document.forms.init);" onkeypress="javascript:alteraEstadoAdmin(document.forms.init);" title="gravar">
						Gravar<img src="../includes/images/go.gif" alt="gravar" />
					</span>
				</span>
				
			<%} %>
                                <%--
                                <span class="go cmp-criar-li">
					<span id="gravar" title="gravar">
						Gravar<img src="../includes/images/go.gif" alt="gravar" />
					</span>
				</span>
                                --%>
		</div>
	</div> 
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
                
                <%if (Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL.equals(pedido.getTipoPedido()) && 
                        !(Constants.PERFIL_SUPERADMIN.equals(perfil) && pedido.getDataNotificacao() == null) ){
                %>
                <div class="LinkBox1">
                    <div class="LinkBox1Head"><h2>Notificações</h2></div>
                    <div class="LinkBox1Body">
                        <ul>
                            <%if (pedido.getDataNotificacao() != null) {%>
                            <%-- Visualizar Carta --%>
                            <li style="background:none;">                            
                                <a href="ConservatoriasController?action=cartanotificacao&requestTimestamp=<%= timestamp%>&numPedido=<%=pedido.getNumPedido()%>" style="text-align:left;text-decoration:underline;font-weight:normal;padding:0;margin-bottom:1em;font-size:102%" target="_blank" title="Visualizar Ultima Carta (Ativa/Confirmada)"> 
                                    Visualizar Ultima Carta (Ativa/Confirmada)
                                </a>                                
                            </li>
                            <%}%>                            
                            <%-- Visualizar Notificacao --%>
                            <%if(pedido.getDataNotificacao() != null){%>
                            <li style="background:none">
                                <a href="ConservatoriasController?action=ultimanotificacaodetalhe&requestTimestamp=<%= timestamp%>&numPedido=<%=pedido.getNumPedido()%>" style="text-align:left;text-decoration:underline;font-weight:normal;padding:0;margin-bottom:1em;font-size:102%" title="Consultar Ultima Notificação (Ativa/Confirmada)"> 
                                    Consultar Ultima Notificação (Ativa/Confirmada)
                                </a>
                            </li>
                            <%}%>
                            <%//if(!Constants.PERFIL_SUPERADMIN.equals(perfil)){%>
                            <%-- Criar Notificacao --%>                            
                            <li style="background:none;">
                                <a href="ConservatoriasController?action=criarNotificacao&requestTimestamp=<%= timestamp%>&numPedido=<%=pedido.getNumPedido()%>&back=pedidodetalhe" style="text-align:left;text-decoration:underline;font-weight:normal;padding:0;font-size:102%" title="Criar<%=" " + (pedido.getDataNotificacao() != null ? "Nova " : "")%>Notificação"> 
                                    Criar<%out.println(" " + (pedido.getDataNotificacao() != null ? "Nova" : ""));%>Notificação
                                </a>
                            </li>
                            <%//}%>
                        </ul>
                    </div>
                </div>
                <%}%>
                
                <%if(!(Constants.TIPO_CMP.equals(pedido.getTipoPedido()) || Constants.TIPO_SUPRIMENTO.equals(pedido.getTipoPedido()) || Constants.TIPO_CANCELAMENTOMATRICULA.equals(pedido.getTipoPedido()))){%>
                <div class="LinkBox1">
                    <div class="LinkBox1Head"><h2>Complemento de Preparo</h2></div>
                    <div class="LinkBox1Body">
                        <ul>
                            <li style="background:none;" class="cmp-criar-li">                            
                                <a href="#" style="text-align:left;text-decoration:underline;font-weight:normal;padding:0;margin-bottom:1em;font-size:102%" target="_blank" title="Criar Complemento de Preparo"> 
                                    <span class="cmp-criar">Criar</span>
                                </a>                                
                            </li>
                            <li style="background:none;" class="cmp-cancel-li">                            
                                <a href="#" style="text-align:left;text-decoration:underline;font-weight:normal;padding:0;margin-bottom:1em;font-size:102%" target="_blank" title="Cancelar Complemento de Preparo"> 
                                    <span class="cmp-cancel">Cancelar</span>
                                </a>                                
                            </li>
                            <li style="background:none;" class="cmp-cancel-li">                            
                                <a href="#" style="text-align:left;text-decoration:underline;font-weight:normal;padding:0;margin-bottom:1em;font-size:102%" target="_blank" title="Submeter Complemento de Preparo"> 
                                    <span class="cmp-submit">Submeter</span>
                                </a>                                
                            </li>
                        </ul>
                    </div>
                </div>
                <%}%>                            
                
	</div>
</div>
</form>
<%@include file="footer.jsp"%>
<script type="text/javascript"><!--//--><![CDATA[//><!--
    new CMP(<%=jsComplemento.toFunctionParameters()%>).validate();
    <%if(jsComplemento2.isCompound() && !jsComplemento2.isReserveRequest()){%>
    new CMP(<%=jsComplemento2.toFunctionParameters()%>).validate();
    <%}%>    
//--><!]]></script>