// Browser Detection
isMac = (navigator.appVersion.indexOf("Mac")!=-1) ? true : false;
NS4 = (document.layers) ? true : false;
IEmac = ((document.all)&&(isMac)) ? true : false;
IE4plus = (document.all) ? true : false;
IE4 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 4.")!=-1)) ? true : false;
IE5 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 5.")!=-1)) ? true : false;
ver4 = (NS4 || IE4plus) ? true : false;
NS6 = (!document.layers) && (navigator.userAgent.indexOf('Netscape')!=-1)?true:false;


////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Pre Passo 1
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function submitFormPP1(form,flag){

	if(flag=="0"){
		if(!validateAllValuesPP1(form))
			return void(0);
	}else if(flag=="1"){
		if(!FormCheckGeneric(form,'matricula','Matr\355cula do ve\355culo','matricula'))
			return void(0);
		SetControlValue(form,'quadro','');
		SetControlValue(form,'marca','');
	}

	SetControlValue(form,'flagSubmitPP1',flag);
	document.forms.init.action="PrePasso1.jsp";
	document.forms.init.submit();

}

function validateAllValuesPP1(init){
var e;
var f;
var g;
var h;

	//validacao do pedido
	if(GetControlValue(document.init,'certificadoTipo')=='R' && document.init.qualidRev[0].checked){
		if(!(document.init.ambosRev[0].checked || document.init.ambosRev[1].checked)){
			alert("Por favor indique se o Vendedor tamb\351m \351 Revendedor.");
			return void(0);	
		}
	}
	if(!FormCheckGeneric(document.init,'data_negocio','Data de Venda','data_negocio'))
		return void(0);
	if(!VerifyDate(document.init,'data_negocio','Data de Venda'))
 			return void(0);
 	 	 			
	e = document.init.elements['tipo'];
	if(!(e[0].checked) && !(e[1].checked)){
		alert("Por favor preencha o tipo de ve\355culo");
		return void(0);
	}
	if(!FormCheckGeneric(document.init,'matricula','Matr\355cula do ve\355culo','matricula'))
		return void(0);
	
	//validacao do comprador
	var nifIndividual = new String();
	nifIndividual = GetControlValue(document.init,'certificadoNif');
		 	
  	if(!FormCheckGeneric(document.init,'nome_comprador','Nome do Comprador','nome_comprador'))
		return void(0);
	
	f = document.init.elements['tipo_documentoC'];
	if(!(GetControlValue(document.init,'certificadoTipo')=='R') || (GetControlValue(document.init,'certificadoTipo')=='R' && document.init.qualidRev[1].checked)){
		if(!FormCheckGeneric(document.init,'num_identificacaoC','N\372mero de Identifica\347\343o do Comprador','num_identificacaoC'))
			return void(0);
		
		if(!(f[0].checked) && !(f[1].checked) && !(f[2].checked)){
			alert("Por favor preencha o Documento de Identifica\347\343o do Comprador");
			return void(0);
		}
		if(f[2].checked){
			if(!FormCheckGeneric(document.init,'outroC','Documento de Identifica\347\343o do Comprador','outroC'))
			return void(0);
		}else{
			SetControlValue(document.init,'outroC','');
			if(f[1].checked && !document.init.elements['representadoC'].checked){
				alert("Ter\341 que indicar o representante da pessoal colectiva.");
				return void(0);
			}
		}
	}else if(GetControlValue(document.init,'certificadoTipo')=='R'){	//empresarios em nome individual
		 if((nifIndividual.charAt(0)=="1") || (nifIndividual.charAt(0)=="2")){
		 	if(!FormCheckGeneric(document.init,'num_identificacaoC','N\372mero de Identifica\347\343o do Comprador','num_identificacaoC'))
				return void(0);
			if(!(f[0].checked) && !(f[2].checked)){
				alert("Por favor preencha o Documento de Identifica\347\343o do Comprador");
				return void(0);
			}
			if(f[2].checked){
				if(!FormCheckGeneric(document.init,'outroC','Documento de Identifica\347\343o do Comprador','outroC'))
					return void(0);
			}
		 }
	}
	
	if(GetControlValue(document.init,'data_emissaoC')!=""){
		if(!VerifyDate(document.init,'data_emissaoC','Data de emiss\343o (Documento de Identifica\347\343o do Comprador)'))
	 		return void(0);
	}
	if(!FormCheckGeneric(document.init,'nif','Nif do Comprador','nif'))
		return void(0);
	
	if(GetControlValue(document.init,'certificadoTipo')=='R' && document.init.qualidRev[0].checked){
		if((nifIndividual.charAt(0)=="1") || (nifIndividual.charAt(0)=="2")){
			if(!ValidateTaxNumber(document.init,'nif','Comprador','S'))
				return void(0);
		}else{
			if(!ValidateTaxNumber(document.init,'nif','Comprador','C'))
				return void(0);
		}
	}else{
		if(f[0].checked){
			if(!ValidateTaxNumber(document.init,'nif','Comprador','S'))
				return void(0);
		}else if(f[1].checked){
			if(!ValidateTaxNumber(document.init,'nif','Comprador','C'))
				return void(0);
		}else{
			if(!ValidateTaxNumber(document.init,'nif','Comprador',''))
				return void(0);
		}
	}
	
	if(f[1].checked){
		if(GetControlValue(document.init,'certidao1')!="" || GetControlValue(document.init,'certidao2')!="" ||GetControlValue(document.init,'certidao3')!=""){
			if(!ValidateInput('integer',document.init,'certidao1','Certid\343o Online (parte 1)',4,4,0,false))
				return void(0);
			if(!ValidateInput('integer',document.init,'certidao2','Certid\343o Online (parte 2)',4,4,0,false))
				return void(0);
			if(!ValidateInput('integer',document.init,'certidao3','Certid\343o Online (parte 3)',4,4,0,false))
				return void(0);
		}
		if(GetControlValue(document.init,'data_emissaoC')!=""){
			alert("O campo Data de emiss\343o (Documento de Identifica\347\343o do Comprador) n\343o deve estar preenchido para Pessoa Colectiva.");
			return void(0);
		}
		if(GetControlValue(document.init,'entidade_emitenteC')!=""){
			alert("O campo Data de emiss\343o (Documento de Identifica\347\343o do Comprador) n\343o deve estar preenchido para Pessoa Colectiva.");
			return void(0);
		}
	}
	
	if(!FormCheckGeneric(document.init,'moradaC','Endere\347o do Comprador','moradaC'))
		return void(0);
	if(!FormCheckGeneric(document.init,'cp4C','C\363digo Postal do Comprador','cp4C') || !FormCheckGeneric(document.init,'cp3C','C\363digo Postal do Comprador','cp3C'))
		return void(0);
	if(!ValidateInput('integer',document.init,'cp4C','C\363digo Postal do Comprador',0,4,0,false))
		return void(0);
	if(!ValidateInput('integer',document.init,'cp3C','C\363digo Postal do Comprador',0,3,0,false))
		return void(0);
	if(GetControlValue(document.init,'localidadeC')==""){
		alert("O C\363digo Postal do Comprador \351 inv\341lido.");
		return void(0);
	}

	if(GetControlValue(document.init,'emailC')=="" && !document.init.elements['representadoC'].checked){
		alert("Por favor preencha o Email do Comprador");
		return void(0);
	}
	if(GetControlValue(document.init,'emailC')!=''){
	   if(!VerifyEmailAddress(document.init,'emailC','Email do Comprador'))
	   		return void(0);
	}

	if(GetControlValue(document.init,'telemovelC')!=""){
		if(!validateTel(document.init,'telemovelC')){
			alert("O campo 'Telem\363vel do Comprador' tem que come\347ar por 9.");
			SetControlFocus(document.init,'telemovelC');
			return void(0);
		}
		if(!ValidateInput('integer',document.init,'telemovelC','Telem\363vel do Comprador',9,9,0,false))
			return void(0);
	}

	//validacao do utilizador
	if(!document.init.elements['compradorU'].checked){	
		if(!FormCheckGeneric(document.init,'nome_utilizador','Nome do Utilizador do Ve\355culo','nome_utilizador'))
			return void(0);
		if(!FormCheckGeneric(document.init,'num_identificacaoU','N\372mero de Identifica\347\343o do Utilizador do Ve\355culo','num_identificacaoU'))
			return void(0);	
		g = document.init.elements['tipo_documentoU'];
		if(!(g[0].checked) && !(g[1].checked) && !(g[2].checked)){
			alert("Por favor preencha o Documento de Identifica\347\343o do Utilizador do Ve\355culo");
			return void(0);
		}
		if(g[2].checked){
			if(!FormCheckGeneric(document.init,'outroU','Documento de Identifica\347\343o do Utilizador do Ve\355culo','outroU'))
				return void(0);
		}else{
			SetControlValue(document.init,'outroU','');
		}
		if(g[1].checked){
			if(GetControlValue(document.init,'data_emissaoU')!=""){
				alert("O campo Data de emiss\343o (Documento de Identifica\347\343o do Utilizador) n\343o deve estar preenchido para Pessoa Colectiva.");
				return void(0);
			}
			if(GetControlValue(document.init,'entidade_emitenteU')!=""){
				alert("O campo Entidade Emissora (Documento de Identifica\347\343o do Utilizador) n\343o deve estar preenchido para Pessoa Colectiva.");
				return void(0);
			}
		}
		if(!FormCheckGeneric(document.init,'moradaU','Endere\347o do Utilizador do Ve\355culo','moradaU'))
			return void(0);
		if(!FormCheckGeneric(document.init,'cp4U','C\363digo Postal do Utilizador do Ve\355culo','cp4U') || !FormCheckGeneric(document.init,'cp3U','C\363digo Postal do Utilizador do Ve\355culo','cp3U'))
			return void(0);
		if(!(document.init.elements['cp4U'].value=="")){
			if(!ValidateInput('integer',document.init,'cp4U','C\363digo Postal do Utilizador do Ve\355culo',0,4,0,false))
				return void(0);
		}
		if(!(document.init.elements['cp3U'].value=="")){
			if(!ValidateInput('integer',document.init,'cp3U','C\363digo Postal do Utilizador do Ve\355culo',0,3,0,false))
				return void(0);
		}
		if(GetControlValue(document.init,'localidadeU')==""){
			alert("O C\363digo Postal do Utilizador do Ve\355culo \351 inv\341lido.");
			return void(0);
		}
	}
		
	//validacao do representante do comprador
	if(document.init.elements['representadoC'].checked){
		if(!FormCheckGeneric(document.init,'nome_representante','Nome do Representante do Comprador','nome_representante'))
			return void(0);
		if(!FormCheckGeneric(document.init,'num_identificacaoR','N\372mero de Identifica\347\343o do Representante do Comprador','num_identificacaoR'))
			return void(0);	
		h = document.init.elements['tipo_documentoR'];
		if(!(h[0].checked) && !(h[1].checked) && !(h[2].checked)){
			alert("Por favor preencha o Documento de Identifica\347\343o do Representante do Comprador");
			return void(0);
		}
		if(h[2].checked){
			if(!FormCheckGeneric(document.init,'outroR','Documento de Identifica\347\343o do Representante do Comprador','outroR'))
				return void(0);
		}else{
			SetControlValue(document.init,'outroR','');
		}
		
		if(GetControlValue(document.init,'data_emissaoRC')!=""){
			if(!VerifyDate(document.init,'data_emissaoRC','Data de emiss\343o (Documento de Identifica\347\343o do Representante do Comprador)'))
		 			return void(0);
		}
		
		/*if(!FormCheckGeneric(init,'data_emissaoRC','Data de emiss\343o (Documento de Identifica\347\343o do Representante do Comprador)','data_emissaoRC'))
			return void(0);
		if(!VerifyDate(init,'data_emissaoRC','Data de emiss\343o (Documento de Identifica\347\343o do Representante do Comprador)'))
	 			return void(0);
		if(!FormCheckGeneric(init,'entidade_emitenteRC','Entidade Emissora (Documento de Identifica\347\343o do Representante do Comprador)','entidade_emitenteRC'))
			return void(0);*/
		if(GetControlValue(document.init,'emailR')=="" && document.init.elements['representadoC'].checked){
			alert("Por favor preencha o Email do Representante do Comprador");
			return void(0);
		}
		if(GetControlValue(document.init,'emailR')!=''){
		   if(!VerifyEmailAddress(document.init,'emailR','Email do Representante do Comprador'))
		   		return void(0);
		}
		
		if(GetControlValue(document.init,'telemovelR')!=""){
			if(!validateTel(document.init,'telemovelR')){
				alert("O campo 'Telem\363vel do Representante' tem que come\347ar por 9.");
				SetControlFocus(document.init,'telemovelC');
				return void(0);
			}
			if(!ValidateInput('integer',document.init,'telemovelR','Telem\363vel do Representante',9,9,0,false))
				return void(0);
		}
		
		if((f[0].checked) && (h[0].checked) && GetControlValue(document.init,'num_identificacaoC')==GetControlValue(document.init,'num_identificacaoR')){
			alert("Os n\372meros dos Documentos de Identifica\347\343o do Comprador e do Representante do Comprador n\343o podem ser iguais.");
			SetControlFocus(document.init,'num_identificacaoR');
			return void(0);
		}
	}
	
	if(GetControlValue(document.init,'certificadoTipo')=='R' && document.init.qualidRev[1].checked){
	 	if(document.init.representadoC.checked && document.init.tipo_documentoR[2].checked && document.getElementById('outroR').value=="3"
	 		&& !document.init.confirmacaoRev.checked){
			alert("Por favor, para continuar, confirme que o ve\355culo se destina a revenda.");
			return void(0);
		}
	}
				  	
	return true;
} 

