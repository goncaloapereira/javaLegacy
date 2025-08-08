<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>

<script type="text/javascript"><!--//--><![CDATA[//><!--

// Browser Detection
isMac = (navigator.appVersion.indexOf("Mac")!=-1) ? true : false;
NS4 = (document.layers) ? true : false;
IEmac = ((document.all)&&(isMac)) ? true : false;
IE4plus = (document.all) ? true : false;
IE4 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 4.")!=-1)) ? true : false;
IE5 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 5.")!=-1)) ? true : false;
ver4 = (NS4 || IE4plus) ? true : false;
NS6 = (!document.layers) && (navigator.userAgent.indexOf('Netscape')!=-1)?true:false;

////////////////////////////////////////////////////////////////////////////////////////////////
//	Funções do Registo Inicial
////////////////////////////////////////////////////////////////////////////////////////////////

function preencheIntervenientes(){
	if(GetControlValue(document.init,'certificadoTipo')=='C'){
		defaultCidadao('A');
	
	} else {
		document.getElementById('div_repA').style.display = 'block';
		
		if(GetControlValue(document.init,'certificadoTipo')=='R'){
			defaultRevendedor('A')
		}
		preencheRepresentante('A',false);
		
	}
}

function validaEmail() {
	if(GetControlValue(document.init,'email_sujA')!=''){
		if(!VerifyEmailAddress(document.init,'email_sujA','<fmt:message bundle="${content}" key="interv.saemail" />')){
	   		return void(0);
	   	}
	}
	if(GetControlValue(document.init,'email_repA')!=''){
		if(!VerifyEmailAddress(document.init,'email_repA','<fmt:message bundle="${content}" key="interv.repsaemail" />')){
	   		return void(0);
	   	}
	}
	
	document.forms.init.submit();
}

function validaMatriculas() {
	if(GetControlValue(document.init,'erroMatriculas')=='1'){
		alert("<fmt:message bundle="${content}" key="script.mandatory18" />");
	   	return void(0);
	
	} else {
		document.getElementById('continuar').value='3';
	}
		
	document.forms.init.submit();
}

function submitFormRI3(flag, timestamp){

	document.getElementById("continuar").onclick = function(){};
	document.getElementById("continuar").onkeypress = function(){};
	
	document.forms.init.submit();
}

//--><!]]></script>