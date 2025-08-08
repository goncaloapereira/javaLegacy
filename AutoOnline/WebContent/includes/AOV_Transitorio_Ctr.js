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
//	Funções de Regime Transitório	
////////////////////////////////////////////////////////////////////////////////////////////////

function preencheReq(init,PP,flag){
var nifIndividual = new String();
nifIndividual = GetControlValue(document.init,'certificadoNif'); 		
		
	if(PP=="1"){ 		////RTPrePasso1  
		if(!document.init.qualidRequerente[0].checked && !document.init.qualidRequerente[1].checked){
			SetControlValue(document.init,'qualidRequerente','C');
			document.init.qualidRequerente[0].checked=true;
		}
		//if(GetControlValue(init,'certificadoTipo')=='R' || (GetControlValue(init,'certificadoTipo')=='C' && !document.forms.init.representadoC.checked)){
		if((GetControlValue(document.init,'certificadoTipo')=='C' && !document.forms.init.representadoC.checked)){
		 	////tipo certificado: cidad\343o sem representante
			document.init.tipo_documentoR[0].checked=false;document.init.tipo_documentoR[0].disabled=false;
			document.init.tipo_documentoR[1].checked=false;document.init.tipo_documentoR[1].disabled=false;	
			SetControlValue(document.init,'nome_representante','');document.init.nome_representante.disabled=false;
			SetControlValue(document.init,'emailR','');document.init.emailR.disabled=false;
			SetControlValue(document.init,'num_identificacaoR','');document.init.num_identificacaoR.disabled=false;
			SetControlValue(document.init,'data_emissaoRC','');
			SetControlValue(document.init,'entidade_emitenteRC','');
			SetControlValue(document.init,'telemovelR','');
						
			if(document.init.qualidRequerente[0].checked){ 		////tipo requerente: comprador
				SetControlValue(document.init,'nome_comprador',GetControlValue(document.init,'certificadoNome'));
				if (GetControlValue(document.init,'emailC')==""){
					SetControlValue(document.init,'emailC',GetControlValue(document.init,'certificadoEmail'));
					//document.init.emailC.disabled=true;
				}
				SetControlValue(document.init,'num_identificacaoC',GetControlValue(document.init,'certificadoDocumento'));
				if(GetControlValue(document.init,'certificadoNome')!="") document.init.nome_comprador.disabled=true;
				if(GetControlValue(document.init,'certificadoDocumento')!=""){
					document.init.num_identificacaoC.disabled=true;
					document.init.outroC.disabled=true;
					document.init.tipo_documentoC[0].checked=true;
					document.init.tipo_documentoC[1].disabled=true;
					document.init.tipo_documentoC[2].disabled=true;
				}
				if (GetControlValue(document.init,'nif')=="")
					SetControlValue(document.init,'nif',GetControlValue(document.init,'certificadoNif'));
				if (GetControlValue(document.init,'moradaC')=="")
					SetControlValue(document.init,'moradaC',GetControlValue(document.init,'certificadoMorada'));
				if (GetControlValue(document.init,'cp4C')=="")
					SetControlValue(document.init,'cp4C',GetControlValue(document.init,'certificadoCP4'));
				if (GetControlValue(document.init,'cp3C')=="")
					SetControlValue(document.init,'cp3C',GetControlValue(document.init,'certificadoCP3'));
				if (GetControlValue(document.init,'localidadeC')=="")
					SetControlValue(document.init,'localidadeC',GetControlValue(document.init,'certificadoLocalidade'));
			}
			else if(document.init.qualidRequerente[1].checked){		////tipo requerente: vendedor
				if(flag=="1"){
					SetControlValue(document.init,'nome_comprador','');SetControlValue(document.init,'emailC','');
					SetControlValue(document.init,'num_identificacaoC','');SetControlValue(document.init,'nif','');
					SetControlValue(document.init,'moradaC','');SetControlValue(document.init,'cp4C','');
					SetControlValue(document.init,'cp3C','');SetControlValue(document.init,'localidadeC','');
					document.init.tipo_documentoC[0].checked=false;
					document.init.nome_comprador.disabled=false;
					document.init.emailC.disabled=false;
					document.init.num_identificacaoC.disabled=false;
					document.init.tipo_documentoC[1].disabled=false;document.init.tipo_documentoC[2].disabled=false;
					document.init.outroC.disabled=false;
				}
			}
			document.init.representadoC.checked=false;document.init.representadoC.disabled=true;
			hideLayer('representante');
		}
		else{ 	////tipo certificado: revendedor, solicitador, advogado, notário ou cidad\343o representante
			if(document.init.qualidRequerente[0].checked){ 		////tipo requerente: comprador
				SetControlValue(document.init,"representadoCValue","Y");
			
				if((GetControlValue(document.init,'certificadoTipo')=='R')){
					if(GetControlValue(document.init,'nome_comprador')==""){
						SetControlValue(document.init,'nome_comprador',GetControlValue(document.init,'certificadoNomeEmpresa'));
					}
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
					if(GetControlValue(document.init,'cp3C')==""){
						SetControlValue(document.init,'cp3C',GetControlValue(document.init,'certificadoCP3'));
					}
					if(GetControlValue(document.init,'localidadeC')==""){
						SetControlValue(document.init,'localidadeC',GetControlValue(document.init,'certificadoLocalidade'));
					}
					//document.init.localidadeC.disabled=true;
					
					hideLayer('dataEmissao_Rev');
				}
				else{
					document.init.nome_comprador.disabled=false;
					document.init.num_identificacaoC.disabled=false;
					document.init.tipo_documentoC[0].disabled=false;
					document.init.tipo_documentoC[1].disabled=false;
					document.init.tipo_documentoC[2].disabled=false;
					document.init.outroC.disabled=false;
				}
				
				SetControlValue(document.init,'nome_representante',GetControlValue(document.init,'certificadoNome'));document.init.nome_representante.disabled=true;
				//if (GetControlValue(document.init,'certificadoEmail')!=''){
				if (GetControlValue(document.init,'emailR')==''){
					SetControlValue(document.init,'emailR',GetControlValue(document.init,'certificadoEmail'));
				}
				if (GetControlValue(document.init,'certificadoDocumento')!=''){
					SetControlValue(document.init,'num_identificacaoR',GetControlValue(document.init,'certificadoDocumento'));
					document.init.num_identificacaoR.disabled=true;
					if(GetControlValue(document.init,'certificadoTipo')=='C'){
						document.init.tipo_documentoR[0].checked=true;
						document.init.tipo_documentoR[1].disabled=true;
						document.init.tipo_documentoR[2].disabled=true;
						document.init.outroR.disabled=true;
						document.init.representadoC.checked=true;document.init.representadoC.disabled=false;
					}else{
						if((GetControlValue(document.init,'certificadoTipo')=='R')){
							document.init.tipo_documentoR[2].checked=true;
							document.init.tipo_documentoR[0].disabled=true;
							document.init.tipo_documentoR[1].disabled=true;
							SetControlValue(document.init,'outroR','3');
							document.init.outroR.disabled=true;
						}
						else{
							document.init.tipo_documentoR[1].checked=true;
							document.init.tipo_documentoR[0].disabled=true;
							document.init.tipo_documentoR[2].disabled=true;
							document.init.outroR.disabled=true;
						}
						document.init.representadoC.checked=true;document.init.representadoC.disabled=true;
					}
				}
				
				document.init.emailC.disabled=false;
								
				showLayer('representante');
			}
			else if(document.init.qualidRequerente[1].checked){		////tipo requerente: vendedor
				
				if((GetControlValue(document.init,'certificadoTipo')=='R') && flag==("1")){
					SetControlValue(document.init,'nome_comprador','');
					SetControlValue(document.init,'num_identificacaoC','');
					document.init.nome_comprador.disabled=false;
					document.init.num_identificacaoC.disabled=false;
					document.init.tipo_documentoC[0].checked=false;document.init.tipo_documentoC[1].checked=false;document.init.tipo_documentoC[2].checked=false;
					document.init.tipo_documentoC[0].disabled=false;document.init.tipo_documentoC[1].disabled=false;document.init.tipo_documentoC[2].disabled=false;
					document.init.outroC.disabled=false;
					SetControlValue(document.init,'nif','');
					document.init.nif.disabled=false;
					SetControlValue(document.init,'moradaC','');
					document.init.moradaC.disabled=false;
					SetControlValue(document.init,'cp4C','');
					SetControlValue(document.init,'cp3C','');
					SetControlValue(document.init,'localidadeC','');
					document.init.localidadeC.disabled=false;
				}				
				
				document.init.tipo_documentoR[0].checked=false;document.init.tipo_documentoR[0].disabled=false;
				document.init.tipo_documentoR[1].checked=false;document.init.tipo_documentoR[1].disabled=false;	
				SetControlValue(document.init,'nome_representante','');document.init.nome_representante.disabled=false;
				SetControlValue(document.init,'emailR','');document.init.emailR.disabled=false;
				SetControlValue(document.init,'num_identificacaoR','');document.init.num_identificacaoR.disabled=false;
				SetControlValue(document.init,'data_emissaoRC','');
				SetControlValue(document.init,'entidade_emitenteRC','');
				SetControlValue(document.init,'telemovelR','');
				document.init.representadoC.checked=false;document.init.representadoC.disabled=true;
				hideLayer('representante');
				showLayer('dataEmissao_Rev');
			}
		}
	}
	else if(PP=="2"){ 		////RTPrePasso2 
		if(GetControlValue(document.init,'qualidRequerente')=='V'){
			//if(GetControlValue(init,'certificadoTipo')=='R' || GetControlValue(init,'certificadoTipo')=='C'){
			if(GetControlValue(document.init,'certificadoTipo')=='C'){
		 		////tipo certificado: cidadão
				document.init.tipo_documentoR[0].checked=false;document.init.tipo_documentoR[0].disabled=false;
				document.init.tipo_documentoR[1].checked=false;document.init.tipo_documentoR[1].disabled=false;	
				SetControlValue(document.init,'nome_representante','');document.init.nome_representante.disabled=false;
				SetControlValue(document.init,'emailR','');document.init.emailR.disabled=false;
				SetControlValue(document.init,'num_identificacaoR','');document.init.num_identificacaoR.disabled=false;
				SetControlValue(document.init,'data_emissaoRV','');
				SetControlValue(document.init,'entidade_emitenteRV','');
				SetControlValue(document.init,'telemovelR','');
				
				SetControlValue(document.init,'nome_vendedor',GetControlValue(document.init,'certificadoNome'));
				if (GetControlValue(document.init,'certificadoEmail')!=""){
					SetControlValue(document.init,'emailV',GetControlValue(document.init,'certificadoEmail'));
					document.init.emailV.disabled=true;
				}
				SetControlValue(document.init,'num_identificacaoV',GetControlValue(document.init,'certificadoDocumento'));
				if(GetControlValue(document.init,'certificadoNome')!="") document.init.nome_vendedor.disabled=true;
				if(GetControlValue(document.init,'certificadoDocumento')!=""){
					document.init.num_identificacaoV.disabled=true;
					document.init.outroV.disabled=true;
					document.init.tipo_documentoV[0].checked=true;
					document.init.tipo_documentoV[1].disabled=true;
					document.init.tipo_documentoV[2].disabled=true;
				}
				if (GetControlValue(document.init,'nif')=="")
					SetControlValue(document.init,'nif',GetControlValue(document.init,'certificadoNif'));
				if (GetControlValue(document.init,'moradaV')=="")
					SetControlValue(document.init,'moradaV',GetControlValue(document.init,'certificadoMorada'));
				if (GetControlValue(document.init,'cp4V')=="")
					SetControlValue(document.init,'cp4V',GetControlValue(document.init,'certificadoCP4'));
				if (GetControlValue(document.init,'cp3V')=="")
					SetControlValue(document.init,'cp3V',GetControlValue(document.init,'certificadoCP3'));
				if (GetControlValue(document.init,'localidadeV')=="")
					SetControlValue(document.init,'localidadeV',GetControlValue(document.init,'certificadoLocalidade'));
				
				SetControlValue(document.init,"representadoVValue","N");
				document.init.representado.checked=false;document.init.representado.disabled=true;
				hideLayer('representante');
			}
			else{		////tipo certificado: revendedor, solicitador, advogado, notário
				SetControlValue(document.init,"representadoVValue","Y");
			
				if((GetControlValue(document.init,'certificadoTipo')=='R')){
					if(GetControlValue(document.init,'nome_vendedor')==""){
						SetControlValue(document.init,'nome_vendedor',GetControlValue(document.init,'certificadoNomeEmpresa'));
					}
					if(nifIndividual.charAt(0)!= "1" && nifIndividual.charAt(0)!="2"){
						SetControlValue(document.init,'num_identificacaoV',GetControlValue(document.init,'certificadoNif'));
						//document.init.nome_vendedor.disabled=true;
						document.init.num_identificacaoV.disabled=true;
						document.init.tipo_documentoV[1].checked=true;document.init.tipo_documentoV[1].disabled=false;
						document.init.tipo_documentoV[0].disabled=true;document.init.tipo_documentoV[2].disabled=true;
						showLayer('certidaoOnline');
						document.init.outroV.disabled=true;
					}else{
						document.init.tipo_documentoV[1].checked=false;document.init.tipo_documentoV[1].disabled=true;
					}
					
					SetControlValue(document.init,'nif',GetControlValue(document.init,'certificadoNif'));
					document.init.nif.disabled=true;
					if(GetControlValue(document.init,'moradaV')==""){
						SetControlValue(document.init,'moradaV',GetControlValue(document.init,'certificadoMorada'));
					}
					//document.init.moradaV.disabled=true;
					if(GetControlValue(document.init,'cp4V')=="")
						SetControlValue(document.init,'cp4V',GetControlValue(document.init,'certificadoCP4'));
					if(GetControlValue(document.init,'cp3V')=="")
						SetControlValue(document.init,'cp3V',GetControlValue(document.init,'certificadoCP3'));
					if(GetControlValue(document.init,'localidadeV')==""){
						SetControlValue(document.init,'localidadeV',GetControlValue(document.init,'certificadoLocalidade'));
					}
					//document.init.localidadeV.disabled=true;
					
					hideLayer('dataEmissao_Rev');
				}
				else{
					document.init.nome_vendedor.disabled=false;
					document.init.num_identificacaoV.disabled=false;
					document.init.tipo_documentoV[0].disabled=false;
					document.init.tipo_documentoV[1].disabled=false;
					document.init.tipo_documentoV[2].disabled=false;
					document.init.outroV.disabled=false;
				}
						
				SetControlValue(document.init,'nome_representante',GetControlValue(document.init,'certificadoNome'));document.init.nome_representante.disabled=true;
				//if (GetControlValue(document.init,'certificadoEmail')!=''){
				if (GetControlValue(document.init,'emailR')==''){
					SetControlValue(document.init,'emailR',GetControlValue(document.init,'certificadoEmail'));
				}
				if (GetControlValue(document.init,'certificadoDocumento')!=''){
					SetControlValue(document.init,'num_identificacaoR',GetControlValue(document.init,'certificadoDocumento'));
					document.init.num_identificacaoR.disabled=true;
					
					if((GetControlValue(document.init,'certificadoTipo')=='R')){
						document.init.tipo_documentoR[2].checked=true;
						document.init.tipo_documentoR[0].disabled=true;
						document.init.tipo_documentoR[1].disabled=true;
						SetControlValue(document.init,'outroR','3');
						document.init.outroR.disabled=true;
					}
					else{
						document.init.tipo_documentoR[1].checked=true;
						document.init.tipo_documentoR[0].disabled=true;
						document.init.tipo_documentoR[2].disabled=true;
						document.init.outroR.disabled=true;
					}	
				}
				document.init.emailV.disabled=false;
				document.init.representado.checked=true;document.init.representado.disabled=true;
				showLayer('representante');
			}
		}
		else{
			document.init.representado.checked=false;document.init.representado.disabled=true;
			showLayer('dataEmissao_Rev');
			document.init.tipo_documentoR[0].checked=false;document.init.tipo_documentoR[0].disabled=false;
			document.init.tipo_documentoR[1].checked=false;document.init.tipo_documentoR[1].disabled=false;	
			SetControlValue(document.init,'nome_representante','');document.init.nome_representante.disabled=false;
			SetControlValue(document.init,'emailR','');document.init.emailR.disabled=false;
			SetControlValue(document.init,'num_identificacaoR','');document.init.num_identificacaoR.disabled=false;
			SetControlValue(document.init,'data_emissaoRV','');
			SetControlValue(document.init,'entidade_emitenteRV','');
			SetControlValue(document.init,'telemovelR','');
			hideLayer('representante');
		}
	}	
}

