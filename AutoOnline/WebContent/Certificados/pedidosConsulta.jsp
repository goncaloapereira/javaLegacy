<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@ page import="novabase.itij.autoonline.bean.PesquisaAvancada"%>
<%@page import="application.properties.Constants"%>

<%
    String aux = "";

    PesquisaAvancada pesquisa = (PesquisaAvancada) session.getAttribute("pesquisa");
%>
<%@include file='header.jsp'%>
<div class="corpo">
    <div class="middle_2col">
        <a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
        <div class="path">
            <fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a> &raquo; <fmt:message bundle="${content}" key="consulta.title" />
        </div>
        <img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
        <h1><fmt:message bundle="${content}" key="consulta.pedidostitle" /></h1>
        <h1><fmt:message bundle="${content}" key="consulta.search" /></h1>
        <div id="pesquisaA">
            <form action="CertificadosController?action=pedidosconsulta" method="post" name="init">
                <div class="corpo_coluna">
                    <label for="tipoPedido"><fmt:message bundle="${content}" key="pedido.type" /></label>
                    <br/>
                    <select name="tipoPedido" id="tipoPedido" onchange="javascript:pesquisaDefaultAll('9', 'certif');" >
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_SEGUNDAVIAMATRICULA)) {%>selected<%}%> value="<%=Constants.TIPO_SEGUNDAVIAMATRICULA%>"><fmt:message bundle="${content}" key="pedido.psegundaviamatricula" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_ALTERACAONOME_MORADA)) {%>selected<%}%> value="<%=Constants.TIPO_ALTERACAONOME_MORADA%>"><fmt:message bundle="${content}" key="pedido.palteracaonomemorada" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_ALTERACAOLOCACAO)) {%>selected<%}%> value="<%=Constants.TIPO_ALTERACAOLOCACAO%>"><fmt:message bundle="${content}" key="pedido.palteracaolocacao" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_APREENSAO)) {%>selected<%}%> value="<%=Constants.TIPO_APREENSAO%>"><fmt:message bundle="${content}" key="pedido.papreensao" /></option>	
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_CANCELAMENTOHIPOTECA)) {%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOHIPOTECA%>"><fmt:message bundle="${content}" key="pedido.pcancelamentohipoteca" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA%>"><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravenda" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_CANCELAMENTOPENHORA)) {%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOPENHORA%>"><fmt:message bundle="${content}" key="pedido.pcancelamentopenhora" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_CANCELAMENTOMATRICULA)) {%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOMATRICULA%>"><fmt:message bundle="${content}" key="pedido.pcancelamentomatricula" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO)) {%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOREGISTOACCAO%>"><fmt:message bundle="${content}" key="pedido.pcancelamentoregistoaccao" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA%>"><fmt:message bundle="${content}" key="pedido.pcompravenda" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_RESERVA)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_RESERVA%>"><fmt:message bundle="${content}" key="pedido.pcompravendareserva" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_TRANSITORIO)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSITORIO%>"><fmt:message bundle="${content}" key="pedido.pcompravendat" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA%>"><fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntaria" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_LOCACAO)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_LOCACAO%>"><fmt:message bundle="${content}" key="pedido.pcompravendalocacao" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_HIPOTECAJUDICIAL)) {%>selected<%}%> value="<%=Constants.TIPO_HIPOTECAJUDICIAL%>"><fmt:message bundle="${content}" key="pedido.phipotecajudicial" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_HIPOTECALEGAL)) {%>selected<%}%> value="<%=Constants.TIPO_HIPOTECALEGAL%>"><fmt:message bundle="${content}" key="pedido.phipotecalegal" /></option>		   	
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_HIPOTECAVOLUNTARIA)) {%>selected<%}%> value="<%=Constants.TIPO_HIPOTECAVOLUNTARIA%>"><fmt:message bundle="${content}" key="pedido.phipotecavoluntaria" /></option> 
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_EXTINCAOLOCACAO)) {%>selected<%}%> value="<%=Constants.TIPO_EXTINCAOLOCACAO%>"><fmt:message bundle="${content}" key="pedido.pextincaolocacao" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO%>"><fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravenda" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_EXTINCAORESERVA)) {%>selected<%}%> value="<%=Constants.TIPO_EXTINCAORESERVA%>"><fmt:message bundle="${content}" key="pedido.pextincaoreserva" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA%>"><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravenda" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_LOCACAO)) {%>selected<%}%> value="<%=Constants.TIPO_LOCACAO%>"><fmt:message bundle="${content}" key="pedido.plocacao" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_PENHORA)) {%>selected<%}%> value="<%=Constants.TIPO_PENHORA%>"><fmt:message bundle="${content}" key="pedido.ppenhora" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL)) {%>selected<%}%> value="<%=Constants.TIPO_CERTIFICADOMATRICULAESPECIAL%>"><fmt:message bundle="${content}" key="pedido.pcertificadomatriculaespecialindexed" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL%>"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeespecialindexed" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_ALDESPECIAL)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_ALDESPECIAL%>"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadealdindexed" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_REGISTOACCAO)) {%>selected<%}%> value="<%=Constants.TIPO_REGISTOACCAO%>"><fmt:message bundle="${content}" key="pedido.pregistoaccao" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_DECISAOJUDICIAL)) {%>selected<%}%> value="<%=Constants.TIPO_DECISAOJUDICIAL%>"><fmt:message bundle="${content}" key="pedido.pdecisaojudicial" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_REGISTOINICIAL)) {%>selected<%}%> value="<%=Constants.TIPO_REGISTOINICIAL%>"><fmt:message bundle="${content}" key="pedido.pregistoinicial" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR%>"><fmt:message bundle="${content}" key="pedido.ptransmissaolocador" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO%>"><fmt:message bundle="${content}" key="pedido.ptransmissaolocatario" /></option>	
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAODOACAO)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAODOACAO%>"><fmt:message bundle="${content}" key="pedido.ptransmissaodoacao" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAOFUSAO)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOFUSAO%>"><fmt:message bundle="${content}" key="pedido.ptransmissaofusao" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO%>"><fmt:message bundle="${content}" key="pedido.ptransmissaopartilhadivorcio" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOPARTILHAHERANCA%>"><fmt:message bundle="${content}" key="pedido.ptransmissaopartilhaheranca" /></option>
                        <option <%if (pesquisa.getTipo().equals(Constants.TIPO_TODOS)) {%>selected<%}%> value="<%=Constants.TIPO_TODOS%>"><fmt:message bundle="${content}" key="pedido.todos" /></option>
                    </select>	
                </div>
                <br class="break"/><br/>
                <div class="corpo_coluna">

                    <%for (int i = 0; i < pesquisa.getEstados().length; i++) {
                                        if (pesquisa.getEstados()[i].equals("-1")) {
                                            aux = " disabled=\"disabled\"";
                                        }
                                    }%>
                    <fieldset class="noborder">
                        <legend class="legend1"><fmt:message bundle="${content}" key="pedido.state" /></legend>
                        <table>
                            <tr>
                                <td>
                                    <input class="radio" name="estadosPedido" type="checkbox" value="0" id="estadosPendentes" <%=aux%> <%for (int i = 0; i < pesquisa.getEstados().length; i++) {
                                                                if (pesquisa.getEstados()[i].equals("0")) {%>checked="checked"<%}
                                                            }%> />
                                    <label for="estadosPendentes"><fmt:message bundle="${content}" key="pedido.pendente" /></label>
                                </td><td>
                                    <input class="radio" name="estadosPedido" type="checkbox" value="1" id="estadosRequeridos" <%=aux%> <%for (int i = 0; i < pesquisa.getEstados().length; i++) {
                                                                if (pesquisa.getEstados()[i].equals("1")) {%>checked="checked"<%}
                                                            }%> />
                                    <label for="estadosRequeridos"><fmt:message bundle="${content}" key="pedido.requerido" /></label>
                                </td><td>
                                    <input class="radio" name="estadosPedido" type="checkbox" value="2" id="estadosPagos" <%=aux%> <%for (int i = 0; i < pesquisa.getEstados().length; i++) {
                                                                if (pesquisa.getEstados()[i].equals("2")) {%>checked="checked"<%}
                                                            }%> />
                                    <label for="estadosPagos"><fmt:message bundle="${content}" key="pedido.pago" /></label>
                                </td><td>
                                    <input class="radio" name="estadosPedido" type="checkbox" value="9" id="estadosApresentados" <%=aux%> <%for (int i = 0; i < pesquisa.getEstados().length; i++) {
                                                                if (pesquisa.getEstados()[i].equals("9")) {%>checked="checked"<%}
                                                            }%> />
                                    <label for="estadosApresentados"><fmt:message bundle="${content}" key="pedido.apresentado" /></label>
                                </td>						
                            </tr>
                            <tr>
                                <td>
                                    <input class="radio" name="estadosPedido" type="checkbox" value="3" id="estadosRecusados" <%=aux%> <%for (int i = 0; i < pesquisa.getEstados().length; i++) {
                                                                if (pesquisa.getEstados()[i].equals("3")) {%>checked="checked"<%}
                                                            }%> />
                                    <label for="estadosRecusados"><fmt:message bundle="${content}" key="pedido.recusado" /></label>
                                </td><td>
                                    <input class="radio" name="estadosPedido" type="checkbox" value="4" id="estadosConcluidos" <%=aux%> <%for (int i = 0; i < pesquisa.getEstados().length; i++) {
                                                                if (pesquisa.getEstados()[i].equals("4")) {%>checked="checked"<%}
                                                            }%> />
                                    <label for="estadosConcluidos"><fmt:message bundle="${content}" key="pedido.concluido" /></label>							
                                </td><td>
                                    <input class="radio" name="estadosPedido" type="checkbox" value="5" id="estadosCancelados" <%=aux%> <%for (int i = 0; i < pesquisa.getEstados().length; i++) {
                                                                if (pesquisa.getEstados()[i].equals("5")) {%>checked="checked"<%}
                                                            }%> />
                                    <label for="estadosCancelados"><fmt:message bundle="${content}" key="pedido.cancelados" /></label>
                                </td><td>
                                    <input class="radio" name="estadosPedido" type="checkbox" value="8" id="estadosNotificados" <%=aux%> <%for (int i = 0; i < pesquisa.getEstados().length; i++) {
                                                                if (pesquisa.getEstados()[i].equals("8")) {%>checked="checked"<%}
                                                            }%> />
                                    <label for="estadosNotificados"><fmt:message bundle="${content}" key="pedido.notificado" /></label>
                                </td><td>
                                    <input onclick="pesquisaTodosEstados('certif');" class="radio" name="estadosPedido" type="checkbox" value="-1" id="estadosTodos" <%if (!aux.equals("")) {%>checked="checked"<%}%> />
                                    <label for="estadosTodos"><fmt:message bundle="${content}" key="pedido.todos" /></label>
                                </td>
                            </tr>					
                        </table>
                    </fieldset>

                </div>
                <br class="break"/><br/>
                <div class="corpo_coluna">
                    <label for="matricula"><fmt:message bundle="${content}" key="vd.matricula" /></label>
                    <br/>
                    <input type="text" name="matricula" id="matricula" value="<%=pesquisa.getMatricula()%>" />
                </div>
                <div class="corpo_coluna">
                    <label for="data_inicio"><fmt:message bundle="${content}" key="pedido.datereqafter" /></label>
                    <br/>
                    <input name="data_inicio" id="data_inicio" type="text" value="<%=pesquisa.getData_inicio()%>" maxlength="10" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
                    <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('data_inicio'), event);" />
                </div>
                <div class="corpo_coluna">
                    <label for="data_fim"><fmt:message bundle="${content}" key="pedido.datereqbefore" /></label>
                    <br />
                    <input name="data_fim" id="data_fim" type="text" value="<%=pesquisa.getData_fim()%>" maxlength="10" onmouseover="Tip('dd-mm-aaaa', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
                    <img src="../includes/images/scw.gif" class="calendariopic" alt="<fmt:message bundle="${content}" key="geral.opencalendar" />" title="<fmt:message bundle="${content}" key="geral.opencalendar" />" onclick="scwShow(scwID('data_fim'), event);" />
                </div>
                <br class="break"/>
                <br class="br2" />
                <h1><fmt:message bundle="${content}" key="consulta.searchor" /></h1>
                <div class="corpo_coluna">
                    <label for="numPedido"><fmt:message bundle="${content}" key="pedido.numreq" /></label>
                    <br />
                    <input type="text" name="numPedido" id="numPedido" value="<%=pesquisa.getNumPedido()%>" /><span class="smallerfont">&nbsp;&nbsp;&nbsp;<fmt:message bundle="${content}" key="consulta.searchtip" /></span>
                    <div class="exemplo">Nº/AAAA</div>
                </div>
            </form>			
        </div>
        <br class="break"/><br/>
        <div class="corpo_coluna">                      
            <span class="pesquisar">
                <span class="boldlink" onclick="javascript:validaPesquisaFO();" onkeypress="javascript:validaPesquisaFO();" title="<fmt:message bundle="${content}" key="geral.search" />"><fmt:message bundle="${content}" key="geral.search" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.search" />" /></span>
            </span>
        </div>
        <br class="break"/><br/>


        <ul class="menutab">
            <!-- juntar os grupos li de forma a não apresentar espaços nas tabs -->
            <li class="selected default-cursor" title="<fmt:message bundle="${content}" key="consulta.requests" />"><fmt:message bundle="${content}" key="consulta.requests" />
            </li><li><a href="CertificadosController?action=pedidosconsultacert&tipo=aprova" title="<fmt:message bundle="${content}" key="consulta.aprove" />"><fmt:message bundle="${content}" key="consulta.aprove" /></a>
            </li><li><a href="CertificadosController?action=pedidosconsultacert&tipo=correctivo" title="<fmt:message bundle="${content}" key="consulta.correction" />"><fmt:message bundle="${content}" key="consulta.correction" /></a>
            </li><li><a href="CertificadosController?action=pedidosconsultacert&tipo=cmp" title="<fmt:message bundle="${content}" key="pedido.complementopreparo" />"><fmt:message bundle="${content}" key="pedido.complementopreparo" /></a>    
            </li><li><a href="CertificadosController?action=referenciamultibancocert" title="<fmt:message bundle="${content}" key="consulta.refmb" />"><fmt:message bundle="${content}" key="consulta.refmb" /></a>
            </li><li><a href="CertificadosController?action=notificacaoconsultacert" title="<fmt:message bundle="${content}" key="consulta.notifications" />"><fmt:message bundle="${content}" key="consulta.notifications" /></a>
            </li>    
        </ul>
        <div class="caixa">
            <display:table requestURI="CertificadosController?action=displaytable" excludedParams="*" id="row" name="sessionScope.listaTotal" export="false" sort="list" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorFrontOffice" pagesize="20" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="descending" >
                <display:column style="text-align: center" title="" sortable="false">
                    <%if(((VoPedidosRegisto) pageContext.getAttribute("row")).getIdPedido() != null){%> 
                    <span class="plainlink" onclick="ConservatoriaPopupSecure2('<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getIdPedido()%>', '<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getNumPedido()%>', '<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getConservatoriaArquivo()%>', event);"	 			
                          onkeypress="ConservatoriaPopupSecure2('<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getIdPedido()%>', '<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getNumPedido()%>', '<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getConservatoriaArquivo()%>', event);" title="<fmt:message bundle="${content}" key="pedido.popupdesc" />"><img src="../includes/images/interrogacao.gif" alt="<fmt:message bundle="${content}" key="pedido.popupdesc" />" /></span>
                    <%}else{%>
                    <span class="plainlink" onclick="ConservatoriaPopupSecure('<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getNumPedido()%>', '<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getCodConservatoria()%>', event);"				
                          onkeypress="ConservatoriaPopupSecure('<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getNumPedido()%>', '<%=((VoPedidosRegisto) pageContext.getAttribute("row")).getCodConservatoria()%>', event);" title="<fmt:message bundle="${content}" key="pedido.popupdesc" />"><img src="../includes/images/interrogacao.gif" alt="<fmt:message bundle="${content}" key="pedido.popupdesc" />" /></span>
                    <%}%>
                </display:column>                                            
                <display:column style="text-align: right" property="link" titleKey="pedido.numreq" sortable="true" sortName="link" comparator="novabase.itij.autoonline.displaytag.LinkComparator"/>
                <display:column style="text-align: center" property="dataPedido" titleKey="pedido.datereq" sortable="true" sortName="dataPedido" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
                <display:column style="text-align: center" property="dataPagamento" titleKey="pedido.datepay" sortable="true" sortName="dataPagamento" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
                <display:column style="text-align: center" property="dataPublicacao" titleKey="pedido.datepub" sortable="true" sortName="dataPublicacao" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
                <display:column style="text-align: right" property="estado" titleKey="pedido.state" sortable="true" sortName="estado" decorator="novabase.itij.autoonline.displaytag.EstadoPedidoColumnDecorator"/>
                <display:column style="text-align: center" property="matricula" titleKey="vd.matricula" sortable="true" sortName="matricula"/>
                <display:column style="text-align: right" property="marca" titleKey="vd.marca" sortable="true" sortName="marca"/>
                <%if (pesquisa.getTipo().equals(Constants.TIPO_TODOS) || !pesquisa.getNumPedido().equals("")) { %>
                    <display:column style="text-align: right" property="tipoPedido" titleKey="pedido.type" sortable="true" sortName="tipoPedido" decorator="novabase.itij.autoonline.displaytag.TipoPedidoColumnDecorator"/>
                <%}%>
                </display:table>
        </div>
    </div>
    <div class="right">
        <a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
        <br/>
    </div>
</div>
<script type="text/javascript"><!--//--><![CDATA[//><!--
	//Change language for calendar
    scwLanguage = '<%= session.getAttribute("language")%>';

    pesquisaDisableEstadosCert();
//--><!]]></script>
<%@include file='footer.jsp'%>