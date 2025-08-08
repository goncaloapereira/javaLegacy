<%@page import="java.net.URLEncoder"%>
<%if(session.getAttribute("language")==null){
	session.setAttribute("language","pt_PT");
}%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value='<%=(String)session.getAttribute("language")%>' scope="session" />
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="application.properties.AppProperties"%>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.business.BusinessConteudo"%>
<%@page import="novabase.itij.autoonline.data.Conteudo"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>

<%
	AppProperties app = new AppProperties();
	BusinessConteudo bc = new BusinessConteudo();
	Conteudo conteudoNoticia = bc.obtemConteudoActivo((String) session.getAttribute("language"), "N");
	Conteudo conteudoAviso = bc.obtemConteudoActivo((String) session.getAttribute("language"), "A");
%>

<%@include file="header.jsp"%>
<div class="corpo">
<!-- include start --> 
	<div class="HomepageContainer">
    	<div class="HC_inner clearfix">
    
    		<h1><fmt:message bundle="${content}" key="homepage.welcome" /></h1>
    		
            <!-- Se existir aviso a mostrar -->
            <% if(conteudoAviso != null) { %>
    		<br />
			<div class="mensagem_aviso_top"><img src="includes/images/msg_top_right.gif" alt=" " /></div>
			<div class="mensagem_aviso">
				<p><strong><%= conteudoAviso.getCorpoConteudo() %></strong></p>
			</div>
			<div class="mensagem_aviso_bottom"><img src="includes/images/msg_bottom_right.gif" alt=" " /></div><br />
            <% }%>
            
        <!--[if !IE]> ... BANNER BOX begin ... <![endif]-->
            <div class="HCBannerBox clearfix">
            
            	<div class="HCBBImage"><img src="includes/images/banner2.jpg" alt="automóvel" /></div>
                
                <div class="HCBBText">
                    <div class="HCBBText_inner">
                    	<fmt:message bundle="${content}" key="homepage.maincontent" />
                    	<div class="header">
                    	<br />
                    	<fmt:message bundle="${content}" key="homepage.readfaqs" >
                    		<fmt:param>
                    			<a href="<%= request.getContextPath() %>/FrontOfficeController?action=faq"><fmt:message bundle="${content}" key="homepage.faqs" /></a>
                    		</fmt:param>
                    	</fmt:message>
                    	</div>
                    </div>
                </div>
                
                <div class="HCBBTransCol">
                	
                	<%if(session.getAttribute("certificado")==null && session.getAttribute("NifUser")==null){ %>
	                	<div class="LinkBox1">
	                        <div class="LinkBox1Head"><h2><fmt:message bundle="${content}" key="homepage.accesscons" /></h2></div>
	                        <div class="LinkBox1Body">
	                            <ul>
	                                <li><fmt:message bundle="${content}" key="homepage.accessconsdesc" />
	                                    <%if(session.getAttribute("perfil")==null || "".equals((String)session.getAttribute("perfil"))
	                                    		|| Constants.PERFIL_ADMIN.equals((String)session.getAttribute("perfil")) || Constants.PERFIL_SUPERADMIN.equals((String)session.getAttribute("perfil"))){ %>
	                                    	<a href="javascript:linkToPost('conservatorias','login');" title="<fmt:message bundle="${content}" key="homepage.accesscons" />"><fmt:message bundle="${content}" key="homepage.enter" /> 
	                                    		<img src="includes/images/go.gif" alt="<fmt:message bundle="${content}" key="homepage.enter" />" class="go" />
	                                    	</a>
	                                    <%} %>
	                                </li>
	                            </ul>
	                        </div>
	                    </div>
              
                   <%} %>
                </div>

            </div>
            
        
        <!--[if !IE]> ... BANNER BOX end ... <![endif]-->

		<!--[if !IE]> ... SERVICE BOX CONTAINER begin ... <![endif]-->
			<div class="ServiceBoxContainer clearfix">
            
            <!--[if !IE]> ... SERVICE BOX begin ... <![endif]-->
            	<div class="ServiceBox floatColumn">
            		
            		<!-- Se existir noticia a mostrar -->
            		<% if(conteudoNoticia != null) { %>
            		<div class="ServiceBoxHead"><h3><%=StringEscapeUtils.escapeHtml(conteudoNoticia.getTitulo())%></h3></div>
            		<div class="ServiceBoxBody">
            			<div class="SBTxt">
            				<p><%=StringEscapeUtils.escapeHtml(conteudoNoticia.getCorpoConteudo())%></p>
            			</div>
            		</div>
            		<br />
            		<% }%>
            		
            		     
            		
                    <div class="ServiceBoxHead"><h3><fmt:message bundle="${content}" key="homepage.authcert" /></h3></div>
                    <div class="ServiceBoxBody">
                    	<div class="SBTxt">
                        	<span class="SBHeadingLine"><fmt:message bundle="${content}" key="homepage.requirementscontent" /></span>
	                        <% if(session.getAttribute("NifUser")==null && session.getAttribute("perfil")==null) { %>
		                        <div class="SBGoLink">
		                        	<a href="javascript:linkToPost('certificados','validaCD');" title="<fmt:message bundle="${content}" key="homepage.authcert" />"><fmt:message bundle="${content}" key="homepage.enter" /> <img src="includes/images/go.gif" alt="<fmt:message bundle="${content}" key="homepage.enter" />" /></a>
		                        </div>
	                        <% }%>
                        </div>
						<div class="SBTxt SBNoBorder">
                        	<span class="SBHeadingLine"><img src="includes/images/lupaazul.gif" alt="<fmt:message bundle="${content}" key="geral.search" />" /><fmt:message bundle="${content}" key="geral.search" /></span>
                        </div>
						<div class="SBTxt">
                            <ul>
								<li>
									<% if(session.getAttribute("certificado") == null) { %>
                        			<fmt:message bundle="${content}" key="pedido.consulta" />
                        		<% } else { %>
                        			<a href="javascript:linkToPost('certificados','pedidosconsulta');" title="<fmt:message bundle="${content}" key="pedido.consulta" />"><fmt:message bundle="${content}" key="pedido.consulta" /></a>
                        		<% } %>
								</li>
							</ul>
						</div>
                    	
                    	<div class="SBTxt SBNoBorder column_left">
                        	<span class="SBHeadingLine">
								<img src="includes/images/maisUtilizados.gif" alt="<fmt:message bundle="${content}" key="pedido.toppedidos" />" /><fmt:message bundle="${content}" key="pedido.toppedidos" />
							</span>
                        </div>
						<div class="SBTxt SBNoBorder column_right">
                        	<span class="SBHeadingLine">
                        		<img src="includes/images/novopedido.gif" alt="<fmt:message bundle="${content}" key="pedido.novospedidos" />" />
                        		<% if(session.getAttribute("certificado") == null) { %>
									<a href="FrontOfficeController?action=lista_pedidos" title="<fmt:message bundle="${content}" key="pedido.novospedidos" />"><fmt:message bundle="${content}" key="pedido.novospedidos" /></a>
								<% } else { %>
									<a href="javascript:linkToPost('certificados','validaCD');" title="<fmt:message bundle="${content}" key="pedido.novospedidos" />"><fmt:message bundle="${content}" key="pedido.novospedidos" /></a>
								<% } %>
							</span>                        
						</div>
                        <div class="SBTxt clearfix clearBoth">
                        
                        	<div class="DisplayOff">Lista - Coluna 1</div>
                            <ul class="SBLeft">
                            	<% if(session.getAttribute("certificado") == null) { %>
									<li><fmt:message bundle="${content}" key="pedido.pcompravenda" /></li>
									<li><fmt:message bundle="${content}" key="pedido.pregistoinicial" /></li>
									<li><fmt:message bundle="${content}" key="pedido.pcompravendareserva" /></li>	
									<li><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravenda" /></li>
									<li><fmt:message bundle="${content}" key="pedido.pcompravendalocacao" /></li>							
								<% } else { %>
                                                                        <li><a href="Certificados/CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcompravenda" />"><fmt:message bundle="${content}" key="pedido.pcompravenda" /></a></li>
									<li><a href="Certificados/CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=registoinicial1", "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pregistoinicial" />"><fmt:message bundle="${content}" key="pedido.pregistoinicial" /></a></li>
									<li><a href="Certificados/CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_RESERVA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcompravendareserva" />"><fmt:message bundle="${content}" key="pedido.pcompravendareserva" /></a></li>
									<li><a href="Certificados/CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pextincaoreservacompravenda" />"><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravenda" /></a></li>
									<li><a href="Certificados/CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_LOCACAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcompravendalocacao" />"><fmt:message bundle="${content}" key="pedido.pcompravendalocacao" /></a></li>
								<% } %>
                            </ul>                          	
								
                            <div class="DisplayOff">Lista - Coluna 2</div>
                            <ul class="SBRight">
                            	<% if(session.getAttribute("certificado") == null) { %>
									<li><a href="FrontOfficeController?action=lista_pedidos&amp;num=1"><fmt:message bundle="${content}" key="pedido.tipo1" /></a></li>
									<li><a href="FrontOfficeController?action=lista_pedidos&amp;num=2"><fmt:message bundle="${content}" key="pedido.tipo2" /></a></li>
									<li><a href="FrontOfficeController?action=lista_pedidos&amp;num=3"><fmt:message bundle="${content}" key="pedido.tipo3" /></a></li>
									<li><a href="FrontOfficeController?action=lista_pedidos&amp;num=4"><fmt:message bundle="${content}" key="pedido.tipo4" /></a></li>
									<li><a href="FrontOfficeController?action=lista_pedidos&amp;num=5"><fmt:message bundle="${content}" key="pedido.tipo5" /></a></li>
									<li><a href="FrontOfficeController?action=lista_pedidos&amp;num=6"><fmt:message bundle="${content}" key="pedido.tipo6" /></a></li>
									<li><a href="FrontOfficeController?action=lista_pedidos&amp;num=7"><fmt:message bundle="${content}" key="pedido.tipo7" /></a></li>
									<li><a href="FrontOfficeController?action=lista_pedidos&amp;num=8"><fmt:message bundle="${content}" key="pedido.tipo8" /></a></li>
								<% } else { %>
									<li><a href="Certificados/CertificadosController?action=servicosonline&amp;num=1"><fmt:message bundle="${content}" key="pedido.tipo1" /></a></li>
									<li><a href="Certificados/CertificadosController?action=servicosonline&amp;num=2"><fmt:message bundle="${content}" key="pedido.tipo2" /></a></li>
									<li><a href="Certificados/CertificadosController?action=servicosonline&amp;num=3"><fmt:message bundle="${content}" key="pedido.tipo3" /></a></li>
									<li><a href="Certificados/CertificadosController?action=servicosonline&amp;num=4"><fmt:message bundle="${content}" key="pedido.tipo4" /></a></li>
									<li><a href="Certificados/CertificadosController?action=servicosonline&amp;num=5"><fmt:message bundle="${content}" key="pedido.tipo5" /></a></li>
									<li><a href="Certificados/CertificadosController?action=servicosonline&amp;num=6"><fmt:message bundle="${content}" key="pedido.tipo6" /></a></li>
									<li><a href="Certificados/CertificadosController?action=servicosonline&amp;num=7"><fmt:message bundle="${content}" key="pedido.tipo7" /></a></li>
									<li><a href="Certificados/CertificadosController?action=servicosonline&amp;num=8"><fmt:message bundle="${content}" key="pedido.tipo8" /></a></li>
								<% } %>
                            </ul>
                        </div>
                    </div>
                </div>
                
               	 <div class="ServiceBox floatColumnRight">
			
	              <div class="ServiceBoxHead"><h3><fmt:message bundle="${content}" key="homepage.linksinteresse" /></h3></div>
                    <div class="ServiceBoxBody">
	                            <ul>							
									<li><br /><a href="http://www.portaldaempresa.pt" title="<fmt:message bundle="${content}" key="homepage.portalempresadesc" />"><fmt:message bundle="${content}" key="homepage.portalempresa" /></a></li>
									<li><br /><a href="http://www.estatisticasempresariais.mj.pt" title="<fmt:message bundle="${content}" key="homepage.estatisticasempresariaisdesc" />"><fmt:message bundle="${content}" key="homepage.estatisticasempresariais" /></a>					
									<a href="http://webmail.dgrn.mj.pt/exchweb/bin/redir.asp?URL=http://www.estatisticasempresariais.mj.pt/>" title="<fmt:message bundle="${content}" key="homepage.mail.estatisticasempresariais" />">
	                                <span class="SBHeadingLine2"><img alt="<fmt:message bundle="${content}" key="homepage.mail.estatisticasempresariais" />" src="includes/images/envelope.png" class="go" /></span>
	                                </a></li>
									<li><br /><a href="http://www.ies.gov.pt" title="<fmt:message bundle="${content}" key="homepage.iesgovdesc" />"><fmt:message bundle="${content}" key="homepage.iesgov" /></a>
									<a href="http://webmail.dgrn.mj.pt/exchweb/bin/redir.asp?URL=http://www.ies.gov.pt/>" title="<fmt:message bundle="${content}" key="homepage.mail.infoempresarialsimplificada" />">
	                                <span class="SBHeadingLine2"><img alt="<fmt:message bundle="${content}" key="homepage.mail.infoempresarialsimplificada" />" src="includes/images/envelope.png" class="go" /></span>
	                                </a></li>
									<li><br /><a href="http://www.civilonline.mj.pt" title="<fmt:message bundle="${content}" key="homepage.civildesc" />"><fmt:message bundle="${content}" key="homepage.civil" /></a></li>
									<li><br /><a href="http://www.irn.mj.pt" title="<fmt:message bundle="${content}" key="homepage.irndesc" />"><fmt:message bundle="${content}" key="homepage.irn" /></a>   
									<a href="http://webmail.dgrn.mj.pt/exchweb/bin/redir.asp?URL=http://www.irn.mj.pt/" title="<fmt:message bundle="${content}" key="homepage.mail.irn" />">
	                                <span class="SBHeadingLine2"><img alt="<fmt:message bundle="${content}" key="homepage.mail.irn" />" src="includes/images/envelope.png" class="go" /></span>
	                                </a></li>  
									<li><br /><a href="http://www.predialonline.pt" title="<fmt:message bundle="${content}" key="homepage.predialdesc" />"><fmt:message bundle="${content}" key="homepage.predial" /></a>
									<a href="http://webmail.dgrn.mj.pt/exchweb/bin/redir.asp?URL=http://www.predialonline.pt/" title="<fmt:message bundle="${content}" key="homepage.mail.predialonline" />">
	                                <span class="SBHeadingLine2"><img alt="<fmt:message bundle="${content}" key="homepage.mail.predialonline" />" src="includes/images/envelope.png" class="go" /></span>
	                                </a></li>              
							
								</ul>
								<br />
							</div>
	             </div>                    
	            </div>
                
            <!--[if !IE]> ... SERVICE BOX end ... <![endif]-->
            
            </div>
		<!--[if !IE]> ... SERVICE BOX CONTAINER end ... <![endif]-->

		<!--[if !IE]> ... SERVICE BOX CONTAINER begin ... <![endif]-->
			<div class="ServiceBoxContainer clearfix">
            
            <!--[if !IE]> ... SERVICE BOX begin ... <![endif]-->
            	<div class="ServiceBox floatLeft">
                	<div class="ServiceBoxHead"><h3><fmt:message bundle="${content}" key="homepage.authnif" /></h3></div>
                    <div class="ServiceBoxBody SBBody1">
						<div class="SBTxt SBNoBorder">
                        	<span class="SBHeadingLine"><img src="includes/images/lupaazul.gif" alt="<fmt:message bundle="${content}" key="geral.search" />" /><fmt:message bundle="${content}" key="geral.search" /></span>
                        </div>
                        <div class="SBTxt" style="border-style:none;">
                            <ul>
								<li>
									<% if(session.getAttribute("NifUser") == null) { %>
	                                	<fmt:message bundle="${content}" key="pedido.consulta" />
	                                <%}else{ %>
	                                	<a href="javascript:linkToPost('contribuintes','pedidosconsulta');" title="<fmt:message bundle="${content}" key="pedido.consulta" />"><fmt:message bundle="${content}" key="pedido.consulta" /></a>
	                                <%} %>
								</li>
							</ul>
						</div>
                    	
                        <%--
                        <div class="SBTxt SBNoBorder">
                        	<span class="SBHeadingLine"><img src="includes/images/novopedido.gif" alt="<fmt:message bundle="${content}" key="pedido.novospedidos" />" /><fmt:message bundle="${content}" key="pedido.novospedidos" /></span>
                        </div>
                        --%>
                        <%--<div class="SBTxt">--%>
                        
                            <%--<ul>--%>
                            	<%// if(session.getAttribute("NifUser") == null) { %>
                                        <%---	
                                        <li>
                                		<fmt:message bundle="${content}" key="pedido.papreensao" />
                                		<p>&nbsp;</p>
                                		<p class="SBBlueHeadingLine"><fmt:message bundle="${content}" key="homepage.aviso.apreensao" /></p>
	                                </li>
                                        --%>
                                <%//}else{ %>
                                        <%--
                                	<li>
                                		<a href="javascript:linkToPost('contribuintes','novopedidoAp');" title="<fmt:message bundle="${content}" key="pedido.papreensao" />"><fmt:message bundle="${content}" key="pedido.papreensao" /></a>
                                	</li>
                                        --%>
                                <%//} %>
                            <%--</ul>--%>
                            
                            
                        <%--</div>--%>
                        <div class="SBGoLink">
                        	<% if(session.getAttribute("certificado")==null && session.getAttribute("perfil")==null) { %>
								<div class="SBGoLink">
	                        		<a href="javascript:document.loginnif.submit();" onkeypress="javascript:document.loginnif.submit();" title="<fmt:message bundle="${content}" key="homepage.enter" />"><fmt:message bundle="${content}" key="homepage.enter" /> 
	                        			<img src="includes/images/go.gif" alt="<fmt:message bundle="${content}" key="homepage.enter" />" />
	                        		</a>
	                        	</div>
	                        	
                        	<%} %>
                        </div>
                    </div>
                </div>
            <!--[if !IE]> ... SERVICE BOX end ... <![endif]-->
            
            <!--[if !IE]> ... SERVICE BOX begin ... <![endif]-->
            	<div class="ServiceBox floatRight">
                	<div class="ServiceBoxHead"><h3><fmt:message bundle="${content}" key="homepage.noauth" /></h3></div>
                    <div class="ServiceBoxBody SBBody1">
                        <div class="SBTxt SBNoBorder">
                        
                            <ul class="SBLinksList1">
                                <li>
                                    <a href="FrontOfficeController?action=validaMatricula&url=<%=URLEncoder.encode("FrontOfficeController?action=pedidocertidao", "UTF-8")%>&contr=FrontOfficeController" title="<fmt:message bundle="${content}" key="homepage.pcertidao" />"><fmt:message bundle="${content}" key="homepage.pcertidao" /></a>
                                    <span class="SBLinkDesc"><fmt:message bundle="${content}" key="homepage.pcertidaodesc" /></span>
                                </li>
                                <li>
                                    <a href="FrontOfficeController?action=downloadcertidao" title="<fmt:message bundle="${content}" key="homepage.conscertidao" />"><fmt:message bundle="${content}" key="homepage.conscertidao" /></a>
                                    <span class="SBLinkDesc"><fmt:message bundle="${content}" key="homepage.conscertidaodesc" /></span>
                                </li>
                                <!--
                                <li>
                                    <a href="javascript:linkToPost('frontoffice','pedidocertidao');" title="<fmt:message bundle="${content}" key="homepage.pcertidao" />"><fmt:message bundle="${content}" key="homepage.pcertidao" /></a>
                                    <span class="SBLinkDesc"><fmt:message bundle="${content}" key="homepage.pcertidaodesc" /></span>
                                </li>
                                <li>
                                    <a href="javascript:linkToPost('frontoffice','downloadcertidao');" title="<fmt:message bundle="${content}" key="homepage.conscertidao" />"><fmt:message bundle="${content}" key="homepage.conscertidao" /></a>
                                    <span class="SBLinkDesc"><fmt:message bundle="${content}" key="homepage.conscertidaodesc" /></span>
                                </li>
                                -->
                            </ul>
                            
                        </div>
                    </div>
                </div>
            <!--[if !IE]> ... SERVICE BOX end ... <![endif]-->
            
            </div>
		<!--[if !IE]> ... SERVICE BOX CONTAINER end ... <![endif]-->
        
        </div>
    </div>
