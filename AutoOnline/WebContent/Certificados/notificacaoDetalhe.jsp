<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8");
    response.setHeader("Cache-Control", "no-cache");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);%>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.data.VoNotificacao"%>

<%
    VoNotificacao notificacao = (VoNotificacao) session.getAttribute("notificacao");
%>   

<%@include file='header.jsp'%>
<div class="corpo">

    <div class="middle_2col">

        <div class="path">
            <fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
            &raquo; <a href="CertificadosController?action=backnotificacaoconsulta"><fmt:message bundle="${content}" key="notifications.title" /></a> &raquo; <fmt:message bundle="${content}" key="notification.detail.title" /> <%=notificacao.getId()%>
        </div>

        <div class="bluestyle">

            <h2 style="margin:1.5em 0"><fmt:message bundle="${content}" key="notification.detail.header" /> <%=notificacao.getNumPedido()%></h2>

            <%-- Notification Adress --%>
            <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
            <%--<span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help1" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()"><img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" /></span>--%>
            <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->            
            <h3 style="margin-bottom:0.5em;"><fmt:message bundle="${content}" key="notification.address.header" /></h3>
            <div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
            <div class="mensagem_aviso notification-fields">
                <fmt:message bundle="${content}" key="notification.adress.body">
                    <fmt:param><%=Apr.value(notificacao.getNome())%></fmt:param>
                    <fmt:param><%=Apr.value(notificacao.getMorada())%></fmt:param>
                    <fmt:param><%=Apr.value(notificacao.getCodigoPostal4()) + " - " + Apr.value(notificacao.getCodigoPostal3())%></fmt:param>
                    <fmt:param><%=Apr.value(notificacao.getLocalidade())%></fmt:param>
                    <fmt:param><%=Apr.value(notificacao.getEmail())%></fmt:param>
                </fmt:message>  
            </div>
            <div class="mensagem_aviso_bottom" style="margin-bottom:1.5em"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>

            <%-- Missing Elements --%>
            <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
            <%--<span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help1" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()"><img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" /></span>--%>
            <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->            
            <h3 style="margin-bottom:0.5em;"><fmt:message bundle="${content}" key="notification.missingnotifications.header" /></h3>
            <div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
            <div class="mensagem_aviso" style="text-align:justify"><%=Apr.value(notificacao.getElementosFalta())%></div>
            <div class="mensagem_aviso_bottom" style="margin-bottom:1.5em"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>

            <%-- Details --%>
            <!--[if !IE]> ... BTN AJUDA Start ... <![endif]-->
            <%--<span class="tooltipblock1" onclick="Tip('<fmt:message bundle="${content}" key="detalhe.help1" />', TITLE, '<fmt:message bundle="${content}" key="geral.helpdesc" />', STICKY, 1, CLICKSTICKY, true, CLOSEBTN, true, CLICKCLOSE, false)" onmouseout="UnTip()"><img src="../includes/images/ajuda_icon.gif" alt="<fmt:message bundle="${content}" key="geral.helpdesc" />" /><fmt:message bundle="${content}" key="geral.help" /></span>--%>
            <!--[if !IE]> ... BTN AJUDA End ... <![endif]-->            
            <h3 style="margin-bottom:0.5em;"><fmt:message bundle="${content}" key="notification.generaldetails.header" /></h3>
            <div class="mensagem_aviso_top"><img alt=" " src="../includes/images/msg_top_right.gif"/></div>
            <div class="mensagem_aviso notification-fields">
                <fmt:message bundle="${content}" key="notification.generaldetails.body">
                    <fmt:param><%=notificacao.getTipoNotificacaoString()%></fmt:param>
                    <fmt:param><%=notificacao.getEstadoNotificacaoString()%></fmt:param>                    
                </fmt:message>
                <%if (notificacao.isConfirmada()) {%>
                <div></div>                
                <fmt:message bundle="${content}" key="notification.confirmationdate.label"/> <%=Apr.dateEmpty(notificacao.getDataConfirmacao())%>
                <%}%>
            </div>
            <div class="mensagem_aviso_bottom"><img alt=" " src="../includes/images/msg_bottom_right.gif"/></div>

            <div style="margin-bottom:1em"></div>

        </div>

        <div class="text_right" style="margin:2em 0 1em 0">
            <span class="go">
                <a href="CertificadosController?action=backnotificacaoconsulta" title="<fmt:message bundle="${content}" key="geral.exit" />">
                    <img src="../includes/images/go_back.gif" tiitle="Ir para Notificações"/><fmt:message bundle="${content}" key="geral.exit" />
                </a>                          
            </span>                         
        </div>
            
    </div>

    <div class="right">
        <a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
        <br/>
    </div>

</div>
<%@include file='footer.jsp'%>