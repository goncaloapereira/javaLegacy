/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
function validaPesquisaGestaoNotificacoes(){

	if ((GetControlValue(document.init,'matricula')=="") &&
		(GetControlValue(document.init,'num_pedido')==""))
		{
		alert('Por favor, introduza os crit\351rios de pesquisa pretendidos: "Matr\355cula" ou "N\272 de Pedido".');
		return void(0);
	}
	
	document.forms.init.submit();
}



