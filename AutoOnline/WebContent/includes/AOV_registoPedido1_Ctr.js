// Browser Detection
isMac = (navigator.appVersion.indexOf("Mac")!=-1) ? true : false;
NS4 = (document.layers) ? true : false;
IEmac = ((document.all)&&(isMac)) ? true : false;
IE4plus = (document.all) ? true : false;
IE4 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 4.")!=-1)) ? true : false;
IE5 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 5.")!=-1)) ? true : false;
ver4 = (NS4 || IE4plus) ? true : false;
NS6 = (!document.layers) && (navigator.userAgent.indexOf('Netscape')!=-1)?true:false;

function validaRegistoPedido1(){

	if(!allValues()){
		return void(0);
	}	
	
	if(document.getElementById('estadoPedido').value=="Correctivo" || 
	   document.getElementById('estadoPedido2').value=="Correctivo"){
		document.getElementById('continuar').disabled=false;
	}
		
	document.forms.init.submit();
}

function ValidacaoPedido(tipoCertificado, compravenda, compravendaName, reserva, reservaName, locacao, locacaoName, extincaoReserva, extincaoLocacao, extincaoName, alteracaoNomeMorada, alteracaoMorada, alteracaoMoradaName, alteracaoNome, alteracaoNomeName, transmissaoLocatario, transmissaoLocador, conversaoName, alteracaoLocacao, cancelamentoMatricula, outroName) {

	this.tipoCertificado=tipoCertificado;
	this.compravenda=compravenda;	
	this.compravendaName=compravendaName;
	this.reserva=reserva;
	this.reservaName=reservaName;
	this.locacao=locacao;
	this.locacaoName=locacaoName;
	this.extincaoReserva=extincaoReserva;
	this.extincaoLocacao=extincaoLocacao;
	this.extincaoName=extincaoName;	
	this.alteracaoNomeMorada=alteracaoNomeMorada;
	this.alteracaoMorada=alteracaoMorada;
	this.alteracaoMoradaName=alteracaoMoradaName;
	this.alteracaoNome=alteracaoNome;
	this.alteracaoNomeName=alteracaoNomeName;
	this.transmissaoLocatario=transmissaoLocatario;
	this.transmissaoLocador=transmissaoLocador;
	this.conversaoName=conversaoName;
	this.alteracaoLocacao=alteracaoLocacao;
	this.cancelamentoMatricula=cancelamentoMatricula;
	this.outroName=outroName;
}

function setPedido(p, v){
		
	escondeDivsPedido(p);	
		
	document.getElementById(p.compravendaName).checked = p.compravenda;
	document.getElementById(p.reservaName).checked = p.reserva;
	document.getElementById(p.locacaoName).checked = p.locacao;
	if(p.extincaoReserva || p.extincaoLocacao){
		document.getElementById(p.extincaoName).checked = true;
	} else {
		document.getElementById(p.extincaoName).checked = false;
	}
	if(p.transmissaoLocatario || p.transmissaoLocador || p.alteracaoLocacao || p.cancelamentoMatricula){
		document.getElementById(p.outroName).checked = true;
	}
		
	if(p.compravenda){
		document.getElementById('datanegocio').disabled = false;
		document.getElementById('checkRentacar').disabled = false;	
	}
	if(p.compravenda && p.reserva){
		document.getElementById('quantia_reserva').disabled = false;
		document.getElementById('clausulapenal_reserva').disabled = false;	
	}
	if(p.locacao){
		document.getElementById('datacontrato').disabled = false;
		document.getElementById('datainicio_locacao').disabled = false;
		document.getElementById('datafim_locacao').disabled = false;
	}
	if(p.extincaoReserva || p.extincaoLocacao){
		document.getElementById('numordem_extincao').disabled = false;
		document.getElementById('dataapresentacao_extincao').disabled = false;
	}	
	if(p.alteracaoNomeMorada){
		document.getElementById(p.alteracaoMoradaName).disabled = false;
		document.getElementById(p.alteracaoNomeName).disabled = false;
		document.getElementById('nome_anterior').disabled = false;
		document.getElementById('datanegocio').disabled = false;
	}	
	if(p.transmissaoLocatario || p.alteracaoLocacao){
		document.getElementById('numordem_outro').disabled = false;
		document.getElementById('dataapresentacao_outro').disabled = false;
	}
	if(p.transmissaoLocador){
		document.getElementById('datanegocio').disabled = false;
	}
	
	
	validaCertificados(p, v);
		
}

