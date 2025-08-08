<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@page import="application.properties.*"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoRefMbPedido"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%
if(request.getAttribute("pedidoDetalhe")==null && session.getAttribute("login")==null)
	response.sendRedirect("pedidosConsultaCompraVenda.jsp");
else if(request.getAttribute("pedidoDetalhe")==null && session.getAttribute("certificado")==null)
	response.sendRedirect("../Certificados/pedidosConsulta.jsp");
else{	
	VoPedidosRegisto pedido = (VoPedidosRegisto) request.getAttribute("pedidoDetalhe");
	VoIntervenientes comprador = (VoIntervenientes) request.getAttribute("intervSujA");
	VoIntervenientes utilizador = (VoIntervenientes) request.getAttribute("intervSujU");
	VoIntervenientes repComprador = (VoIntervenientes) request.getAttribute("intervRepA");
	
	VoIntervenientes vendedor = (VoIntervenientes) request.getAttribute("intervSujP");
	VoIntervenientes repVendedor = (VoIntervenientes) request.getAttribute("intervRepP");
	
	VoRefMbPedido refMb =  (VoRefMbPedido) request.getAttribute("refMb");
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3c.org/TR/1999/REC-html401-19991224/loose.dtd">
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>Comprovativo <%=pedido.getNumPedido()%></title>
<link href="../includes/styles.css" rel="stylesheet" type="text/css" />
</head>
<body>
	<div class="confirmacao">
		<div class="confirmacao_left">
			<h1><img src="../includes/images/documento_unico_logo.gif" alt="Documento Único" /></h1>
			<%if(pedido.getTipoPedido().equals(Constants.TIPO_TRANSITORIO)){ %>
				<img src="../includes/images/RegimeTransitorio.gif" alt="Regime Transitório" />
			<%} %>
		</div>
		<div class="confirmacao_right">
			<h2><img src="../includes/images/requerimento.gif" alt="Requerimento - declaração para registo de propriedade - Contrato verbal de Compra e Venda" /></h2>
			<br/>
			<div class="corpo_coluna">
            	<p>N&ordm; Pedido</p>
	      	</div>
	      	<div class="corpo_coluna label">
            	<p><%=Apr.value(pedido.getNumPedido()) %></p>
	      	</div>
	      	<div class="corpo_coluna">
		  		<p>Data de pedido </p>
	      	</div>
		  	<div class="corpo_coluna label">
		  		<p><%=Apr.date(pedido.getDataPedido()) %></p>
	      	</div>
			<br class="break"/><br/>		  	
			<div class="corpo_coluna">
            	<p>N&ordm; Apresentação</p>
	      	</div>
	      	<div class="corpo_coluna label">
            	<p><%=Apr.value(pedido.getNumApresentacao()) %></p>
	      	</div>
	      	<div class="corpo_coluna">
            	<p>Data de Apresentação</p>
	      	</div>
	      	<div class="corpo_coluna label">
            	<p><%=Apr.date(pedido.getDataApresentacao()) %></p>
	      	</div>
			<div class="corpo_coluna">
            	<p>N&ordm; Conta</p>
	      	</div>
	      	<div class="corpo_coluna label">
            	<p><%=Apr.value(pedido.getNumConta()) %></p>
	      	</div>
		  	<br class="break"/><br/>
		  	<div class="corpo_coluna">
		  		<p>Data de publicação </p>
	      	</div>
		  	<div class="corpo_coluna label">
		  		<p><%=Apr.date(pedido.getDataPublicacao()) %></p>
	      	</div>
		  	<br class="break"/><br/>
			<h3>Dados de Pagamento </h3>
		    <div class="corpo_coluna">
            	<p>Entidade</p>
		    	<p>Refer&ecirc;ncia</p>
		    	<p>Montante </p>
		    	<p>Valor Pago </p>
		    	<p>Data Limite </p>
		    	<p>Data Pagamento </p>
	      	</div>
		  	<div class="corpo_coluna label">
            	<p><%=Apr.value(refMb.getEntidade()) %></p>
		    	<p><%=Apr.value(refMb.getReferencia()) %></p>
		    	<p><%=Utils.formatMoneyValues(refMb.getValor()) %></p>
		    	<p><%=Utils.formatMoneyValues(refMb.getValorPago()) %></p>
		    	<p><%=Apr.date(refMb.getDataLimite()) %></p>
		    	<p><%=Apr.date(refMb.getDataPagamento()) %></p>		    	
	      	</div>
		</div>
		<br class="break"/><br/>
		<h3>Ve&iacute;culo </h3>
      	<div class="corpo_coluna">
      		Tipo <br/>
        	<span class="label"><%=pedido.getTipoVeiculoApr() %></span>
        </div>
        <div class="corpo_coluna">
			Matr&iacute;cula <br/>
        	<span class="label"><%=pedido.getMatricula() %></span>
        </div>
      	<div class="corpo_coluna">
      		Marca <br/>
        	<span class="label"><%=pedido.getMarca() %></span>
        </div>
        <div class="corpo_coluna">
			Quadro n&ordm; <br/>
          	<span class="label"><%=pedido.getNumQuadro() %></span>
        </div>
        <br class="break"/>
        <br/>
       	<div class="corpo_coluna">
	  		Data de Venda <br/>
	  		<span class="label"><%=Apr.date(pedido.getDataNegocio()) %></span>
      	</div>
        <br class="break"/>
        <br/>
        <div class="break"></div>
        <h3>Comprador &nbsp;
        <%if(repComprador!= null && repComprador.getOutroDocId() != null && new Integer(3).equals(repComprador.getOutroDocId())){ %>
        	(* O Comprador é Revendedor Autorizado)
        <%} %>
        </h3>        
      	<div class="corpo_coluna">
      		Nome <br/>
          	<span class="label"><%=Apr.value(comprador.getNome()) %></span>
        </div>
        <br class="break"/>
        <br/>
      	<div class="corpo_coluna">
			N&uacute;mero de Identifica&ccedil;&atilde;o <br/>
          	<span class="label"><%=Apr.value(comprador.getNumDocId()) %></span>
        </div>
        <div class="corpo_coluna">
        	Documento de Identifica&ccedil;&atilde;o <br/>
            <span class="label"><%=comprador.getDocIdApr() %></span>
        </div>
        <div class="corpo_coluna">
        	Data Emissão <br/>
            <span class="label"><%=Apr.date(comprador.getDataEmissao()) %></span>
        </div>
        <div class="corpo_coluna">
        	Entidade Emissora <br/>
            <span class="label"><%=Apr.value(comprador.getEntidadeEmitente()) %></span>
        </div>
        <div class="corpo_coluna">
			NIF <br/>
          	<span class="label"><%=Apr.value(comprador.getNif()) %></span>
        </div>
        <br class="break"/>
        <br/>
      	<div class="corpo_coluna">
			Morada <br/>
          	<span class="label"><%=Apr.value(comprador.getMorada()) %></span>
        </div>
      	<div class="corpo_coluna">
      		C&oacute;digo Postal <br/>
          	<span class="label"><%=Apr.value(comprador.getCodigoPostal4()) %>-<%=Apr.value(comprador.getCodigoPostal3()) %></span>
        </div>
        <div class="corpo_coluna">
        	Localidade <br/>
            <span class="label"><%=Apr.value(comprador.getLocalidade()) %></span>
        </div>
        <br class="break"/>
        <br/>
        <div class="break"></div>

		<%if(utilizador!=null){ %>
        <h3>Utilizador do Veículo </h3>
      	<div class="corpo_coluna">
      		Nome <br/>
          	<span class="label"><%=Apr.value(utilizador.getNome()) %></span>
        </div>
        <br class="break"/>
        <br/>
      	<div class="corpo_coluna">
			N&uacute;mero de Identifica&ccedil;&atilde;o <br/>
          	<span class="label"><%=Apr.value(utilizador.getNumDocId()) %></span>
        </div>
        <div class="corpo_coluna">
        	Documento de Identifica&ccedil;&atilde;o <br/>
            <span class="label"><%=utilizador.getDocIdApr() %></span>
        </div>
        <br class="break"/>
        <br/>
      	<div class="corpo_coluna">
			Morada <br/>
          	<span class="label"><%=Apr.value(utilizador.getMorada()) %></span>
        </div>
      	<div class="corpo_coluna">
      		C&oacute;digo Postal <br/>
          	<span class="label"><%=Apr.value(utilizador.getCodigoPostal4()) %>-<%=Apr.value(utilizador.getCodigoPostal3()) %></span>
        </div>
        <div class="corpo_coluna">
        	Localidade <br/>
            <span class="label"><%=Apr.value(utilizador.getLocalidade()) %></span>
        </div>
        <br class="break"/>
        <br/>
        <div class="break"></div>
		<%} %>
		<h3>Vendedor &nbsp;
		<%if(repVendedor!=null && repVendedor.getOutroDocId() != null && new Integer(3).equals(repVendedor.getOutroDocId())){ %>
        	(* O Vendedor é Revendedor Autorizado)
        <%} %>
      	</h3>
		<div class="corpo_coluna">
      		Nome <br/>
          	<span class="label"><%=Apr.value(vendedor.getNome()) %></span>
        </div>
        <br class="break"/>
        <br/>
      	<div class="corpo_coluna">
			N&uacute;mero de Identifica&ccedil;&atilde;o <br/>
          	<span class="label"><%=Apr.value(vendedor.getNumDocId()) %></span>
        </div>
        <div class="corpo_coluna">
        	Documento de Identifica&ccedil;&atilde;o <br/>
            <span class="label"><%=vendedor.getDocIdApr() %></span>
        </div>
        <div class="corpo_coluna">
        	Data Emissão <br/>
            <span class="label"><%=Apr.date(vendedor.getDataEmissao()) %></span>
        </div>
        <div class="corpo_coluna">
        	Entidade Emissora <br/>
            <span class="label"><%=Apr.value(vendedor.getEntidadeEmitente()) %></span>
        </div>
        <div class="corpo_coluna">
			NIF <br/>
          	<span class="label"><%=Apr.value(vendedor.getNif()) %></span>
        </div>
        <br class="break"/>
        <br/>
      	<div class="corpo_coluna">
			Morada <br/>
          	<span class="label"><%=Apr.value(vendedor.getMorada()) %></span>
        </div>
      	<div class="corpo_coluna">
      		C&oacute;digo Postal <br/>
          	<span class="label"><%=Apr.value(vendedor.getCodigoPostal4()) %>-<%=Apr.value(vendedor.getCodigoPostal3()) %></span>
        </div>
        <div class="corpo_coluna">
        	Localidade <br/>
            <span class="label"><%=Apr.value(vendedor.getLocalidade()) %></span>
        </div>
        <br class="break"/>
        <br/>        
	</div>
</body>
</html>
<%}%>