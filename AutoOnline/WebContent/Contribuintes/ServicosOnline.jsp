
<%@page import="novabase.itij.autoonline.bean.NifUser"%>
<%
    /*
    NifUser nifUser = new NifUser();

    nifUser.setNif("" + 200000152);
    nifUser.setUserID("" + 0);
    nifUser.setUserName("ROSA MARIA INACIO GOIS GONÇALVES");
    nifUser.setTipo("NF");
    nifUser.setEstado("A");

    session.setAttribute("NifUser", nifUser);
    */
%>    


<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8");%>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@include file='header.jsp'%>
<style type="text/css">
    ul.lista_nivel1 > :first-child h3{color:#787878;}
    ul.lista_nivel1 > :first-child span{font-style:italic;}
</style>
<div class="corpo">
    <div class="middle_2col">
        <a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
        <div class="path">
            <fmt:message bundle="${content}" key="geral.backto" /> <a href="ContribuintesController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <fmt:message bundle="${content}" key="pedido.servicos" />
        </div>
        <img src="../includes/images/spacer.gif" width="369px" height="1px" alt="" />
        <h1><fmt:message bundle="${content}" key="pedido.servicos" /></h1>
        <h2><fmt:message bundle="${content}" key="pedido.servicosdesc" /></h2>
        <br/> 
        <ul class="lista_nivel1">
            <li>
                <h3><fmt:message bundle="${content}" key="pedido.papreensao" /></h3>
                <span style="color:orange;text-decoration:underline;"><fmt:message bundle="${content}" key="geral.warning" />!</span><span>&nbsp;&nbsp;<fmt:message bundle="${content}" key="pedido.papreensaoextincao" /></span>
            </li>
            <li>
                <h3><a href="ContribuintesController?action=pedidosconsulta" title="<fmt:message bundle="${content}" key="pedido.consulta" />"><fmt:message bundle="${content}" key="pedido.consulta" /></a></h3>
                    <fmt:message bundle="${content}" key="pedido.consultadesc" />
            </li>			  
        </ul>
    </div>
    <div class="right">
        <a style="POSITION:absolute" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
        <br/>
    </div>
</div>
<%@include file='footer.jsp'%>