function validaCertificados(p, v){
	//preenche os representantes automaticamente consoante o certificado e  o tipo de pedido
	
	//cidadao
	if(p.tipoCertificado=="C"){
		
		if(p.cancelamentoMatricula){
			document.getElementById(v.repAName).disabled = true;				
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
			
		} else if(p.alteracaoLocacao){
			document.getElementById(v.repAName).disabled = true;				
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
			
		} else if(p.transmissaoLocatario){
			document.getElementById(v.repAName).disabled = true;				
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;

		} else if(p.transmissaoLocador){
			document.getElementById(v.repAcertName).disabled = true;				
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
			document.getElementById(v.repLcertName).disabled = true;
			
		} else if(p.alteracaoNomeMorada){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.extincaoReserva || p.extincaoLocacao){
			document.getElementById(v.repAName).disabled = true;				
			if(p.compravenda){
				document.getElementById(v.repPcertName).disabled = true;
			} else {
				document.getElementById(v.repPName).disabled = true;
			}
			document.getElementById(v.repLName).disabled = true;
			
		} else if(p.compravenda && p.locacao){
			document.getElementById(v.repAcertName).disabled = true;
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.locacao){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;	
						
		} else if(p.compravenda){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		} 
	}
	
	//revendedor autorizado
	if(p.tipoCertificado=="R"){
		
		if(p.cancelamentoMatricula){
			v.repA = true;			
			v.repAcert = true;	
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
			
		} else if(p.alteracaoLocacao){
			v.repA = true;			
			v.repAcert = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;			
			
		} else if(p.transmissaoLocatario){
			v.repA = true;			
			v.repAcert = true;
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;	
			
		} else if(p.transmissaoLocador){
			v.repL = true;			
			v.repLcert = true;
			document.getElementById(v.repAcertName).disabled = true;
			document.getElementById(v.repPcertName).disabled = true;			
			
		} else if(p.alteracaoNomeMorada){
			v.repA = true;			
			v.repAcert = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.extincaoReserva || p.extincaoLocacao){
			v.repA = true;			
			v.repAcert = true;
			if(p.compravenda){
				document.getElementById(v.repPcertName).disabled = true;
			} else {
				document.getElementById(v.repPName).disabled = true;
			}
			document.getElementById(v.repLName).disabled = true;			
			
		} else if(p.compravenda && p.locacao){
			document.getElementById(v.repAcertName).disabled = true;
			v.repP = true;
			v.repPcert = true;
			document.getElementById(v.repLcertName).disabled = true;
			
		} else if(p.locacao){
			v.repA = true;
			v.repAcert = true;
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.compravenda && p.reserva){
			document.getElementById(v.repAcertName).disabled = true;
			v.repP = true;
			v.repPcert = true;
			document.getElementById(v.repLName).disabled = true;
			
		} else if(p.compravenda){
			document.getElementById(v.repLName).disabled = true;
		
		}		
	}
	
	//outros certificados
	if(p.tipoCertificado!="R" && p.tipoCertificado!="C"){
		
		if(p.alteracaoLocatario || (p.compravenda && p.locacao)){
			//pode ser representante dos 3 sujeitos
		
		} else if(p.cancelamentoMatricula){
			v.repA = true;			
			v.repAcert = true;	
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
			
		} else if(p.alteracaoLocacao){
			v.repA = true;			
			v.repAcert = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;			
			
		} else if(p.transmissaoLocador){
			document.getElementById(v.repLName).disabled = true;				
				
		} else if(p.alteracaoNomeMorada){
			v.repA = true;			
			v.repAcert = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.extincaoReserva || p.extincaoLocacao){
			if(!p.compravenda){
				v.repA = true;			
				v.repAcert = true;
				document.getElementById(v.repPName).disabled = true;
			} 
			document.getElementById(v.repLName).disabled = true;						
		
		} else if(p.locacao){
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.compravenda && p.reserva){
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.compravenda){
			document.getElementById(v.repLName).disabled = true;
		
		}	
	}
	
	
	if(v.repADisabled) {
		document.getElementById(v.repAName).disabled = true;
		document.getElementById(v.repAcertName).disabled = true;
	}
	if(v.repPDisabled) {
		document.getElementById(v.repPName).disabled = true;
		document.getElementById(v.repPcertName).disabled = true;
	}
	if(v.repLDisabled) {
		document.getElementById(v.repLName).disabled = true;
		document.getElementById(v.repLcertName).disabled = true;
	}
	
}

function ValidacaoRepresentantes(repA, repAName, repAcert, repAcertName, repADisabled, repP, repPName, repPcert, repPcertName, repPDisabled, repL, repLName, repLcert, repLcertName, repLDisabled, divRepA, divRepP, divRepL) {

	this.repA=repA;
	this.repAName=repAName;
	this.repAcert=repAcert;
	this.repAcertName=repAcertName;
	this.repADisabled=repADisabled;
	this.repP=repP;
	this.repPName=repPName;
	this.repPcert=repPcert;
	this.repPcertName=repPcertName;
	this.repPDisabled = repPDisabled;
	this.repL=repL;
	this.repLName=repLName;
	this.repLcert=repLcert;
	this.repLcertName=repLcertName;
	this.repLDisabled=repLDisabled;
	this.divRepA=divRepA;
	this.divRepP=divRepP;
	this.divRepL=divRepL;
}

