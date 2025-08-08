<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8");%>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ page import="novabase.itij.autoonline.data.VoPedidosRegisto" %>

<%@include file='header.jsp'%>
<div class="corpo">
    <div class="full">
        <a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
        <div class="path">
            <fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a> &raquo; <fmt:message bundle="${content}" key="consulta.title" />
        </div>

        <img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
        <h1><fmt:message bundle="${content}" key="consulta.pedidostitle" /></h1>
        <ul class="menutab">
            <!-- juntar os grupos li de forma a não apresentar espaços nas tabs -->
            <li><a href="CertificadosController?action=backpedidosconsulta&back=" title="<fmt:message bundle="${content}" key="consulta.requests" />"><fmt:message bundle="${content}" key="consulta.requests" /></a>
            </li><li><a href="CertificadosController?action=pedidosconsultacert&tipo=aprova" title="<fmt:message bundle="${content}" key="consulta.aprove" />"><fmt:message bundle="${content}" key="consulta.aprove" /></a>
            </li><li class="selected" title="<fmt:message bundle="${content}" key="consulta.correction" />"><fmt:message bundle="${content}" key="consulta.correction" />
            </li><li><a href="CertificadosController?action=pedidosconsultacert&tipo=cmp" title="<fmt:message bundle="${content}" key="pedido.complementopreparo" />"><fmt:message bundle="${content}" key="pedido.complementopreparo" /></a>
            </li><li><a href="CertificadosController?action=referenciamultibancocert" title="<fmt:message bundle="${content}" key="consulta.refmb" />"><fmt:message bundle="${content}" key="consulta.refmb" /></a>
            </li><li><a href="CertificadosController?action=notificacaoconsultacert" title="<fmt:message bundle="${content}" key="consulta.notifications" />"><fmt:message bundle="${content}" key="consulta.notifications" /></a>
            </li>	
        </ul>
        <div class="caixa">
            <display:table requestURI="CertificadosController?action=displaytablecorrectivo" excludedParams="*" id="row" name="sessionScope.listaTotalCorrectivo" export="false" sort="list" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorFrontOffice" pagesize="20" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="descending" >
                <display:column style="text-align: center" title="" sortable="false">
                    <span class="plainlink" onclick="ConservatoriaPopupSecure('<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getNumPedido()%>', '<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getCodConservatoria()%>', event);"				
                          onkeypress="ConservatoriaPopupSecure('<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getNumPedido()%>', '<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getCodConservatoria()%>', event);" title="<fmt:message bundle="${content}" key="pedido.popupdesc" />"><img src="../includes/images/interrogacao.gif" alt="<fmt:message bundle="${content}" key="pedido.popupdesc" />" /></span>
                    </display:column>
                    <display:column style="text-align: right" property="link" titleKey="pedido.numreq" sortable="true" sortName="link" comparator="novabase.itij.autoonline.displaytag.LinkComparator"/>
                    <display:column style="text-align: center; padding-left:10px;" property="dataPedido" titleKey="pedido.datereq" sortable="true" sortName="dataPedido" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
                    <display:column style="text-align: center; padding-left:10px;" property="dataEstado" titleKey="pedido.limitcorrectiondate" sortable="true" sortName="dataEstado" decorator="novabase.itij.autoonline.displaytag.Add5ToDateColumnDecorator"/>
                    <display:column style="text-align: right; padding-left:10px;" property="estado" titleKey="pedido.state" sortable="true" sortName="estado" decorator="novabase.itij.autoonline.displaytag.EstadoPedidoColumnDecorator"/>
                    <display:column style="text-align: right; padding-left:10px;" property="estadoSuprimento" titleKey="pedido.correctiveState" sortable="true" sortName="estadoSuprimento"/>
                    <display:column style="text-align: center; padding-left:10px;" property="matricula" titleKey="vd.matricula" sortable="true" sortName="matricula"/>
                    <display:column style="text-align: right; padding-left:10px;" property="marca" titleKey="vd.marca" sortable="true" sortName="marca"/>
                </display:table>
        </div>
    </div>
</div>
<%@include file='footer.jsp'%>