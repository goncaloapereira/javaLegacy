<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.data.*"%>
<%
if(request.getAttribute("pedidoDetalhe")==null)
	response.sendRedirect("pedidosConsultaCompraVenda.jsp");
else{
	VoPedidosRegisto pedidoPenhora = (VoPedidosRegisto) request.getAttribute("pedidoDetalhe");
	VoIntervenientes requerente = (VoIntervenientes) request.getAttribute("requerente");
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3c.org/TR/1999/REC-html401-19991224/loose.dtd">
<%@page import="novabase.itij.autoonline.Apr"%>
<html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>Comprovativo <%=pedidoPenhora.getNumPedido()%></title>
<link href="../includes/styles.css" rel="stylesheet" type="text/css" />
</head>
<body>
	<br/><br/><br/><br/>
		<table>
			<tr>
				<td width="60%">&nbsp;</td>
				<td align="left"><%=Apr.value(requerente.getNome()) %></td>
			</tr>
			<tr>
				<td width="60%">&nbsp;</td>
				<td align="left"><%=Apr.value(requerente.getMorada()) %></td>
			</tr>
			<tr>
				<td width="60%">&nbsp;</td>
				<td align="left"><%=Apr.value(requerente.getCodigoPostal4()) %>-<%=Apr.value(requerente.getCodigoPostal3()) %> <%=Apr.value(requerente.getLocalidade()) %></td>
			</tr>
			<tr>
				<td>&nbsp;</td>
			</tr>
			<tr>
				<td>&nbsp;</td>
			</tr>
			<tr>
				<td>&nbsp;</td>
			</tr>
			<tr>
				<td>&nbsp;</td>
			</tr>
			<tr>
				<td>&nbsp;</td>
			</tr>
			<tr>
				<td colspan="2">PEDIDO PENHORA <%=pedidoPenhora.getNumPedido()%> MATRICULA <%=pedidoPenhora.getMatricula()%></td>
			</tr>
		</table>
</body>
</html>
<%}%>