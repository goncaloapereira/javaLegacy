<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@page import="autoonline.pedido.Operacoes"%>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); 

Operacoes op = new Operacoes();

String conservatoria = op.getNomeConservatoria(request.getParameter("conservatoria"));
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<link href="../includes/styles.css" rel="stylesheet" type="text/css" />
<title>Conservatória</title>
</head>
<body>
	<div>
		<img src="../includes/images/logo_autoonline.gif" alt="Automóvel Online" />
	</div>
	<br/>
	<div id="wrapper" class="mainwrapper" style="width: 100%">
		<br/>
		<div style="text-align: left">
			<strong>Utilizador:</strong>
			<br/>
			<%= request.getParameter("utilizador") %>
			<br/><br/>
			<strong>Conservatória:</strong>
			<br/>
			<%= conservatoria %>
		</div>
		<br class="break"/>
		<div align="center">
			<span class="plainlink2">
				<span onclick="javascript:window.close();" onkeypress="javascript:window.close();" title="fechar">Fechar</span>
			</span>
		</div>
	</div>
</body>
</html>