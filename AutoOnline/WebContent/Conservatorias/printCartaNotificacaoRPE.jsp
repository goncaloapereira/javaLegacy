<%-- 
    Document   : printCartaNotificacaoRPE
    Created on : Feb 16, 2015, 11:02:29 AM
    Author     : pedro.m.nunes_fe
--%>

<%@page import="novabase.itij.autoonline.Apr"%>
<%@page import="novabase.itij.autoonline.data.VoIntervenientes"%>
<%@page import="novabase.itij.autoonline.data.VoNotificacao"%>
<%@page import="novabase.itij.autoonline.bean.PesquisaPedido"%>
<%@page import="novabase.itij.autoonline.bean.PesquisaPedido"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Carta de Notificação</title>
        <style type="text/css">
            *{font-family: Arial,Helvetica;}
            body{padding:2em;}
            /*div#irnLogo{margin-bottom:5em;}*/
            div#irnLogo img{width:150px}
            div#greetings{text-align:right;padding-right:25%;margin-bottom:5em}
            div#greetings div.address,div.conservatoria div{margin-bottom:0.3em;}
            div#body{margin-bottom: 7em;}
            div#body p{text-align:justify;}
            div#body span{font-weight:bold;}
            div#body div#missingElements{background:#CDE1E2;padding:0.5em;font-style:italic;}
            div.conservatoria{margin-bottom:5em;text-indent:13px;}            
            div#footer p{text-align:center;}
            div#footer hr{margin-top:2em;}
        </style>   
    </head>
    <body>
        <%
            PesquisaPedido pesquisa = (PesquisaPedido) session.getAttribute("pesquisaPedido");
            VoNotificacao notificacao = pesquisa.getNotificacao();
            VoIntervenientes comprador = pesquisa.getComprador();
            VoIntervenientes vendedor = pesquisa.getVendedor();
        %>
        <div id="irnLogo">
            <img src="../includes/images/LogoIRN.png" alt="Instituto dos Registos e do Notariado" title="Instituto dos Registos e do Notariado" id="irnLogo"/>
        </div>
        <div class="conservatoria">
                <div><%=Apr.value(pesquisa.getPedidoPesquisa().getPedidoToConservatorias().getNome())%></div>
                <div><%=Apr.value(pesquisa.getPedidoPesquisa().getPedidoToConservatorias().getMorada())%></div>
            </div>
        <div id="greetings">
            <p>Exmo(a) Senhor(a)</p>          
            <div class="address"><%=Apr.value(notificacao.getNome())%></div>
            <div class="address"><%=Apr.value(notificacao.getMorada())%></div>
            <div class="address"><%=notificacao.codPostalToString()%></div>
        </div>
        <div id="body">
            <p><%=Apr.date(notificacao.getDataNotificacao())%></p>
            <p>Assunto: Procedimento especial para regularização do registo de propriedade de veículos – Pedido nº <span><%=notificacao.getNumPedido()%></span></p>
            <p>
                Nos termos e para os efeitos previstos no nº 1 do artigo 3º do Decreto-Lei nº 177/2014, de 15 de
                dezembro, fica V. Exa. notificado (a) de que foi requerido por <span><%=vendedor.getNome()%></span> o registo de propriedade do
                veículo de marca <span><%=notificacao.getMarca()%></span>, com a matrícula <span><%=notificacao.getMatricula()%></span> a favor de <span><%=comprador.getNome()%></span>, facto do qual pode deduzir oposição
                escrita ou apresentar contestação aos elementos constantes do requerimento, no prazo de 15 dias a
                contar da presente notificação.
            </p>            
            <%if(StringUtils.isNotEmpty(notificacao.getElementosFalta())){%>
            <div id="missingElements">
                <p><%=notificacao.getElementosFalta()%></p>
            </div>
            <%}%>
            <p>
                Adverte-se V. Exa. que a falta de oposição no prazo indicado, ou a improcedência da oposição
                deduzida, importa a feitura do registo requerido.
            </p>
            <p>
                Junta-se, para o efeito, cópia do pedido de registo apresentado ao abrigo do referido DL nº
                177/2014.
            </p>            
        </div>
        <div id="footer">
            <p>O (A) Conservador (a)</p>
            <hr>
        </div>
    </body>
</html>
