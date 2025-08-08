// Browser DetectionalteraEstadoAdminMac")!=-1) ? true : false;
NS4 = (document.layers) ? true : false;
IEmac = ((document.all)&&(isMac)) ? true : false;
IE4plus = (document.all) ? true : false;
IE4 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 4.")!=-1)) ? true : false;
IE5 = ((document.all)&&(navigator.appVersion.indexOf("MSIE 5.")!=-1)) ? true : false;
ver4 = (NS4 || IE4plus) ? true : false;
NS6 = (!document.layers) && (navigator.userAgent.indexOf('Netscape')!=-1)?true:false;


////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Alteraçao do estado do Pedido
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function alteraEstado(form){
    
    // check if is complemento preparo
    if (jQuery("span.cmp-submit").is(":visible")) {
        if (!cmp.msgs.confirm()) {
            return false;
        }
        document.forms.init.submit();
        return;
    }    
    
    var acerto=0;
    var valor_pago=0;	
	
	if(GetControlValue(form,'estadoPedido')==9){ 	
		alert("Indique a altera\347\343o do estado do pedido.");
		SetControlFocus(form,'estadoPedido');
		return void(0);
	
	} else if(GetControlValue(form,'estadoPedido')==7 || GetControlValue(form,'estadoPedido')==3){
		if(GetControlValue(form,'observacoes')==''){
			alert("Por favor, indique o motivo da altera\347\343o do estado do pedido.");
			SetControlFocus(form,'observacoes');
			return void(0);
		}
	}	
	
	if(GetControlValue(form,'tipoPedido')!='CM'){
			 
		if(GetControlValue(form,'valor_acerto')=='' && GetControlValue(form,'estadoPedido')==3){
			alert("Por favor, indique o Valor do Acerto.");
			SetControlFocus(form,'valor_acerto');
			return void(0);
		}
		
		if(GetControlValue(form,'valor_acerto')!=''){
			if(!ValidateInput('decimal',form,'valor_acerto','Valor do Acerto',0,15,2,false)){
					return void(0);
			}	
		}
	}
	
	// Solicitar confirmação da passagem do pedido a correctivo para não gerar "de imediato"  a ref MB
	if(GetControlValue(form,'oldEstadoPedido')!=7 && GetControlValue(form,'estadoPedido')==7) {
		if (!confirm('Confirma a passagem do pedido a corretivo?')) {
			return void(0);
		}
	}

	document.getElementById("gravar").onclick = function(){};
	document.getElementById("gravar").onkeypress = function(){};
	//document.forms.init.action="ConservatoriasController?action=alteradetalhe";
	document.forms.init.submit();
}