function RTchangeMatriculaPP1(form){
	if(!ValidateInput('string',form,'matricula','Matr\355cula',0,8,0,false))
		return void(0);
	var regex = new RegExp("[a-zA-Z0-9]-");
	if(!regex.test(GetControlValue(form,'matricula'))){
		alert("Matr\355cula com formato incorrecto.");
		return(false);
	}
	SetControlValue(form,'marca','');
	SetControlValue(form,'quadro','');
	if(GetControlValue(form,'matricula')!=''){
		SetControlValue(form,'flagSubmitPP1','1');
		document.forms.init.action="RTPrePasso1.jsp";	
		document.forms.init.submit();
	}
}

function RTvalidatePP1(){
var e;
var f;
var g;
var h;
var nifIndividual = new String();
nifIndividual = GetControlValue(document.init,'certificadoNif');
	
		if(!FormCheckGeneric(document.init,'data_negocio','Data de Venda','data_negocio'))
			return void(0);
		if(!VerifyDate(document.init,'data_negocio','Data de Venda'))
	 		return void(0);
	 	if(!VerifyDate2(GetControlValue(document.init,'data_negocio'),"31-01-2008")){
	 		alert("O campo Data de Venda \351 uma data incorrecta pois \351 posterior ao dia 31 de Janeiro de 2008.");
   			SetControlFocus(document.init,'data_negocio');
	 		return void(0);
	 	}			
	 	 	 			
		e = document.init.elements['tipo'];
		if(!(e[0].checked) && !(e[1].checked)){
			alert("Por favor preencha o tipo de ve\355culo");
			return void(0);
		}
		if(!FormCheckGeneric(document.init,'matricula','Matr\355cula do ve\355culo','matricula'))
			return void(0);
			
		if(document.init.qualidRequerente[1].checked){ 			////validação somente do nome
			//validacao do comprador	
		  	if(!FormCheckGeneric(document.init,'nome_comprador','Nome do Comprador','nome_comprador'))
				return void(0);
			f = document.init.elements['tipo_documentoC'];
			if(GetControlValue(document.init,'data_emissaoC')!="" ){
				if(!VerifyDate(document.init,'data_emissaoC','Data de emiss\343o (Documento de Identifica\347\343o do Comprador)'))
			 		return void(0);
			}
			if(GetControlValue(document.init,'nif')!="" ){
				if(GetControlValue(document.init,'certificadoTipo')=='R' && GetControlValue(document.init,'qualidRequerente')=='C'){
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
			/*if(!FormCheckGeneric(document.init,'moradaC','Endere\347o do Comprador','moradaC'))
				return void(0);
			if(!FormCheckGeneric(document.init,'cp4C','C\363digo Postal do Comprador','cp4C') || !FormCheckGeneric(document.init,'cp3C','C\363digo Postal do Comprador','cp3C'))
				return void(0);
			if(!ValidateInput('integer',document.init,'cp4C','C\363digo Postal do Comprador',0,4,0,false))
				return void(0);
			if(!ValidateInput('integer',document.init,'cp3C','C\363digo Postal do Comprador',0,3,0,false))
				return void(0);
			if(!FormCheckGeneric(document.init,'localidadeC','Localidade do Comprador','localidadeC'))
				return void(0);*/
			
			if(GetControlValue(document.init,'cp4C')!=""){
				if(!ValidateInput('integer',document.init,'cp4C','C\363digo Postal do Comprador',0,4,0,false))
					return void(0);
			}
			if(GetControlValue(document.init,'cp3C')!=""){
				if(!ValidateInput('integer',document.init,'cp3C','C\363digo Postal do Comprador',0,3,0,false))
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
		}
		else if(document.init.qualidRequerente[0].checked){			//valida todos os campos
			//validacao do comprador	
		  	if(!FormCheckGeneric(document.init,'nome_comprador','Nome do Comprador','nome_comprador'))
				return void(0);
			f = document.init.elements['tipo_documentoC'];
			
			if(!(GetControlValue(document.init,'certificadoTipo')=='R')){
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
				
				if(document.init.elements['representadoC'].checked && !f[1].checked){
					if(GetControlValue(document.init,'data_emissaoC')!=""){
						if(!VerifyDate(document.init,'data_emissaoC','Data de emiss\343o (Documento de Identifica\347\343o do Comprador)'))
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
		
			if(!FormCheckGeneric(document.init,'nif','Nif do Comprador','nif'))
				return void(0);
			
			if(GetControlValue(document.init,'certificadoTipo')=='R'){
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
				
				if(GetControlValue(document.init,'data_emissaoRC')!=""){
					if(!VerifyDate(document.init,'data_emissaoRC','Data de emiss\343o (Documento de Identifica\347\343o do Representante do Comprador)'))
				 			return void(0);
				}
				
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
		
		}
		  	
	document.forms.init.submit();
}

function RTvalidatePP2(){
var f;
var h;
var nifIndividual = new String();
nifIndividual = GetControlValue(document.init,'certificadoNif');
	
	if(GetControlValue(document.init,'qualidRequerente')=='C'){			//valida só o nome do vendedor
		if(!FormCheckGeneric(document.init,'nome_vendedor','Nome do Vendedor','nome_vendedor'))
			return void(0);	
			
		f = document.init.elements['tipo_documentoV'];
		if(GetControlValue(document.init,'data_emissaoV')!="" ){
			if(!VerifyDate(document.init,'data_emissaoV','Data de emiss\343o (Documento de Identifica\347\343o do Vendedor)'))
			 	return void(0);				
		}
		if(GetControlValue(document.init,'nif')!="" ){
			if((GetControlValue(document.init,'certificadoTipo')=='R') && GetControlValue(document.init,'qualidRequerente')=='V'){
				if((nifIndividual.charAt(0)=="1") || (nifIndividual.charAt(0)=="2")){
					if(!ValidateTaxNumber(document.init,'nif','Comprador','S'))
						return void(0);
				}else{
					if(!ValidateTaxNumber(document.init,'nif','Comprador','C'))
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
		/*if(!FormCheckGeneric(document.init,'moradaV','Endere\347o do Vendedor','moradaV'))
			return void(0);
		if(!FormCheckGeneric(document.init,'cp4V','C\363digo Postal do Vendedor','cp4V') || !FormCheckGeneric(document.init,'cp3V','C\363digo Postal do Vendedor','cp3V'))
			return void(0);
		if(!ValidateInput('integer',document.init,'cp4V','C\363digo Postal do Vendedor',0,4,0,false))
			return void(0);
		if(!ValidateInput('integer',document.init,'cp3V','C\363digo Postal do Vendedor',0,3,0,false))
			return void(0);
		if(!FormCheckGeneric(document.init,'localidadeV','Localidade do Vendedor','localidadeV'))
			return void(0);*/
		if(GetControlValue(document.init,'cp4V')!=""){
			if(!ValidateInput('integer',document.init,'cp4V','C\363digo Postal do Vendedor',0,4,0,false))
				return void(0);
		}
		if(GetControlValue(document.init,'cp3V')!=""){
			if(!ValidateInput('integer',document.init,'cp3V','C\363digo Postal do Vendedor',0,3,0,false))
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
	}
	else{														//valida todos os campos
		//validacao do vendedor	
	  	if(!FormCheckGeneric(document.init,'nome_vendedor','Nome do Vendedor','nome_vendedor'))
			return void(0);
		
		f = document.init.elements['tipo_documentoV'];
		if(document.init.num_identificacaoV.disabled==false){
			if(!FormCheckGeneric(document.init,'num_identificacaoV','N\372mero de Identifica\347\343o do Vendedor','num_identificacaoV'))
				return void(0);
			
			if(GetControlValue(document.init,'certificadoTipo')!='R'){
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
			}else if((nifIndividual.charAt(0)=="1") || (nifIndividual.charAt(0)=="2")){	//empresarios em nome individual
				if(!(f[0].checked) && !(f[2].checked)){
					alert("Por favor preencha o Documento de Identifica\347\343o do Vendedor");
					return void(0);
				}
				if(f[2].checked){
					if(!FormCheckGeneric(document.init,'outroV','Documento de Identifica\347\343o do Vendedor','outroV'))
					return void(0);
				}
			}
		}
		if(GetControlValue(document.init,'data_emissaoV')!=""){
			if(!VerifyDate(document.init,'data_emissaoV','Data de emiss\343o (Documento de Identifica\347\343o do Vendedor)'))
		 			return void(0);
		 }
		if(!FormCheckGeneric(document.init,'nif','Nif do Vendedor','nif'))
			return void(0);
	
		if(GetControlValue(document.init,'certificadoTipo')=='R' && GetControlValue(document.init,'qualidRequerente')=='V'){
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
	
		if(document.init.elements['emailV'].value=="" && !document.init.elements['representado'].checked){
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
			if(GetControlValue(document.init,'data_emissaoRV')!=''){
				if(!VerifyDate(document.init,'data_emissaoRV','Data de emiss\343o (Documento de Identifica\347\343o do Representante do Vendedor)'))
			 			return void(0);
			}
			if(document.init.elements['emailR'].value=="" && document.init.elements['representado'].checked){
				alert("Por favor preencha o Email do Representante do Vendedor");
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
	}

	document.forms.init.submit();
}

function RTsubmitFormPP3(flag){

	if(flag=="0"){
		alert("Para o tipo de neg\363cio indicado \351 necess\341rio o upload de documenta\347\343o.");
		return void(0);
	}

	document.forms.init.submit();

}

function alteraEstadoRT(form){
var acerto=0;
var valor_pago=0;	
	
	if(GetControlValue(form,'estadoPedido')==GetControlValue(form,'hiddenEstado')){
		alert("Indique a altera\347\343o do estado do pedido.");
		SetControlFocus(form,'estadoPedido');
		return void(0);
	}
		
	if(GetControlValue(form,'estadoPedido')==8){
		if(GetControlValue(form,'data_notificacao')==''){
			alert("Indique a Data de Notifica\347\343o.");
			SetControlFocus(form,'data_notificacao');
			return void(0);
		}
		if(!VerifyDate(form,'data_notificacao','Data de Notifica\347\343o')){
	 		return void(0);
	 	}
	 	if(!VerifyDate2(GetControlValue(form,'data_apresentacao'),GetControlValue(form,'data_notificacao'))){
	 		alert("A Data de Notifica\347\343o tem de ser igual ou posterior \340 Data de Apresenta\347\343o.");
	  		SetControlFocus(form,'data_notificacao');
	 		return void(0);
		 }
	}
	
	if(GetControlValue(form,'valor_acerto')=='' && GetControlValue(form,'estadoPedido')==3){
		alert("Por favor, indique o Valor do Acerto.");
		SetControlFocus(form,'valor_acerto');
		return void(0);
	}
	if(GetControlValue(form,'observacoes')=='' && GetControlValue(form,'estadoPedido')==3){
		alert("Por favor, indique o motivo da altera\347\343o do estado do pedido.");
		SetControlFocus(form,'observacoes');
		return void(0);
	}
	if(GetControlValue(form,'valor_acerto')!=''){
		if(!ValidateInput('decimal',form,'valor_acerto','Valor do Acerto',0,15,2,false))
				return void(0);
		acerto=parseFloat(GetControlValue(form,'valor_acerto').replace(",","."),10);
		valor_pago=parseFloat(GetControlValue(form,'valor_pago').replace(",","."),10);
		if(GetControlValue(form,'estadoPedido')!=3){
			if(acerto>valor_pago){
				alert("O valor do acerto tem que ser menor ou igual ao valor pago pelo utente ("+GetControlValue(form,'valor_pago')+")");
				SetControlFocus(form,'valor_acerto');
				return void(0);
			}
		}else{
			if(acerto!=valor_pago){
				alert("O valor do acerto tem que ser igual ao valor pago pelo utente ("+GetControlValue(form,'valor_pago')+")");
				SetControlFocus(form,'valor_acerto');
				return void(0);
			}
		}
	}
	
	document.forms.init.action="ConservatoriasController?action=alteradetalhe";
	document.forms.init.submit();
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Alteraçao do estado do Pedido para Administradores
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function alteraEstadoRTAdmin(form){
		
	if(GetControlValue(form,'data_apresentacao')!=''){
		if(!VerifyDate4(form,'data_apresentacao','Data de Apresenta\347\343o')){
 			return void(0);
 		}
	}
	
	if(GetControlValue(form,'data_notificacao')!=''){
		if(!VerifyDate(form,'data_notificacao','Data de Notifica\347\343o')){
 			return void(0);
 		}
	}
	
		
	document.forms.init.action="ConservatoriasController?action=alteradetalhe";
	document.forms.init.submit();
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

////////////////////////////////////////////////////////////////////////////////////////////////////////////
//Muda certos campos para read only caso o estado do pedido seja Correctivo
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function makeReadOnlyPP1(){
	
	if(document.getElementById('estadoPedido').value=="Correctivo"){

		document.getElementById("qualidRequerenteC").disabled = true;
		document.getElementById("qualidRequerenteV").disabled = true;
		document.getElementById("data_negocio").disabled = true;
		document.getElementById("tipoA").disabled = true;
		document.getElementById("tipoB").disabled = true;
		document.getElementById("matricula").disabled = true;
		document.getElementById("marca").disabled = true;
		document.getElementById("quadro").disabled = true;
		document.getElementById("representadoC").disabled = true;
		
	}
}

function makeReadOnlyPP2(){
	
	if(document.getElementById('estadoPedido').value=="Correctivo"){

		document.getElementById("representado").disabled = true;
		
	}
}