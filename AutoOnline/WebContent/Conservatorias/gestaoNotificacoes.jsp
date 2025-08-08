<%-- 
    Document   : gestaoNotificacoes
    Created on : Feb 12, 2015, 4:00:24 PM
    Author     : pedro.m.nunes_fe
--%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8");
%>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ page import="novabase.itij.autoonline.bean.PesquisaPedido"%>
<%@ page import="application.properties.*"%>
<%@ page import="novabase.itij.autoonline.Apr"%>


<%
    String perfil = (String) session.getAttribute("perfil");
    String acedeArquivo = (String) session.getAttribute("acedearquivo");
    PesquisaPedido pesquisaPedido = (PesquisaPedido) session.getAttribute("pesquisaPedido");
    String errorMessage = (request.getAttribute("errorMessage") == null) ? "" : (String) request.getAttribute("errorMessage");
%>
<%@include file="header.jsp"%>

<div class="corpo">
    <div class="middle_2col">
        <a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
        <div class="path">voltar para: Conservatórias</div>
        <h1>Pesquisa pelos campos:</h1>        
        <div>
            <form action="ConservatoriasController" method="post" name="init">
                <input type="hidden" name="action" id="action" value="gestaonotificacoes" />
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

                <div class="corpo_coluna">
                    <label for="matricula">Matrícula</label>
                    <br />
                    <input name="matricula" id="matricula" size="8" value="<%=Apr.nullToEmpty(pesquisaPedido.getPedidoPesquisa().getMatricula())%>" type="text" maxlength="8" onblur="javascript:validaMatricula('<%=Constants.ACTO_TRANSFERENCIAPROPRIEDADEESPECIAL%>', '<%=Constants.REVENDEDOR_NENHUM%>', false, 'gestaoNotificacoes');" />
                    <div class="exemplo">XX-XX-XX</div>
                </div>
                <div class="corpo_coluna">
                    <label for="marca">Marca</label>
                    <br />
                    <input readonly="readonly" name="marca" id="marca" type="text" maxlength="25" value="<%=Apr.nullToEmpty(pesquisaPedido.getPedidoPesquisa().getMarca())%>" />
                </div>
                <div class="corpo_coluna">
                    <label for="quadro">Quadro n&ordm;</label>
                    <br/>
                    <input readonly="readonly" name="quadro" size="25" id="quadro" type="text" value="<%=Apr.nullToEmpty(pesquisaPedido.getPedidoPesquisa().getNumQuadro())%>" />
                </div>
                <br class="break"/>
                <br class="br2" />
                <h1>Ou por:</h1>
                <div class="corpo_coluna">
                    <label for="numPedido">Nº de Pedido</label>
                    <br />
                    <input type="text" name="num_pedido" id="num_pedido" value="<%=Apr.nullToEmpty(pesquisaPedido.getPedidoPesquisa().getNumPedido())%>" /><span class="smallerfont">&nbsp;&nbsp;&nbsp;[Caso preencha o Nº de Pedido, os restantes critérios serão ignorados]</span>
                    <div class="exemplo">Nº/AAAA</div>
                </div>
            </form>
        </div>
        <br class="break"/><br/>
        <div class="corpo_coluna field-line">                      
            <span class="pesquisar">
                <span class="boldlink" onclick="javascript:validaPesquisaGestaoNotificacoes();" onkeypress="javascript:validaPesquisaGestaoNotificacoes();" title="Pesquisar">Pesquisar <img src="../includes/images/go.gif" alt="Pesquisar" /></span>
            </span>
        </div>
        <br />

        <div class="break field-line"></div>
        <!--<br class="break"/>-->

        <ul class="menutab">
            <!-- juntar os grupos li de forma a não apresentar espaços nas tabs -->
            <li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a>
                <%if (!perfil.equals("")) { %>
                <%//if(perfil.equals(Constants.PERFIL_ADMIN)) {%>
                <!-- <li><a href="ConservatoriasController?action=usersConsulta">Utilizadores</a></li> -->
                <%//} %>
            </li><li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a>
            </li><li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a>
                <% } %>
            </li><li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a>
                <%if(acedeArquivo.equals("1")){ %>
            </li><li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a>
                <% }%>
            </li><li  class="selected">Gestão de Notificações            
                <%if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
            </li><li><a href="ConservatoriasController?action=administracao">Administração</a>
                <%} %>
            </li><li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a>
            </li><li><a href="ConservatoriasController?action=consultaIMS">Consultas</a>
            </li>
        </ul>
        <div class="corpo_coluna">
            <div class="caixa">
                <display:table requestURI="ConservatoriasController?action=displaytablenotificacoes" excludedParams="*" id="row" name="sessionScope.listaNotificacoes" export="false" sort="list" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorGestaoNotificacoes" pagesize="20" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="descending" >
                    <display:column style="text-align: right" property="link" title="ID Notificacao" sortable="true" sortName="link" comparator="novabase.itij.autoonline.displaytag.LinkComparator"/>                    
                    <display:column style="text-align: center" property="numPedido" title="Nº Pedido" sortable="true" sortName="numPedido" decorator="novabase.itij.autoonline.displaytag.NullStringColumnDecorator"/>
                    <display:column style="text-align: center" property="matricula" title="Matrícula" sortable="true" sortName="matricula"/>                    
                    <display:column style="text-align: center" property="tipoNotificacao" title="Tipo" sortable="true" sortName="tipoNotificacao" decorator="novabase.itij.autoonline.displaytag.TipoNotificacaoColumnDecorator"/>
                    <display:column style="text-align: center" property="dataNotificacao" title="Data de  Notificação" sortable="true" sortName="dataNotificacao"  decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
                    <display:column style="text-align: center" property="dataConfirmacao" title="Data de  Confirmação" sortable="true" sortName="dataConfirmacao"  decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>                    
                    <display:column style="text-align: center" property="estadoNotificacao" title="Estado" sortable="true" sortName="estadoNotificacao" decorator="novabase.itij.autoonline.displaytag.EstadoNotificacaoColumnDecorator"/>
                </display:table>
            </div>
        </div>

    </div>
</div>
<%@include file='footer.jsp'%>





