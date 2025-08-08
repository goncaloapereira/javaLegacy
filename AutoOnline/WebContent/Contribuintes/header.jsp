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
<!-- <script src="../includes/AOV_Util_Ctr.js" type="text/javascript"></script> -->
<!-- <script src="../includes/AOV_registoPedido1_Ctr.js" type="text/javascript"></script> -->
<script src="../includes/resizer.js" type="text/javascript"></script>
<script src="../includes/popup.js" type="text/javascript"></script>
<script src="../includes/areas.js" type="text/javascript"></script>
<script src="../includes/calendar.js" type="text/javascript"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/engine.js"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/interface/Remote.js"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/util.js"></script>
<script type="text/javascript"><!--//--><![CDATA[//><!--
history.forward();
//--><!]]></script>

<%@include file="../includes/AOV_Util_Ctr.jsp"%>
<%@include file="../includes/AOV_Apreensao_Ctr.jsp"%>

<%@include file="../includes/piwik.jsp"%>

</head>
<body>
<noscript><fmt:message bundle="${content}" key="header.javascript" /></noscript>
<div class="mainwrapper" id="wrapper">
	<div class="top" id="top">
		<div class="image_banner">
		<a style="POSITION:absolute" name="Apoio" href="#Menu" accesskey="1"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Menu de apoio, seleccione para saltar este menu" /></a>				
		<ul class="menuajuda">
			<%if(session.getAttribute("NifUser")!=null){ %>
				<li class="first color"><a href="<%= request.getContextPath() %>/Contribuintes/ContribuintesController?action=logout"><fmt:message bundle="${content}" key="header.logout" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Contribuintes/ContribuintesController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
			<%}else{ %>
				<li class="first"><a href="<%= request.getContextPath() %>/Contribuintes/ContribuintesController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
			<%} %>
			<li><a href="<%= request.getContextPath() %>/Contribuintes/ContribuintesController?action=contactos"><fmt:message bundle="${content}" key="header.contacts" /></a></li>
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