function setRepresentantes(v){
	
	document.getElementById(v.repAName).checked = v.repA;
	document.getElementById(v.repAcertName).checked = v.repAcert;
	if(v.repA){
		document.getElementById(v.divRepA).style.display = 'block';
	}else{
		document.getElementById(v.divRepA).style.display = 'none';
	}	
	preencheRepresentante('A',false);
	
	document.getElementById(v.repPName).checked = v.repP;
	document.getElementById(v.repPcertName).checked = v.repPcert;
	if(v.repP){
		document.getElementById(v.divRepP).style.display = 'block';
	}else{
		document.getElementById(v.divRepP).style.display = 'none';
	}
	preencheRepresentante('P',false);
	
	document.getElementById(v.repLName).checked = v.repL;
	document.getElementById(v.repLcertName).checked = v.repLcert;
	if(v.repL){
		document.getElementById(v.divRepL).style.display = 'block';
	}else{
		document.getElementById(v.divRepL).style.display = 'none';
	}	
	preencheRepresentante('L',false);
}

function preencheRepresentante(rep, checkbox){
		
	if(document.getElementById('checkConfirmoSuj'+rep).checked){
		if (GetControlValue(document.init,'certificadoNome')!=''){
			SetControlValue(document.init,'nome_rep'+rep,GetControlValue(document.init,'certificadoNome'));
			document.getElementById('nome_rep'+rep).disabled = true;
		}
		if (GetControlValue(document.init,'email_rep'+rep)==''){
			SetControlValue(document.init,'email_rep'+rep,GetControlValue(document.init,'certificadoEmail'));
		}
		if (GetControlValue(document.init,'certificadoDocumento')!=''){
			SetControlValue(document.init,'numid_rep'+rep,GetControlValue(document.init,'certificadoDocumento'));
			document.getElementById('numid_rep'+rep).disabled = true;
			document.getElementById('tipoid1_rep'+rep).checked=false;document.getElementById('tipoid2_rep'+rep).checked=false;document.getElementById('tipoid3_rep'+rep).checked=false;
			if(GetControlValue(document.init,'certificadoTipo')=='R'){
				document.getElementById('tipoid3_rep'+rep).checked=true;
				SetControlValue(document.init,'outroid_rep'+rep,'3');
			}else{
				document.getElementById('tipoid2_rep'+rep).checked=true;
			}
			document.getElementById('tipoid1_rep'+rep).disabled=true;
			document.getElementById('tipoid2_rep'+rep).disabled=true;
			document.getElementById('tipoid3_rep'+rep).disabled=true;
			document.getElementById('outroid_rep'+rep).disabled=true;
		}
	
	} else {
		if(checkbox){
			document.getElementById('nome_rep'+rep).disabled=false;SetControlValue(document.init,'nome_rep'+rep,'');
			document.getElementById('numid_rep'+rep).disabled=false;SetControlValue(document.init,'numid_rep'+rep,'');
			document.getElementById('tipoid1_rep'+rep).checked=false;document.getElementById('tipoid2_rep'+rep).checked=false;document.getElementById('tipoid3_rep'+rep).checked=false;
			document.getElementById('tipoid1_rep'+rep).disabled=false;document.getElementById('tipoid2_rep'+rep).disabled=false;document.getElementById('tipoid3_rep'+rep).disabled=false;
			document.getElementById('outroid_rep'+rep).disabled=false;SetControlValue(document.init,'outroid_rep'+rep,'');
		}
	}
}

function escondeDivsPedido(p){

	document.getElementById('divPedido1').style.display = 'none';
	document.getElementById('divPedido2').style.display = 'none';
	document.getElementById('divPedido3').style.display = 'none';
	document.getElementById('divPedido4').style.display = 'none';
	document.getElementById('divPedido5').style.display = 'none';
	document.getElementById('divPedido6').style.display = 'none';
	document.getElementById('divPedido7').style.display = 'none';
	document.getElementById('divPedido8').style.display = 'none';
	document.getElementById('divPedido9').style.display = 'none';
	document.getElementById('divPedido10').style.display = 'none';
	
	if(p.transmissaoLocatario || p.transmissaoLocador || p.cancelamentoMatricula || p.alteracaoLocacao){
		document.getElementById('divPedido7').style.display = 'block';
	
	} else if(p.alteracaoNomeMorada){
		document.getElementById('divPedido9').style.display = 'block';
	
	} else if(p.extincaoReserva || p.extincaoLocacao){
		if(p.compravenda){
			document.getElementById('divPedido2').style.display = 'block';
		}
		document.getElementById('divPedido8').style.display = 'block';
	
	} else if(p.compravenda && p.locacao){
		document.getElementById('divPedido2').style.display = 'block';
		document.getElementById('divPedido4').style.display = 'block';
	
	} else if(p.locacao){
		document.getElementById('divPedido4').style.display = 'block';
	
	} else if(p.compravenda || p.reserva){
		document.getElementById('divPedido2').style.display = 'block';	
	}
}

