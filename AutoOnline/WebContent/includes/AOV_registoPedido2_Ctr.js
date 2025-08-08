// Browser Detection
isMac = (navigator.appVersion.indexOf("Mac")!=-1) ? true : false;
NS4 = (document.layers) ? true : false;
IEmac = ((document.all)&&(isMac)) ? true : false;
IE4plus = (document.all) ? true : false;
IE4 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 4.")!=-1)) ? true : false;
IE5 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 5.")!=-1)) ? true : false;
ver4 = (NS4 || IE4plus) ? true : false;
NS6 = (!document.layers) && (navigator.userAgent.indexOf('Netscape')!=-1)?true:false;

function validaRegistoPedido2(){

	if(!allValues2()){
		return void(0);
	}	
	
	document.forms.init.submit();
}

function ValidacaoSujeitos(sujA, divSujA, sujP, divSujP, sujL, divSujL, sujUDisabled, divSujU, sujU, sujUName, divCheckSujU) {

	this.sujA=sujA;	
	this.divSujA=divSujA;
	this.sujP=sujP;
	this.divSujP=divSujP;
	this.sujL=sujL;
	this.divSujL=divSujL;
	this.sujUDisabled=sujUDisabled;	
	this.divSujU=divSujU;
	this.sujU=sujU;
	this.sujUName=sujUName;
	this.divCheckSujU=divCheckSujU;
}

function setSujeitos(p, v, i){
		
	//Certificado de Cidadao
	if(p.tipoCertificado=="C"){
		
		if(p.cancelamentoMatricula){
			defaultCidadao('A');		
		
		} else if(p.alteracaoLocacao){
			defaultCidadao('A');		
		
		} else if(p.transmissaoLocador){
			defaultCidadao('L');		
		
		} else if(p.transmissaoLocatario){
			defaultCidadao('A');		
		
		} else if(p.alteracaoNomeMorada){
			defaultCidadao('A');		
		
		} else if(p.extincaoReserva || p.extincaoLocacao){
			defaultCidadao('A');		
		
		} else if(p.compravenda && p.locacao){
			defaultCidadao('L');		
		
		} else if(p.compravenda){
			defaultCidadao('A');		
		
		} else if(p.locacao){
			defaultCidadao('A');
		
		}
	}
	
	//Certificado de Revendedor
	if(p.tipoCertificado=="R"){
		
		if(p.cancelamentoMatricula){
			defaultRevendedor('A');		
		
		} else if(p.alteracaoLocacao){
			defaultRevendedor('A');		
		
		} else if(p.transmissaoLocador){
			defaultRevendedor('L');		
		
		} else if(p.transmissaoLocatario){
			defaultRevendedor('A');		
		
		} else if(p.alteracaoNomeMorada){
			defaultRevendedor('A');		
		
		} else if(p.extincaoReserva || p.extincaoLocacao){
			defaultRevendedor('A');		
		
		} else if(p.compravenda && p.locacao){
			defaultRevendedor('P');		
		
		} else if(p.locacao){
			defaultRevendedor('A');		
		
		} else if(p.compravenda){
			if(v.repA && v.repAcert){
				defaultRevendedor('A');			
			}			
			if(v.repP && v.repPcert){
				defaultRevendedor('P');	
			}		
		}			
	}
		
	
	//divs dos sujeitos
	if(i.sujA){
		document.getElementById(i.divSujA).style.display = 'block';
	}else{
		document.getElementById(i.divSujA).style.display = 'none';
	}
	if(i.sujP){
		document.getElementById(i.divSujP).style.display = 'block';
	}else{
		document.getElementById(i.divSujP).style.display = 'none';
	}
	if(i.sujL){
		document.getElementById(i.divSujL).style.display = 'block';
	}else{
		document.getElementById(i.divSujL).style.display = 'none';
	}
	if(i.sujUDisabled){
		document.getElementById(i.divSujU).style.display = 'none';
	}else{
		document.getElementById(i.divSujU).style.display = 'block';
		document.getElementById(i.sujUName).checked = !i.sujU;
		if(i.sujU){
			document.getElementById(i.divCheckSujU).style.display = 'block';
		}else{
			document.getElementById(i.divCheckSujU).style.display = 'none';
		}
	}	
			
}

function defaultCidadao(sujeito){
	
	SetControlValue(document.init,'nome_suj'+sujeito,GetControlValue(document.init,'certificadoNome'));
	document.getElementById('nome_suj'+sujeito).disabled = true;
	SetControlValue(document.init,'numid_suj'+sujeito,GetControlValue(document.init,'certificadoDocumento'));
	document.getElementById('numid_suj'+sujeito).disabled = true;			
	document.getElementById('tipoid1_suj'+sujeito).checked = true;
	document.getElementById('tipoid1_suj'+sujeito).disabled = true;
	document.getElementById('tipoid2_suj'+sujeito).disabled = true;
	document.getElementById('tipoid3_suj'+sujeito).disabled = true;
	document.getElementById('outroid_suj'+sujeito).disabled = true;
}

