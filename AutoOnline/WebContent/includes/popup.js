function AbrirPopUp(url, width, height)
{
	features = "toolbar=no,location=no,directories=no,status=no,menubar=yes,scrollbars=yes,resizable=no,width=" + 450 + ",height=" + 550;
	popup = window.open(url, 'name', features);	
}

function ConservatoriaPopup(numPedido, conservatoria, event) {

	w = screen.width;
	h = screen.height;

	//divide a resolução por 2, obtendo o centro do monitor
	pos_x = w/2 - 130;
	pos_y = h/2 - 120;
	
//	alert('pos_x: ' + pos_x + ', pos_y:' + pos_y);
		
	window.open('conservatoriaPopup.jsp?numPedido='+numPedido+'&conservatoria='+conservatoria+'', '_blank', 'height=250px,width=260px,resizable=no,scrollbars=no,status=no,toolbar=no,left='+pos_x+',top='+pos_y+'');
	return false;
}

function UtilizadorConservatoriaPopup(utilizador, conservatoria, event) {

	w = screen.width;
	h = screen.height;

	//divide a resolução por 2, obtendo o centro do monitor
	pos_x = w/2 - 130;
	pos_y = h/2 - 120;
	
//	alert('pos_x: ' + pos_x + ', pos_y:' + pos_y);
		
	window.open('utilizadorConservatoriaPopup.jsp?utilizador='+utilizador+'&conservatoria='+conservatoria+'', '_blank', 'height=250px,width=260px,resizable=no,scrollbars=no,status=no,toolbar=no,left='+pos_x+',top='+pos_y+'');
	return false;
}

function ConservatoriaPopupSecure(numPedido, conservatoria, event) {

	w = screen.width;
	h = screen.height;

	//divide a resolução por 2, obtendo o centro do monitor
	pos_x = w/2 - 130;
	pos_y = h/2 - 120;
	
//	alert('pos_x: ' + pos_x + ', pos_y:' + pos_y);
		
	window.open('../Conservatorias/conservatoriaPopup.jsp?numPedido='+numPedido+'&conservatoria='+conservatoria+'', '_blank', 'height=250px,width=260px,resizable=no,scrollbars=no,status=no,toolbar=no,left='+pos_x+',top='+pos_y+'');
	return false;
}

function ConservatoriaPopupSecure2(idPedido, numPedido, conservatoria, event) {

	w = screen.width;
	h = screen.height;

	//divide a resolução por 2, obtendo o centro do monitor
	pos_x = w/2 - 130;
	pos_y = h/2 - 120;
	
//	alert('pos_x: ' + pos_x + ', pos_y:' + pos_y);
		
	window.open('../Conservatorias/conservatoriaPopup.jsp?idPedido='+idPedido+'&numPedido='+numPedido+'&conservatoria='+conservatoria+'', '_blank', 'height=250px,width=260px,resizable=no,scrollbars=no,status=no,toolbar=no,left='+pos_x+',top='+pos_y+'');
	return false;
}

