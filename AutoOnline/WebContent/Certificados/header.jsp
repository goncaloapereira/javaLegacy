<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">

<%@page import="application.properties.Constants"%><html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt"><!-- InstanceBegin template="/Templates/home.dwt" codeOutsideHTMLIsLocked="false" -->
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title><fmt:message bundle="${content}" key="header.title" /></title>

<link href="../includes/styles.css" rel="stylesheet" type="text/css" />
<link href="../includes/calendar.css" rel="stylesheet" type="text/css" />
<!-- <script src="../includes/AOV_Apreensao_Ctr.js" type="text/javascript"></script> -->
<!-- <script src="../includes/AOV_CertidaoOnline_Ctr.js" type="text/javascript"></script> -->
<!-- <script src="../includes/AOV_CompraVenda_Ctr.js" type="text/javascript"></script> -->
<!-- <script src="../includes/AOV_Penhora_Ctr.js" type="text/javascript"></script> -->
<!-- <script src="../includes/AOV_Transitorio_Ctr.js" type="text/javascript"></script> -->
<!-- <script src="../includes/AOV_RegistoInicial_Ctr.js" type="text/javascript"></script> -->
<!-- <script src="../includes/AOV_Util_Ctr.js" type="text/javascript"></script> -->
<!-- <script src="../includes/AOV_registoPedido1_Ctr.js" type="text/javascript"></script> -->
<!-- <script src="../includes/AOV_registoPedido2_Ctr.js" type="text/javascript"></script> -->
<!-- <script src="../includes/AOV_registoPedido3_Ctr.js" type="text/javascript"></script> -->
<script src="../includes/resizer.js" type="text/javascript"></script>
<script src="../includes/popup.js" type="text/javascript"></script>
<script src="../includes/areas.js" type="text/javascript"></script>
<script src="../includes/calendar.js" type="text/javascript"></script>
<script src="../includes/jquery-1.11.1.min.js" type="text/javascript"></script>
<script src="../includes/lightbox.js" type="text/javascript"></script>
<script src="../includes/browser.detector.js" type="text/javascript"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/engine.js"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/interface/Remote.js"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/util.js"></script>
<script type="text/javascript"><!--//--><![CDATA[//><!--
history.forward();
//--><!]]></script>

<link href="../includes/lightbox.css" rel="stylesheet" type="text/css" />

<%@include file="../includes/AOV_Util_Ctr.jsp"%>
<%@include file="../includes/AOV_Transitorio_Ctr.jsp"%>
<%@include file="../includes/AOV_registoPedido1_Ctr.jsp"%>
<%@include file="../includes/AOV_registoPedido2_Ctr.jsp"%>
<%@include file="../includes/AOV_registoPedido3_Ctr.jsp"%>
<%@include file="../includes/AOV_RegistoInicial_Ctr.jsp"%>
<%@include file="../includes/AOV_CertidaoOnline_Ctr.jsp"%>
<%@include file="../includes/AOV_Apreensao_Ctr.jsp"%>

<%@include file="../includes/piwik.jsp"%>

</head>
<body>
<noscript><fmt:message bundle="${content}" key="header.javascript" /></noscript>
<script type="text/javascript" src="../includes/wz_tooltip.js"></script>
<div class="mainwrapper" id="wrapper">
	<div class="top" id="top">
		<div class="image_banner">
		<ul class="menuajuda">
			<%if(session.getAttribute("certificado")!=null){ %>
				<li class="first color"><a href="<%= request.getContextPath() %>/Certificados/CertificadosController?action=logout"><fmt:message bundle="${content}" key="header.logout" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Certificados/CertificadosController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
			<%}else{ %>
				<li class="first"><a href="<%= request.getContextPath() %>/Certificados/CertificadosController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
			<%} %>
			<li><a href="<%= request.getContextPath() %>/Certificados/CertificadosController?action=contactos"><fmt:message bundle="${content}" key="header.contacts" /></a></li>
			<%if(session.getAttribute("language")==null || Constants.LANGUAGE_PT.equals((String)session.getAttribute("language"))){ %>
				<li><a href="<%= request.getContextPath() %>/FrontOfficeController?action=changeLanguage&language=en_EN">English Version</a></li>
			<%}else if(Constants.LANGUAGE_EN.equals((String)session.getAttribute("language"))){ %>
				<li><a href="<%= request.getContextPath() %>/FrontOfficeController?action=changeLanguage&language=pt_PT">Versão Portuguesa</a></li>
			<%} %>
		</ul>
		<div class="banner">
			<img src="../includes/images/logo_autoonline.gif" alt="<fmt:message bundle="${content}" key="header.title" />" class="img_banner00" /><br/>
       	</div>		
	</div>
</div>