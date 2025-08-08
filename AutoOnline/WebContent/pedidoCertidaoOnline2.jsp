<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.data.VoRefMbPedido"%>
<%@page import="novabase.itij.autoonline.data.ChaveAcesso"%>
<%@page import="application.properties.AppProperties"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<% 
	AppProperties props = new AppProperties();

	VoPedidosRegisto pedido = (VoPedidosRegisto)request.getAttribute("pedido");
	VoIntervenientes requerente = (VoIntervenientes)request.getAttribute("requerente");
	VoRefMbPedido dadosPagamento = (VoRefMbPedido)request.getAttribute("dadosPagamento");
	ChaveAcesso chaveAcesso = (ChaveAcesso)request.getAttribute("chaveAcesso");
%>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="FrontOfficeController" title="<fmt:message bundle="${content}" key="geral.backto" />"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <fmt:message bundle="${content}" key="certidao.title" />
  		</div>
		<img src="includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1><fmt:message bundle="${content}" key="certidao.title" /></h1>
		<p>&nbsp;</p>
		<h2><fmt:message bundle="${content}" key="certidao.subheader2" /></h2>
		<div class="break"><img src="includes/images/spacer.gif" width="1" height="1" alt=" " /></div>
		<div class="mensagem_aviso_top"><img src="includes/images/msg_top_right.gif" alt=" " /></div>
		<div class="mensagem_aviso">
			<p><fmt:message bundle="${content}" key="certidao.printmessage" /></p>
			<p><span class="boldlink" onclick="javascript:window.print()" onkeypress="javascript:window.print()" title="<fmt:message bundle="${content}" key="certidao.print" />"><strong><fmt:message bundle="${content}" key="certidao.print" /></strong></span></p>
			<p>
				<br class="break"/>
				<fmt:message bundle="${content}" key="certidao.paymentmessage1">
					<fmt:param><%=props.getPropertyValue("AO_DIAS_EXPIRACAO") %></fmt:param>
				</fmt:message>
			</p>
			<br/>
			<p>
                            <fmt:message bundle="${content}" key="certidao.paymentmessage2">
                                <fmt:param><%=Utils.formatMoneyValues(dadosPagamento.getValor())%></fmt:param>
                            </fmt:message>    
                        </p>
			<br/>
			<br/>
			<p><fmt:message bundle="${content}" key="certidao.irn" /></p>
			<br/>
			<p><span class="obrigatorio"><strong><fmt:message bundle="${content}" key="certidao.warning1" /> </strong></span><fmt:message bundle="${content}" key="certidao.warning2" /></p>
			<br/>
			<span class="obrigatorio"><fmt:message bundle="${content}" key="certidao.accesscode" />: </span>
			<span class="label"><strong><span class="obrigatorio"><%=chaveAcesso.getChave()%></span></strong></span>
		</div>
		<div class="mensagem_aviso_bottom"><img src="includes/images/msg_bottom_right.gif" alt=" " /></div>
		<br class="break"/><br/>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.numreq" />
             <br/>
             <span class="label"><%=Apr.value(pedido.getNumPedido())%></span>
		</div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.datereq" />
             <br/>
             <span class="label"><%=Apr.date(pedido.getDataPedido())%></span>
		</div>
		<br class="break"/><br/>
		<h3><fmt:message bundle="${content}" key="pedido.paymentdata" /></h3>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.entity" />
             <br/>
             <span class="label"><%=Apr.value(dadosPagamento.getEntidade())%></span>
        </div>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.ref" />
             <br/>
             <span class="label"><%=Apr.value(dadosPagamento.getReferencia())%></span>
        </div>
		<br class="break"/>
		<br/>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.value" />
             <br/>
             <span class="label"><%=Utils.formatMoneyValues(dadosPagamento.getValor())%> &euro;</span>
        </div>
		<div class="corpo_coluna">
             <fmt:message bundle="${content}" key="pedido.limitdate" />
             <br/>
             <span class="label"><%=Apr.date(dadosPagamento.getDataLimite())%></span>
        </div>
		<br class="break"/><br/>
		<div class="break"></div>
		
		<%@include file="jspf/veiculoDetailTRD.jspf"%>
	    
		<div class="break"></div>
		<h3><fmt:message bundle="${content}" key="certidao.requerente" /> </h3>		
		<div class="corpo_coluna">
			<fmt:message bundle="${content}" key="geral.nome" />
			<br/>
			<span class="label"><%=StringEscapeUtils.escapeHtml(Apr.value(requerente.getNome()))%></span>
		</div>
		<br class="break"/><br/> 
	    <div class="corpo_coluna">
			 <fmt:message bundle="${content}" key="geral.email" />
			 <br/>
			 <span class="label"><%=StringEscapeUtils.escapeHtml(Apr.value(requerente.getEmail()))%></span>
		</div>
		<br class="break"/><br/>
		<div class="break"></div>
		<div class="text_right"><span class="go"><a href="FrontOfficeController"><img src="includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.exit" />"  /> <fmt:message bundle="${content}" key="geral.exit" /> </a></span></div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
		<div class="Heading_caixa2"><h2><fmt:message bundle="${content}" key="geral.steps" /> </h2></div>
		<div class="corpo_caixa">
			<ul class="etapas">
				<li><span>1</span><fmt:message bundle="${content}" key="certidao.step1" /> </li>
			  	<li class="etapa"><span>2</span><fmt:message bundle="${content}" key="certidao.step2" /></li>
			</ul>
	  	</div>
	</div>
</div>
<%@include file='footer.jsp'%>