<%-- 
    Document   : notificacaoDetalhe
    Created on : Feb 15, 2015, 2:14:14 PM
    Author     : pedro.m.nunes_fe
--%>

<%@page import="novabase.itij.autoonline.data.VoNotificacao"%>
<%@page import="novabase.itij.autoonline.data.VoNotificacao.JsNotification"%>
<%@page import="novabase.itij.autoonline.utils.AppUtils.Enumerations"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8");
%>
<%@ page language="java" session="true" %>
<%@ page import="novabase.itij.autoonline.bean.PesquisaPedido"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>

<%
    String timestamp = (String) request.getAttribute("requestTimestamp");

    PesquisaPedido pesquisaPedido = (PesquisaPedido) session.getAttribute("pesquisaPedido");
    VoPedidosRegisto pedido = pesquisaPedido.getPedidoPesquisa();
    VoNotificacao notificacao = pesquisaPedido.getNotificacao();

    String errorMessage = (request.getAttribute("errorMessage") == null) ? "" : (String) request.getAttribute("errorMessage");

    String optionsTipoNotificacao = (String) request.getAttribute("optionsTipoNotificacao");
    String optionsEstadoNotificacao = (String) request.getAttribute("optionsEstadoNotificacao");

    JsNotification jsNotification = ((JsNotification) session.getAttribute("jsNotification"));
%>

<%@include file="header.jsp"%>