<!-- include end --> 


<%--<form name="loginnif" action="Contribuintes/ServicosOnline.jsp" method="post">--%>
<form name="loginnif" action="<%= app.getPropertyValue(Constants.AO_DGITA_ACTION_FORM) %>" method="post">
        <input type="hidden" name="partID" value="<%= app.getPropertyValue(Constants.AO_DGITA_IDSISTEMA) %>"/>
	<input type="hidden" name="path" value="<%= app.getPropertyValue(Constants.AO_DGITA_RETURN) %>"/>
	<input type="submit" style="display: none" />
</form>

<form id="certificados" name="certificados" action="Certificados/CertificadosController" method="post">
	<input type="hidden" name="action" id="certificados.action" value=""/>
	<input type="hidden" name="tipopedido" id="tipopedido" value=""/>
	<input type="submit" style="display: none" />
</form>

<form id="contribuintes" name="contribuintes" action="Contribuintes/ContribuintesController" method="post">
	<input type="hidden" name="action" id="contribuintes.action" value=""/>
	<input type="submit" style="display: none" />
</form>

<form id="frontoffice" name="frontoffice" action="FrontOfficeController" method="post">
	<input type="hidden" name="action" id="frontoffice.action" value=""/>
	<input type="submit" style="display: none" />
</form>

<form id="conservatorias" name="conservatorias"  action="Conservatorias/ConservatoriasController" method="post">
	<input type="hidden" name="action" id="conservatorias.action" value=""/>
	<input type="submit" name="access_a_compliance" style="display: none" />
</form>
<script>
    function detectIE11() {
        var userAgent = window.navigator.userAgent;

        var msie = userAgent.indexOf('MSIE ');
        if (msie > 0) {
            return false;
        }

        return true; //Other Browser
    }
    window.onload = function validate(){
        if(!detectIE11()){
            window.location.replace('./error_browser.jsp');
            return false;
        }
        return true;
    }
</script>
<%@include file="footer.jsp"%>