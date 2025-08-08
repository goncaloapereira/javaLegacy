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
//	Funções de Apreensao	
////////////////////////////////////////////////////////////////////////////////////////////////

function submitFormPA(){
	if(!validateAllValuesPA()){
		return void(0);
	}
	
	document.forms.init.submit();
}

/*function changeMatriculaPA(){

	if(!ValidateInput('string',document.init,'matricula','<fmt:message bundle="${content}" key="vd.matricula" />',0,8,0,false))
		return void(0);
	var regex = new RegExp("[a-zA-Z0-9]-");

	if(!regex.test(GetControlValue(document.init,'matricula'))){
		alert("Matr\355cula com formato incorrecto.");
		return(false);
	}
	
	SetControlValue(document.init,'marca','');
	SetControlValue(document.init,'quadro','');
	if(GetControlValue(document.init,'matricula')!='')
		submitFormPA('1');
}*/


function validateAllValuesPA(){
var e;
var f;
var g;
var h;

	if(!document.init.confirmacao.checked){
		alert("<fmt:message bundle="${content}" key="script.mandatory19" />");
		return void(0);
	}

	e = document.init.elements['tipo'];
	if(!(e[0].checked) && !(e[1].checked)){
		alert("<fmt:message bundle="${content}" key="script.mandatory6" />");
		return void(0);
	}
	if(!FormCheckGeneric(document.init,'matricula','<fmt:message bundle="${content}" key="vd.matricula" />','matricula'))
		return void(0);
	
	//validacao do proprietario	
  	if(!FormCheckGeneric(document.init,'nome_proprietario','<fmt:message bundle="${content}" key="interv.proname" />','nome_proprietario'))
		return void(0);
	
	f = document.init.elements['tipo_documentoP'];
	if(!FormCheckGeneric(document.init,'num_identificacaoP','<fmt:message bundle="${content}" key="interv.proidnumber" />','num_identificacaoP')){
		return void(0);
	}
	if(!(f[0].checked) && !(f[1].checked) && !(f[2].checked)){
		aux = "<fmt:message bundle="${content}" key="interv.proiddoc" />";
		alert("<fmt:message bundle="${content}" key="script.mandatory"><fmt:param>"+aux+"</fmt:param></fmt:message>");
		return void(0);
	}
	if(f[2].checked){
		if(!FormCheckGeneric(document.init,'outroP','<fmt:message bundle="${content}" key="interv.proiddoc" />','outroP'))
		return void(0);
	}else{
		SetControlValue(document.init,'outroP','');
		if(f[1].checked && !document.init.elements['representadoP'].checked){
			alert("<fmt:message bundle="${content}" key="script.mandatory10" />");
			return void(0);
		}
	}
	if(!validaBI('tipo_documentoP','num_identificacaoP')){
		return void(0);
	}
	
	if(GetControlValue(document.init,'data_emissaoP')!=""){
		if(!VerifyDate(document.init,'data_emissaoP','<fmt:message bundle="${content}" key="interv.proemissiondate" />'))
	 		return void(0);
	}
	if(!FormCheckGeneric(document.init,'nif','<fmt:message bundle="${content}" key="interv.pronif" />','nif'))
		return void(0);
	
	if(f[0].checked){
		if(!ValidateTaxNumber(document.init,'nif','<fmt:message bundle="${content}" key="interv.proptitle" />','S'))
			return void(0);
	}else if(f[1].checked){
		if(!ValidateTaxNumber(document.init,'nif','<fmt:message bundle="${content}" key="interv.proptitle" />','C'))
			return void(0);
	}else{
		if(!ValidateTaxNumber(document.init,'nif','<fmt:message bundle="${content}" key="interv.proptitle" />',''))
			return void(0);
	}
	
	if(f[1].checked){
		if(GetControlValue(document.init,'data_emissaoP')!=""){
			alert("<fmt:message bundle="${content}" key="script.mandatory20" />");
			return void(0);
		}
		if(GetControlValue(document.init,'entidade_emitenteP')!=""){
			alert("<fmt:message bundle="${content}" key="script.mandatory21" />");
			return void(0);
		}
	}
	
	if(!FormCheckGeneric(document.init,'moradaP','<fmt:message bundle="${content}" key="interv.proaddress" />','moradaP'))
		return void(0);
	if(!FormCheckGeneric(document.init,'cp4P','<fmt:message bundle="${content}" key="interv.propostalcode" />','cp4P') || !FormCheckGeneric(document.init,'cp3P','<fmt:message bundle="${content}" key="interv.propostalcode" />','cp3P'))
		return void(0);
	if(!ValidateInput('integer',document.init,'cp4P','<fmt:message bundle="${content}" key="interv.propostalcode" />',0,4,0,false))
		return void(0);
	if(!ValidateInput('integer',document.init,'cp3P','<fmt:message bundle="${content}" key="interv.propostalcode" />',0,3,0,false))
		return void(0);
	if(GetControlValue(document.init,'localidadeP')==""){
		aux = "<fmt:message bundle="${content}" key="interv.propostalcode" />";
		alert("<fmt:message bundle="${content}" key="script.mandatory5"><fmt:param>"+aux+"</fmt:param></fmt:message>");
		return void(0);
	}

	if(GetControlValue(document.init,'nifPedido')=="1"){
		if(GetControlValue(document.init,'emailP')=="" && !document.init.elements['representadoP'].checked){
			aux = "<fmt:message bundle="${content}" key="interv.proemail" />";
			alert("<fmt:message bundle="${content}" key="script.mandatory"><fmt:param>"+aux+"</fmt:param></fmt:message>");
			return void(0);
		}
	}else{
		if(!FormCheckGeneric(document.init,'emailP','<fmt:message bundle="${content}" key="interv.proemail" />','emailP'))
			return void(0);
	}
	if(GetControlValue(document.init,'emailP')!=''){
	   if(!VerifyEmailAddress(document.init,'emailP','<fmt:message bundle="${content}" key="interv.proemail" />'))
	   		return void(0);
	}
	
	if(GetControlValue(document.init,'nifPedido')=="1"){
		//validacao do representante do proprietario
		if(document.init.elements['representadoP'].checked){
			if(!FormCheckGeneric(document.init,'nome_representante','<fmt:message bundle="${content}" key="interv.repproname" />','nome_representante'))
				return void(0);
			if(!FormCheckGeneric(document.init,'num_identificacaoR','<fmt:message bundle="${content}" key="interv.repproidnumber" />','num_identificacaoR'))
				return void(0);	
			h = document.init.elements['tipo_documentoR'];
			if(!(h[0].checked) && !(h[1].checked) && !(h[2].checked)){
				aux = "<fmt:message bundle="${content}" key="interv.repproiddoc" />";
				alert("<fmt:message bundle="${content}" key="script.mandatory"><fmt:param>"+aux+"</fmt:param></fmt:message>");
				return void(0);
			}
			
			if(GetControlValue(document.init,'data_emissaoRP')!=""){
				if(!VerifyDate(document.init,'data_emissaoRP','<fmt:message bundle="${content}" key="interv.repproemissiondate" />'))
			 			return void(0);
			}
					
			if(GetControlValue(document.init,'emailR')=="" && document.init.elements['representadoP'].checked){
				aux = "<fmt:message bundle="${content}" key="interv.repproemail" />";
				alert("<fmt:message bundle="${content}" key="script.mandatory"><fmt:param>"+aux+"</fmt:param></fmt:message>");
				return void(0);
			}
			if(GetControlValue(document.init,'emailR')!=''){
			   if(!VerifyEmailAddress(document.init,'emailR','<fmt:message bundle="${content}" key="interv.repproemail" />'))
			   		return void(0);
			}
					
			if((f[0].checked) && (h[0].checked) && GetControlValue(document.init,'num_identificacaoP')==GetControlValue(document.init,'num_identificacaoR')){
				alert("<fmt:message bundle="${content}" key="script.mandatory22" />");
				SetControlFocus(document.init,'num_identificacaoR');
				return void(0);
			}
		}
	}
				  	
	return true;
}

