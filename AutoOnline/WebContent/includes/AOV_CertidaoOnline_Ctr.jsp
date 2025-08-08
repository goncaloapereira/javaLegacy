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
//	Funções da Certidão Online	
////////////////////////////////////////////////////////////////////////////////////////////////

function submitFormPCO(){
	if(!validateAllValuesPCO()){
		return void(0);
	}

	document.getElementById("continuar").onclick = function(){};
	document.getElementById("continuar").onkeypress = function(){};
	
	document.forms.init.submit();
}

function validateAllValuesPCO(){
	if(!FormCheckGeneric(document.init,'matricula','<fmt:message bundle="${content}" key="vd.matricula" />','matricula'))
		return void(0);
  	if(!FormCheckGeneric(document.init,'nome_requerente','<fmt:message bundle="${content}" key="interv.reqname" />','nome_requerente'))
		return void(0);
	if(!FormCheckGeneric(document.init,'email_requerente','<fmt:message bundle="${content}" key="interv.reqemail" />','email_requerente'))
		return void(0);
	if(!VerifyEmailAddress(document.init,'email_requerente','<fmt:message bundle="${content}" key="interv.reqemail" />'))
	   	return void(0);
	return true;
}

function alteraEstadoCertidaoOnline(init, numPedido){

	if(GetControlValue(document.init,'estadoPedido')==2){
		alert("Indique a altera\347\343o do estado do pedido.");
		SetControlFocus(document.init,'estadoPedido');
		return void(0);
	}else if(GetControlValue(document.init,'estadoPedido')==4){
		if(GetControlValue(document.init,'n_apresentacao')==''){
			alert("Indique o N\272 de Apresenta\347\343o.");
			SetControlFocus(document.init,'n_apresentacao');
			return void(0);
		}else if(GetControlValue(document.init,'n_conta')==''){
			alert("Indique o N\272 de Conta.");
			SetControlFocus(document.init,'n_conta');
			return void(0);
		}
	}
	
	if(GetControlValue(document.init,'n_apresentacao')!='' && GetControlValue(document.init,'n_conta')==''){
		alert("Indique o N\272 de Conta.");
		SetControlFocus(document.init,'n_conta');
		return void(0);
	}
	
	if(GetControlValue(document.init,'n_apresentacao')=='' && GetControlValue(document.init,'n_conta')!=''){
		alert("Indique o N\272 de Apresenta\347\343o.");
		SetControlFocus(document.init,'n_apresentacao');
		return void(0);
	}
	
	if(GetControlValue(document.init,'observacoes')=='' && GetControlValue(document.init,'estadoPedido')==3){
		alert("Por favor, indique o motivo da altera\347\343o do estado do pedido.");
		SetControlFocus(document.init,'observacoes');
		return void(0);
	}
		
	document.forms.init.action="alteradetalhe";
	document.forms.init.submit();

}

function validaConsulta(){
/*  	if(!FormCheckGeneric(document.init,'g-recaptcha-response','<fmt:message bundle="${content}" key="script.verificationcode" />','g-recaptcha-response'))
		return void(0);
		
	if(!FormCheckGeneric(document.init,'codigo_acesso_1','<fmt:message bundle="${content}" key="script.accesscode" />','codigo_acesso_1'))
		return void(0);
	
	if(!FormCheckGeneric(document.init,'codigo_acesso_2','<fmt:message bundle="${content}" key="script.accesscode" />','codigo_acesso_2'))
		return void(0);
	
	if(!FormCheckGeneric(document.init,'codigo_acesso_3','<fmt:message bundle="${content}" key="script.accesscode" />','codigo_acesso_3'))
		return void(0); */
		
	document.forms.init.submit();
}

function backofficeSubmitFormPCO(){

	cont=confirm("Confirma a cria\347\343o do pedido de Certid\343o Permanente?");
	if(!cont){
		return void(0);
	}
	
	if(!backofficeValidateAllValuesPCO()){
		return void(0);
	}

	document.forms.init.submit();
}

function backofficeValidateAllValuesPCO(){

	if(GetControlValue(document.init,'matricula')==''){
		alert("Indique a matr\355cula do ve\355culo.");
		SetControlFocus(document.init,'matricula');
		return void(0);
	}
	
	if(GetControlValue(document.init,'motivo')==''){
		alert("Indique o motivo de cria\347\343o do pedido de Certid\343o Permanente.");
		SetControlFocus(document.init,'motivo');
		return void(0);
	}

	return true;
}

function backofficeSubmitSearchPCO(){

	if(GetControlValue(document.search,'matriculaPesquisa')==''){
		alert("Indique a matr\355cula do ve\355culo.");
		SetControlFocus(document.search,'matriculaPesquisa');
		return void(0);
	}
	
	document.forms.search.submit();
}

function backofficeSubmitStatsPCO()
{
	if(GetControlValue(document.forms.stats,'data_inicio')!=""){
		if(!VerifyDate(document.forms.stats,'data_inicio','Data de Fim'))
 			return void(0);
	}
 			
	if(GetControlValue(document.forms.stats,'data_fim')!=""){
		if(!VerifyDate(document.forms.stats,'data_fim','Data de Fim'))
			return void(0);
	}
	
	document.forms.stats.submit();
}

//--><!]]></script>