function representantePP1(c){
	
	if(GetControlValue(document.init,'certificadoTipo')=='R' && !c){
		if(!document.init.qualidRev[0].checked && !document.init.qualidRev[1].checked){
			SetControlValue(document.init,'qualidRev','CR');
			document.init.qualidRev[0].checked=true;
		}
		if(document.init.qualidRev[0].checked){
			preencheRev(document.forms.init, '1');
		}
	}
	else if(document.init.representadoC.checked){
		SetControlValue(document.init,"representadoCValue","Y");
		
		if(!(GetControlValue(document.init,'certificadoTipo')=='R')){
			if (GetControlValue(document.init,'certificadoNome')!=''){
				SetControlValue(document.init,'nome_representante',GetControlValue(document.init,'certificadoNome'));
				document.init.nome_representante.disabled=true;
				if(c) SetControlValue(document.init,'nome_comprador','');
			}
			if (GetControlValue(document.init,'emailR')==''){
				SetControlValue(document.init,'emailR',GetControlValue(document.init,'certificadoEmail'));
				//document.init.emailR.disabled=true;
				if(c) SetControlValue(document.init,'emailC','');
			}
			if (GetControlValue(document.init,'certificadoDocumento')!=''){
				SetControlValue(document.init,'num_identificacaoR',GetControlValue(document.init,'certificadoDocumento'));
				document.init.num_identificacaoR.disabled=true;
				if(GetControlValue(document.init,'certificadoTipo')=='C'){
					document.init.tipo_documentoR[0].checked=true;
					document.init.tipo_documentoR[1].disabled=true;
					document.init.tipo_documentoR[2].disabled=true;
				}else{
					document.init.tipo_documentoR[1].checked=true;
					document.init.tipo_documentoR[0].disabled=true;
					document.init.tipo_documentoR[2].disabled=true;
				}
				if(c) SetControlValue(document.init,'num_identificacaoC','');	
			}
		}else{
			document.init.nome_representante.disabled=false;document.init.num_identificacaoR.disabled=false;
			document.init.tipo_documentoR[0].checked=false;document.init.tipo_documentoR[1].checked=false;document.init.tipo_documentoR[2].checked=false;
			document.init.tipo_documentoR[0].disabled=false;document.init.tipo_documentoR[1].disabled=false;document.init.tipo_documentoR[2].disabled=false;
			SetControlValue(document.init,'outroR','');
			document.init.outroR.disabled=false;
		}	
			
		document.init.nome_comprador.disabled=false;
		document.init.emailC.disabled=false;
		document.init.num_identificacaoC.disabled=false;
		document.init.tipo_documentoC[0].disabled=false;
		document.init.tipo_documentoC[1].disabled=false;
		document.init.tipo_documentoC[2].disabled=false;
		document.init.outroC.disabled=false;
		
		showLayer('representante');
	}else{
		
		if(!(GetControlValue(document.forms.init,'certificadoTipo')=='R')){
			SetControlValue(document.init,'nome_comprador',GetControlValue(document.init,'certificadoNome'));
			if (GetControlValue(document.init,'emailC')=='')
				SetControlValue(document.init,'emailC',GetControlValue(document.init,'certificadoEmail'));
			SetControlValue(document.init,'num_identificacaoC',GetControlValue(document.init,'certificadoDocumento'));
			
			if(GetControlValue(document.init,'certificadoNome')!="") document.init.nome_comprador.disabled=true;
			if(GetControlValue(document.init,'certificadoEmail')!="") document.init.emailC.disabled=true;
			if(GetControlValue(document.init,'certificadoDocumento')!=""){
				document.init.num_identificacaoC.disabled=true;
				if(GetControlValue(document.init,'certificadoTipo')=='C'){
					document.init.outroC.disabled=true;
					document.init.tipo_documentoC[0].checked=true;
					document.init.tipo_documentoC[1].disabled=true;
					document.init.tipo_documentoC[2].disabled=true;
				}
			}
		}
		SetControlValue(document.init,"representadoCValue","N");
		hideLayer('representante');
	}
	
	if(c){
		document.init.tipo_documentoR[0].checked=false;document.init.tipo_documentoR[1].checked=false;document.init.tipo_documentoR[2].checked=false;
		document.init.tipo_documentoR[0].disabled=false;document.init.tipo_documentoR[1].disabled=false;document.init.tipo_documentoR[2].disabled=false;		
		document.init.nome_representante.disabled=false;
		document.init.emailR.disabled=false;
		document.init.num_identificacaoR.disabled=false;
		SetControlValue(document.init,'nome_representante','');
		SetControlValue(document.init,'emailR','');
		SetControlValue(document.init,'data_emissaoRC','');
		SetControlValue(document.init,'entidade_emitenteRC','');
		SetControlValue(document.init,'num_identificacaoR','');
		SetControlValue(document.init,'telemovelR','');
		SetControlValue(document.init,'outroR','');
	}
}

