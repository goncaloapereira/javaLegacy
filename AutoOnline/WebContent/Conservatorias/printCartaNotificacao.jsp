<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%
if(request.getAttribute("pedidoDetalhe")==null)
	response.sendRedirect("pedidosConsultaTransitorio.jsp");
else{
	VoPedidosRegisto pedido = (VoPedidosRegisto) request.getAttribute("pedidoDetalhe");
	VoIntervenientes notificado = (VoIntervenientes) request.getAttribute("notificado");
	VoIntervenientes requerente = (VoIntervenientes) request.getAttribute("requerente");
	VoIntervenientes favorecido = (VoIntervenientes) request.getAttribute("favorecido");
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3c.org/TR/1999/REC-html401-19991224/loose.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>Notificacao <%= pedido.getNumPedido()%></title>
<link href="../includes/styles.css" rel="stylesheet" type="text/css" />
</head>
<body>
	<img src="../includes/images/irn.PNG" alt="Instituto dos Registos e do Notariado" />
	<br/><br/><br/><br/>
	<table>
		<tr>
			<td width="60%">&nbsp;</td>
			<td align="left">Exmº(ª) Senhor(a)</td>
		</tr>
		<tr>
			<td width="60%">&nbsp;</td>
			<td align="left"><%= Apr.value(notificado.getNome()) %></td>
		</tr>
		<tr>
			<td width="60%">&nbsp;</td>
			<td align="left"><%= Apr.value(notificado.getMorada()) %></td>
		</tr>
		<tr>
			<td width="60%">&nbsp;</td>
			<td align="left"><%= Apr.value(notificado.getCodigoPostal4()) %> <%if (notificado.getCodigoPostal4()!=null){%>- <%}%><%=Apr.value(notificado.getCodigoPostal3()) %> <%=Apr.value(notificado.getLocalidade()) %></td>
		</tr>
	</table>
	<br/><br/><br/><br/><br/>
	<br/><br/><br/><br/><br/>
	<div style="text-align:justify">
	<p>
		Pedido Nº <%= pedido.getNumPedido()%>
	</p>
	<br/><br/>
	<p style="text-indent:1cm">
		Fica Vª Exª notificado(a), nos termos e para os efeitos previstos no artigo 24.º nº 4 da Portaria 99/2008 
		de 31 de Janeiro, de que foi requerido por <%= requerente.getNome() %> o registo de propriedade do veículo com 
		a matricula <%=pedido.getMatricula() %> a favor de <%= favorecido.getNome() %>, 
		facto do qual pode deduzir oposição no prazo de 10 dias a contar da presente notificação.
	</p>
	<br/>
	<p style="text-indent:1cm">
		Se não deduzir oposição no prazo referido, ou se a oposição deduzida for julgada improcedente, 
		o facto requerido será registado.
	</p>
	<br/><br/><br/>
	<p>
		<%=Apr.value(pedido.getPedidoToConservatorias().getNome()) %>
	</p>
	<p>
		Em, <%=Apr.date(pedido.getDataNotificacao()) %>
	</p>
	<br/><br/><br/>
	<p style="text-align:center">
		O (A)  Conservador(a)
	</p>
	</div>
</body>
</html>
<% } %>