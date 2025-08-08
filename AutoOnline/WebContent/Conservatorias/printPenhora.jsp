<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@page import="novabase.itij.autoonline.data.*"%>
<%
if(session.getAttribute("pedidoDetalhe")==null)
	response.sendRedirect("pedidosConsultaCompraVenda.jsp");
else{
	VoPedidosRegisto pedidoPenhora = (VoPedidosRegisto) session.getAttribute("pedidoDetalhe");
	VoIntervenientes sujActivo = (VoIntervenientes) session.getAttribute("sujActivo");
	VoIntervenientes sujPassivo = (VoIntervenientes) session.getAttribute("sujPassivo");	
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3c.org/TR/1999/REC-html401-19991224/loose.dtd">
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>Comprovativo <%=pedidoPenhora.getNumPedido()%></title>
<link href="../includes/styles.css" rel="stylesheet" type="text/css" />
</head>
<body>
	<div class="confirmacao">
		<div class="confirmacao_left">
			<h1><img src="../includes/images/documento_unico_logoP.gif" alt="Documento Único" /></h1>
		</div>
		<div class="confirmacao_right">
			<h2><img src="../includes/images/requerimentoP.gif" alt=" " /></h2>
			<br/>
			<div class="corpo_coluna">
            	<p>N&ordm; Pedido</p>
	      	</div>
	      	<div class="corpo_coluna label">
            	<p><%=pedidoPenhora.getNumPedido() %></p>
	      	</div>
	      	<div class="corpo_coluna">
		  		<p>Data de pedido </p>
	      	</div>
		  	<div class="corpo_coluna label">
		  		<p><%=Apr.date(pedidoPenhora.getDataPedido()) %></p>
	      	</div>
	      	<br class="break"/><br/>
	      	<div class="corpo_coluna">
            	<p>N&ordm; Apresentação</p>
	      	</div>
	      	<div class="corpo_coluna label">
            	<p><%=Apr.value(pedidoPenhora.getNumApresentacao()) %></p>
	      	</div>
	      	<div class="corpo_coluna">
            	<p>Data de Apresentação</p>
	      	</div>
	      	<div class="corpo_coluna label">
            	<p><%=Apr.date(pedidoPenhora.getDataApresentacao()) %></p>
	      	</div>
	      	<div class="corpo_coluna">
            	<p>N&ordm; Conta</p>
	      	</div>
	      	<div class="corpo_coluna label">
            	<p><%=Apr.value(pedidoPenhora.getNumConta()) %></p>
	      	</div>
	      	<br class="break"/>
	      	<h3>Dados de Pagamento </h3>
		    <div class="corpo_coluna">
	      		Valor Pago (&euro;)<br/>
	        	<span class="label"><%=Utils.formatMoneyValues(pedidoPenhora.getValorTotal()) %></span>
	        </div>
	        <div class="corpo_coluna">
				Referência <br/>
	        	<span class="label"><%=Apr.value(pedidoPenhora.getReferenciaPagamento()) %></span>
	        </div>
		    <div class="corpo_coluna">
				Data de Pagamento <br/>
	        	<span class="label"><%=Apr.date(pedidoPenhora.getDataPagamento()) %></span>
	        </div>
		    <br class="break"/><br/>
		    <div class="corpo_coluna">
      			Despacho <br/>
	        	<span class="label"><%=Apr.value(pedidoPenhora.getComentarios()) %></span>
	        </div>
	      	<br class="break"/><br/>
		</div>
		<br class="break"/><br/>
        <h3>Ve&iacute;culo </h3>
      	<div class="corpo_coluna">
      		Tipo <br/>
        	<span class="label"><%=pedidoPenhora.getTipoVeiculoApr() %></span>
        </div>
        <div class="corpo_coluna">
			Matr&iacute;cula <br/>
        	<span class="label"><%=pedidoPenhora.getMatricula() %></span>
        </div>
        <div class="corpo_coluna">
      		Marca <br/>
        	<span class="label"><%=pedidoPenhora.getMarca() %></span>
        </div>
      	<div class="corpo_coluna">
			Quadro n&ordm; <br/>
          	<span class="label"><%=pedidoPenhora.getNumQuadro() %></span>
        </div>
        <div class="break"></div>
        <h3>Sujeito Activo </h3>
      	<div class="corpo_coluna">
      		Nome <br/>
          	<span class="label"><%=sujActivo.getNome() %></span>
        </div>
        <br class="break"/>
        <br/>
        <div class="corpo_coluna">
			Morada <br/>
          	<span class="label"><%=Apr.value(sujActivo.getMorada()) %></span>
        </div>
        <div class="corpo_coluna">
      		C&oacute;digo Postal <br/>
          	<span class="label"><%=Apr.value(sujActivo.getCodigoPostal4()) %>-<%=Apr.value(sujActivo.getCodigoPostal3()) %></span>
        </div>
        <div class="corpo_coluna">
        	Localidade <br/>
            <span class="label"><%=Apr.value(sujActivo.getLocalidade()) %></span>
        </div>
        <br class="break"/>
        <br/>
      	<div class="corpo_coluna">
			N&uacute;mero de Identifica&ccedil;&atilde;o <br/>
          	<span class="label"><%=Apr.value(sujActivo.getNumDocId()) %></span>
        </div>
        <div class="corpo_coluna">
        	Documento de Identifica&ccedil;&atilde;o <br/>
			<span class="label">
<%
	try {
%>		
			<%= sujActivo.getDocIdApr() %>
<%
	} catch(Exception e) {
%>
			Outro: ----
<%
	}
%>
			</span>
        </div>
        <div class="corpo_coluna">
			NIF <br/>
          	<span class="label"><%=Apr.value(sujActivo.getNif()) %></span>
        </div>
        <br class="break"/>
        <br/>
      	<%if(sujActivo.getMaiorMenor()!=null && (sujActivo.getMaiorMenor()).equals("N")){ %>
			Solteiro Menor
			<br class="break"/><br/>
		<%} %>
        <div class="break"></div>

		<h3 nopadding>Sujeito Passivo</h3>
      	<div class="corpo_coluna">
      		Nome <br/>
          	<span class="label"><%=sujPassivo.getNome() %></span>
        </div>
        <br class="break"/>
        <br/>
        <div class="corpo_coluna">
			Morada <br/>
          	<span class="label"><%=Apr.value(sujPassivo.getMorada()) %></span>
        </div>
        <div class="corpo_coluna">
      		C&oacute;digo Postal <br/>
          	<span class="label"><%=Apr.value(sujPassivo.getCodigoPostal4()) %>-<%=Apr.value(sujPassivo.getCodigoPostal3()) %></span>
        </div>
        <div class="corpo_coluna">
        	Localidade <br/>
            <span class="label"><%=Apr.value(sujPassivo.getLocalidade()) %></span>
        </div>
        <br class="break"/>
        <br/>
      	<div class="corpo_coluna">
			N&uacute;mero de Identifica&ccedil;&atilde;o <br/>
          	<span class="label"><%=Apr.value(sujPassivo.getNumDocId()) %></span>
        </div>
        <div class="corpo_coluna">
        	Documento de Identifica&ccedil;&atilde;o <br/>
			<span class="label">
<%
	try {
%>		
			<%= sujPassivo.getDocIdApr() %>
<%
	} catch(Exception e) {
%>
			Outro: ----
<%
	}
%>
			</span>
		</div>
        <div class="corpo_coluna">
			NIF <br/>
          	<span class="label"><%=Apr.value(sujPassivo.getNif()) %></span>
        </div>
        <br class="break"/><br/>
        <%if(sujPassivo.getMaiorMenor()!=null && (sujPassivo.getMaiorMenor()).equals("N")){ %>
			Solteiro Menor
			<br class="break"/><br/>
		<%} %>
        <div class="break"></div>
		<h3 style="padding-top:2px;">Registo que se requer</h3>
      	<div class="corpo_coluna">
      		<br/><span class="label">Penhora</span>
        </div>
        <div class="corpo_coluna">
			Para garantia de (&euro;)<br/>
          	<span class="label"><%=Utils.formatMoneyValues(pedidoPenhora.getMontantePenhora()) %></span>
        </div>
        <br class="break"/><br/>
        <div class="corpo_coluna">
	  		<p>Conversão em definitivo </p>
      	</div>
        <div class="corpo_coluna label">
           	<p>&nbsp;&nbsp;&nbsp;</p>
      	</div>
      	<div class="corpo_coluna">
	  		<p>Nº de ordem </p>
      	</div>
        <div class="corpo_coluna label">
           	<p>----</p>
      	</div>
      	<div class="corpo_coluna">
	  		<p>Data </p>
      	</div>
        <div class="corpo_coluna label">
           	<p>----</p>
      	</div>
	    <br class="break"/><br/>
        <div class="corpo_coluna">
	  		<p>Conversão de arresto em Penhora </p>
      	</div>
        <div class="corpo_coluna label">
           	<p>&nbsp;&nbsp;&nbsp;</p>
      	</div>
      	<div class="corpo_coluna">
	  		<p>Nº de ordem </p>
      	</div>
        <div class="corpo_coluna label">
           	<p>----</p>
      	</div>
      	<div class="corpo_coluna">
	  		<p>Data </p>
      	</div>
        <div class="corpo_coluna label">
           	<p>----</p>
      	</div>
      	<br class="break"/><br/>
        <div class="corpo_coluna">
        	Tribunal <br/>
            <span class="label"><%=Apr.value(pedidoPenhora.getDescritivoTribunal()) %></span>
        </div>
        <div class="corpo_coluna">
        	Nº Processo/Juízo<br/>
            <span class="label"><%=Apr.value(pedidoPenhora.getNProcesso()) %></span>
        </div>
        <br class="break"/>
        <br/>
        <div class="corpo_coluna">
        	Data de apreensão<br/>
            <span class="label">----</span>
        </div>
        <br class="break"/>
        <br/>
	</div>
</body>
</html>
<%}%>