// Browser Detection
isMac = (navigator.appVersion.indexOf("Mac")!=-1) ? true : false;
NS4 = (document.layers) ? true : false;
IEmac = ((document.all)&&(isMac)) ? true : false;
IE4plus = (document.all) ? true : false;
IE4 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 4.")!=-1)) ? true : false;
IE5 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 5.")!=-1)) ? true : false;
ver4 = (NS4 || IE4plus) ? true : false;
NS6 = (!document.layers) && (navigator.userAgent.indexOf('Netscape')!=-1)?true:false;

function validaRegistoPedido3(){

	if(document.getElementById('estadoPedido').value=="Correctivo" ||
			document.getElementById('estadoPedido2').value=="Correctivo"){
		document.getElementById('continuar').disabled=false;
	}
		
	document.forms.init.submit();
}

function makeAllReadOnlyExceptSubmit3(){

	if(document.getElementById('estadoPedido').value=="Correctivo" ||
			document.getElementById('estadoPedido2').value=="Correctivo"){

		var f = document.getElementById("init");
		var inputs = f.getElementsByTagName("input");
		for(var i = 0; i < inputs.length; i++){
			inputs[i].disabled = true;
		}
	}
}