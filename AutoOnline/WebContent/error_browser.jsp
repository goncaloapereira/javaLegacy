<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@include file="/header.jsp"%>
<div class="corpo">
    <div class="middle_2col">
        <br/>
        <div class="obrigatorio" ><fmt:message bundle="${content}" key="error.message91" /></div>
        <div class="break"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="spacer" /></div>
        <div class="text_right">
            <span class="go"><a href="<%= request.getContextPath() %>/homepage.jsp"><img src="<%= request.getContextPath() %>/includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.exit" />" /> <fmt:message bundle="${content}" key="geral.exit" /> </a></span>
        </div>
    </div>
    <div class="right">
        <a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
        <br/>
    </div>
</div>
<%@include file="/footer.jsp"%>