function utilizadorPP1(){
	if(document.forms.init.compradorU.checked){
		SetControlValue(document.init,"compradorUValue","Y");
		SetControlValue(document.init,"nome_utilizador","");
		SetControlValue(document.init,"num_identificacaoU","");
		document.init.tipo_documentoU[0].checked=false;
		document.init.tipo_documentoU[1].checked=false;
		document.init.tipo_documentoU[2].checked=false;
		SetControlValue(document.init,"outroU","");
		SetControlValue(document.init,"data_emissaoU","");
		SetControlValue(document.init,"entidade_emitenteU","");
		SetControlValue(document.init,"moradaU","");
		SetControlValue(document.init,"cp4U","");
		SetControlValue(document.init,"cp3U","");
		SetControlValue(document.init,"localidadeU","");
		
		hideLayer('condutor_habitual');
	}else{
		SetControlValue(document.init,"compradorUValue","N");
		showLayer('condutor_habitual');
	}
	
}

function changeMatriculaPP1(form){
	if(!ValidateInput('string',form,'matricula','Matr\355cula',0,8,0,false))
		return void(0);
	
	var regex = new RegExp("[a-zA-Z0-9]-");

	if(!regex.test(GetControlValue(form,'matricula'))){
		alert("Matr\355cula com formato incorrecto.");
		return(false);
	}
	
	
	SetControlValue(form,'marca','');
	SetControlValue(form,'quadro','');

	if(GetControlValue(form,'matricula')!='')
		submitFormPP1(form,'1');
	
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Pre Passo 2
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function submitFormPP2(form,flag){

	if(flag=="0"){
		if(!validateAllValuesPP2(form))
			return void(0);
	}

	SetControlValue(form,'flagSubmitPP2',flag);
	document.forms.init.action="PrePasso2.jsp";
	document.forms.init.submit();
}

function validateAllValuesPP2(init){
var f;
var h;
var h1;
var h2;
var h3;	

	/*
	if((GetControlValue(document.init,'certificadoTipo')=='R') && (GetControlValue(document.init,'qualidRev')=='VR')){
		if(!(document.init.ambosRev[0].checked || document.init.ambosRev[1].checked)){
			alert("Por favor indique se o Comprador tamb\351m \351 Revendedor.");
			return void(0);	
		}
	}*/
	//validacao do vendedor	
	var nifIndividual = new String();
	nifIndividual = GetControlValue(document.init,'certificadoNif');
	
  	if(!FormCheckGeneric(document.init,'nome_vendedor','Nome do Vendedor','nome_vendedor'))
		return void(0);
	f = document.init.elements['tipo_documentoV'];
	if(document.init.num_identificacaoV.disabled==false){
		if(!FormCheckGeneric(document.init,'num_identificacaoV','N\372mero de Identifica\347\343o do Vendedor','num_identificacaoV'))
				return void(0);
				
		if(GetControlValue(document.init,'certificadoTipo')=='R' && ((nifIndividual.charAt(0)=="1") || (nifIndividual.charAt(0)=="2"))){	//empresarios em nome individual
			if(!(f[0].checked) && !(f[2].checked)){
				alert("Por favor preencha o Documento de Identifica\347\343o do Vendedor");
				return void(0);
			}
			if(f[2].checked){
				if(!FormCheckGeneric(document.init,'outroV','Documento de Identifica\347\343o do Vendedor','outroV'))
				return void(0);
			}
		}else{
			if(!(f[0].checked) && !(f[1].checked) && !(f[2].checked)){
				alert("Por favor preencha o Documento de Identifica\347\343o do Vendedor");
				return void(0);
			}
			if(f[2].checked){
				if(!FormCheckGeneric(document.init,'outroV','Documento de Identifica\347\343o do Vendedor','outroV'))
				return void(0);
			}else{
				SetControlValue(document.init,'outroV','');
				if(f[1].checked && !document.init.elements['representado'].checked){
					alert("Ter\341 que indicar o representante da pessoa colectiva.");
					return void(0);
				}
			}
		} 
	}	
	
	if(GetControlValue(document.init,'data_emissaoV')!=""){
		if(!VerifyDate(document.init,'data_emissaoV','Data de emiss\343o (Documento de Identifica\347\343o do Vendedor)'))
	 			return void(0);
	}
	
	if(!FormCheckGeneric(document.init,'nif','Nif do Vendedor','nif'))
		return void(0);
	
	if(GetControlValue(document.init,'certificadoTipo')=='R' && GetControlValue(document.init,'qualidRev')=='VR'){
		if((nifIndividual.charAt(0)=="1") || (nifIndividual.charAt(0)=="2")){
			if(!ValidateTaxNumber(document.init,'nif','Vendedor','S'))
				return void(0);
		}else{
			if(!ValidateTaxNumber(document.init,'nif','Vendedor','C'))
				return void(0);
		}
	}else{
		if(f[0].checked){
			if(!ValidateTaxNumber(document.init,'nif','Vendedor','S'))
				return void(0);
		}else if(f[1].checked){
			if(!ValidateTaxNumber(document.init,'nif','Vendedor','C'))
				return void(0);
		}else{
			if(!ValidateTaxNumber(document.init,'nif','Vendedor',''))
				return void(0);
		}
	}
	
	if(GetControlValue(document.init,'nifComprador')==GetControlValue(document.init,'nif')){
		if(f[0].checked || f[2].checked){
			alert("O NIF do Comprador e do Vendedor n\343o devem ser iguais.");
		}else if(f[1].checked){
			alert("O NIPC do Comprador e do Vendedor n\343o devem ser iguais.");
		}
		return void(0);
	}
	
	if(f[1].checked){
		if(GetControlValue(document.init,'certidao1V')!="" || GetControlValue(document.init,'certidao2V')!="" ||GetControlValue(document.init,'certidao3V')!=""){
			if(!ValidateInput('integer',document.init,'certidao1V','Certid\343o Online (parte 1)',4,4,0,false))
				return void(0);
			if(!ValidateInput('integer',document.init,'certidao2V','Certid\343o Online (parte 2)',4,4,0,false))
				return void(0);
			if(!ValidateInput('integer',document.init,'certidao3V','Certid\343o Online (parte 3)',4,4,0,false))
				return void(0);
		}
		if(GetControlValue(document.init,'data_emissaoV')!=""){
			alert("O campo Data de emiss\343o (Documento de Identifica\347\343o do Vendedor) n\343o deve estar preenchido para Pessoa Colectiva.");
			return void(0);
		}
		if(GetControlValue(document.init,'entidade_emitenteV')!=""){
			alert("O campo Data de emiss\343o (Documento de Identifica\347\343o do Vendedor) n\343o deve estar preenchido para Pessoa Colectiva.");
			return void(0);
		}
	}

	if(!FormCheckGeneric(document.init,'moradaV','Endere\347o do Vendedor','moradaV'))
		return void(0);
	if(!FormCheckGeneric(document.init,'cp4V','C\363digo Postal do Vendedor','cp4V') || !FormCheckGeneric(document.init,'cp3V','C\363digo Postal do Vendedor','cp3V'))
		return void(0);
	if(!ValidateInput('integer',document.init,'cp4V','C\363digo Postal do Vendedor',0,4,0,false))
		return void(0);
	if(!ValidateInput('integer',document.init,'cp3V','C\363digo Postal do Vendedor',0,3,0,false))
		return void(0);
	if(GetControlValue(document.init,'localidadeV')==""){
		alert("O C\363digo Postal do Vendedor \351 inv\341lido.");
		return void(0);
	}

	if(document.init.elements['emailV'].value=="" && document.init.elements['aprovacaoOnlineV'].checked && !document.init.elements['representado'].checked){
		alert("Por favor preencha o Email do Vendedor");
		return void(0);
	}
	if(GetControlValue(document.init,'emailV')!=''){
	   if(!VerifyEmailAddress(document.init,'emailV','Email do Vendedor'))
	   		return void(0);
	}

	if(GetControlValue(document.init,'telemovelV')!=""){
		if(!validateTel(document.init,'telemovelV')){
			alert("O campo 'Telem\363vel do Vendedor' tem que come\347ar por 9.");
			SetControlFocus(document.init,'telemovelV');
			return void(0);
		}
		if(!ValidateInput('integer',document.init,'telemovelV','Telem\363vel do Vendedor',9,9,0,false))
			return void(0);
	}
	
	//validacao do representante do vendedor
	if(document.init.elements['representado'].checked){
		if(!FormCheckGeneric(document.init,'nome_representante','Nome do Representante do Vendedor','nome_representante'))
			return void(0);
		if(!FormCheckGeneric(document.init,'num_identificacaoR','N\372mero de Identifica\347\343o do Representante do Vendedor','num_identificacaoR'))
			return void(0);	
		h = document.init.elements['tipo_documentoR'];
		if(!(h[0].checked) && !(h[1].checked) && !(h[2].checked)){
			alert("Por favor preencha o Documento de Identifica\347\343o do Representante do Vendedor");
			return void(0);
		}
		if(h[2].checked){
			if(!FormCheckGeneric(document.init,'outroR','Documento de Identifica\347\343o do Representante do Vendedor','outroR'))
				return void(0);
		}else{
			SetControlValue(document.init,'outroR','');
		}
		
		if(GetControlValue(document.init,'docRepComprador')==GetControlValue(document.init,'num_identificacaoR')){
			if(GetControlValue(document.init,'certificadoTipo')=='R'){
				alert("Os N\372meros de Identifica\347\343o dos Revendedores n\343o devem ser iguais.");
				return void(0);
			}
		}		
		
		if(GetControlValue(document.init,'data_emissaoRV')!=""){
			if(!VerifyDate(document.init,'data_emissaoRV','Data de emiss\343o (Documento de Identifica\347\343o do Representante do Vendedor)'))
	 			return void(0);
	 	}
		if(document.init.elements['emailR'].value=="" && document.init.elements['aprovacaoOnlineV'].checked && document.init.elements['representado'].checked){
			alert("Por favor preencha o Email do Representante do Vendedor");
			return void(0);
		}
		if((GetControlValue(document.init,'certificadoTipo')=='R') && (GetControlValue(document.init,'qualidRev')=='VR')){
			if(!FormCheckGeneric(document.init,'emailR','Email do Representante do Vendedor','emailR'))
				return void(0);
		}
		if(GetControlValue(document.init,'emailR')!=''){
		   if(!VerifyEmailAddress(document.init,'emailR','Email do Representante do Vendedor'))
		   		return void(0);
		}

		if(GetControlValue(document.init,'telemovelR')!=""){
			if(!validateTel(document.init,'telemovelR')){
				alert("O campo 'Telem\363vel do Representante' tem que come\347ar por 9.");
				SetControlFocus(document.init,'telemovelR');
				return void(0);
			}
			if(!ValidateInput('integer',document.init,'telemovelR','Telem\363vel do Representante',9,9,0,false))
				return void(0);
		}
		
		if((f[0].checked) && (h[0].checked) && GetControlValue(document.init,'num_identificacaoV')==GetControlValue(document.init,'num_identificacaoR')){
			alert("Os n\372meros dos Documentos de Identifica\347\343o do Vendedor e do Representante do Vendedor n\343o podem ser iguais.");
			SetControlFocus(document.init,'num_identificacaoR');
			return void(0);
		}
		if((f[2].checked) && (h[2].checked) && GetControlValue(document.init,'outroR')==GetControlValue(document.init,'outroV') && GetControlValue(document.init,'num_identificacaoV')==GetControlValue(document.init,'num_identificacaoR')){
			alert("Os n\372meros dos Documentos de Identifica\347\343o do Vendedor e do Representante do Vendedor n\343o podem ser iguais.");
			SetControlFocus(document.init,'num_identificacaoR');
			return void(0);
		}
	}
	
	//validacao da aprovacao Online
	if (GetControlValue(document.init,'qualidRev')!="VR"){
		h = document.init.elements['aprovacaoOnline'];
		if(!(h[0].checked) && !(h[1].checked)){
			alert("Por favor indique como pretende realizar a aprova\347\343o do pedido");
			return void(0);
		}
		
		if(h[1].checked){
			h1 = document.init.elements['tipoR'];
			h2 = document.init.elements['tipo_documentoV'];
			h3 = document.init.elements['tipo_documentoR'];
			//h4 = document.init.elements['outroR'];
	
			if(!h1[0].checked && !h1[1].checked && !h1[2].checked && !h1[3].checked && !h1[4].checked){
				alert("Por favor indique a qualidade do representante para aprova\347\343o Online");
				return void(0);			
			}
			
			if(document.init.elements['representado'].checked){
				if(h1[0].checked && !h3[0].checked){
					alert("Para solicitar a aprova\347\343o online pelo vendedor este ter\341 que ser identificado pelo N\372mero de Bilhete de Identidade");
					return void(0);
				}
				
				if((h1[1].checked || h1[2].checked || h1[3].checked) && !h3[1].checked){
					alert("Para solicitar a aprova\347\343o online pelo vendedor este ter\341 que ser identificado pelo N\372mero de C\351dula Profissional");
					return void(0);
				}
				
				if(h1[4].checked && (!h3[2].checked || (h3[2].checked && (GetControlValue(document.init,'outroR')!="3")))){
					alert("Para solicitar a aprova\347\343o online pelo vendedor este ter\341 que ser identificado pelo n\372mero de Identifica\347\343o do Revendedor");
					return void(0);
				}
			}else{
				if(!h2[0].checked){
					alert("Para solicitar a aprova\347\343o online pelo vendedor este ter\341 que ser identificado pelo N\372mero de Bilhete de Identidade");
					return void(0);
				}
			}
		}
	}
	
	return true;
}

function representantePP2(){

	document.init.tipoR[0].checked=false;
	document.init.tipoR[1].checked=false;
	document.init.tipoR[2].checked=false;
	document.init.tipoR[3].checked=false;
	document.init.tipoR[4].checked=false;

	if(document.forms.init.representado.checked){
		SetControlValue(document.init,"representadoVValue","Y");
		showLayer('representante');
		showLayer('tipoRep');
		if(document.init.aprovacaoOnline[1].checked){
			document.init.tipoR[0].disabled=false;
			document.init.tipoR[1].disabled=false;
			document.init.tipoR[2].disabled=false;
			document.init.tipoR[3].disabled=false;
			if(document.init.certificadoTipo.value != 'R') {
				document.init.tipoR[4].disabled=false;
			}
			showLayer('tipoRep');
		}else
			hideLayer('tipoRep');
	}else{
		SetControlValue(document.init,"nome_representante","");
		SetControlValue(document.init,"num_identificacaoR","");
		document.init.tipo_documentoR[0].checked=false;
		document.init.tipo_documentoR[1].checked=false;
		document.init.tipo_documentoR[2].checked=false;
		SetControlValue(document.init,"outroR","");
		SetControlValue(document.init,"data_emissaoRV","");
		SetControlValue(document.init,"entidade_emitenteRV","");
		SetControlValue(document.init,"emailR","");
		SetControlValue(document.init,"telemovelR","");
		SetControlValue(document.init,"representadoVValue","N");
		hideLayer('representante');

		if(document.init.aprovacaoOnline[1].checked){
			document.init.tipoR[0].checked=true;
			document.init.tipoR[0].disabled=false;
			document.init.tipoR[1].disabled=true;
			document.init.tipoR[2].disabled=true;
			document.init.tipoR[3].disabled=true;
			document.init.tipoR[4].disabled=true;
			showLayer('tipoRep');
		}else
			hideLayer('tipoRep');

	}
}

function aprovacaoRPP2(){

	document.init.tipoR[0].checked=false;
	document.init.tipoR[1].checked=false;
	document.init.tipoR[2].checked=false;
	document.init.tipoR[3].checked=false;
	document.init.tipoR[4].checked=false;

	if(document.init.aprovacaoOnline[1].checked){
		if(!document.forms.init.representado.checked){
			document.init.tipoR[0].checked=true;
			document.init.tipoR[1].disabled=true;
			document.init.tipoR[2].disabled=true;
			document.init.tipoR[3].disabled=true;
			document.init.tipoR[4].disabled=true;
		}else{
			document.init.tipoR[0].disabled=false;
			document.init.tipoR[1].disabled=false;
			document.init.tipoR[2].disabled=false;
			document.init.tipoR[3].disabled=false;
			if(document.init.certificadoTipo.value != 'R') {
				document.init.tipoR[4].disabled=false;
			}
//			document.init.tipoR[4].disabled=false;
		}
		showLayer('tipoRep');
	}else{
		hideLayer('tipoRep');
	}
}

function CertidaoC(){

	if(document.init.tipo_documentoC[1].checked){
		showLayer('certidaoOnline');
		copiaNIF('C');
	}else{
		SetControlValue(document.init,"certidao1","");
		SetControlValue(document.init,"certidao2","");
		SetControlValue(document.init,"certidao3","");
		hideLayer('certidaoOnline');
	}
}

function CertidaoV(){

	if(document.init.tipo_documentoV[1].checked){
		showLayer('certidaoOnline');
		copiaNIF('V');
	}else{
		SetControlValue(document.init,"certidao1V","");
		SetControlValue(document.init,"certidao2V","");
		SetControlValue(document.init,"certidao3V","");
		hideLayer('certidaoOnline');
	}
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Pre Passo 3
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function submitFormPP3(flag){

	if(flag=="0"){
		alert("Para o tipo de neg\363cio indicado \351 necess\341rio o upload de documenta\347\343o.");
		return void(0);
	}

	document.forms.init.action="PrePasso4.jsp";
	document.forms.init.submit();

}

////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Aprovaçao Pedido
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function aprovaPedido(){
	if(!document.forms.init.aprova.checked){
		alert("Indique se confirma os dados e autoriza a transmiss\343o de propriedade do ve\355culo.");
		return void(0);
	}

	document.forms.init.action="pedidosDetalhe.jsp";
	document.forms.init.submit();

}

function preencheRev(init, flag){
var nifIndividual = new String();
	
	if(document.init.qualidRev[0].checked){			//O revendedor é parte compradora
		if(GetControlValue(document.init,'nome_comprador')==""){
			SetControlValue(document.init,'nome_comprador',GetControlValue(document.init,'certificadoNomeEmpresa'));
		}
		nifIndividual = GetControlValue(document.init,'certificadoNif'); 
		if(nifIndividual.charAt(0) != "1" && nifIndividual.charAt(0)!="2"){
			SetControlValue(document.init,'num_identificacaoC',GetControlValue(document.init,'certificadoNif'));
			//document.init.nome_comprador.disabled=true;
			document.init.num_identificacaoC.disabled=true;
			document.init.tipo_documentoC[1].checked=true;document.init.tipo_documentoC[1].disabled=false;
			document.init.tipo_documentoC[0].disabled=true;document.init.tipo_documentoC[2].disabled=true;
			showLayer('certidaoOnline');
			document.init.outroC.disabled=true;
		}else{
			document.init.tipo_documentoC[1].checked=false;document.init.tipo_documentoC[1].disabled=true;
		}		
				
		SetControlValue(document.init,'nif',GetControlValue(document.init,'certificadoNif'));
		document.init.nif.disabled=true;
		if(GetControlValue(document.init,'moradaC')==""){
			SetControlValue(document.init,'moradaC',GetControlValue(document.init,'certificadoMorada'));
		}
		//document.init.moradaC.disabled=true;
		if(GetControlValue(document.init,'cp4C')==""){
			SetControlValue(document.init,'cp4C',GetControlValue(document.init,'certificadoCP4'));
		}
		//document.init.cp4C.disabled=true;
		if(GetControlValue(document.init,'cp3C')==""){
			SetControlValue(document.init,'cp3C',GetControlValue(document.init,'certificadoCP3'));
		}
		//document.init.cp3C.disabled=true;
		if(GetControlValue(document.init,'localidadeC')==""){
			SetControlValue(document.init,'localidadeC',GetControlValue(document.init,'certificadoLocalidade'));
		}
		//document.init.localidadeC.disabled=true;
		
		SetControlValue(document.init,'nome_representante',GetControlValue(document.init,'certificadoNome'));
		document.init.nome_representante.disabled=true;
		SetControlValue(document.init,'num_identificacaoR',GetControlValue(document.init,'certificadoDocumento'));
		document.init.num_identificacaoR.disabled=true;		
		SetControlValue(document.init,'outroR','3');
		document.init.outroR.disabled=true;
		document.init.tipo_documentoR[2].checked=true;
		document.init.tipo_documentoR[0].disabled=true;document.init.tipo_documentoR[1].disabled=true;	
		if(GetControlValue(document.init,'emailR')==""){
				SetControlValue(document.init,'emailR',GetControlValue(document.init,'emailR'));
		}
			
		document.init.representadoC.checked=true;document.init.representadoC.disabled=true;
		showLayer('representante');
		showLayer('ambosRevendedores');
		hideLayer('utilizador_CompRev');
		document.init.compradorU.checked=true;
		hideLayer('condutor_habitual');
		hideLayer('dataEmissao_Rev');
		if(flag=="0"){
			if(document.getElementById('msgErroTop')!=null){
				hideLayer('msgErroTop');
			}
		}
		if((!document.init.ambosRev[0].checked && !document.init.ambosRev[1].checked) || document.init.ambosRev[0].checked){
			hideLayer('dadosComprador');
			if(document.init.ambosRev[0].checked){
				showLayer('msgErro');
			}
		}		
	}else if(document.init.qualidRev[1].checked){	//O revendedor é parte vendedora
		
		if(flag=="0"){ //alteração do radioButton 
			SetControlValue(document.init,'nome_comprador','');SetControlValue(document.init,'emailC','');
			SetControlValue(document.init,'num_identificacaoC','');
			SetControlValue(document.init,'nif','');SetControlValue(document.init,'moradaC','');
			SetControlValue(document.init,'cp4C','');SetControlValue(document.init,'cp3C','');
			SetControlValue(document.init,'localidadeC','');
			
			SetControlValue(document.init,'nome_representante','');SetControlValue(document.init,'emailR','');
			SetControlValue(document.init,'num_identificacaoR','');
		}
		document.init.nome_comprador.disabled=false;document.init.emailC.disabled=false;
		document.init.num_identificacaoC.disabled=false;
		document.init.tipo_documentoC[0].checked=false;document.init.tipo_documentoC[1].checked=false;document.init.tipo_documentoC[2].checked=false;
		document.init.tipo_documentoC[0].disabled=false;document.init.tipo_documentoC[1].disabled=false;document.init.tipo_documentoC[2].disabled=false;
		hideLayer('certidaoOnline');
		document.init.outroC.disabled=false;
		document.init.nif.disabled=false;document.init.moradaC.disabled=false;
		document.init.localidadeC.disabled=false;
		document.init.representadoC.checked=false;document.init.representadoC.disabled=false;
		
		SetControlValue(document.init,"representadoCValue","N");
		hideLayer('representante');
		hideLayer('ambosRevendedores');
		showLayer('utilizador_CompRev');
		showLayer('dataEmissao_Rev');
		showLayer('dadosComprador');
		hideLayer('msgErro');
		if(document.getElementById('msgErroTop')!=null){
			hideLayer('msgErroTop');
		}
	}
}

function revendedorVend(){
var nifIndividual = new String();

	if(GetControlValue(document.init,'certificadoTipo')=='R'){
		if(GetControlValue(document.init,'qualidRev')=='VR'){
			
			if(GetControlValue(document.init,'nome_vendedor')==""){
				SetControlValue(document.init,'nome_vendedor',GetControlValue(document.init,'certificadoNomeEmpresa'));
			}
			//document.init.nome_vendedor.disabled=true;
			nifIndividual = GetControlValue(document.init,'certificadoNif'); 
			if(nifIndividual.charAt(0) != "1" && nifIndividual.charAt(0)!="2"){
				SetControlValue(document.init,'num_identificacaoV',GetControlValue(document.init,'certificadoNif'));
				document.init.num_identificacaoV.disabled=true;
				document.init.outroV.disabled=true;
				document.init.tipo_documentoV[0].checked=false;document.init.tipo_documentoV[0].disabled=true;
				document.init.tipo_documentoV[1].checked=true;document.init.tipo_documentoV[1].disabled=false;
				document.init.tipo_documentoV[2].checked=false;document.init.tipo_documentoV[2].disabled=true;
				showLayer('certidaoOnline');
			}else{
				document.init.tipo_documentoV[1].checked=false;document.init.tipo_documentoV[1].disabled=true;
			}
			
			SetControlValue(document.init,'nif',GetControlValue(document.init,'certificadoNif'));
			document.init.nif.disabled=true;
			if(GetControlValue(document.init,'moradaV')==""){
				SetControlValue(document.init,'moradaV',GetControlValue(document.init,'certificadoMorada'));
			}
			//document.init.moradaV.disabled=true;
			if(GetControlValue(document.init,'cp4V')==""){
				SetControlValue(document.init,'cp4V',GetControlValue(document.init,'certificadoCP4'));
			}
			document.init.cp4V.disabled=false;
			if (GetControlValue(document.init,'cp3V')==""){
				SetControlValue(document.init,'cp3V',GetControlValue(document.init,'certificadoCP3'));
			}
			document.init.cp3V.disabled=false;
			if (GetControlValue(document.init,'localidadeV')==""){
				SetControlValue(document.init,'localidadeV',GetControlValue(document.init,'certificadoLocalidade'));
			}
			//document.init.localidadeV.disabled=true;
			
			SetControlValue(document.init,'nome_representante',GetControlValue(document.init,'certificadoNome'));
			document.init.nome_representante.disabled=true;
			SetControlValue(document.init,'num_identificacaoR',GetControlValue(document.init,'certificadoDocumento'));
			document.init.num_identificacaoR.disabled=true;	
			document.init.tipo_documentoR[0].checked=false;document.init.tipo_documentoR[0].disabled=true;
			document.init.tipo_documentoR[1].checked=false;document.init.tipo_documentoR[1].disabled=true;	
			document.init.tipo_documentoR[2].checked=true;
			SetControlValue(document.init,'outroR','3');
			document.init.outroR.disabled=true;
			if(GetControlValue(document.init,'emailR')==""){
				SetControlValue(document.init,'emailR',GetControlValue(document.init,'certificadoEmail'));
			}
			
			SetControlValue(document.init,"representadoVValue","Y");
			document.init.representado.checked=true;document.init.representado.disabled=true;
			showLayer('representante');
			hideLayer('validacao');
			hideLayer('dataEmissao_Rev');
		}
		else if(GetControlValue(document.init,'qualidRev')=='CR'){
			showLayer('validacao');
			showLayer('dataEmissao_Rev');
		}
			
		document.init.repAmbos.checked = false;
		document.init.repAmbos.disabled = true;
	}
}

function copiaRepresentante(){
	if(document.init.repAmbos.checked){
		if (GetControlValue(document.init,'certificadoNome')!=''){
			SetControlValue(document.init,'nome_representante',GetControlValue(document.init,'certificadoNome'));
			//document.init.nome_representante.disabled=true;
		}
		if (GetControlValue(document.init,'emailR')==''){
			SetControlValue(document.init,'emailR',GetControlValue(document.init,'certificadoEmail'));
		}
		if (GetControlValue(document.init,'certificadoDocumento')!=''){
			SetControlValue(document.init,'num_identificacaoR',GetControlValue(document.init,'certificadoDocumento'));
			//document.init.num_identificacaoR.disabled=true;
		
			if(GetControlValue(document.init,'certificadoTipo')=='C'){
				document.init.tipo_documentoR[0].checked=true;
				//document.init.tipo_documentoR[1].disabled=true;
			}else{
				document.init.tipo_documentoR[1].checked=true;
				//document.init.tipo_documentoR[0].disabled=true;
			}
		}
		SetControlValue(document.init,'telemovelR',GetControlValue(document.init,'copiaTelefone'));
		SetControlValue(document.init,'data_emissaoRV',GetControlValue(document.init,'copiaDataEmissao'));
		SetControlValue(document.init,'entidade_emitenteRV',GetControlValue(document.init,'copiaEntidade'));
	}
}

function checkboxRev(){
	if(document.init.tipo_documentoR[2].checked && document.getElementById('outroR').value=="3"){
		showLayer('divConfirmacaoRev');
	}else{
		hideLayer('divConfirmacaoRev');
	}
}