function defaultRevendedor(sujeito){

	var nifIndividual = GetControlValue(document.init,'certificadoNif');
	
	SetControlValue(document.init,'nome_suj'+sujeito,GetControlValue(document.init,'certificadoNomeEmpresa'));	
	document.getElementById('nome_suj'+sujeito).disabled = true;
	if(nifIndividual.charAt(0) != "1" && nifIndividual.charAt(0)!="2"){
		SetControlValue(document.init,'numid_suj'+sujeito,GetControlValue(document.init,'certificadoNif'));
		document.getElementById('numid_suj'+sujeito).disabled = true;
		document.getElementById('tipoid2_suj'+sujeito).checked = true;
		document.getElementById('tipoid1_suj'+sujeito).disabled = true;
		document.getElementById('tipoid2_suj'+sujeito).disabled = true;
		document.getElementById('tipoid3_suj'+sujeito).disabled = true;
		document.getElementById('outroid_suj'+sujeito).disabled = true;					
	}else{
		document.getElementById('tipoid2_suj'+sujeito).checked = false;
		document.getElementById('tipoid2_suj'+sujeito).disabled = true;
	}
	SetControlValue(document.init,'nif_suj'+sujeito,GetControlValue(document.init,'certificadoNif'));
	document.getElementById('nif_suj'+sujeito).disabled = true;
	if(GetControlValue(document.init,'morada_suj'+sujeito)==""){
		SetControlValue(document.init,'morada_suj'+sujeito,GetControlValue(document.init,'certificadoMorada'));
	}
	if(GetControlValue(document.init,'codpostal4_suj'+sujeito)==""){
		SetControlValue(document.init,'codpostal4_suj'+sujeito,GetControlValue(document.init,'certificadoCP4'));
	}
	if(GetControlValue(document.init,'codpostal3_suj'+sujeito)==""){
		SetControlValue(document.init,'codpostal3_suj'+sujeito,GetControlValue(document.init,'certificadoCP3'));
	}
	if(GetControlValue(document.init,'localidade_suj'+sujeito)==""){
		SetControlValue(document.init,'localidade_suj'+sujeito,GetControlValue(document.init,'certificadoLocalidade'));
	}
}

function allValues2(){
	
	//sujeito activo
	if(document.getElementById('nif_sujA').value!=""){
		if(document.getElementById('tipoid2_sujA').checked){
			if(!ValidateTaxNumber(document.init,'nif_sujA','Sujeito Activo','C'))
					return void(0);
		} else {
			if(!ValidateTaxNumber(document.init,'nif_sujA','Sujeito Activo','S'))
					return void(0);
		}
	}	
	if(GetControlValue(document.init,'email_sujA')!=''){
	   if(!VerifyEmailAddress(document.init,'email_sujA','Email do Sujeito Activo'))
	   		return void(0);
	}
	
	//sujeito passivo
	if(document.getElementById('nif_sujP').value!=""){
		if(document.getElementById('tipoid2_sujP').checked){
			if(!ValidateTaxNumber(document.init,'nif_sujP','Sujeito Passivo','C'))
					return void(0);
		} else {
			if(!ValidateTaxNumber(document.init,'nif_sujP','Sujeito Passivo','S'))
					return void(0);
		}
	}
	if(GetControlValue(document.init,'email_sujP')!=''){
	   if(!VerifyEmailAddress(document.init,'email_sujP','Email do Sujeito Passivo'))
	   		return void(0);
	}
	
	//locatario
	if(document.getElementById('nif_sujL').value!=""){
		if(document.getElementById('tipoid2_sujL').checked){
			if(!ValidateTaxNumber(document.init,'nif_sujL','Locat\341rio','C'))
					return void(0);
		} else {
			if(!ValidateTaxNumber(document.init,'nif_sujL','Locat\341rio','S'))
					return void(0);
		}
	}
	if(GetControlValue(document.init,'email_sujL')!=''){
	   if(!VerifyEmailAddress(document.init,'email_sujL','Email do Locat\341rio'))
	   		return void(0);
	}
	
	//utilizador
	if(document.getElementById('nif_sujU').value!=""){
		if(document.getElementById('tipoid2_sujU').checked){
			if(!ValidateTaxNumber(document.init,'nif_sujU','Utilizador','C'))
					return void(0);
		} else {
			if(!ValidateTaxNumber(document.init,'nif_sujU','Utilizador','S'))
					return void(0);
		}
	}
	
	return true;
}