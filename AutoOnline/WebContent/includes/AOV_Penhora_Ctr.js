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
//	Funções de Penhora	
////////////////////////////////////////////////////////////////////////////////////////////////

function alteraEstadoPenhora(form, numPedido){

	if(GetControlValue(form,'estadoPedido')==9){
		alert("Indique a altera\347\343o do estado do pedido.");
		SetControlFocus(form,'estadoPedido');
		return void(0);
	}
	
	if(GetControlValue(form,'observacoes')=='' && GetControlValue(form,'estadoPedido')==3){
		alert("Por favor, indique o motivo da altera\347\343o do estado do pedido.");
		SetControlFocus(form,'observacoes');
		return void(0);
	}
		
	document.forms.init.action="ConservatoriasController?action=alteradetalhe";
	document.forms.init.submit();

}