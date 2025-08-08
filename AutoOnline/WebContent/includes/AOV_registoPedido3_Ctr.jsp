<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8");
    request.setCharacterEncoding("UTF-8");%>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>

<script type="text/javascript"><!--//--><![CDATA[//><!--

// Browser Detection
    isMac = (navigator.appVersion.indexOf("Mac") != -1) ? true : false;
    NS4 = (document.layers) ? true : false;
    IEmac = ((document.all) && (isMac)) ? true : false;
    IE4plus = (document.all) ? true : false;
    IE4 = ((document.all) && (navigator.appVersion.indexOf("MSIE 4.") != -1)) ? true : false;
    IE5 = ((document.all) && (navigator.appVersion.indexOf("MSIE 5.") != -1)) ? true : false;
    ver4 = (NS4 || IE4plus) ? true : false;
    NS6 = (!document.layers) && (navigator.userAgent.indexOf('Netscape') != -1) ? true : false;


    /*
     $(document).ready(function() {
     
     $('input[name="veiculoOwner"]').click(function() {
     $('input[name="uploadVeiculoOwner"]').val(($(this).is(":checked") ? "S" : "N"));       
     });    
     
     $('input[name="declaranteIdoneidade"]').click(function() {
     $('input[name="uploadDeclaranteIdoneidade"]').val(($(this).is(":checked") ? "S" : "N"));
     });   
     
     });
     */

    function validaRegistoPedido3() {

        if (document.getElementById('estadoPedido').value == "Correctivo" ||
                document.getElementById('estadoPedido2').value == "Correctivo") {
            document.getElementById('continuar').disabled = false;
        }

        document.forms.init.submit();
    }

    function makeAllReadOnlyExceptSubmit3() {

        if (document.getElementById('estadoPedido').value == "Correctivo" ||
                document.getElementById('estadoPedido2').value == "Correctivo") {

            var f = document.getElementById("init");
            var inputs = f.getElementsByTagName("input");
            for (var i = 0; i < inputs.length; i++) {
                inputs[i].disabled = true;
            }
        }
    }

    function uploadFile(timestamp) {
        document.getElementById('continue').href = '#';
        /*
        var action =  "CertificadosController?action=novoregisto3&uploaddoc=S";
        if($('input[name="veiculoOwner"]')){
            action += "&veiculoOwner=" + ($('input[name="veiculoOwner"]').is(":checked") ? "S" : "N");
        }
        if($('input[name="declaranteIdoneidade"]')){
            action += "&declaranteIdoneidade=" + ($('input[name="declaranteIdoneidade"]').is(":checked") ? "S" : "N");  
        }
        action += "&requestTimestamp=" + timestamp;
        document.forms.anexo.action = action;
        */
        document.forms.anexo.action="CertificadosController?action=novoregisto3&uploaddoc=S&requestTimestamp="+timestamp;
        document.forms.anexo.submit();       
    }

//--><!]]></script>