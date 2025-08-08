<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="java.util.ArrayList"%>
<%
	String numPergunta= (request.getParameter("num")==null)?"":request.getParameter("num");

	ArrayList<String> perguntas = new ArrayList<String>();
	ArrayList<String> respostas = new ArrayList<String>();
	int numTotalFAQs = 53;

	for(int i=1;i<=numTotalFAQs;i++){
		perguntas.add("faq.question"+i);
	}	
	
	for(int i=1;i<=numTotalFAQs;i++){
		respostas.add("faq.answer"+i);
	}	
	
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<%@page import="application.properties.Constants"%>
<html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title><fmt:message bundle="${content}" key="header.title" /></title>
<link href="<%= request.getContextPath() %>/includes/styles.css" rel="stylesheet" type="text/css" />
<script src="<%= request.getContextPath() %>/includes/resizer.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/popup.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/areas.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/calendar.js" type="text/javascript"></script>
<script type="text/javascript"><!--//--><![CDATA[//><!--
history.forward();
//--><!]]></script>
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
			<%if(Constants.LANGUAGE_PT.equals((String)session.getAttribute("language"))){ %>
				<li><a href="<%= request.getContextPath() %>/FrontOfficeController?action=changeLanguage&language=en_EN">English Version</a></li>
			<%}else if(Constants.LANGUAGE_EN.equals((String)session.getAttribute("language"))){ %>
				<li><a href="<%= request.getContextPath() %>/FrontOfficeController?action=changeLanguage&language=pt_PT">Versão Portuguesa</a></li>
			<%} %>			
		</ul>
		<div class="banner">
			<a href="<%= request.getContextPath() %>/FrontOfficeController"><img src="<%= request.getContextPath() %>/includes/images/logo_autoonline.gif" alt="<fmt:message bundle="${content}" key="header.title" />" class="img_banner00" /></a><br/>
       	</div>
		<a class="posabs" name="Menu" href="#Corpo" accesskey="2"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Menu principal, seleccione para saltar este menu" /></a>				

	</div>
</div>
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="../FrontOfficeController"><fmt:message bundle="${content}" key="geral.homepage" /></a> » <fmt:message bundle="${content}" key="header.faqs" /> <!-- InstanceEndEditable -->
		</div>
		<img src="../includes/images/spacer.gif" width="369" height="1" alt=" " />
		<h1><fmt:message bundle="${content}" key="header.faqs" /></h1>
		
		<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
			<div class="mensagem_aviso">
				<fmt:message bundle="${content}" key="faq.advertencia" />
				</div>
		<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br />
		<br />
		<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
			<div class="mensagem_aviso">
				<fmt:message bundle="${content}" key="faq.advertencia2" />
			</div>
		<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br />
		
		<img src="../includes/images/pdf.png" alt="pdf" />&nbsp;
		<a href="<%= request.getContextPath() %>/FrontOfficeController?action=download&tipo=faq&idioma=<%= (String)session.getAttribute("language") %>&tipoDoc=PDF" />
			<fmt:message bundle="${content}" key="faq.download" />
		</a>
	</div>	
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
<%if(session.getAttribute("certificado")!=null){ %>
	<%@include file='../Certificados/footer.jsp'%>
<%}else if(session.getAttribute("NifUser")!=null){ %>
	<%@include file='../Contribuintes/footer.jsp'%>
<%}else if(session.getAttribute("login")!=null){ %>
	<%@include file='../Conservatorias/footer.jsp'%>
<%}else{ %>
	<%@include file='../footer.jsp'%>
<%} %>