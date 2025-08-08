<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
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
			<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
			<div class="path">
				voltar para: <a href="../FrontOfficeController">página inicial</a> » acessibilidade 
			</div>
		
			<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		
			<h1>Acessibilidade</h1>
			<span id="ph_Conteudo">O Portal Automóvel Online foi desenvolvido respeitando, sempre que possível, os principais critérios de acessibilidade: 
    		<ul class="lista">
				<li>Ao utilizar as opções [View]-[Text size] do seu browser pode aumentar e diminuir o tamanho da fonte de modo a facilitar a leitura; </li>
				<li>As imagens utilizadas apresentam texto alternativo; </li>
				<li>Apesar do uso de JavaScript aumentar as funcionalidades deste portal, todos os conteúdos funcionam mesmo sem ter o JavaScript ativado; </li>
				<li>Foi tido em conta a navegação através de browsers não tradicionais; </li>
				<li>Se necessitar, pode navegar ao longo de todo o site sem recurso ao rato, utilizando as teclas [tab] para avançar entre links e [shift]+[tab] para retroceder; </li>
				<li>Para facilitar a navegação através do teclado foram criadas ainda as seguintes teclas de atalho: <br />Alt + 1 - coloca o cursor na zona do menu de apoio; <br />Alt + 2 - coloca o cursor na zona do menu principal; <br />Alt + 4 - coloca o cursor na zona central; <br />Alt + 5 - coloca o cursor na zona lateral direita. </li>
			</ul>
			<p>O Portal Automóvel Online não usa tabelas para maquetar as suas páginas o que, para além de ser correto estruturalmente, facilita a navegação a utilizadores que necessitem linearizar a informação, como é o caso de pessoas com baixa visão. Para estes utilizadores recomendamos a utilização do navegador Opera e das suas múltiplas folhas de estilo.</p>
			<p> </p>
			<p>Todos os menus do Portal se encontram formatados como listas, o que facilita a consulta a utilizadores que façam uso de tecnologias de navegação como é o caso dos cidadãos cegos que recorrem aos softwares de leitura de ecrã. Para os utilizadores do leitor de ecrã JAWS, podem facilmente navegar entre menus pressionando na tecla &quot;L&quot; e &quot;Shift-L&quot;.</p>
			<p> </p>
			<h2>Descrição do Símbolo de Acessibilidade à Web </h2>
			<p>Um globo inclinado, com uma grelha sobreposta. Na sua superfície está recortado um buraco de fechadura.</p>
			<p> </p>
			<h2>Afixação do Símbolo de Acessibilidade à Web. </h2>
			<p>A afixação do Símbolo de Acessibilidade não garante que este sítio seja 100% acessível. A utilização deste símbolo demonstra, unicamente, um esforço em aumentar a acessibilidade deste sítio em conformidade com a Resolução do Conselho de Ministros Nº 97/99 sobre acessibilidade dos sítios da administração pública na Internet pelos cidadãos com necessidades especiais.<br /><br /></p>
			<h2>Ligações de enquadramento sobre acessibilidade:</h2>
			<ul class="lista">
				<li>Plano Nacional para a Participação dos Cidadãos com Necessidades Especiais na Sociedade da Informação</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.acesso.umic.pt/legis/pnpcnesi.htm" target="_blank">http://www.acesso.umic.pt/legis/pnpcnesi.htm</a></p>
			</blockquote>
			<ul class="lista">
				<li>Iniciativa para a acessibilidade da Web do W3C</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.w3c.org/wai" target="_blank">http://www.w3c.org/wai</a></p>
			</blockquote>
			<ul class="lista">
				<li>ACESSIBILIDADE.net/CERTIC da UTAD</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.acessibilidade.net" target="_blank">http://www.acessibilidade.net</a></p>
			</blockquote>
			<ul class="lista">
				<li>Microsoft Accessibility - Technology for Everyone</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.microsoft.com/enable/" target="_blank">http://www.microsoft.com/enable/</a>  </p>
			</blockquote>
			<ul class="lista">
				<li>IBM - Accessibility Center</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www-3.ibm.com/able/" target="_blank">http://www-3.ibm.com/able/</a></p>
			</blockquote>
			<ul class="lista">
				<li>Macromedia - Accessibility Tools</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.macromedia.com/macromedia/accessibility/" target="_blank">http://www.macromedia.com/macromedia/accessibility/</a>  </p>
			</blockquote>
			<ul class="lista">
				<li>Adobe</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.adobe.com/enterprise/accessibility/main.html" target="_blank">http://www.adobe.com/enterprise/accessibility/main.html</a>  </p>
			</blockquote>
			<ul class="lista">
				<li>Sun Microsystem</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.sun.com/access/" target="_blank">http://www.sun.com/access/</a>  </p>
			</blockquote>
			<ul class="lista">
				<li>Apple</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.apple.com/accessibility/" target="_blank">http://www.apple.com/accessibility/</a>  </p>
			</blockquote>
			<ul class="lista">
				<li>Oracle: livro branco Accessibility in Oracle Forms Applications</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.oracle.com/accessibility/apps02.html" target="_blank">http://www.oracle.com/accessibility/apps02.html</a>  </p>
			</blockquote>
			<ul class="lista">
				<li>Fórum de discussão para Webmasters da Administração Pública: ACESSO WEBMASTERS</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.egroups.com/group/acesso-webmasters/" target="_blank">http://www.egroups.com/group/acesso-webmasters/</a> <br /><br /></p>
			</blockquote>
			<ul class="lista">
				<li>Web@x - Benchmarking da Acessibilidade Web da AP Portuguesa</li>
			</ul>
			<blockquote dir="ltr" style="MARGIN-RIGHT: 0px">
				<p><a href="http://www.acesso.umic.pt/webax" target="_blank">http://www.acesso.umic.pt/webax</a> </p>
			</blockquote>
			</span>
		</div>
		<div class="right">
			<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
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