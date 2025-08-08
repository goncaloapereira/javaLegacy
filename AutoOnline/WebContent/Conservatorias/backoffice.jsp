<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ page import="java.util.ArrayList"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@ page import="novabase.itij.autoonline.bean.PesquisaAvancada"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>

<%
    if (session.getAttribute("perfil") == null || !(((String) session.getAttribute("perfil")).equals("SA") || ((String) session.getAttribute("perfil")).equals("A"))) {
        response.sendRedirect("pedidosConsultaCompraVenda.jsp");
    } else {

        String perfil = (session.getAttribute("perfil") == null) ? "" : (String) session.getAttribute("perfil");
        String listaConservatorias = (session.getAttribute("listaConservatorias") == null) ? "" : (String) session.getAttribute("listaConservatorias");

        PesquisaAvancada pesquisaRelatorio = (PesquisaAvancada) session.getAttribute("pesquisaRelatorio");
        String conserv = (pesquisaRelatorio.getCodConservatoria() == null) ? "" : pesquisaRelatorio.getCodConservatoria();
        String estadoPedido = (pesquisaRelatorio.getEstados() == null) ? "" : pesquisaRelatorio.getEstados()[0];
        String tipoPedido = (pesquisaRelatorio.getTipo() == null) ? "" : pesquisaRelatorio.getTipo();
        String data_inicio = (pesquisaRelatorio.getData_inicio() == null) ? "" : pesquisaRelatorio.getData_inicio();
        String data_fim = (pesquisaRelatorio.getData_fim() == null) ? "" : pesquisaRelatorio.getData_fim();

        String acedeArquivo = (String) session.getAttribute("acedearquivo");
%>
<%@include file='header.jsp'%>
<form action="ConservatoriasController" method="post" name="init">
    <input type="hidden" name="action" id="action" value="stats" />
    <input type="hidden" name="tipo" id="tipo" value="B" />
    <div class="corpo">
        <div class="middle_2col">
            <a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
            <div class="path">voltar para: Conservatórias</div>
            <img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
            <h1>Conservatórias</h1>
            <div class="corpo_coluna">
                <label for="conservatoria">Conservatória<span class="obrigatorio">*</span></label>
                <br/>
                <select name="conservatoria" id="conservatoria" <%if (perfil.equals("A")) { %>disabled="disabled"<%}%>>
                    <option value="">--escolha--</option>
                    <%=listaConservatorias%>
                    <option <%if ("Todas".equals(conserv)) {%>selected<%}%> value="Todas">Todas</option>
                </select>	
            </div>
            <br/>
            <br class="break"/><br/>

            <div class="corpo_coluna">
                <label for="data_inicio">Data de Publicação: <span class="obrigatorio">*</span></label>
                <br/>
                de 
                <input name="data_inicio" id="data_inicio" type="text" value="<%=data_inicio%>" maxlength="16" />
                <img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_inicio'), event);" />
                <div class="exemplo">DD-MM-AAAA HH:MI</div>
            </div>
            <div class="corpo_coluna">
                <br/>
                <label for="data_fim">a</label> 
                <input name="data_fim" id="data_fim" type="text" value="<%=data_fim%>" maxlength="16" />
                <img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_fim'), event);" />
                <div class="exemplo">DD-MM-AAAA HH:MI</div>
            </div>
            <br class="break"/><br/>

            <div class="corpo_coluna">
                <label for="tipoPedido">Tipo do Pedido<span class="obrigatorio">*</span></label>
                <br/>
                <select name="tipoPedido" id="tipoPedido">
                    <option <%if (tipoPedido.equals(Constants.TIPO_SEGUNDAVIAMATRICULA)) {%>selected<%}%> value="<%=Constants.TIPO_SEGUNDAVIAMATRICULA%>"><%=Constants.TIPO_SEGUNDAVIAMATRICULA_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_ALTERACAONOME_MORADA)) {%>selected<%}%> value="<%=Constants.TIPO_ALTERACAONOME_MORADA%>"><%=Constants.TIPO_ALTERACAONOME_MORADA_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_ALTERACAOLOCACAO)) {%>selected<%}%> value="<%=Constants.TIPO_ALTERACAOLOCACAO%>"><%=Constants.TIPO_ALTERACAOLOCACAO_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_APREENSAO)) {%>selected<%}%> value="<%=Constants.TIPO_APREENSAO%>"><%=Constants.TIPO_APREENSAO_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_CANCELAMENTOHIPOTECA)) {%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOHIPOTECA%>"><%=Constants.TIPO_CANCELAMENTOHIPOTECA_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_CANCELAMENTOPENHORA)) {%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOPENHORA%>"><%=Constants.TIPO_CANCELAMENTOPENHORA_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_CANCELAMENTOMATRICULA)) {%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOMATRICULA%>"><%=Constants.TIPO_CANCELAMENTOMATRICULA_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO)) {%>selected<%}%> value="<%=Constants.TIPO_CANCELAMENTOREGISTOACCAO%>"><%=Constants.TIPO_CANCELAMENTOREGISTOACCAO_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_CMP)) {%>selected<%}%> value="<%=Constants.TIPO_CMP%>"><%=Constants.TIPO_CMP_DESC%></option>
                    <%if (perfil.equals("SA")) { %>
                    <option <%if (tipoPedido.equals(Constants.TIPO_CERTIDAOONLINE)) {%>selected<%}%> value="<%=Constants.TIPO_CERTIDAOONLINE%>"><%=Constants.TIPO_CERTIDAOONLINE_DESC%></option>
                    <%} %>
                    <option <%if (tipoPedido.equals(Constants.TIPO_COMPRAVENDA)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA%>"><%=Constants.TIPO_COMPRAVENDA_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_TRANSITORIO)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSITORIO%>"><%=Constants.TIPO_TRANSITORIO_DESC%></option>	   	
                    <option <%if (tipoPedido.equals(Constants.TIPO_HIPOTECAJUDICIAL)) {%>selected<%}%> value="<%=Constants.TIPO_HIPOTECAJUDICIAL%>"><%=Constants.TIPO_HIPOTECAJUDICIAL_DESC%></option>	
                    <option <%if (tipoPedido.equals(Constants.TIPO_HIPOTECALEGAL)) {%>selected<%}%> value="<%=Constants.TIPO_HIPOTECALEGAL%>"><%=Constants.TIPO_HIPOTECALEGAL_DESC%></option>	
                    <option <%if (tipoPedido.equals(Constants.TIPO_HIPOTECAVOLUNTARIA)) {%>selected<%}%> value="<%=Constants.TIPO_HIPOTECAVOLUNTARIA%>"><%=Constants.TIPO_HIPOTECAVOLUNTARIA_DESC%></option>	
                    <option <%if (tipoPedido.equals(Constants.TIPO_EXTINCAOLOCACAO)) {%>selected<%}%> value="<%=Constants.TIPO_EXTINCAOLOCACAO%>"><%=Constants.TIPO_EXTINCAOLOCACAO_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_EXTINCAORESERVA)) {%>selected<%}%> value="<%=Constants.TIPO_EXTINCAORESERVA%>"><%=Constants.TIPO_EXTINCAORESERVA_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_LOCACAO)) {%>selected<%}%> value="<%=Constants.TIPO_LOCACAO%>"><%=Constants.TIPO_LOCACAO_DESC%></option>				
                    <option <%if (tipoPedido.equals(Constants.TIPO_PENHORA)) {%>selected<%}%> value="<%=Constants.TIPO_PENHORA%>"><%=Constants.TIPO_PENHORA_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL)) {%>selected<%}%> value="<%=Constants.TIPO_CERTIFICADOMATRICULAESPECIAL%>">Procedimento Especial - Certificado de Matrícula</option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL%>">Procedimento Especial - Registo de Transferência de Propriedade</option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_COMPRAVENDA_ALDESPECIAL)) {%>selected<%}%> value="<%=Constants.TIPO_COMPRAVENDA_ALDESPECIAL%>">Registo de Transferência de Propriedade no Fim de Locação Financeira ou ALD, requerido pelo vendedor</option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_REGISTOACCAO)) {%>selected<%}%> value="<%=Constants.TIPO_REGISTOACCAO%>"><%=Constants.TIPO_REGISTOACCAO_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_DECISAOJUDICIAL)) {%>selected<%}%> value="<%=Constants.TIPO_DECISAOJUDICIAL%>"><%=Constants.TIPO_DECISAOJUDICIAL_DESC%></option>	
                    <option <%if (tipoPedido.equals(Constants.TIPO_REGISTOINICIAL)) {%>selected<%}%> value="<%=Constants.TIPO_REGISTOINICIAL%>"><%=Constants.TIPO_REGISTOINICIAL_DESC%></option>	
                    <option <%if (tipoPedido.equals(Constants.TIPO_RESERVA)) {%>selected<%}%> value="<%=Constants.TIPO_RESERVA%>"><%=Constants.TIPO_RESERVA_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_SUPRIMENTO)) {%>selected<%}%> value="<%=Constants.TIPO_SUPRIMENTO%>"><%=Constants.TIPO_SUPRIMENTO_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR%>"><%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO%>"><%=Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_TRANSMISSAODOACAO)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAODOACAO%>"><%=Constants.TIPO_TRANSMISSAODOACAO_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_TRANSMISSAOFUSAO)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOFUSAO%>"><%=Constants.TIPO_TRANSMISSAOFUSAO_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO%>"><%=Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA)) {%>selected<%}%> value="<%=Constants.TIPO_TRANSMISSAOPARTILHAHERANCA%>"><%=Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC%></option>
                    <option <%if (tipoPedido.equals(Constants.TIPO_TODOS)) {%>selected<%}%> value="<%=Constants.TIPO_TODOS%>"><%=Constants.TIPO_TODOS%></option>
                </select>	
            </div>

            <div class="corpo_coluna">
                <label for="estadoPedido">Estado do Pedido<span class="obrigatorio">*</span></label>
                <br/>
                <select name="estadoPedido" id="estadoPedido">
                    <option <%if (estadoPedido.equals(((Integer) Constants.REQUERIDO).toString())) {%>selected<%}%> value="1">Requerido</option>
                    <option <%if (estadoPedido.equals(((Integer) Constants.PAGO).toString())) {%>selected<%}%> value="2">Pagos</option>
                    <option <%if (estadoPedido.equals(((Integer) Constants.CORRECTIVO).toString())) {%>selected<%}%> value="7">Correctivos</option>
                    <option <%if (estadoPedido.equals(((Integer) Constants.APRESENTADO).toString())) {%>selected<%}%> value="9">Apresentados</option>
                    <option <%if (estadoPedido.equals(((Integer) Constants.NOTIFICADO).toString())) {%>selected<%}%> value="8">Notificados</option>
                    <option <%if (estadoPedido.equals(((Integer) Constants.CONCLUIDO).toString())) {%>selected<%}%> value="4">Concluídos</option>
                    <option <%if (estadoPedido.equals(((Integer) Constants.RECUSADO).toString())) {%>selected<%}%> value="3">Recusados</option>
                    <option <%if (estadoPedido.equals(((Integer) Constants.CANCELADO).toString())) {%>selected<%}%> value="5">Cancelados</option>
                    <option <%if (estadoPedido.equals(((Integer) Constants.ARQUIVADO).toString())) {%>selected<%}%> value="6">Arquivados</option>   	   		    
                    <option <%if (estadoPedido.equals("-1")) {%>selected<%}%> value="-1">Todos</option>
                </select>	
            </div>

            <div class="corpo_coluna">
                <br/>
                <span class="plainlink2" onclick="javascript:formBackoffice();" onkeypress="javascript:formBackoffice();" title="Pesquisar">Pesquisar</span>
                <%if (session.getAttribute("listaTotalBackoffice") != null && ((ArrayList) session.getAttribute("listaTotalBackoffice")).size() > 0) { %>
                <a href="ConservatoriasController?action=download&tipo=backoffice" title="Relatório">Relatório</a>
                <%}%>
            </div>
            <br class="break"/><br/>		

            <ul class="menutab">	
                <li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a>
                </li><li class="selected">Relatório
                </li><li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a>
                </li><li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a>
                    <%if (acedeArquivo.equals("1")) { %>
                </li><li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a>
                    <% }%>
                    <%if (perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)) { %>
                </li><li><a href="ConservatoriasController?action=administracao">Administração</a>
                    <%} %>
                </li><li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a>
                </li><li><a href="ConservatoriasController?action=consultaIMS">Consultas</a>
                </li>
            </ul>
            <div class="corpo_coluna">
                <div class="caixa">
                    <display:table id="row" name="sessionScope.listaTotalBackoffice" export="false" sort="list" decorator="novabase.itij.autoonline.displaytag.HrefTableDecoratorBackOffice" pagesize="20" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="descending" >
                        <display:column style="text-align: right" property="link" title="Nº Pedido" sortable="true" sortName="link" comparator="novabase.itij.autoonline.displaytag.LinkComparator"/>
                        <display:column style="text-align: center" property="dataPedido" title="Data Pedido" sortable="true" sortName="dataPedido" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator" />
                        <display:column style="text-align: right" property="valorTotal" title="Emolumento" sortable="true" sortName="valorTotal" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator" />
                        <display:column style="text-align: center" property="dataPagamento" title="Data Pagamento" sortable="true" sortName="dataPagamento"  decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator" />
                        <display:column style="text-align: center" property="dataPublicacao" title="Data Publicação" sortable="true" sortName="dataPublicacao"  decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator" />
                        <display:column style="text-align: right" property="estado" title="Estado" sortable="true" sortName="estado" decorator="novabase.itij.autoonline.displaytag.EstadoPedidoColumnDecorator" />
                        <display:column style="text-align: center" property="matricula" title="Matrícula" sortable="true" sortName="matricula"/>
                        <%if (tipoPedido.equals(Constants.TIPO_TODOS)) { %>
                        <display:column style="text-align: right" property="tipoPedido" title="Tipo Pedido" sortable="true" sortName="tipoPedido" decorator="novabase.itij.autoonline.displaytag.TipoPedidoColumnDecorator"/>
                        <%} %>
                    </display:table>
                </div>
            </div>
        </div>
        <div class="right">
            <a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
            <br/>
        </div>
    </div>
</form>
<%@include file='footer.jsp'%>
<%
    }
%>

<script type="text/javascript">
<!--    
    try {
       jQuery("select[name=conservatoria] option[value='Todas']").remove();
    } catch (e) {
        //empty
    }
//-->
</script>