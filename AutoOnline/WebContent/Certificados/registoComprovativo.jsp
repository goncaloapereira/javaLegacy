<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="novabase.itij.autoonline.data.views.ArtigosV.ArtigosList"%>
<%@page import="novabase.itij.autoonline.data.views.ArtigosV"%>
<%@page import="novabase.itij.autoonline.business.BusinessArtigos"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoSuprimentos"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%> 
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.bean.Validacoes"%>
<%@page import="novabase.itij.autoonline.data.VoRefMbPedido"%>
<%@page import="novabase.itij.autoonline.Utils"%>
<%@page import="application.properties.AppProperties"%>
<%@page import="org.apache.commons.lang.StringUtils"%>

<%
	AppProperties props = new AppProperties();

	VoPedidosRegisto pedido = (VoPedidosRegisto) request.getAttribute("pedido");
	VoPedidosRegisto pedido2 = (VoPedidosRegisto) request.getAttribute("pedido2");
	VoRefMbPedido refMb = (VoRefMbPedido) request.getAttribute("refMb");
	VoCentroArbitral centroArbitral = pedido.getPedidoToCentroArbitral();
        
        VoIntervenientes interveniente = null;
	VoIntervenientes representante = null;
		
	Validacoes validacoes = (Validacoes) request.getAttribute("validacoes");
        
        boolean showArtigos = ArtigosV.show(pedido.getDataPedido());
        String bankLabel = ArtigosV.getBankLabel(pedido.getDataPedido());
        
        ArtigosList artigos = showArtigos ? BusinessArtigos.getArtigosList(pedido) : null;       
        
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<%@page import="novabase.itij.autoonline.data.VoCentroArbitral"%>
<html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <title>Automovel Online</title>

    <link href="../includes/styles.css" rel="stylesheet" type="text/css" />

    <script src="../includes/jquery-1.11.1.min.js" type="text/javascript"></script>
    <script src="../includes/browser.detector.js" type="text/javascript"></script>
    <script src="../includes/utils.js" type="text/javascript"></script>    
    <script src="../includes/ao.comprovativo.js" type="text/javascript"></script>

</head>

