<%@page import="java.net.URLEncoder"%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="application.properties.Constants"%>
<%@page import="autoonline.certificado.Certificado"%>
<%
    Certificado certificado = session.getAttribute("certificado") == null ? null : (Certificado) session.getAttribute("certificado");
    String numTipo = (request.getParameter("num") == null) ? "" : request.getParameter("num");
%>

<%@include file='header.jsp'%>
<div class="corpo">
    <div class="middle_2col">
        <a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="<%= request.getContextPath()%>/includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
        <div class="path">
            <fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <fmt:message bundle="${content}" key="pedido.servicos" />
        </div>
        <img src="../includes/images/spacer.gif" width="369px" height="1px" alt="" />
        <h1><fmt:message bundle="${content}" key="pedido.servicos" /></h1>
        <h2><fmt:message bundle="${content}" key="pedido.servicosdesc" /></h2>

        <div class="SBTxt SBNoBorder">
            <span class="SBHeadingLine"><img src="../includes/images/lupaazul.gif" alt="<fmt:message bundle="${content}" key="geral.search" />" /><fmt:message bundle="${content}" key="geral.search" /></span>
        </div>
        <ul class="lista_nivel1">
            <li>
                <h3><a href="CertificadosController?action=pedidosconsulta" title="<fmt:message bundle="${content}" key="pedido.consulta" />" /><fmt:message bundle="${content}" key="pedido.consulta" /></a></h3>
                    <fmt:message bundle="${content}" key="pedido.consultadesc" />
            </li>
        </ul>

        <div class="SBTxt SBNoBorder">
            <span class="SBHeadingLine"><img src="<%= request.getContextPath()%>/includes/images/novopedido.gif" alt="<fmt:message bundle="${content}" key="pedido.novospedidos" />" /><fmt:message bundle="${content}" key="pedido.novospedidos" /></span>
        </div>

        <div class="mTop10">
            <img src="<%= request.getContextPath()%>/includes/images/lista_mais.gif" alt="<fmt:message bundle="${content}" key="faq.ver" />"/><a href="#" onclick="<%for (int i = 1; i <= 8; i++) {
                            out.print("showLayer('" + i + "'); ");
                        }%> return false"><fmt:message bundle="${content}" key="faq.ver" /></a> 
            &nbsp;|&nbsp;
            <img src="<%= request.getContextPath()%>/includes/images/lista_menos.gif" alt="<fmt:message bundle="${content}" key="faq.fechar" />"/><a href="#" onclick="<%for (int i = 1; i <= 8; i++) {
                            out.print("hideLayer('" + i + "'); ");
                        }%> return false"><fmt:message bundle="${content}" key="faq.fechar" /></a> 
        </div>    

        <ul class="lista_expansivel">
            <li>					
                <h3>
                    <img src="../includes/images/lista_menos.gif" alt="fechar"/>
                    <a href="#1" onclick="toggle_visibility('1'); return false"><fmt:message bundle="${content}" key="pedido.tipo1" /></a>
                </h3>
                <div <%if (!numTipo.equals("1")) {%>class="hide"<%}%> id="1">
                    <ul class="lista_nivel2">
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_REGISTOACCAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pregistoaccao" />"><fmt:message bundle="${content}" key="pedido.pregistoaccao" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pregistoaccaodesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_CANCELAMENTOREGISTOACCAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcancelamentoregistoaccao" />"><fmt:message bundle="${content}" key="pedido.pcancelamentoregistoaccao" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentoregistoaccaodesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_DECISAOJUDICIAL, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pdecisaojudicial" />"><fmt:message bundle="${content}" key="pedido.pdecisaojudicial" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pdecisaojudicialdesc" /></p>
                    </ul>
                </div>
            </li>
            <li>					
                <h3>
                    <img src="../includes/images/lista_menos.gif" alt="fechar"/>
                    <a href="#2" onclick="toggle_visibility('2'); return false"><fmt:message bundle="${content}" key="pedido.tipo2" /></a>
                </h3>
                <div <%if (!numTipo.equals("2")) {%>class="hide"<%}%> id="2">
                    <ul class="lista_nivel2">
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_LOCACAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcompravendalocacao" />"><fmt:message bundle="${content}" key="pedido.pcompravendalocacao" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendalocacaodesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_RESERVA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcompravendareserva" />"><fmt:message bundle="${content}" key="pedido.pcompravendareserva" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendareservadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcompravenda" />"><fmt:message bundle="${content}" key="pedido.pcompravenda" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendadesc" /></p>
                        <%//if("pt_PT".equals((String)session.getAttribute("language"))){%>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeespecial" />"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeespecial" /></a><span style="margin-left:1em;color:orange;font-weight:bolder;"><%="en_EN".equals((String) session.getAttribute("language")) ? "New!" : "Novo!"%></span></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeespecialdesc" /></p>
                        <%//}%>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_ALDESPECIAL, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeald" />"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadeald" /></a><span style="margin-left:1em;color:orange;font-weight:bolder;"><%="en_EN".equals((String) session.getAttribute("language")) ? "New!" : "Novo!"%></span></li>                                                
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.ptransferenciapropriedadealddesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravenda" />"><fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravenda" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravendadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pextincaoreservacompravenda" />"><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravenda" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravendadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntaria" />"><fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntaria" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntariadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravenda" />"><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravenda" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravendadesc" /></p>                                                                                    
                    </ul>
                </div>
            </li>
            <li>					
                <h3>
                    <img src="../includes/images/lista_menos.gif" alt="fechar"/>
                    <a href="#3" onclick="toggle_visibility('3'); return false"><fmt:message bundle="${content}" key="pedido.tipo3" /></a>
                </h3>
                <div <%if (!numTipo.equals("3")) {%>class="hide"<%}%> id="3">
                    <ul class="lista_nivel2">
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_HIPOTECALEGAL, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.phipotecalegal" />"><fmt:message bundle="${content}" key="pedido.phipotecalegal" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.phipotecalegaldesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_HIPOTECAJUDICIAL, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.phipotecajudicial" />"><fmt:message bundle="${content}" key="pedido.phipotecajudicial" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.phipotecajudicialdesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_HIPOTECAVOLUNTARIA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.phipotecavoluntaria" />"><fmt:message bundle="${content}" key="pedido.phipotecavoluntaria" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.phipotecavoluntariadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_CANCELAMENTOHIPOTECA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcancelamentohipoteca" />"><fmt:message bundle="${content}" key="pedido.pcancelamentohipoteca" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntaria" />"><fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntaria" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendahipotecavoluntariadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravenda" />"><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravenda" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentohipotecacompravendadesc" /></p>
                    </ul>
                </div>
            </li>
            <li>					
                <h3>
                    <img src="../includes/images/lista_menos.gif" alt="fechar"/>
                    <a href="#4" onclick="toggle_visibility('4'); return false"><fmt:message bundle="${content}" key="pedido.tipo4" /></a>
                </h3>
                <div <%if (!numTipo.equals("4")) {%>class="hide"<%}%> id="4">
                    <ul class="lista_nivel2">
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_ALTERACAOLOCACAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.palteracaolocacao" />"><fmt:message bundle="${content}" key="pedido.palteracaolocacao" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.palteracaolocacaodesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_EXTINCAOLOCACAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pextincaolocacao" />"><fmt:message bundle="${content}" key="pedido.pextincaolocacao" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaolocacaodesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_LOCACAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcompravendalocacao" />"><fmt:message bundle="${content}" key="pedido.pcompravendalocacao" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendalocacaodesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravenda" />"><fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravenda" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaolocacaocompravendadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_LOCACAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.plocacao" />"><fmt:message bundle="${content}" key="pedido.plocacao" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.plocacaodesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.ptransmissaolocador" />"><fmt:message bundle="${content}" key="pedido.ptransmissaolocador" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaolocadordesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.ptransmissaolocatario" />"><fmt:message bundle="${content}" key="pedido.ptransmissaolocatario" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaolocatariodesc" /></p>
                    </ul>
                </div>
            </li>
            <li>					
                <h3>
                    <img src="../includes/images/lista_menos.gif" alt="fechar"/>
                    <a href="#5" onclick="toggle_visibility('5'); return false"><fmt:message bundle="${content}" key="pedido.tipo5" /></a>
                </h3>
                <div <%if (!numTipo.equals("5")) {%>class="hide"<%}%> id="5">
                    <ul class="lista_nivel2">
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_SEGUNDAVIAMATRICULA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.psegundaviamatricula" />"><fmt:message bundle="${content}" key="pedido.psegundaviamatricula" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.psegundaviamatriculadesc" /></p>                                                                                  
                        <%//if("pt_PT".equals((String)session.getAttribute("language"))){%>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_CERTIFICADOMATRICULAESPECIAL, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcertificadomatriculaespecial" />"><fmt:message bundle="${content}" key="pedido.pcertificadomatriculaespecial" /></a><span style="margin-left:1em;color:orange;font-weight:bolder;"><%="en_EN".equals((String) session.getAttribute("language")) ? "New!" : "Novo!"%></span></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcertificadomatriculaespecialdesc" /></p>
                        <%//}%>
                    </ul>
                </div>
            </li>
            <li>					
                <h3>
                    <img src="../includes/images/lista_menos.gif" alt="fechar"/>
                    <a href="#6" onclick="toggle_visibility('6'); return false"><fmt:message bundle="${content}" key="pedido.tipo6" /></a>
                </h3>
                <div <%if(!numTipo.equals("6")){%>class="hide"<%}%> id="6">
                    <ul class="lista_nivel2">
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_RESERVA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcompravendareserva" />"><fmt:message bundle="${content}" key="pedido.pcompravendareserva" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcompravendareservadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_EXTINCAORESERVA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pextincaoreserva" />"><fmt:message bundle="${content}" key="pedido.pextincaoreserva" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaoreservadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pextincaoreservacompravenda" />"><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravenda" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pextincaoreservacompravendadesc" /></p>
                    </ul>
                </div>
            </li>
            <li>					
                <h3>
                    <img src="../includes/images/lista_menos.gif" alt="fechar"/>
                    <a href="#7" onclick="toggle_visibility('7'); return false"><fmt:message bundle="${content}" key="pedido.tipo7" /></a>
                </h3>
                <div <%if (!numTipo.equals("7")) {%>class="hide"<%}%> id="7">
                    <ul class="lista_nivel2">
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_TRANSMISSAODOACAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.ptransmissaodoacao" />"><fmt:message bundle="${content}" key="pedido.ptransmissaodoacao" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaodoacaodesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_TRANSMISSAOFUSAO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.ptransmissaofusao" />"><fmt:message bundle="${content}" key="pedido.ptransmissaofusao" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaofusaodesc" /></p>
                        <li>
                            <% if (certificado != null && certificado.getTipo().equals(Constants.TIPO_CERT_REVENDEDOR)) { %>
                            <fmt:message bundle="${content}" key="pedido.ptransmissaopartilhadivorcio" />
                            <% } else {%>
                            <a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.ptransmissaopartilhadivorcio" />"><fmt:message bundle="${content}" key="pedido.ptransmissaopartilhadivorcio" /></a>
                            <% } %>
                        </li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaopartilhadivorciodesc" /></p>
                        <li>
                            <% if (certificado != null && certificado.getTipo().equals(Constants.TIPO_CERT_REVENDEDOR)) { %>
                            <fmt:message bundle="${content}" key="pedido.ptransmissaopartilhaheranca" />
                            <% } else {%>
                            <a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.ptransmissaopartilhaheranca" />"><fmt:message bundle="${content}" key="pedido.ptransmissaopartilhaheranca" /></a>
                            <% } %>
                        </li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.ptransmissaopartilhaherancadesc" /></p>
                    </ul>
                </div>
            </li>
            <li>					
                <h3>
                    <img src="../includes/images/lista_menos.gif" alt="fechar"/>
                    <a href="#8" onclick="toggle_visibility('8'); return false"><fmt:message bundle="${content}" key="pedido.tipo8" /></a>
                </h3>
                <div <%if (!numTipo.equals("8")) {%>class="hide"<%}%> id="8">
                    <ul class="lista_nivel2">
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_ALTERACAONOME_MORADA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.palteracaonomemorada" />"><fmt:message bundle="${content}" key="pedido.palteracaonomemorada" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.palteracaonomemoradadesc" /></p>
                        <li><fmt:message bundle="${content}" key="pedido.papreensao" /></li>
                        <div style="margin:0.5em 0 0;font-style:italic;">
                            <span style="color:orange;text-decoration:underline;"><fmt:message bundle="${content}" key="geral.warning" />!</span><span>&nbsp;&nbsp;<fmt:message bundle="${content}" key="pedido.papreensaoextincao" /></span>
                            <p class="normal"><fmt:message bundle="${content}" key="pedido.papreensaodesc" /></p>
                        </div>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_CANCELAMENTOPENHORA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcancelamentopenhora" />"><fmt:message bundle="${content}" key="pedido.pcancelamentopenhora" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentopenhoradesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=novoregisto1&tipopedido=" + Constants.TIPO_CANCELAMENTOMATRICULA, "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pcancelamentomatricula" />"><fmt:message bundle="${content}" key="pedido.pcancelamentomatricula" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pcancelamentomatriculadesc" /></p>
                        <li><a href="CertificadosController?action=validaMatricula&url=<%=URLEncoder.encode("Certificados/CertificadosController?action=registoinicial1", "UTF-8")%>" title="<fmt:message bundle="${content}" key="pedido.pregistoinicial" />"><fmt:message bundle="${content}" key="pedido.pregistoinicial" /></a></li>
                        <p class="normal"><fmt:message bundle="${content}" key="pedido.pregistoinicialdesc" /></p>

                    </ul>
                </div>
            </li>
        </ul>
    </div>

    <div class="right">
        <a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
        <br/>
    </div>
</div>
<%@include file="../jspf/session.jspf"%>
<%@include file='footer.jsp'%>