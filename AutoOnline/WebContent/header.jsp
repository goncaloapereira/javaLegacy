<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">

<%@page import="application.properties.Constants"%><html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt"><!-- InstanceBegin template="/Templates/home.dwt" codeOutsideHTMLIsLocked="false" -->
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title><fmt:message bundle="${content}" key="header.title" /></title>
<meta http-equiv="x-ua-compatible" content="IE=11"><!-- Compatibilidade IE11 -->
<link href="<%= request.getContextPath() %>/includes/styles.css" rel="stylesheet" type="text/css" />
<script src="<%= request.getContextPath()%>/includes/jquery-1.11.1.min.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/resizer.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/popup.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/areas.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/calendar.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/wz_tooltip.js" type="text/javascript" ></script>
<script src="<%= request.getContextPath() %>/includes/ao.certidao.js" type="text/javascript" ></script>
<script src="<%= request.getContextPath() %>/includes/browser.detector.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/ao.utils.js" type="text/javascript"></script>
<%--<script src="<%= request.getContextPath()%>/includes/init.tinymce.js" type="text/javascript"></script>--%>
<script type="text/javascript"><!--//--><![CDATA[//><!--
history.forward();
//--><!]]></script>

<link href="<%= request.getContextPath() %>/includes/lightbox.css" rel="stylesheet" type="text/css" />

<%@include file="../includes/AOV_Util_Ctr.jsp"%>
<%@include file="../includes/AOV_CertidaoOnline_Ctr.jsp"%>

<%@include file="../includes/piwik.jsp"%>

</head>
<body>
<noscript><fmt:message bundle="${content}" key="header.javascript" /></noscript>
<div class="mainwrapper" id="wrapper">
	<div class="top" id="top">
		<div class="image_banner">
		<a class="posabs" name="Apoio" href="#Menu" accesskey="1"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Menu de apoio, seleccione para saltar este menu" /></a>				
		<ul class="menuajuda">
			<%if(session.getAttribute("certificado")!=null){ %>
				<li class="first color"><a href="<%= request.getContextPath() %>/Certificados/CertificadosController?action=logout"><fmt:message bundle="${content}" key="header.logout" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Certificados/CertificadosController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Certificados/CertificadosController?action=contactos"><fmt:message bundle="${content}" key="header.contacts" /></a></li>
			<%}else if(session.getAttribute("NifUser")!=null){ %>
				<li class="first color"><a href="<%= request.getContextPath() %>/Contribuintes/ContribuintesController?action=logout"><fmt:message bundle="${content}" key="header.logout" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Contribuintes/ContribuintesController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Contribuintes/ContribuintesController?action=contactos"><fmt:message bundle="${content}" key="header.contacts" /></a></li>
			<%}else if(session.getAttribute("login")!=null){ %>
				<li class="first color"><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=logout"><fmt:message bundle="${content}" key="header.logout" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=contactos"><fmt:message bundle="${content}" key="header.contacts" /></a></li>
			<%}else{ %>
				<li class="first"><a href="<%= request.getContextPath() %>/FrontOfficeController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
				<li><a href="<%= request.getContextPath() %>/FrontOfficeController?action=contactos"><fmt:message bundle="${content}" key="header.contacts" /></a></li>
			<%} %>
			<%if(session.getAttribute("language")==null || Constants.LANGUAGE_PT.equals((String)session.getAttribute("language"))){ %>
				<li><a href="<%= request.getContextPath() %>/FrontOfficeController?action=changeLanguage&amp;language=en_EN">English Version</a></li>
			<%}else if(Constants.LANGUAGE_EN.equals((String)session.getAttribute("language"))){ %>
				<li><a href="<%= request.getContextPath() %>/FrontOfficeController?action=changeLanguage&amp;language=pt_PT">Versão Portuguesa</a></li>
			<%} %>			
		</ul>
		<div class="banner">
			<a href="<%= request.getContextPath() %>/FrontOfficeController"><img src="<%= request.getContextPath() %>/includes/images/logo_autoonline.gif" alt="<fmt:message bundle="${content}" key="header.title" />" class="img_banner00" /></a><br/>
       	</div>
		<a class="posabs" name="Menu" href="#Corpo" accesskey="2"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Menu principal, seleccione para saltar este menu" /></a>				

	</div>
</div>