<div class="corpo">    
    <div style="padding: 1em;font-size:1.1em">      
        <div class="path">
            voltar para:  <a href="ConservatoriasController?action=backgestaonotificacoes" title="Gestão de Notificações">Gestão Notificações</a> &raquo; detalhe da notificação do pedido <%=pedido.getNumPedido()%>
            <%//if (Enumerations.contains(request.getParameterNames(), "back")) {%>
            <%--<a href="ConservatoriasController?action=pedidodetalhe&numPedido=<%=pedido.getNumPedido()%>" title="Detalhe do Pedido">detalhe do pedido</a> &raquo; detalhe do pedido <%=pedido.getNumPedido()%> --%>
            <%//} else {%>

            <%//}%>          
        </div>

        <h1 style="margin:1.5em 0">Notificação do pedido: <%=pedido.getNumPedido()%></h1>

        <%if (Enumerations.contains(request.getAttributeNames(), "goodMessage")) {%>        
        <div class="goodMessage">                    
            <ul>
                <li><%=request.getAttribute("goodMessage")%></li>
            </ul>                    
        </div>
        <%}%>

        <div id="carta" style="margin-bottom:2.5em">
            <%if (pedido.getDataNotificacao() != null) {%>
            <a href="ConservatoriasController?action=cartanotificacao&id=<%=notificacao.getId()%>&numPedido=<%=pedido.getNumPedido()%>" target="_blank" title="Visualizar Carta" style="margin-right: 1em;">
                Visualizar Carta
            </a>
            <%}%>
            <a href="ConservatoriasController?action=verregistocomprovativo&requestTimestamp=<%=timestamp%>&numPedido=<%=pedido.getNumPedido()%>" target="_blank" title=" Visualizar Comprovativo" style="margin-right: 1em;">
                Visualizar Comprovativo
            </a>
            <!--<div style="margin-top:1em">-->
            <a href="ConservatoriasController?action=pedidodetalhe&requestTimestamp=<%=timestamp%>&numPedido=<%=pedido.getNumPedido()%>" title="Visualizar Detalhe do Pedido">
                Visualizar Detalhe do Pedido
            </a>  
            <!--</div>-->   
        </div>  

        <div>
            <form action="ConservatoriasController" method="post" name="init">
                <input type="hidden" name="action" id="action" value="efetuarNotificacao" />
                <input type="hidden" name="dataApresentacao" value="<%=Apr.dateEmpty(pedido.getDataApresentacao())%>"/>

                <% if (!errorMessage.equals("")) {
                        String code = "";
                %>
                <div class="error">
                    <span class="obrigatorio">

                        <%	if (errorMessage.substring(0, 6).equals("error.")) {
                                if (errorMessage.substring(6, 13).equals("message")) {
                                    if (errorMessage.length() - 13 == 2) {
                                        code = " E0" + errorMessage.substring(13, errorMessage.length()) + " - ";
                                    } else if (errorMessage.length() - 13 == 1) {
                                        code = " E00" + errorMessage.substring(13, errorMessage.length()) + " - ";
                                    } else {
                                        code = " E" + errorMessage.substring(13, errorMessage.length()) + " - ";
                                    }
                                }
                            }
                        %>	

                            <b><%out.println(code);
                                code = "";%>	</b> 	       		   		 		
                            <fmt:message bundle="${content}" key="<%=errorMessage%>" />
                    </span>
                </div>
                <%}%>            

                <%-- Endereco da Notificacao --%>    
                <div id="notificationAdrress" class="module">
                    <h3 style="background-color:#CDE1E2;color:#005878;padding:0.5em;">Endereço da Notificação</h3>
                    <div style="margin:1em 0" id="name">
                        <label for="nome">Nome&nbsp;<span class="obrigatorio">*</span></label>
                        <br/>
                        <input type="text" name="nome" id="nome" style="width:70%" value="<%=Apr.nullToEmpty(notificacao.getNome())%>" maxlength="160">
                        <br/>
                        <span class="obrigatorio usermsg"></span>
                    </div>
                    <div style="margin:1em 0">
                        <label for="morada" style="mar">Morada</label>
                        <br/>
                        <input type="text" name="morada" id="morada" style="width:70%" value="<%=Apr.nullToEmpty(notificacao.getMorada())%>" maxlength="240">
                        <div class="exemplo">Rua, Av., Lugar/N.º da porta de Lote/Andar, piso e lado</div>
                    </div>                    
                    <div style="float:left;margin:0 1em 0.5em 0;">
                        <label for="codPostal4">Código-Postal</label>
                        <br/>
                        <input type="text" name="codPostal4" id="codPostal4" size="3" maxlength="4" value="<%=Apr.nullToEmpty(notificacao.getCodigoPostal4())%>"
                               onblur="javascript:validaCodigoPostal('localidade', 'codPostal4', 'codPostal3');"
                               onkeypress="return ValidateInput('integer', document.init, 'codPostal4', 'Código Postal', 0, 9, 0, true, event);">                        
                        &nbsp;-
                        <label for="codpostal3_sujP">&nbsp;</label>
                        <input type="text" name="codPostal3" id="codPostal3" size="2" maxlength="3" value="<%=Apr.nullToEmpty(notificacao.getCodigoPostal3())%>"
                               onblur="javascript:validaCodigoPostal('localidade', 'codPostal4', 'codPostal3');"
                               onkeypress="return ValidateInput('integer', document.init, 'codPostal3', 'Código Postal', 0, 9, 0, true, event);">                                  
                    </div>
                    <div style="float:left;margin:0 0 0.5em 0; ">                   
                        <label for="localidade">Localidade</label>
                        <br/>
                        <input type="text" name="localidade" id="localidade" size="40" value="<%=Apr.nullToEmpty(notificacao.getLocalidade())%>" readonly>
                    </div>

                    <br style="clear: both"/>

                    <div style="margin:1em 0" id="email">
                        <label for="email">Email:</label>
                        <br/>
                        <input type="text" name="email" id="email" style="width:70%" value="<%=Apr.nullToEmpty(notificacao.getEmail())%>" maxlength="50"/>
                        <br/>
                        <span class="obrigatorio usermsg"></span>
                    </div>
                </div>

                <%-- Elementos em Falta --%>               
                <div id="missingElements" class="module">                    
                    <h3 style="background-color:#CDE1E2;color:#005878;padding:0.5em;margin-top:1.5em">Elementos em Falha</h3>                  
                    <textarea maxlength="4000" name="elementosFalta" rows="10" id="elementosFalta" style="width:70%;"><%=Apr.nullToEmpty(notificacao.getElementosFalta())%></textarea>
                </div>                

                <%-- Detalhes --%>
                <div id="notificationDetails" class="module">
                    <h3 style="background-color:#CDE1E2;color:#005878;padding:0.5em;margin:1.5em 0">Detalhes da Notificação</h3>
                    <div style="margin:1em 0" id="notificationType">
                        <label for="tipoNotificacao">Tipo de Notificação&nbsp;<span class="obrigatorio">*</span></label>
                        <br/>
                        <select name="tipoNotificacao" id="tipoNotificacao" style="cursor:pointer" title="Tipo de Notificação">
                            <%=optionsTipoNotificacao%>
                        </select>
                        <span class="obrigatorio usermsg"></span>
                    </div>   
                    <div style="margin:1em 0">
                        <label for="estadoNotificacao">Estado de Notificação</label> 
                        <br/>
                        <select name="estadoNotificacao" id="estadoNotificacao" style="cursor:pointer" title="Estado da Notificação">
                            <%=optionsEstadoNotificacao%>
                        </select>  
                    </div>   

                    <%-- operations - admin --%>   
                    <div style="margin:1em 0" id="operations">
                        <input type="radio" name="operation" id="rbConfirmar" value="C"><label for="rbConfirmar">Confirmar</label>
                        <input type="radio" name="operation" id="rbInativar" value="I" style="margin-left:1.5em"><label for="rbInativar">Inativar</label>
                    </div>

                    <div style="margin:1em 0" id="confirmationDate">
                        <label for="dataConfirmacao">Data de Confirmação</label>
                        <br/>        
                        <input name="dataConfirmacao" size="15" id="dataConfirmacao" value="<%=Apr.dateEmpty(notificacao.getDataConfirmacao())%>" type="text" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" class="">
                        <img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('dataConfirmacao'), event);">                        
                        <span class="obrigatorio"></span>
                    </div>
                    <div style="margin:1em 0" id="inactivationCause">
                        <label for="motivoInactivacao">Motivo da Inactivação</label>
                        <br/>
                        <input type="text" name="motivoInactivacao" id="motivoInactivacao" style="width:50%" maxlength="50" value="<%=Apr.nullToEmpty(notificacao.getMotivoInactivacao())%>"/> 
                        <span class="obrigatorio"></span>
                    </div>
                </div>

                <%-- Buttons--%>
                <div class="text_right">                
                    <input type="submit" name="newNotification" value="Criar Notificação" style="cursor:pointer;height:2.5em" title="Criar Notificação"/>
                    <input type="submit" name="confirmNotification" id="confirmNotification" value="Confirmar Notificação" style="cursor:pointer;height:2.5em" title="Confirmar Notificação">
                    <input type="submit" name="disableNotification" value="Inativar Notificação" style="cursor:pointer;height:2.5em" title="Inativar Notificação">
                </div>

                <div class="text_right" style="margin-top: 1.5em;">
                    <span class="go">
                        <a href="ConservatoriasController?action=pedidodetalhe&requestTimestamp=<%=timestamp%>&numPedido=<%=pedido.getNumPedido()%>" title="Ir para Pedido">
                            <img src="../includes/images/go_back.gif" tiitle="Ir para Pedido"/>Pedido
                        </a>                          
                    </span>
                    <span class="go">
                        <a href="ConservatoriasController?action=backgestaonotificacoes" title="Ir para Notificações">
                            <img src="../includes/images/go_back.gif" tiitle="Ir para Notificações"/>Notificações
                        </a>                          
                    </span>                         
                </div>

            </form>
        </div>
    </div>
    <div style="margin:3em"></div>  
</div>
<%@include file='footer.jsp'%>
<script type="text/javascript"><!--//--><![CDATA[//><!--

    new Notification(<%=jsNotification.toFunctionParameters()%>).validate();

    /*var head = document.getElementsByTagName('head')[0],script = document.createElement('script');
     $(script).attr('type' , 'text/javascript');    
     head.appendChild(script);
     $(script).append("window.history.forward();");*/

//--><!]]></script>