<body>

	<div class="confirmacao greenstyle">
    	
        <div class="header_box">
            <div class="header_logo_left"><img src="../includes/images/irn_logo.gif" alt="Instituto dos Registos e do Notariado" /></div>
            <div class="header_title"><h1>Requerimento de Registo Automóvel</h1></div>
            <div class="header_logo_right"><h2><img src="../includes/images/dua_logo.gif" alt="Documento Único Automóvel" /></h2></div>
		</div>
        
        <%if(pedido.getEstado()!=Constants.PENDENTE && (pedido.getEstado()!=Constants.REQUERIDO)){ %>
        	<h2><%=Apr.value(pedido.getPedidoToConservatorias().getNome()) %></h2>
			<strong>Morada:</strong> <%=Apr.value(pedido.getPedidoToConservatorias().getMorada()) %><br/>
			<strong>NIF:</strong> <%=Apr.value(pedido.getPedidoToConservatorias().getNif()) %><br/>
			<strong>Email:</strong> <%=Apr.value(pedido.getPedidoToConservatorias().getEmail()) %>
        <%} %> 
        
        <h3 style="background:#666666;border:1px solid #000000;color:#000000">(A preencher pelos serviços competentes)</h3>        
        <div class="corpo_coluna">
			Nº Pedido <br />
        	<span class="label"><%=Apr.value(pedido.getNumPedido()) %></span>
        </div>
      	<div class="corpo_coluna">
      		Data de Pedido <br />
        	<span class="label"><%=Apr.datetime(pedido.getDataPedido()) %></span>
        </div>
        <div class="corpo_coluna">
      		Data de Publicação <br />
        	<span class="label"><%=Apr.datetime(pedido.getDataPublicacao()) %></span>
        </div>
        <div class="corpo_coluna">
      		Data de Venda/Facto <br />
        	<span class="label">
        	<%if(!Constants.TIPO_REGISTOINICIAL.equals(pedido.getTipoPedido())){%>
        		<%=Apr.date(pedido.getDataNegocio()) %>
        	<%} else { %>----<% } %>     
        	</span>
        </div>
        <div class="corpo_coluna">
      		Data de Contrato <br />
        	<span class="label"><%=Apr.date(pedido.getDataContrato()) %></span>
        </div>
        
        <br class="breakline1" /><br />
        
        <strong>Ato <%=pedido.getTipoPedidoApr() %>
			<%if(Constants.TIPO_SUPRIMENTO.equals(pedido.getTipoPedido()) || Constants.TIPO_CMP.equals(pedido.getTipoPedido())) {
				VoSuprimentos suprimento = pedido.getSuprimentoToSuprimentoPedido();
				if(suprimento != null) {
					VoPedidosRegisto pedidoBase = suprimento.getPedidoFromSuprimentoPedidos();
					if(pedidoBase != null) { %> 
						referente ao Pedido nº <%=pedidoBase.getNumPedido()%>
					<%}
				}
			}%>        
        </strong>
        <div class="clearBoth"></div>
        
        <div class="corpo_coluna">
			Nº Apresentação <br />
          	<span class="label"><%=Apr.value(pedido.getNumApresentacao()) %></span>
        </div>
       	<div class="corpo_coluna">
			Data de Apresentação <br />
          	<span class="label"><%=Apr.datetime(pedido.getDataApresentacao()) %></span>
        </div>
       	<div class="corpo_coluna" id="account">
			Nº Conta <br />
         	<span class="label"><%=Apr.value(pedido.getNumConta()) %></span>
        </div>
        <div class="corpo_coluna" id="valorTotal">
			Valor <br />
         	<span class="label"><%=Utils.formatMoneyValues(pedido.getValorTotal()) %> &euro;</span>
        </div>
        <br class="breakline1" />
        
        <%
        ArtigosV artigo = null;
            
        if(showArtigos){%>
        
        <%
            artigo = artigos.get(pedido);
        
            if (artigo.hasArtigo() || Constants.TIPO_CMP.equals(pedido.getTipoPedido())){
        %> 
        
        <div class="artigos">
            <div class="artigo-label">Emolumento&nbsp;</div>
            <div class="artigo-desc"><%=Constants.TIPO_CMP.equals(pedido.getTipoPedido()) ? Apr.value(Apr.getCMPArticle(pedido)) : artigo.getArtigoEmolumento()%></div>
            <div class="artigo-money"><%=artigo.getValor()%> &euro;</div>
            <br class="breakline1"/>
            <div class="spacer"></div>
            <%if(StringUtils.isNotEmpty(artigo.getArtigoAgravamento())){%>
                <div class="artigo-label">Agravamento&nbsp;</div>
                <div class="artigo-desc"><%=artigo.getArtigoAgravamento()%></div>
                <div class="artigo-money"><%=artigo.getValorAgravamento()%> &euro;</div>
                <br class="breakline1"/>
                <div class="spacer"></div>
            <%}%>
            <%if(StringUtils.isNotEmpty(artigo.getArtigoReducao())){%>
                <div class="artigo-label">Redução&nbsp;</div>
                <div class="artigo-desc"><%=artigo.getArtigoReducao()%></div>
                <div class="artigo-money"><%=artigo.getValorReducao()%> &euro;</div>
                <br class="breakline1"/>                
            <%}%> 
        </div>
        
        <br class="breakline1" />
        
        <%}%>
        
        <%}%>
        
        <%//if (Constants.TIPO_CMP.equals(pedido.getTipoPedido())) {%>
            <%--
            <div class="artigos" style="background-color:#FFFFFF;border:0"> 
                Artigo <br />
                <div style="border:solid #666666 1px;padding:3px 0;background-color:#ededed">
                    <%=Apr.value(Apr.getCMPArticle(pedido))%>
                </div>
            </div>
            <br class="breakline1" />
           --%>
        <%//}%>
       
        <div class="corpo_coluna">
			Despacho <br />
         	<span class="label"><%=Apr.value(Apr.substringComment(pedido))%></span>
        </div>
        
        <br class="breakline1" /><br />
        
        <%if(pedido2!=null && pedido2.getTipoPedido()!=null){ %>
	        <strong>Ato <%=pedido2.getTipoPedidoApr() %></strong>
	        <div class="clearBoth"></div>

	        <div class="corpo_coluna">
				Nº Apresentação <br />
	          	<span class="label"><%=Apr.value(pedido2.getNumApresentacao()) %></span>
	        </div>
	       	<div class="corpo_coluna">
				Data de Apresentação <br />
	          	<span class="label"><%=Apr.datetime(pedido2.getDataApresentacao()) %></span>
	        </div>
	       	<div class="corpo_coluna">
				Nº Conta <br />
	         	<span class="label"><%=Apr.value(pedido2.getNumConta()) %></span>
	        </div>
	        <div class="corpo_coluna">
				Valor <br />
	         	<span class="label"><%=Utils.formatMoneyValues(pedido2.getValorTotal()) %> &euro;</span>
	        </div>
	        <br class="breakline1" />
                
                <%if(showArtigos){%>

                <%if(artigos.hasComposto()){
                
                    artigo = artigos.get(pedido2);
                    
                    if (artigo.hasArtigo()){
                %>
                        <div class="artigos">
                            <div class="artigo-label">Emolumento&nbsp;</div>
                            <div class="artigo-desc"><%=artigo.getArtigoEmolumento()%></div>
                            <div class="artigo-money"><%=artigo.getValor()%> &euro;</div>
                            <br class="breakline1"/>
                            <div class="spacer"></div>
                            <%if(StringUtils.isNotEmpty(artigo.getArtigoAgravamento())){%>
                                <div class="artigo-label">Agravamento&nbsp;</div>
                                <div class="artigo-desc"><%=artigo.getArtigoAgravamento()%></div>
                                <div class="artigo-money"><%=artigo.getValorAgravamento()%> &euro;</div>
                                <br class="breakline1"/>
                                <div class="spacer"></div>
                            <%}%>
                            <%if(StringUtils.isNotEmpty(artigo.getArtigoReducao())){%>
                                <div class="artigo-label">Redução&nbsp;</div>
                                <div class="artigo-desc"><%=artigo.getArtigoReducao()%></div>
                                <div class="artigo-money"><%=artigo.getValorReducao()%> &euro;</div> 
                                <br class="breakline1"/>
                            <%}%> 
                        </div>
                    
                    <%}%>
                
                <%}%>
                
                <%}%>
                
                <br class="breakline1" />
                
	        <div class="corpo_coluna">
				Despacho <br />
	         	<span class="label"><%=Apr.value(pedido2.getComentarios()) %></span>
	        </div>
	        
	        <br class="breakline1" /><br />
        <%} %>
        
        <%if(refMb!=null && refMb.getIdReferencia()!=null){ %>
	        <strong>Dados de Pagamento</strong>
	        <div class="clearBoth"></div>

	        <div class="corpo_coluna">
	             Entidade
	             <br/>
	             <span class="label"><%=Apr.value(refMb.getEntidade()) %></span>
			</div>
			<div class="corpo_coluna">
	             Referência
	             <br/>
	             <span class="label"><%=Apr.value(refMb.getReferencia()) %></span>
			</div>
			<div class="corpo_coluna">
	             Montante
	             <br/>
	             <span class="label"><%=Utils.formatMoneyValues(refMb.getValor()) %> &euro;</span>
			</div>
			<div class="corpo_coluna">
	             Valor Pago
	             <br/>
	             <span class="label"><%=Utils.formatMoneyValues(refMb.getValorPago()) %> &euro;</span>
			</div>
			<div class="corpo_coluna">
	             Data Limite
	             <br/>
	             <span class="label"><%=Apr.date(refMb.getDataLimite()) %></span>
			</div>
			<div class="corpo_coluna">
	             Data de Pagamento
	             <br/>
	             <span class="label"><%=Apr.datetime(refMb.getDataPagamento()) %></span>      
			</div>
			
			<%if(pedido.getTipoPedido().equals(Constants.TIPO_REGISTOINICIAL)){%>
				 <div class="breakline1"></div>
				 * O Valor Pago indicado refere-se ao lote de matrículas introduzido.
			<%} else if(pedido.getTipoPedido().equals(Constants.TIPO_SUPRIMENTO) || pedido.getTipoPedido().equals(Constants.TIPO_CMP)){%>
				 <div class="breakline1"></div>
				* O Valor Pago indicado refere-se ao conjunto de pedidos de suprimento dos dois atos em caso de pedidos compostos.
			<%} %>
			<div class="breakline1"></div>
			<%if (pedido.getEstado().equals(Constants.REQUERIDO)){%>
				ESTE DOCUMENTO NÃO SERVE COMO COMPROVATIVO. IMPRIMA O DOCUMENTO APÓS CONFIRMAÇÃO DE PAGAMENTO.
			<%} else { %>
				DOCUMENTO PARA IMPRIMIR. SERVE COMO COMPROVATIVO E RECIBO DEPOIS DE EFEtUADO O PAGAMENTO.
				<br><br>Ato não sujeito a IVA, nos termos do nº 2 do artigo 2 º do CIVA.
			<%} %>
	    	<%if (!pedido.getTipoPedido().equals(Constants.TIPO_APREENSAO) && 
	    		  !pedido.getTipoPedido().equals(Constants.TIPO_CANCELAMENTOMATRICULA)) { %>
				<br/><br/>A indicação do <%=bankLabel%> é da exclusiva responsabilidade do apresentante/requerente, 
				sendo para o <%=bankLabel%> indicado que se procederá às restituições que venham a ser devidas.<br/>
				Nas restituições que venham a ser efetuadas por cheque, o mesmo deverá ser levantado 
				até ao último dia do segundo mês seguinte àquele em que foram emitidos, sob pena de se 
				considerar perdido a favor do Estado.
			<%} %>
			
	        <div class="breakline1"></div>
	    <%} else if (pedido.getTipoPedido().equals(Constants.TIPO_PENHORA)) { %>
	        <strong>Dados de Pagamento</strong>
	        <div class="clearBoth"></div>

			<div class="corpo_coluna">
	             Referência
	             <br/>
	             <span class="label"><%=Apr.value(pedido.getReferenciaPagamento()) %></span>
			</div>
			<div class="corpo_coluna">
	             Data de Pagamento
	             <br/>
	             <span class="label"><%=Apr.date(pedido.getDataPagamento()) %></span>      
			</div>
			
			<div class="breakline1"></div>
			<br/>A indicação do <%=bankLabel%> é da exclusiva responsabilidade do apresentante/requerente, 
			sendo para o <%=bankLabel%> indicado que se procederá às restituições que venham a ser devidas.<br/>
			Nas restituições que venham a ser efetuadas por cheque, o mesmo deverá ser levantado 
			até ao último dia do segundo mês seguinte àquele em que foram emitidos, sob pena de se 
			considerar perdido a favor do Estado.
	        <div class="breakline1"></div>
	    <%} %>
        
		<h3>Veículo</h3>        
        <div class="corpo_coluna">
			Matrícula <br />
        	<span class="label"><%=Apr.value(pedido.getMatricula()) %></span>
        </div>
      	<div class="corpo_coluna">
      		Marca <br />
        	<span class="label"><%=Apr.value(pedido.getMarca()) %></span>
        </div>
        <div class="corpo_coluna">
			Quota parte <br />
          	<span class="label">----</span>
        </div>
       	<div class="corpo_coluna">
			Quadro nº <br />
          	<span class="label"><%=Apr.value(pedido.getNumQuadro()) %></span>
        </div>
        
        <div class="breakline1"></div>
        
        <h3>Ato(s) de registo requeridos(s)</h3>
        
        <div class="corpo_coluna">
            <label class="checkbox1"><input type="checkbox" <%if(Constants.TIPO_REGISTOINICIAL.equals(pedido.getTipoPedido())){%>checked="checked"<%}%> onclick="return false;" />Registo inicial de propriedade</label>
       </div>
       
       <%-- Procedimento especial - compra venda --%>
       <br class="breakline1" />
       <br/>
       <div class="corpo_coluna">
            <label class="checkbox1"><input type="checkbox" <%if(validacoes.isTransferenciaPropriedadeEspecial()){%>checked="checked"<%}%> onclick="return false;" />Procedimento Especial - Declaração para registo  de propriedade (Contrato verbal de compra e venda)</label>
       </div>
       
       <%-- Transferencia Propriedade ALD --%>
       <br class="breakline1" />
       <br/>
       <div class="corpo_coluna">
            <label class="checkbox1"><input type="checkbox" <%if(validacoes.isTransferenciaPropriedadeALD()){%>checked="checked"<%}%> onclick="return false;" />Registo de Transferência de Propriedade no Fim do Contrato de Locação Financeira ou ALD</label>
       </div>
       
        <br class="breakline1" />
        <br />
        
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(validacoes.isCompravenda()){%>checked="checked"<%}%> onclick="return false;" />Declaração para registo  de propriedade (Contrato verbal de compra e venda)</label>
        </div>
        <br class="breakline1" />
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(validacoes.isReserva()){%>checked="checked"<%}%> onclick="return false;" />Reserva de propriedade</label>
        </div>
        <br class="break" />
      	<div class="corpo_coluna">
			Quantia <br />
          	<span class="label"><%=Apr.money(pedido.getQuantiaReserva()) %></span>
        </div>
      	<div class="corpo_coluna">
			Cláusula Penal <br />
          	<span class="label"><%=Apr.money(pedido.getClausulapenalReserva()) %></span>
        </div>
        <div class="corpo_coluna">
        	<br />
      		<label class="checkbox1"><input type="checkbox" class="radio" <%if(("S").equals(pedido.getRentacar())){%>checked="checked"<%}%> onclick="return false;" />O veículo destina-se a rent-a-car</label>
        </div>
        
        <br class="break" />
        <br />
        
      	<div class="corpo_coluna">      	
			<label class="checkbox1"><input type="checkbox" <%if(validacoes.isTransmissaoDoacao() || validacoes.isTransmissaoPartilhaHeranca() || validacoes.isTransmissaoPartilhaDivorcio() || validacoes.isTransmissaoFusao()){%>checked="checked"<%}%> onclick="return false;" />Outras causas de aquisição de propriedade  (contrato escrito, sucessão por morte, venda judicial)</label> <br />
          	Indicar <span class="label">
          		<%if(validacoes.isTransmissaoDoacao()){out.println(Apr.value(Constants.TIPO_TRANSMISSAODOACAO_DESC));} 
          			else if(validacoes.isTransmissaoPartilhaHeranca()){out.println(Apr.value(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC));} 
          			else if(validacoes.isTransmissaoPartilhaDivorcio()){out.println(Apr.value(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC));}
          			else if(validacoes.isTransmissaoFusao()){out.println(Apr.value(Constants.TIPO_TRANSMISSAOFUSAO_DESC));}
          			else {out.println("----");}
          		%></span>
        </div>
        
        <br class="break" />
        <br />
        
      	<div class="corpo_coluna">
			<label class="checkbox1"><input type="checkbox" <%if(validacoes.isLocacao()){%>checked="checked"<%}%> onclick="return false;" />Locação Financeira</label>
        </div>
        
        <br class="breakline1" />
        
      	<div class="corpo_coluna">
			Data de inicio <br />
          	<span class="label"><%=Apr.date(pedido.getDataInicioLocacao()) %></span>
        </div>
      	<div class="corpo_coluna">
			Data de fim <br />
          	<span class="label"><%=Apr.date(pedido.getDataFimLocacao()) %></span>
        </div>
        
        <br class="break" />
        <br />
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(validacoes.isHipotecaLegal() || validacoes.isHipotecaJudicial() || validacoes.isHipotecaVoluntaria()){%>checked="checked"<%}%> onclick="return false;" />Hipoteca</label>
        </div>
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(validacoes.isPenhora()){%>checked="checked"<%}%>onclick="return false;" />Penhora</label>
        </div>
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" onclick="return false;" />Arresto</label>
        </div>
        <br class="breakline1" />
      	<div class="corpo_coluna">
			Quantia <br />
          	<span class="label"><%if(validacoes.isPenhora()){out.println(Apr.money(pedido.getMontantePenhora()));} else if (validacoes.isHipotecaLegal() || validacoes.isHipotecaJudicial() || validacoes.isHipotecaVoluntaria()) {out.println(Apr.money(pedido.getQuantiaHpa()));}else{%>----<%} %></span>
        </div>
      	<div class="corpo_coluna">
			Tribunal / Nº de Processo <br />
			<span class="label"><%if(validacoes.isPenhora()){out.println(Apr.value(pedido.getDescritivoTribunal() + " / " + pedido.getNProcesso()));} else if (validacoes.isHipotecaLegal() || validacoes.isHipotecaJudicial() || validacoes.isHipotecaVoluntaria()) {out.println(Apr.value(pedido.getDescritivoTribunal()));}else{%>----<%} %></span>
        </div>
        
        <br class="break" />
        <br />
        
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" onclick="return false;" />Conversão de arresto em penhora</label>
        </div>
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" onclick="return false;" />Conversão de registo</label>
        </div>
        <br class="breakline1" />
      	<div class="corpo_coluna">
			N.º de ordem <br />
          	<span class="label">----</span>
        </div>
      	<div class="corpo_coluna">
			Data <br />
          	<span class="label">----</span>
        </div>
        
        <br class="break" />
        <br />

      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" onclick="return false;" />Apreensão</label>
        </div>
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(validacoes.isRegistoAccao()){%>checked="checked"<%}%> onclick="return false;" />Ação</label>
        </div>
        <br class="breakline1" />
      	<div class="corpo_coluna">
			Data <br />
          	<span class="label"><%=Apr.date(pedido.getDataAa()) %></span>
        </div>
      	<div class="corpo_coluna">
			Tribunal <br />
          	<span class="label"><%if(validacoes.isRegistoAccao() || validacoes.isDecisaoJudicial()){out.println(Apr.value(pedido.getDescritivoTribunal()));} else{%>----<%} %></span>
        </div>
        
        <br class="break" />
        <br />
        
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" onclick="return false;" />Usufruto</label>
        </div>
        <br class="breakline1" />
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(validacoes.isTransmissaoLocatario() || validacoes.isTransmissaoLocador() || validacoes.isAlteracaoLocacao() || validacoes.isCancelamentoMatricula() || validacoes.isDecisaoJudicial()){%>checked="checked"<%}%> onclick="return false;" />Outro</label><br />
          	<span class="label"><%if(validacoes.isTransmissaoLocatario() || validacoes.isTransmissaoLocador() || validacoes.isAlteracaoLocacao() || validacoes.isCancelamentoMatricula() || validacoes.isDecisaoJudicial()){out.println(pedido.getTipoPedidoApr());}else{%>----<%} %></span>
        </div>
        <div class="corpo_coluna">
			N.º de ordem <br />
          	<span class="label"><%if(validacoes.isTransmissaoLocatario() || validacoes.isAlteracaoLocacao()){out.println(Apr.value(pedido.getNumApresentacaoRegisto()));}else{%>----<%} %></span>
        </div>
        <div class="corpo_coluna">
			Data <br />
          	<span class="label"><%if(validacoes.isTransmissaoLocatario() || validacoes.isAlteracaoLocacao()){out.println(Apr.date(pedido.getDataApresentacaoRegisto()));}else{%>----<%} %></span>
        </div>
        
        <br class="break" />
        <br />

      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){%>checked="checked"<%}%> onclick="return false;" />Extinção de registo</label>
        </div>
        <br class="breakline1" />
      	<div class="corpo_coluna">
			Qual <br />
          	<span class="label">
          	<%
          	if((!validacoes.isCompravenda()) && (validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()))
          	{
          		out.println(Apr.nullToEmpty(pedido.getTipoPedidoApr()));
          	}
          	else if (validacoes.isCompravenda())
           	{
   				if (validacoes.isExtincaoReserva())
   				{
   					out.println(Apr.value(Constants.TIPO_EXTINCAORESERVA_DESC));
   				}
   				else if (validacoes.isExtincaoLocacao())
   				{
   					out.println(Apr.value(Constants.TIPO_EXTINCAOLOCACAO_DESC));
   				}
   				else if (validacoes.isCancelamentoHipoteca())
   				{
   					out.println(Apr.value(Constants.TIPO_CANCELAMENTOHIPOTECA_DESC));
   				}
   				else
   				{
   		          	%>----<%
   		        }
           	}	
          	else
          	{
          	%>----<%
          	} 
          	%>
          	</span>        
        </div>
      	<div class="corpo_coluna">
			N.º de ordem <br />
          	<span class="label"><%if(validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){out.println(Apr.value(pedido.getNumApresentacaoRegisto()));}else{%>----<%} %></span>
        </div>
      	<div class="corpo_coluna">
			Data <br />
          	<span class="label"><%if(validacoes.isExtincaoReserva() || validacoes.isExtincaoLocacao() || validacoes.isCancelamentoHipoteca() || validacoes.isCancelamentoRegistoAccao() || validacoes.isCancelamentoPenhora()){out.println(Apr.date(pedido.getDataApresentacaoRegisto()));}else{%>----<%} %></span>
        </div>
        
        <br class="break" />
        <br />
        
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(validacoes.isAlteracaoMorada()){%>checked="checked"<%}%> onclick="return false;" />Mudança de residência ou sede</label>
        </div>
        <br class="breakline1" />
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(validacoes.isAlteracaoNome()){%>checked="checked"<%}%> onclick="return false;" />Alteração de nome ou firma</label>
        </div>
        <br class="breakline1" />
      	<div class="corpo_coluna">
			Nome ou firma anterior <br />
          	<span class="label"><%=Apr.value(pedido.getNomeAnterior()) %></span>
        </div>
        
        <br class="break" />
        <br />
        
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(validacoes.isSegundaViaMatricula()){%>checked="checked"<%}%> onclick="return false;" />Pedido de 2.ª via do Certificado de matrícula</label>
        </div>
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if("D".equals(Apr.value(pedido.getMotivoSegundaVia()))){%>checked="checked"<%}%>onclick="return false;" />por destruição</label>
        </div>
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" <%if(!validacoes.isCertificadoMatriculaEspecial() && "E".equals(Apr.value(pedido.getMotivoSegundaVia()))){%>checked="checked"<%}%>onclick="return false;" />por extravio</label>
        </div>
        
       <%-- Procedimento especial - certificado matricula --%>
       <br class="breakline1" />
       <br/>
       <div class="corpo_coluna">
            <label class="checkbox1"><input type="checkbox" <%if(validacoes.isCertificadoMatriculaEspecial()){%>checked="checked"<%}%> onclick="return false;" />Pedido de Certificado de Matricula na Sequência de Procedimento Especial</label>
       </div>
        
        <br class="break" />
        <!--<br />-->
        <!-- <div class="breakline1 PageBreak"></div> -->        
       		
		<%	// Sujeito Ativo
			interveniente = (VoIntervenientes) request.getAttribute("intervSujA");
			representante = (VoIntervenientes) request.getAttribute("intervRepA");
	      	if(interveniente!=null && interveniente.getNome()!=null){ %>
				<h3>Sujeito Ativo (comprador/adquirente/requerente/exequente) 
				<%  if(representante != null && representante.getNome()!=null) 
					{ 
						out.println(Apr.value(Utils.getQualidadeSujeito(representante))); 
					} 
					else 
					{
						out.println(Apr.value(Utils.getQualidadeSujeito(interveniente)));
					} %>
				</h3>
			
				<%@include file="../jspf/intervenienteRegistoDetail.jspf"%>
		<%} %>
		
		<%	// Sujeito Passivo
			interveniente = (VoIntervenientes) request.getAttribute("intervSujP");
			representante = (VoIntervenientes) request.getAttribute("intervRepP");
	      	if(interveniente!=null && interveniente.getNome()!=null){ %>
				<h3>Sujeito Passivo (vendedor/transmitente/requerido/executado) 
                                                                <%=representante != null 
                                                                    ? Apr.value(Utils.getQualidadeSujeito(representante)) 
                                                                    : (validacoes.isTransferenciaPropriedadeEspecial() ? Apr.value(Utils.getQualidadeSujeito(interveniente)) : Apr.value(null))
                                                                %> 
                                                        </h3>
			
				<%@include file="../jspf/intervenienteRegistoDetail.jspf"%>
		<%} %>
		
		<%	// Locatario
			interveniente = (VoIntervenientes) request.getAttribute("intervSujL");
			representante = (VoIntervenientes) request.getAttribute("intervRepL");
	      	if(interveniente!=null && interveniente.getNome()!=null){ %>
				<h3>Outro Interveniente (Locatário, Usufrutuário) 
				<!-- Fase IV -->
				<%= Apr.value(Utils.getQualidadeSujeito(representante)) %>
				</h3>
			
				<%@include file="../jspf/intervenienteRegistoDetail.jspf"%>
		<%} %>
		
		<%	// Utilizador
			interveniente = (VoIntervenientes) request.getAttribute("intervSujU");
	      	if(interveniente!=null && interveniente.getNome()!=null){ %>
				<h3>Utilizador</h3>
			
				<%@include file="../jspf/intervenienteRegistoDetail.jspf"%>
		<%} %>
        
        <div class="breakline1"></div>
		
		<h3>Declarações</h3>
        
      	<div class="corpo_coluna">
      		<label class="checkbox1"><input type="checkbox" 
      		<%if(((validacoes.isCompravenda() || validacoes.isTransmissaoDoacao() || validacoes.isTransmissaoFusao())
      				&& Constants.PENDENTE!=pedido.getEstado()) || validacoes.isTransferenciaPropriedadeEspecial() || validacoes.isTransferenciaPropriedadeALD()){
      				%>checked="checked"<%}%> onclick="return false;" />
      			O contraente indicado como sujeito passivo (vendedor) declara que em <strong class="bolditem"><%=Apr.date(pedido.getDataNegocio())%></strong> efetivamente celebrou nessa qualidade o contrato nele especificado e por isso confirma-o sem quaisquer restrições 
      			(<em>preencher caso se trate de contrato verbal de compra e venda com ou sem reserva de propriedade</em>).
      		</label>
        </div>
                        
         <% if (!(validacoes.isCertificadoMatriculaEspecial() || validacoes.isTransferenciaPropriedadeEspecial())){%>                   
        <br class="break" /><br />
      	<div class="corpo_coluna">
      		<label class="checkbox1" <%if(validacoes.isTransferenciaPropriedadeALD()){%>style="color:#787878"<%}%> >
                        <input type="checkbox" <%if(("E").equals(pedido.getMotivoSegundaVia())){%>checked="checked"<%}%> onclick="return false;" />
                        O requerente compromete-se a entregar na conservatória o exemplar perdido se o vier a recuperar, sob pena de ficar sujeito às sanções penais aplicáveis (<em>obrigatório assinalar em caso de pedido de 2.ª via por extravio</em>).
      		</label>
        </div>
        <br class="break" /><br />
        <div class="corpo_coluna">
      		<label class="checkbox1" <%if(validacoes.isTransferenciaPropriedadeALD()){%>style="color:#787878"<%}%> >
                        <input type="checkbox" <%if(("V").equals(pedido.getConfirmacaoOnline())){%>checked="checked"<%}%> onclick="return false;" />
      			O pedido foi requerido com Aprovação pelo Sujeito Passivo.
      		</label>
        </div>
        <%}%>
        
         <%-- procedimentos especiais --%>
        <%if (validacoes.isTransferenciaPropriedadeEspecial() || validacoes.isCertificadoMatriculaEspecial()){%>
        
        <%-- compra/venda - procedimento especial --%>
        <%if(validacoes.isTransferenciaPropriedadeEspecial()){%>
                    <br class="break" /><br />                   
                    <%
                          VoIntervenientes repP =  (VoIntervenientes) request.getAttribute("intervRepP");
                          boolean isRevendedor = repP != null ?  "(* Revendedor Autorizado)".equals(Utils.getQualidadeSujeito(repP)) : false;                          
                    %>
                    <div class="corpo_coluna justify" style="margin-bottom:1em;"> 
                        <label class="checkbox1">                            
                        <input type="checkbox" class="radio" name="noDocs" id="noDocs" <%if(!isRevendedor && pedido.getPedidoToDocumentos().isEmpty()){%>checked<%}%> onclick="return false;" /> 
                        <label for="noDocs" <%if(isRevendedor || !pedido.getPedidoToDocumentos().isEmpty()){%>style="color:#787878"<%}%>><fmt:message bundle="${content}" key="pedido.field36" /></label>
                        </label>
                    </div>                    
                    <div class="corpo_coluna justify">
                        <label class="checkbox1">
                        <input type="checkbox" class="radio" name="requerenteIdoneidade" id="requerenteIdoneidade" checked onclick="return false;"/> 
                        <label for="requerenteIdoneidade"><fmt:message bundle="${content}" key="pedido.field37" /></label>
                        </label>
                    </div>      
        <%}%>
        
        <%-- certificado matricula - procedimento especial --%>
        <%if (validacoes.isCertificadoMatriculaEspecial()){%>
                <br class="break" /><br />
                <div class="corpo_coluna justify" style="margin-bottom:1em;">
                    <label class="checkbox1">
                    <input type="checkbox" class="radio" name="veiculoOwner" id="veiculoOwner" checked  onclick="return false;"/> 
                    <label for="veiculoOwner"><fmt:message bundle="${content}" key="pedido.field34" /></label>
                    </label>
                    </div> 
                </label>       
                <div class="corpo_coluna justify">
                    <label class="checkbox1">
                    <input type="checkbox" class="radio" name="declaranteIdoneidade" id="declaranteIdoneidade" checked  onclick="return false;"/> 
                    <label for="declaranteIdoneidade"><fmt:message bundle="${content}" key="pedido.field38" /></label>
                    </label>
                </div>        
        <%}%>
        
        <%}%>
        
        <%if(centroArbitral!=null){ %>
        	<br class="break" /><br />
           	<div class="corpo_coluna">
	      		<label class="checkbox1"><input type="checkbox" <%if(centroArbitral.getSujActivo()!=null && centroArbitral.getSujPassivo()!=null && ("S").equals(centroArbitral.getSujActivo()) && ("S").equals(centroArbitral.getSujPassivo())){%>checked="checked"<%}%> onclick="return false;" />
	      			Declara aderir ao Tribunal Arbitral do <a href="<%=props.getPropertyValue("AO_URL_CASA") %>" target="_blank">Centro de Arbitragem do Setor Automóvel</a>, aceitando a Arbitragem como forma de resolução dos conflitos, eventuais e futuros, originados pela presente compra e venda de veículo, nos termos do respetivo 
	      			<a href="<%=props.getPropertyValue("AO_URL_REGULAMENTO") %>" target="_blank">Regulamento Interno</a>.<br />
					Declara igualmente acatar as decisões que vierem a ser tomadas pelo juiz-árbitro.
				</label>	      		
	        </div>
	    <%}	%>
        
        <br class="break" />
        <br />        
	</div>



</body>
</html>
