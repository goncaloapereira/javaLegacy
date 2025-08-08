<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ page import="novabase.itij.autoonline.data.VoPedidosRegisto" %>
<%@ page import="novabase.itij.autoonline.bean.PesquisaAvancada"%>

<% PesquisaAvancada pesquisaRefMb = (PesquisaAvancada) session.getAttribute("pesquisaRefMb");%>

<%@include file='header.jsp'%>
<div class="corpo">
    <div class="middle_2col">
        <a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
        <div class="path">
            <fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a> &raquo; <fmt:message bundle="${content}" key="consulta.title" />
        </div>

        <img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
        <h1><fmt:message bundle="${content}" key="consulta.pedidostitle" /></h1>
        <ul class="menutab">
            <li><a href="CertificadosController?action=backpedidosconsulta&back=" title="<fmt:message bundle="${content}" key="consulta.requests" />"><fmt:message bundle="${content}" key="consulta.requests" /></a>
            </li><li><a href="CertificadosController?action=pedidosconsultacert&tipo=aprova" title="<fmt:message bundle="${content}" key="consulta.aprove" />"><fmt:message bundle="${content}" key="consulta.aprove" /></a>
            </li><li><a href="CertificadosController?action=pedidosconsultacert&tipo=correctivo" title="<fmt:message bundle="${content}" key="consulta.correction" />"><fmt:message bundle="${content}" key="consulta.correction" /></a>
            </li><li><a href="CertificadosController?action=pedidosconsultacert&tipo=cmp" title="<fmt:message bundle="${content}" key="pedido.complementopreparo" />"><fmt:message bundle="${content}" key="pedido.complementopreparo" /></a>        
            </li><li class="selected" title="<fmt:message bundle="${content}" key="consulta.refmb" />"><fmt:message bundle="${content}" key="consulta.refmb" />
            </li><li><a href="CertificadosController?action=notificacaoconsultacert" title="<fmt:message bundle="${content}" key="consulta.notifications" />"><fmt:message bundle="${content}" key="consulta.notifications" /></a>
            </li>
        </ul>
        <br class="break"/><br/>
        <div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
        <div class="mensagem_aviso">
            <fmt:message bundle="${content}" key="consulta.refmbdisclaimer" />
        </div>
        <div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div>
        <br class="break"/><br/>
        <form action="CertificadosController?action=referenciamultibancocert" method="post" name="init">
            <div id="pesquisaA">
                <div class="corpo_coluna">
                    <label for="data"><fmt:message bundle="${content}" key="pedido.datereq" /></label>
                    <br/>
                    <input name="data" id="data" type="text" value="<%=pesquisaRefMb.getData_inicio()%>" maxlength="10" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
                    <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('data'), event);" />
                </div>
            </div>
        </form>	
        <br class="break"/><br/>
        <div class="corpo_coluna">                      
            <span class="pesquisar">
                <span class="boldlink" onclick="javascript:validaPesquisaRefMB();" onkeypress="javascript:validaPesquisaRefMB();" title="<fmt:message bundle="${content}" key="geral.search" />"><fmt:message bundle="${content}" key="geral.search" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.search" />" /></span>
            </span>
        </div>
        <br class="break"/><br/>
        <div class="caixa">
            <display:table requestURI="CertificadosController?action=displaytablereferenciamultibanco" excludedParams="*" id="row" name="sessionScope.listaConsultaRefMB" export="false" sort="list" pagesize="20" class="dados" cellpadding="0" cellspacing="0" defaultsort="6" defaultorder="descending" >
                <display:column style="text-align: right" property="numPedido" titleKey="pedido.numreq" sortable="true" sortName="numPedido"/>
                <display:column style="text-align: center" property="matricula" titleKey="vd.matricula" sortable="true" sortName="matricula"/>
                <display:column style="text-align: right" property="marca" titleKey="vd.marca" sortable="true" sortName="marca"/>
                <display:column style="text-align: right" property="numQuadro" titleKey="vd.quadro" sortable="true" sortName="numQuadro"/>
                <display:column style="text-align: center" property="entidade" titleKey="pedido.entity" sortable="true" sortName="entidade"/>
                <display:column style="text-align: center" property="referencia" titleKey="pedido.ref" sortable="true" sortName="referencia"/>
                <display:column style="text-align: center" property="valorPagamento" titleKey="pedido.value" sortable="true" sortName="valorPagamento"/>
                <display:column style="text-align: center" property="dataLimitePagamento" titleKey="pedido.limitdate" sortable="true" sortName="dataLimitePagamento"/>
                <display:column style="text-align: right" property="tipo" titleKey="pedido.tiporef" sortable="true" sortName="tipo"/>
            </display:table>
        </div>
    </div>
    <div class="right">
        <a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
        <br/>
    </div>
</div>
<%@include file='footer.jsp'%>