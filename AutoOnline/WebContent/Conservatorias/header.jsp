<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt"><!-- InstanceBegin template="/Templates/home.dwt" codeOutsideHTMLIsLocked="false" -->
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>Automovel Online</title>

<link href="../includes/styles.css" rel="stylesheet" type="text/css" />
<link href="../includes/calendar.css" rel="stylesheet" type="text/css" />
<link href="../includes/lightbox.css" rel="stylesheet" type="text/css" />
<link href="../includes/tooltipster/tooltipster.bundle.min.css" rel="stylesheet" type="text/css"/>
<link href="../includes/tooltipster/tooltipster-sidetip-customized.css" rel="stylesheet" type="text/css"/>
<script src="../includes/jquery-1.11.1.min.js" type="text/javascript"></script>
<script src="../includes/tooltipster/tooltipster.bundle.min.js" type="text/javascript"></script>
<script src="../includes/utils.js" type="text/javascript"></script>
<script src="../includes/AOV_Apreensao_Ctr.js" type="text/javascript"></script>
<script src="../includes/AOV_CertidaoOnline_Ctr.js" type="text/javascript"></script>
<!-- <script src="../includes/AOV_CompraVenda_Ctr.js" type="text/javascript"></script> -->
<script src="../includes/AOV_Penhora_Ctr.js" type="text/javascript"></script>
<script src="../includes/AOV_Transitorio_Ctr.js" type="text/javascript"></script>
<script src="../includes/AOV_registoPedido1_Ctr.js" type="text/javascript"></script>
<script src="../includes/resizer.js" type="text/javascript"></script>
<script src="../includes/popup.js" type="text/javascript"></script>
<script src="../includes/areas.js" type="text/javascript"></script>
<script src="../includes/calendar.js" type="text/javascript"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/engine.js"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/interface/Remote.js"></script>
<script type="text/javascript" src="<%= request.getContextPath() %>/dwr/util.js"></script>
<script src="../includes/AOV_GestaoArquivo.js" type="text/javascript"></script>
<script src="../includes/AOV_GestaoNotificacoes.js" type="text/javascript"></script>
<script src="../includes/AOV_Conservatorias.js" type="text/javascript"></script>
<script src="../includes/jquery.jqEasyCharCounter.min.js" type="text/javascript"></script>
<script src="../includes/AOV_Notification.js" type="text/javascript"></script>
<script src="../includes/AOV_ComplementoPreparo.js" type="text/javascript"></script>
<!--<script src="../includes/init.tinymce.js" type="text/javascript"></script>-->

<!-- <script src="../includes/AOV_Util_Ctr.js" type="text/javascript"></script> -->
<%@include file="../includes/AOV_Util_Ctr.jsp"%>
<%@include file="../includes/AOV_CertidaoOnline_Ctr.jsp"%>

<%@include file="../includes/piwik.jsp"%>

</head>
<body>
<noscript>Para tirar proveito de todas as potencialidades do Automóvel Online, recomendamos que active o javascript do seu Browser.</noscript>
<script type="text/javascript" src="../includes/wz_tooltip.js"></script>
<div class="mainwrapper" id="wrapper">
	<div class="top" id="top">
		<div class="image_banner">
		<ul class="menuajuda">
			<% if(session.getAttribute("login")!=null) {%>
				<li class="first color"><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=logout">Logout</a></li>
				<li><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=usersPerfil">Perfil de Utilizador</a></li>
				<li><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=contactos">Contactos</a></li>
			<%}else{ %>
				<li class="first"><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=faq">Perguntas Frequentes</a></li>
				<li><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=contactos">Contactos</a></li>
			<%} %>
		</ul>
		<div class="banner">
			<img src="../includes/images/logo_autoonline.gif" alt="Automóvel Online" class="img_banner00" /><br/>
       	</div>
	</div>
</div>