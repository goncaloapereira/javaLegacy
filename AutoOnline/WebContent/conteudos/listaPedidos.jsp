<%if(session.getAttribute("language")==null){
	session.setAttribute("language","pt_PT");
}%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<fmt:setLocale value='<%=(String)session.getAttribute("language")%>' scope="session" />
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="application.properties.Constants"%>
<%
	String numTipo= (request.getParameter("num")==null)?"":request.getParameter("num");
%>

<%@include file="../header.jsp"%>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="<%= request.getContextPath() %>/FrontOfficeController"><fmt:message bundle="${content}" key="geral.homepage" /></a> » <fmt:message bundle="${content}" key="homepage.allrequests" />
		</div>
		<img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="369px" height="1px" alt="" />
		<h1><fmt:message bundle="${content}" key="pedido.servicos" /></h1>
		<h2><fmt:message bundle="${content}" key="pedido.listapedidosdesc" /></h2>

		<div class="SBTxt SBNoBorder">
        	<span class="SBHeadingLine"><img src="<%= request.getContextPath() %>/includes/images/novopedido.gif" alt="<fmt:message bundle="${content}" key="pedido.novospedidos" />" /><fmt:message bundle="${content}" key="pedido.novospedidos" /></span>
		</div>
	
    	<div class="mTop10">
			<img src="<%= request.getContextPath() %>/includes/images/lista_mais.gif" alt="<fmt:message bundle="${content}" key="faq.ver" />"/>
		    <a href="#" onclick="<%for(int i=1;i<=8;i++) out.print("showLayer('"+i+"'); ");%> return false"><fmt:message bundle="${content}" key="faq.ver" /></a> 
		    &nbsp;|&nbsp;
			<img src="<%= request.getContextPath() %>/includes/images/lista_menos.gif" alt="<fmt:message bundle="${content}" key="faq.fechar" />"/>
		    <a href="#" onclick="<%for(int i=1;i<=8;i++) out.print("hideLayer('"+i+"'); ");%> return false"><fmt:message bundle="${content}" key="faq.fechar" /></a> 
	    </div>    
		
		<ul class="lista_expansivel">
			<li>					
				<h3>
					<img src="<%= request.getContextPath() %>/includes/images/lista_menos.gif" alt="fechar"/>
					<a href="#1" onclick="toggle_visibility('1'); return false"><fmt:message bundle="${content}" key="pedido.tipo1" /></a>
				</h3>
	        	<div <%if(!numTipo.equals("1")){%>class="hide"<%}%> id="1">
	        		<ul class="lista_nivel2">
		        		<li><fmt:message bundle="${content}" key="pedido.pregistoaccao" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pregistoaccaodesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pcancelamentoregistoaccao" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentoregistoaccaodesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pdecisaojudicial" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pdecisaojudicialdesc" /></p>						
					</ul>
				</div>
			</li>
			<li>					
				<h3>
					<img src="<%= request.getContextPath() %>/includes/images/lista_menos.gif" alt="fechar"/>
					<a href="#2" onclick="toggle_visibility('2'); return false"><fmt:message bundle="${content}" key="pedido.tipo2" /></a>
				</h3>
	        	<div <%if(!numTipo.equals("2")){%>class="hide"<%}%> id="2">
	        		<ul class="lista_nivel2">
						<li><fmt:message bundle="${content}" key="pedido.pcompravendalocacao" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendalocacaodesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pcompravendareserva" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendareservadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pcompravenda" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendadesc" /></p>
                                                <li><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeespecial" /><span style="margin-left:1em;color:orange;font-weight:bolder;"><%="en_EN".equals((String)session.getAttribute("language"))?"New!":"Novo!"%></span></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeespecialdesc" /></p> 
						<li><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeald" /><span style="margin-left:1em;color:orange;font-weight:bolder;"><%="en_EN".equals((String)session.getAttribute("language"))?"New!":"Novo!"%></span></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadealddesc" /></p> 
                                                <li><fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravenda" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravendadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravenda" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravendadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntaria" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntariadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravenda" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravendadesc" /></p>
					</ul>
				</div>
			</li>
			<li>					
				<h3>
					<img src="<%= request.getContextPath() %>/includes/images/lista_menos.gif" alt="fechar"/>
					<a href="#3" onclick="toggle_visibility('3'); return false"><fmt:message bundle="${content}" key="pedido.tipo3" /></a>
				</h3>
	        	<div <%if(!numTipo.equals("3")){%>class="hide"<%}%> id="3">
	        		<ul class="lista_nivel2">
			   			<li><fmt:message bundle="${content}" key="pedido.phipotecalegal" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.phipotecalegaldesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.phipotecajudicial" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.phipotecajudicialdesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.phipotecavoluntaria" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.phipotecavoluntariadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pcancelamentohipoteca" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntaria" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntariadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravenda" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravendadesc" /></p>
					</ul>
				</div>
			</li>
			<li>					
				<h3>
					<img src="<%= request.getContextPath() %>/includes/images/lista_menos.gif" alt="fechar"/>
					<a href="#4" onclick="toggle_visibility('4'); return false"><fmt:message bundle="${content}" key="pedido.tipo4" /></a>
				</h3>
	        	<div <%if(!numTipo.equals("4")){%>class="hide"<%}%> id="4">
	        		<ul class="lista_nivel2">
			   			<li><fmt:message bundle="${content}" key="pedido.palteracaolocacao" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.palteracaolocacaodesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pextincaolocacao" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaolocacaodesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pcompravendalocacao" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendalocacaodesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravenda" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravendadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.plocacao" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.plocacaodesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.ptransmissaolocador" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaolocadordesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.ptransmissaolocatario" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaolocatariodesc" /></p>
					</ul>
				</div>
			</li>
			<li>					
				<h3>
					<img src="<%= request.getContextPath() %>/includes/images/lista_menos.gif" alt="fechar"/>
					<a href="#5" onclick="toggle_visibility('5'); return false"><fmt:message bundle="${content}" key="pedido.tipo5" /></a>
				</h3>
	        	<div <%if(!numTipo.equals("5")){%>class="hide"<%}%> id="5">
	        		<ul class="lista_nivel2">
						<li><fmt:message bundle="${content}" key="pedido.psegundaviamatricula" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.psegundaviamatriculadesc" /></p>
                                                                                      <li><fmt:message bundle="${content}" key="pedido.pcertificadomatriculaespecial" /><span style="margin-left:1em;color:orange;font-weight:bolder;"><%="en_EN".equals((String)session.getAttribute("language"))?"New!":"Novo!"%></span></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcertificadomatriculaespecialdesc" /></p>     
					</ul>
				</div>
			</li>
			<li>					
				<h3>
					<img src="<%= request.getContextPath() %>/includes/images/lista_menos.gif" alt="fechar"/>
					<a href="#6" onclick="toggle_visibility('6'); return false"><fmt:message bundle="${content}" key="pedido.tipo6" /></a>
				</h3>
	        	<div <%if(!numTipo.equals("6")){%>class="hide"<%}%> id="6">
	        		<ul class="lista_nivel2">
		   				<li><fmt:message bundle="${content}" key="pedido.pcompravendareserva" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendareservadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pextincaoreserva" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaoreservadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravenda" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravendadesc" /></p>
					</ul>
				</div>
			</li>
			<li>					
				<h3>
					<img src="<%= request.getContextPath() %>/includes/images/lista_menos.gif" alt="fechar"/>
					<a href="#7" onclick="toggle_visibility('7'); return false"><fmt:message bundle="${content}" key="pedido.tipo7" /></a>
				</h3>
	        	<div <%if(!numTipo.equals("7")){%>class="hide"<%}%> id="7">
	        		<ul class="lista_nivel2">
			   			<li><fmt:message bundle="${content}" key="pedido.ptransmissaodoacao" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaodoacaodesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.ptransmissaofusao" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaofusaodesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.ptransmissaopartilhadivorcio" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaopartilhadivorciodesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.ptransmissaopartilhaheranca" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaopartilhaherancadesc" /></p>
					</ul>
				</div>
			</li>
			<li>					
				<h3>
					<img src="<%= request.getContextPath() %>/includes/images/lista_menos.gif" alt="fechar"/>
					<a href="#8" onclick="toggle_visibility('8'); return false"><fmt:message bundle="${content}" key="pedido.tipo8" /></a>
				</h3>
	        	<div <%if(!numTipo.equals("8")){%>class="hide"<%}%> id="8">
	        		<ul class="lista_nivel2">
			   			<li><fmt:message bundle="${content}" key="pedido.palteracaonomemorada" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.palteracaonomemoradadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.papreensao" /></li>
                                                <div style="margin:0.5em 0 0;font-style:italic;">
                                                    <span style="color:orange;text-decoration:underline;"><fmt:message bundle="${content}" key="geral.warning" />!</span><span>&nbsp;&nbsp;<fmt:message bundle="${content}" key="pedido.papreensaoextincao" /></span>                                                    
                                                </div>
						<%--<p class="normal"><fmt:message bundle="${content}" key="pedido.papreensaodesc" /></p>--%>
						<li><fmt:message bundle="${content}" key="pedido.pcancelamentopenhora" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentopenhoradesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pcancelamentomatricula" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentomatriculadesc" /></p>
						<li><fmt:message bundle="${content}" key="pedido.pregistoinicial" /></li>
						<p class="normal"><fmt:message bundle="${content}" key="pedido.pregistoinicialdesc" /></p>
					</ul>
				</div>
			</li>
		</ul>    

		<% if(session.getAttribute("NifUser")==null && session.getAttribute("perfil")==null) { %>
	    	<div class="SBGoLink">
				<a href="javascript:linkToPost('certificados','validaCD');" title="<fmt:message bundle="${content}" key="homepage.enter" />"><fmt:message bundle="${content}" key="homepage.enter" /> <img src="<%= request.getContextPath() %>/includes/images/go.gif" alt="<fmt:message bundle="${content}" key="homepage.enter" />" /></a>
			</div>
		<% }%>
	</div>
	
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>

<form id="certificados" name="certificados" action="<%= request.getContextPath() %>/Certificados/CertificadosController" method="post">
	<input type="hidden" name="action" id="action" value=""/>
</form>

<%@include file="../footer.jsp"%>