function allValues(){

	if(!FormCheckGeneric(document.init,'matricula','Matr\355cula','matricula')){
		return void(0);
	}
	
	if(GetControlValue(document.init,'datanegocio')!=""){
		if(!VerifyDate(document.init,'datanegocio','Data de Venda'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'datacontrato')!=""){
		if(!VerifyDate(document.init,'datacontrato','Data de Contrato'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'quantia_reserva')!=""){
		if(!ValidateInput('decimal',document.init,'quantia_reserva','Quantia da Reserva de Propriedade',0,15,2,false))
	 		return void(0);
	}
	if(GetControlValue(document.init,'clausulapenal_reserva')!=""){
		if(!ValidateInput('decimal',document.init,'clausulapenal_reserva','Cl\341usula Penal de Reserva de Propriedade',0,15,2,false))
	 		return void(0);
	}
	if(GetControlValue(document.init,'datainicio_locacao')!=""){
		if(!VerifyDateSemLimite('datainicio_locacao','Data de in\355cio de Loca\347\343o Financeira'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'datafim_locacao')!=""){
		if(!VerifyDateSemLimite('datafim_locacao','Data de fim de Loca\347\343o Financeira'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'datacontrato')!="" && GetControlValue(document.init,'datainicio_locacao')!=""){
		if(!VerifyDate2(GetControlValue(document.init,'datacontrato'),GetControlValue(document.init,'datainicio_locacao'))){
	 		alert("A Data de Contrato de Loca\347\343o Financeira deve ser anterior \340 Data de in\355cio de Loca\347\343o Financeira .");
	  		SetControlFocus(document.init,'datainicio_locacao');
	 		return void(0);
	 	}
	}
	if(GetControlValue(document.init,'datainicio_locacao')!="" && GetControlValue(document.init,'datafim_locacao')!=""){
		if(!VerifyDate2(GetControlValue(document.init,'datainicio_locacao'),GetControlValue(document.init,'datafim_locacao'))){
	 		alert("A Data de in\355cio de Loca\347\343o Financeira deve ser anterior \340 Data de fim de Loca\347\343o Financeira.");
	  		SetControlFocus(document.init,'datainicio_locacao');
	 		return void(0);
	 	}
	 }
	if(GetControlValue(document.init,'dataapresentacao_extincao')!=""){
		if(!VerifyDate(document.init,'dataapresentacao_extincao','Data de Apresenta\347\343o'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'dataapresentacao_outro')!=""){
		if(!VerifyDate(document.init,'dataapresentacao_outro','Data de Apresenta\347\343o'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'DataEmissao_repA')!=""){
		if(!VerifyDate(document.init,'DataEmissao_repA','Data de emiss\343o (Representante do Sujeito Activo)'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'email_repA')!=''){
	   if(!VerifyEmailAddress(document.init,'email_repA','Email do Representante do Sujeito Activo'))
	   		return void(0);
	}
	if(GetControlValue(document.init,'DataEmissao_repP')!=""){
		if(!VerifyDate(document.init,'DataEmissao_repP','Data de emiss\343o (Representante do Sujeito Passivo)'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'email_repP')!=''){
	   if(!VerifyEmailAddress(document.init,'email_repP','Email do Representante do Sujeito Passivo'))
	   		return void(0);
	}
	if(GetControlValue(document.init,'DataEmissao_repL')!=""){
		if(!VerifyDate(document.init,'DataEmissao_repL','Data de emiss\343o (Representante do Locat\341rio)'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'email_repL')!=''){
	   if(!VerifyEmailAddress(document.init,'email_repL','Email do Representante do Locat\341rio'))
	   		return void(0);
	}
	
	return true;
}

function makeAllReadOnlyExceptSubmit1(){

	if(document.getElementById('estadoPedido').value=="Correctivo" ||
			document.getElementById('estadoPedido2').value=="Correctivo") {
		
		var f = document.getElementById("init");
		var inputs = f.getElementsByTagName("input");
		for(var i = 0; i < inputs.length; i++){
			inputs[i].disabled = true;
		}
		inputs = f.getElementsByTagName("select");
		for(i = 0; i < inputs.length; i++){
			inputs[i].disabled = true;
		}
	}
}