function representantePA(c){
var nifIndividual = new String();
	
	if(document.init.representadoP.checked){
		SetControlValue(document.init,"representadoPValue","Y");
		
		if (GetControlValue(document.init,'certificadoNome')!=''){
			SetControlValue(document.init,'nome_representante',GetControlValue(document.init,'certificadoNome'));
			document.init.nome_representante.disabled=true;
			if(c) SetControlValue(document.init,'nome_proprietario','');
		}
		if (GetControlValue(document.init,'emailR')==''){
			SetControlValue(document.init,'emailR',GetControlValue(document.init,'certificadoEmail'));
			if(c) SetControlValue(document.init,'emailP','');
		}		
		if (GetControlValue(document.init,'certificadoDocumento')!=''){
			SetControlValue(document.init,'num_identificacaoR',GetControlValue(document.init,'certificadoDocumento'));
			document.init.num_identificacaoR.disabled=true;
			if(GetControlValue(document.init,'certificadoTipo')=='C'){
				document.init.tipo_documentoR[0].checked=true;
				document.init.tipo_documentoR[1].disabled=true;
				document.init.tipo_documentoR[2].disabled=true;
				document.init.outroR.disabled=true;
			}else if(GetControlValue(document.init,'certificadoTipo')=='R'){
				document.init.tipo_documentoR[1].disabled=true;
				document.init.tipo_documentoR[0].disabled=true;
				document.init.tipo_documentoR[2].checked=true;
				SetControlValue(document.init,'outroR','3');
				document.init.outroR.disabled=true;
			}else{
				document.init.tipo_documentoR[1].checked=true;
				document.init.tipo_documentoR[0].disabled=true;
				document.init.tipo_documentoR[2].disabled=true;
				document.init.outroR.disabled=true;
			}
			if(c) SetControlValue(document.init,'num_identificacaoP','');	
		}
		
		if(GetControlValue(document.init,'certificadoTipo')!='R'){
			document.init.nome_proprietario.disabled=false;
			document.init.emailP.disabled=false;
			document.init.num_identificacaoP.disabled=false;
			if(c) document.init.tipo_documentoP[0].checked=false;
			document.init.tipo_documentoP[0].disabled=false;
			document.init.tipo_documentoP[1].disabled=false;
			document.init.tipo_documentoP[2].disabled=false;
			document.init.outroP.disabled=false;
		}else{	//preenchimento dos dados para revendedores
			nifIndividual = GetControlValue(document.init,'certificadoNif'); 
			SetControlValue(document.init,'nome_proprietario',GetControlValue(document.init,'certificadoNomeEmpresa'));
			document.init.nome_proprietario.disabled=true;
			if(nifIndividual.charAt(0) != "1" && nifIndividual.charAt(0)!="2"){
				SetControlValue(document.init,'num_identificacaoP',GetControlValue(document.init,'certificadoNif'));
				document.init.num_identificacaoP.disabled=true;
				document.init.tipo_documentoP[0].disabled=true;document.init.tipo_documentoP[1].checked=true;
				document.init.tipo_documentoP[2].disabled=true;document.init.outroP.disabled=true;
			}
			SetControlValue(document.init,'nif',GetControlValue(document.init,'certificadoNif'));
			document.init.nif.disabled=true;
			if(GetControlValue(document.init,'cp4P')==""){
				SetControlValue(document.init,'cp4P',GetControlValue(document.init,'certificadoCP4'));
			}
			if(GetControlValue(document.init,'cp3P')==""){
				SetControlValue(document.init,'cp3P',GetControlValue(document.init,'certificadoCP3'));
			}
			if(GetControlValue(document.init,'localidadeP')==""){
				SetControlValue(document.init,'localidadeP',GetControlValue(document.init,'certificadoLocalidade'));			
			}	
			if(GetControlValue(document.init,'moradaP')==""){
				SetControlValue(document.init,'moradaP',GetControlValue(document.init,'certificadoMorada'));			
			}		
		}
		
		showLayer('representante');
	}else{
		SetControlValue(document.init,'nome_proprietario',GetControlValue(document.init,'certificadoNome'));
		if (GetControlValue(document.init,'emailP')=='')
			SetControlValue(document.init,'emailP',GetControlValue(document.init,'certificadoEmail'));
		SetControlValue(document.init,'num_identificacaoP',GetControlValue(document.init,'certificadoDocumento'));
		
		if(GetControlValue(document.init,'certificadoNome')!="") document.init.nome_proprietario.disabled=true;
		//if(GetControlValue(document.init,'certificadoEmail')!="") document.init.emailP.disabled=true;
		if(GetControlValue(document.init,'certificadoDocumento')!=""){
			document.init.num_identificacaoP.disabled=true;
			if(GetControlValue(document.init,'certificadoTipo')=='C'){
				document.init.outroP.disabled=true;
				document.init.tipo_documentoP[0].checked=true;
				document.init.tipo_documentoP[1].disabled=true;
				document.init.tipo_documentoP[2].disabled=true;
			}
		}
		SetControlValue(document.init,"representadoPValue","N");
		hideLayer('representante');
	}
	
	/*if(c){
		document.init.tipo_documentoR[0].checked=false;document.init.tipo_documentoR[1].checked=false;document.init.tipo_documentoR[2].checked=false;
		document.init.tipo_documentoR[0].disabled=false;document.init.tipo_documentoR[1].disabled=false;document.init.tipo_documentoR[2].disabled=false;		
		document.init.nome_representante.disabled=false;
		document.init.emailR.disabled=false;
		document.init.num_identificacaoR.disabled=false;
		SetControlValue(document.init,'nome_representante','');
		SetControlValue(document.init,'emailR','');
		SetControlValue(document.init,'data_emissaoRP','');
		SetControlValue(document.init,'entidade_emitenteRP','');
		SetControlValue(document.init,'num_identificacaoR','');
		//SetControlValue(document.init,'telemovelR','');
		SetControlValue(document.init,'outroR','');
	}*/
}

function submitFormPA2(flag){

	if(flag=="0"){
		alert("<fmt:message bundle="${content}" key="script.mandatory15" />");
		return void(0);
	}

	document.forms.init.action="apreensaoPasso3.jsp";
	document.forms.init.submit();
}

function submitFormPA2(flag, timestamp){

	if(flag=="0"){
		alert("<fmt:message bundle="${content}" key="script.mandatory15" />");
		return void(0);
	}

	document.forms.init.action="apreensaoPasso3.jsp?requestTimestamp=" + timestamp;
	document.forms.init.submit();
}

function submitFormPA3(flag, timestamp){

	document.getElementById("continuar").onclick = function(){};
	document.getElementById("continuar").onkeypress = function(){};
	
	document.forms.init.submit();
}

//--><!]]></script>