////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Alteraçao do estado do Pedido Composto
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function alteraEstadoPedidoComposto(form){
    
            // check if is complemento preparo
        if(jQuery("span.cmp-submit").is(":visible")){
            if (!cmp.msgs.confirm()) {
                return false;
            }   
            document.forms.init.submit();
            return;
        }

	var tipoActo1 = GetControlValue(form,'tipoPedido');
	var tipoActo2 = GetControlValue(form,'tipoPedidoActo2');
	var tipoActo1Apr = GetControlValue(form,'tipoPedidoApr');
	var tipoActo2Apr = GetControlValue(form,'tipoPedidoActo2Apr');
	
	// validacao da passagem de estado de pelo menos um dos actos
	if((GetControlValue(form,'estadoPedido')==9) && (GetControlValue(form,'estadoPedidoActo2')==9)){
		alert("Indique a altera\347\343o do estado de pelo menos um dos Actos.");
		return void(0);
	}	
	// validacoes da passagem para o estado Correctivo e Recusado
	if(GetControlValue(form,'estadoPedido')==7 || GetControlValue(form,'estadoPedido')==3){
		if(GetControlValue(form,'observacoes')==''){
			alert("Por favor, indique o motivo da altera\347\343o do Acto de " + tipoActo1Apr + ".");
			SetControlFocus(form,'observacoes');
			return void(0);
		}
	}
	if(GetControlValue(form,'estadoPedidoActo2')==7 || GetControlValue(form,'estadoPedidoActo2')==3){
		if(GetControlValue(form,'observacoesActo2')==''){
			alert("Por favor, indique o motivo da altera\347\343o do Acto de " + tipoActo2Apr + ".");
			SetControlFocus(form,'observacoesActo2');
			return void(0);
		}
	}
			
	//Verificacao do valor do acerto
	if(GetControlValue(form,'valor_acerto')!='' && GetControlValue(form,'valor_acerto')!=0.0){
		if(!ValidateInput('decimal',form,'valor_acerto','Valor do Acerto',0,15,2,false))
				return void(0);
	}
	
	// Solicitar confirmação da passagem do pedido a correctivo para não gerar "de imediato"  a ref MB
	if((GetControlValue(form,'oldEstadoPedido')!=7 && GetControlValue(form,'estadoPedido')==7) || 
	   (GetControlValue(form,'oldEstadoPedidoActo2')!=7 && GetControlValue(form,'estadoPedidoActo2')==7)) {
		if (!confirm('Confirma a passagem do pedido a corretivo?')) {
			return void(0);
		}
	}
	
	document.getElementById("gravar").onclick = function(){};
	document.getElementById("gravar").onkeypress = function(){};
	//document.forms.init.action="ConservatoriasController?action=alteradetalhe";
	document.forms.init.submit();	
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Alteraçao do estado do Pedido para Administradores
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function alteraEstadoAdmin(form){
    
        // check if is complemento preparo
        if(jQuery("span.cmp-submit").is(":visible")){
            if (!cmp.msgs.confirm()) {
                return false;
            }
            document.forms.init.submit();
            return;
        }
        
        var tipoActo1Apr = GetControlValue(form,'tipoPedidoApr');
	var tipoActo2Apr = GetControlValue(form,'tipoPedidoActo2Apr');

	if(GetControlValue(form,'data_apresentacao')!=''){
		if(!VerifyDate4(form,'data_apresentacao','Data de Apresenta\347\343o')){
 			return void(0);
 		}
	}

	// validacoes da passagem para o estado Correctivo
	if(GetControlValue(form,'estadoPedido')==7){
		if(GetControlValue(form,'observacoes')==''){
			alert("Por favor, indique o motivo da altera\347\343o do Acto de " + tipoActo1Apr + ".");
			SetControlFocus(form,'observacoes');
			return void(0);
		}
	}
	if(tipoActo2Apr!='' && GetControlValue(form,'estadoPedidoActo2')==7){
		if(GetControlValue(form,'observacoesActo2')==''){
			alert("Por favor, indique o motivo da altera\347\343o do Acto de " + tipoActo2Apr + ".");
			SetControlFocus(form,'observacoesActo2');
			return void(0);
		}
	}	
	
	// Solicitar confirmação da passagem do pedido a correctivo para não gerar "de imediato"  a ref MB
	if((GetControlValue(form,'oldEstadoPedido')!=7 && GetControlValue(form,'estadoPedido')==7) || 
	   (tipoActo2Apr!='' && GetControlValue(form,'oldEstadoPedidoActo2')!=7 && GetControlValue(form,'estadoPedidoActo2')==7)) {
		if (!confirm('Confirma a passagem do pedido a corretivo?')) {
			return void(0);
		}
	}
	
	document.getElementById("gravar").onclick = function(){};
	document.getElementById("gravar").onkeypress = function(){};
	//document.forms.init.action="ConservatoriasController?action=alteradetalhe";
	document.forms.init.submit();
}

function validaData(tipo, tamanhoLista){

	if(tipo=='locais'){

		if(VerifyDateFeriado(document.getElementById('feriadolocal').value)){
			linkToPost('init','feriadolocalupdate');
		}		
		
	} else {

		var temp = 'update';
		for(var i=0;i<=tamanhoLista;i++){			
			if(document.getElementById('dtFeriado_'+i)!=null){

				if(!VerifyDateFeriado(document.getElementById('dtFeriado_'+i).value)){
					temp = 'notUpdate';
				}

			}
		}

		if(temp=='update'){
			linkToPost('init','feriadosupdate');
		}		
	}
}

function VerifyDateFeriado(date){
	var auxStr = new String(),
	dateStr = new String();
	var dateArray;
	var numDay = new Number();
	var numMonth = new Number();
	var day, month;

	dateStr = date;

	if (dateStr.length != 5) {
		alert("Por favor preencha o feriado "+date+" no formato 'dd-mm'.");			
	  	return false;
	}

	auxStr = dateStr.replace(/[0-9]|-*/g,"");
	if (auxStr.length != 0){
		alert("Por favor preencha o feriado "+date+" no formato 'dd-mm'.");
   	  	return false;
	}

	dateArray = dateStr.split("-");
	if (dateArray.length != 2){
		alert("Por favor preencha o feriado "+date+" no formato 'dd-mm'.");
		return false;
	}
	  
	numDay = parseInt(dateArray[0], 10);
	if ((numDay<=0) || (numDay>=32)) {
		alert("O feriado "+date+" tem o formato inv\341lido. O dia est\341 incorrecto.");
   	  	return false;
	}
	
	numMonth = parseInt(dateArray[1], 10);
	if ((numMonth<=0) || (numMonth>=13)){
		alert("O feriado "+date+" tem o formato inv\341lido. O m\352s est\341 incorrecto.");
		return false;
	}
			
	if(((numMonth==4) || (numMonth==6) || (numMonth==9) || (numMonth==11)) && (numDay==31)){
		alert("O feriado "+date+" tem o formato inv\341lido. O dia est\341 incorrecto.");
	  	return false;
	}
	if((numMonth==2) && (numDay==30)){
		alert("O feriado "+date+" tem o formato inv\341lido. O dia est\341 incorrecto.");
   	  	return false;
	}	
	
	return true;	
}

function validaDadosConservatoria(perfil){
	
	if(perfil!=null && perfil=='SA'){
		if(!FormCheckGeneric(document.init,'nomeCons','Nome','nomeCons')){
			return void(0);
		}
		if(!FormCheckGeneric(document.init,'nifCons','NIF','nifCons')){
			return void(0);
		} else if(!ValidateTaxNumber(document.init,'nifCons','NIF','C')){
			return void(0);
		}
		if(!FormCheckGeneric(document.init,'emailCons','Email','emailCons')){
			return void(0);
		} else if(!VerifyEmailAddress(document.init,'emailCons','Email')){
		   		return void(0);
		}
		if(!FormCheckGeneric(document.init,'moradaCons','Morada','moradaCons')){
			return void(0);
		}		
	}	
	
	if(!FormCheckGeneric(document.init,'feriadoCons','Feriado Local','feriadoCons')){
		return void(0);
	} else if(!VerifyDateFeriado(document.getElementById('feriadoCons').value)){
		return void(0);
	}	
	
	var confirmacao = confirm("Tem a certeza que pretende alterar os dados da Conservat\363ria?");
	if(!confirmacao){
		return void(0);
	}
	
	SetControlValue(document.init,'action','actualizaConservatorias');
	document.forms.init.submit();
}

function validaCriacaoConservatoria(){
	
	if(!FormCheckGeneric(document.init,'codigoCons','C\363digo','codigoCons')){
		return void(0);
	} else if(!ValidateInput('integer',document.init,'codigoCons','Codigo',7,7,0,false)){
		return void(0);
	}
	if(!FormCheckGeneric(document.init,'nomeCons','Nome','nomeCons')){
		return void(0);
	}	
	
	if(!FormCheckGeneric(document.init,'feriadoCons','Feriado Local','feriadoCons')){
		return void(0);
	} else if(!VerifyDateFeriado(document.getElementById('feriadoCons').value)){
		return void(0);
	}
	if(!FormCheckGeneric(document.init,'nifCons','NIF','nifCons')){
		return void(0);
	} else if(!ValidateTaxNumber(document.init,'nifCons','NIF','C')){
		return void(0);
	}
	if(!FormCheckGeneric(document.init,'emailCons','Email','emailCons')){
		return void(0);
	} else if(!VerifyEmailAddress(document.init,'emailCons','Email')){
	   		return void(0);
	}
	if(!FormCheckGeneric(document.init,'moradaCons','Morada','moradaCons')){
		return void(0);
	}	
	
	var confirmacao = confirm("Tem a certeza que pretende criar a Conservat\363ria?");
	if(!confirmacao){
		return void(0);
	}
	
	document.forms.init.submit();
}

function validaInactivacaoConservatoria(){
	
	var confirmacao = confirm("Tem a certeza que pretende eliminar a Conservat\363ria seleccionada?");
	if(!confirmacao){
		return void(0);
	}
	
	SetControlValue(document.init,'action','inactivarConservatoria');
	document.forms.init.submit();
}

function validaInactivacaoTemporaria(){
	
	if(!FormCheckGeneric(document.init,'data_inicio_inactivacao','In\355cio','data_inicio_inactivacao')){
		return void(0);
	} else if(!VerifyDateSemLimite('data_inicio_inactivacao','In\355cio')){
		return void(0);
	}
	if(!FormCheckGeneric(document.init,'data_fim_inactivacao','Fim','data_fim_inactivacao')){
		return void(0);
	} else if(!VerifyDateSemLimite('data_fim_inactivacao','Fim')){
		return void(0);
	}	
	if(!VerifyDate2(document.getElementById('data_inicio_inactivacao').value,document.getElementById('data_fim_inactivacao').value)){
 		alert("A Data de Fim deve ser posterior \340 Data de In\355cio.");
  		return void(0);
 	}
	if(!FormCheckGeneric(document.init,'motivo_inactivacao','Motivo','motivo_inactivacao')){
		return void(0);
	}
	
	var confirmacao = confirm("Tem a certeza que pretende inactivar a Conservat\363ria no per\355odo seleccionado?");
	if(!confirmacao){
		return void(0);
	}
	
	SetControlValue(document.init,'action','inactivarTemporariamente');
	document.forms.init.submit();
}

function formDistribuicao(){
	document.forms.init.submit();
}

function formUpdate(){

	var confirmacao = confirm("Tem a certeza que pretende importar a nova Distribui\347\343o? Por motivos de seguran\347a, ser\341 criada uma c\363pia da actual Distribui\347\343o.");
	if(!confirmacao){
		return void(0);
	}
	
	document.forms.init.action="ConservatoriasController?action=confirmaUpdateDistribuicao";
	document.forms.init.submit();
}

function validateResetPassword(codigoUser){

	cont=confirm("Tem a certeza que pretende fazer reset da Password do Utilizador?");
	
	if(!cont){
		return void(0);
	}
	
	SetControlValue(document.init,'action','usersResetPass');
	SetControlValue(document.init,'codigoUser',codigoUser);
	
	document.forms.init.submit();
}

function validateTornarAdministrador(codigoUser){

	cont=confirm("Tem a certeza que pretende atribuir o perfil de 'Administrador de Conservat\363ria' ao Utilizador?");
	
	if(!cont){
		return void(0);
	}
	
	SetControlValue(document.init,'action','usersAtribuirPerfilAdmin');
	SetControlValue(document.init,'codigoUser',codigoUser);
	
	document.forms.init.submit();
}

function validaConteudosFAQs()
{
	if(document.getElementById('idFilenetFAQ').value == "")
	{
		alert("Por favor, introduza o ficheiro.");
		return void(0);
	}
	
	if(!document.getElementById('portugues').checked &&
		!document.getElementById('ingles').checked)
	{
		alert("Por favor, seleccione o idioma do documento.");
		return void(0);
	}
	
	if(!document.getElementById('doc').checked &&
		!document.getElementById('pdf').checked)
	{
		alert("Por favor, seleccione o tipo de ficheiro do documento.");
		return void(0);
	}
		
	SetControlValue(document.init,'action','updateConteudosFAQs');
	document.forms.init.submit();
}

function validaConteudosNoticias()
{
	if(document.getElementById('titulo').value == "")
	{
		alert("Por favor, introduza o t\355tulo da \341rea.");
		return void(0);
	}
	
	if(document.getElementById('conteudo').value == "")
	{
		alert("Por favor, introduza o conteudo da not\355cia.");
		return void(0);
	}
	else if (document.getElementById('conteudo').value.length > 500)
	{
		alert("O conteudo da not\355cia tem um tamanho m\341ximo de 500 caracteres.");
		return void(0);
	}
	
	if(!document.getElementById('portugues').checked &&
		!document.getElementById('ingles').checked)
	{
		alert("Por favor, seleccione o idioma do documento.");
		return void(0);
	}
	
	if(document.getElementById('validade').checked)
	{
		if(FormCheckGeneric(document.init,'dataInicialValidade','In\355cio','dataInicialValidade'))
		{
			if(!VerifyDate3(document.init,'dataInicialValidade','In\355cio'))
		 		return void(0);
			
		}
		if(FormCheckGeneric(document.init,'dataFinalValidade','Fim','dataFinalValidade'))
		{
			if(!VerifyDate3(document.init,'dataFinalValidade','Fim'))
		 		return void(0);
		}	
		if(!VerifyDate2(document.getElementById('dataInicialValidade').value,document.getElementById('dataFinalValidade').value)){
	 		alert("A data final deve ser posterior a data inicial.");
	  		return void(0);
	 	}
	}
	
	if (document.getElementById('to').value == "new")
	{
		SetControlValue(document.init,'action','insertConteudosNoticias');
	}
	else if (document.getElementById('to').value == "edit")
	{
		SetControlValue(document.init,'action','updateConteudosNoticias');
	}

	document.forms.init.submit();
}

function validaConteudosAvisos()
{
	
	if(document.getElementById('conteudoPT').value == "")
	{
		alert("Por favor, introduza o conte\372do do aviso em Portugu\352s.");
		return void(0);
	}
	else if (document.getElementById('conteudoPT').value.length > 500)
	{
		alert("O conte\372do do aviso tem um tamanho m\341ximo de 500 caracteres.");
		return void(0);
	}
	
	if(document.getElementById('conteudoEN').value == "")
	{
		alert("Por favor, introduza o conte\372do do aviso em Ingl\352s.");
		return void(0);
	}
	else if (document.getElementById('conteudoEN').value.length > 500)
	{
		alert("O conte\372do do aviso tem um tamanho m\341ximo de 500 caracteres.");
		return void(0);
	}
	
	if(document.getElementById('validade').checked)
	{
		if(FormCheckGeneric(document.init,'dataInicialValidade','da data inicial','dataInicialValidade'))
		{
			
			if(!VerifyDate3(document.init,'dataInicialValidade','da data inicial'))
		 		return void(0);
						
		}
		if(FormCheckGeneric(document.init,'dataFinalValidade','da data final','dataFinalValidade'))
		{
			
			if(!VerifyDate3(document.init,'dataFinalValidade','da data final'))
		 		return void(0);
				
			
		}	
		if(!VerifyDate2(document.getElementById('dataInicialValidade').value,document.getElementById('dataFinalValidade').value)){
	 		alert("A data final deve ser posterior \340 data inicial.");
	  		return void(0);
	 	}
	}

	document.forms.init.submit();
}
