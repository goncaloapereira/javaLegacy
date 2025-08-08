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
// Alteracao da informacao do arquivo do pedido
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function alteraArquivo(form){

	if(GetControlValue(form,'arquivado')=='1'){
		if(GetControlValue(form,'data_arquivo')==''){
			alert("Indique a Data de Arquivo.");
			SetControlFocus(form,'data_arquivo');
			return void(0);
		}
		else {
			if(!VerifyDate(document.init,'data_arquivo','"Data de Arquivo"'))
	 			return void(0);
	 		if(!VerifyDate2(GetControlValue(form,'data_apresentacao'),GetControlValue(form,'data_arquivo'))){
		 		alert("A Data de Arquivo tem de ser igual ou posterior \340 Data de Apresenta\347\343o.");
		  		SetControlFocus(form,'data_arquivo');
		 		return void(0);
			 }
	 	}
 	}

	document.forms.init.action="ConservatoriasController?action=arquivoalteradetalhe";
	document.forms.init.submit();
}

function validaPesquisaGestaoArquivo(){

	if ((GetControlValue(document.init,'matricula')=="") &&
		(GetControlValue(document.init,'num_pedido')==""))
		{
		alert('Por favor, introduza os crit\351rios de pesquisa pretendidos: "Matr\355cula" ou "N\272 de Pedido".');
		return void(0);
	}
	
	document.forms.init.submit();
}

function activaPesquisaEstatica(){
//	document.forms.init.action="ConservatoriasController?action=pesquisaestatica";
	document.forms.init.action.value="pesquisaestatica";
	document.forms.init.submit();
}