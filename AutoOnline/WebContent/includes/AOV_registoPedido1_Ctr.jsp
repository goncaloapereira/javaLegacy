<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>

<script type="text/javascript"><!--//--><![CDATA[//><!--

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

function ValidacaoPedido(tipoCertificado, compravenda, compravendaName, reserva, reservaName, locacao, locacaoName, extincaoReserva, extincaoLocacao, extincaoName, alteracaoNomeMorada, alteracaoMorada, alteracaoMoradaName, alteracaoNome, alteracaoNomeName, transmissaoLocatario, transmissaoLocador, conversaoName, alteracaoLocacao, cancelamentoMatricula, outroName, hipotecaLegal, hipotecaName, hipotecaJudicial, hipotecaVoluntaria, cancelamentoHipoteca, transmissaoDoacao, outrasCausasName, transmissaoPartilhaHeranca, transmissaoPartilhaDivorcio, segundaViaMatricula, segundaViaMatriculaName, registoAccao, registoAccaoName, cancelamentoRegistoAccao, decisaoJudicial, penhora, cancelamentoPenhora, transmissaoFusao, transferenciaPropriedadeEspecial, certificadoMatriculaEspecial, certificadoMatriculaEspecialName, transferenciaPropriedadeALD) {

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
	this.hipotecaLegal=hipotecaLegal;
	this.hipotecaName=hipotecaName;
	this.hipotecaJudicial=hipotecaJudicial;
	this.hipotecaVoluntaria=hipotecaVoluntaria;
	this.cancelamentoHipoteca=cancelamentoHipoteca;
	this.transmissaoDoacao=transmissaoDoacao;
	this.outrasCausasName=outrasCausasName;
	this.transmissaoPartilhaHeranca=transmissaoPartilhaHeranca;
	this.transmissaoPartilhaDivorcio=transmissaoPartilhaDivorcio;
	this.segundaViaMatricula=segundaViaMatricula;
	this.segundaViaMatriculaName=segundaViaMatriculaName;
	this.registoAccao=registoAccao;
	this.registoAccaoName=registoAccaoName;
	this.cancelamentoRegistoAccao=cancelamentoRegistoAccao;
	this.decisaoJudicial=decisaoJudicial;
	this.penhora=penhora;
	this.cancelamentoPenhora=cancelamentoPenhora;
	this.transmissaoFusao=transmissaoFusao;
        this.transferenciaPropriedadeEspecial = transferenciaPropriedadeEspecial;
        this.certificadoMatriculaEspecial=certificadoMatriculaEspecial;
        this.certificadoMatriculaEspecialName=certificadoMatriculaEspecialName;
        this.transferenciaPropriedadeALD = transferenciaPropriedadeALD;
}

function setPedido(p, v){    
		
	escondeDivsPedido(p);	
		
	document.getElementById(p.compravendaName).checked = p.compravenda;
	document.getElementById(p.reservaName).checked = p.reserva;
	document.getElementById(p.locacaoName).checked = p.locacao;
	
	if(p.extincaoReserva || p.extincaoLocacao || p.cancelamentoHipoteca || p.cancelamentoRegistoAccao || p.cancelamentoPenhora){
		document.getElementById(p.extincaoName).checked = true;
	} else {
		document.getElementById(p.extincaoName).checked = false;
	}
	if(p.transmissaoLocatario || p.transmissaoLocador || p.alteracaoLocacao || p.cancelamentoMatricula || p.decisaoJudicial){
		document.getElementById(p.outroName).checked = true;
	}
	if(p.compravenda){
		document.getElementById('datanegocio').disabled = false;
		document.getElementById('checkRentacar').disabled = false;	
	}
        // procedimento especial - transferencia propiedade especial
        if(p.transferenciaPropriedadeEspecial){
             document.getElementById('datanegocio').disabled = false;
             document.getElementById('checkTransferenciaPropriedadeEspecial').checked = true;
        }
        // transferencia ALD - 2015 June        
        if (p.transferenciaPropriedadeALD){
             document.getElementById('datanegocio').disabled = false;
             document.getElementById('checkTransferenciaPropriedadeALD').checked = true;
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
	if(p.extincaoReserva || p.extincaoLocacao || p.cancelamentoHipoteca || p.cancelamentoRegistoAccao || p.cancelamentoPenhora){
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
	if(p.transmissaoLocador || p.transmissaoLocatario || p.alteracaoLocacao){
		document.getElementById('datanegocio').disabled = false;
	}
	if(p.hipotecaLegal || p.hipotecaJudicial || p.hipotecaVoluntaria){
		document.getElementById(p.hipotecaName).checked = true;
		document.getElementById('quantiaHPA').disabled = false;
		if (!p.hipotecaVoluntaria)
			document.getElementById('tribunalHPA').disabled = false;
	}
	if(p.transmissaoDoacao || p.transmissaoPartilhaHeranca || p.transmissaoPartilhaDivorcio || p.transmissaoFusao){
		document.getElementById(p.outrasCausasName).checked = true;
		document.getElementById('datanegocio').disabled = false;
		document.getElementById('checkRentacar').disabled = false;
	}
	if(p.segundaViaMatricula){
		document.getElementById(p.segundaViaMatriculaName).checked = true;
	}
              if(p.certificadoMatriculaEspecial){                  
                            document.getElementById(p.certificadoMatriculaEspecialName).checked = true;
               } 
	if(p.registoAccao || p.decisaoJudicial){
		if(p.registoAccao){
			document.getElementById(p.registoAccaoName).checked = true;
		}
		document.getElementById('dataAA').disabled = false;
		document.getElementById('tribunalAA').disabled = false;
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
		
		} else if(p.compravenda && p.hipotecaVoluntaria){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLcertName).disabled = true;
				
		} else if(p.compravenda && p.cancelamentoHipoteca){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
				
		} else if(p.compravenda){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.hipotecaLegal || p.hipotecaJudicial || p.hipotecaVoluntaria){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
			document.getElementById(v.repPcertName).disabled = true;
		
		} else if(p.transmissaoDoacao || p.transmissaoFusao){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.cancelamentoHipoteca || p.segundaViaMatricula || p.registoAccao || p.cancelamentoRegistoAccao || p.decisaoJudicial || p.cancelamentoPenhora || p.certificadoMatriculaEspecial){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.transmissaoPartilhaHeranca){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		}  else if(p.transmissaoPartilhaDivorcio){
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPcertName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.transferenciaPropriedadeEspecial || p.transferenciaPropriedadeALD){
                        document.getElementById(v.repAName).disabled = true;
                        document.getElementById(v.repPName).disabled = true;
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
		
		} else if(p.compravenda && p.hipotecaVoluntaria){
			// Permite todas as combinacoes
				
		} else if(p.compravenda && p.cancelamentoHipoteca){
			document.getElementById(v.repLName).disabled = true;
				
		} else if(p.compravenda){
			document.getElementById(v.repLName).disabled = true;

		} else if(p.hipotecaLegal || p.hipotecaJudicial || p.hipotecaVoluntaria){
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.cancelamentoHipoteca || p.segundaViaMatricula || p.registoAccao || p.cancelamentoRegistoAccao || p.cancelamentoPenhora || p.certificadoMatriculaEspecial){
			v.repA = true;
			v.repAcert = true;
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;

		} else if (p.transmissaoDoacao || p.transmissaoFusao){
			document.getElementById(v.repLName).disabled = true;
		
		} else if (p.transmissaoPartilhaHeranca || p.decisaoJudicial){
			v.repA = true;
			v.repAcert = true;
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
                        
                }else if(p.transferenciaPropriedadeEspecial || p.transferenciaPropriedadeALD){
                        document.getElementById(v.repAName).disabled = true;       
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
		
		} else if(p.compravenda && p.hipotecaVoluntaria){
			// Permite todas as combinacoes
			
		} else if(p.compravenda && p.cancelamentoHipoteca){
			document.getElementById(v.repLName).disabled = true;
				
		} else if(p.compravenda){
			document.getElementById(v.repLName).disabled = true;

		} else if(p.hipotecaLegal || p.hipotecaJudicial || p.hipotecaVoluntaria){
			document.getElementById(v.repLName).disabled = true;
		
		} else if(p.cancelamentoHipoteca || p.segundaViaMatricula || p.registoAccao || p.cancelamentoRegistoAccao || p.decisaoJudicial | p.cancelamentoPenhora || p.certificadoMatriculaEspecial){
			v.repA = true;			
			v.repAcert = true;
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
			document.getElementById(v.repAcertName).disabled = true;

		} else if (p.transmissaoDoacao || p.transmissaoFusao){
			document.getElementById(v.repLName).disabled = true;
		
		} else if (p.transmissaoPartilhaHeranca){
			v.repA = true;			
			v.repAcert = true;
			document.getElementById(v.repAName).disabled = true;
			document.getElementById(v.repPName).disabled = true;
			document.getElementById(v.repLName).disabled = true;
			document.getElementById(v.repAcertName).disabled = true;
		
		} else if (p.transmissaoPartilhaDivorcio){
			document.getElementById(v.repLName).disabled = true;
		
		}else if(p.transferenciaPropriedadeEspecial || p.transferenciaPropriedadeALD){
                        document.getElementById(v.repAName).disabled = true;       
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
        document.getElementById('divPedido11').style.display = 'none';
        document.getElementById('divPedido12').style.display = 'none';
        document.getElementById('divPedido13').style.display = 'none';
	
	if(p.transmissaoLocatario || p.transmissaoLocador || p.cancelamentoMatricula || p.alteracaoLocacao || p.registoAccao || p.decisaoJudicial){
		document.getElementById('divPedido7').style.display = 'block';
	
	} else if(p.alteracaoNomeMorada){
		document.getElementById('divPedido9').style.display = 'block';
	} else if(p.extincaoReserva || p.extincaoLocacao || p.cancelamentoHipoteca || p.cancelamentoRegistoAccao || p.cancelamentoPenhora){
		if(p.compravenda){
			document.getElementById('divPedido2').style.display = 'block';
		}
		document.getElementById('divPedido8').style.display = 'block';
	} else if(p.compravenda && p.locacao){
		document.getElementById('divPedido2').style.display = 'block';
		document.getElementById('divPedido4').style.display = 'block';
	} else if(p.locacao){
		document.getElementById('divPedido4').style.display = 'block'; 
	}else if(p.hipotecaLegal || p.hipotecaJudicial || p.hipotecaVoluntaria){ 
		document.getElementById('divPedido5').style.display = 'block';
		if(p.compravenda){
			document.getElementById('divPedido2').style.display = 'block';
		}
	} else if(p.compravenda || p.reserva){
		document.getElementById('divPedido2').style.display = 'block';	
	} else if(p.transmissaoDoacao || p.transmissaoPartilhaHeranca || p.transmissaoPartilhaDivorcio){
		document.getElementById('divPedido3').style.display = 'block';	
	} else if (p.segundaViaMatricula){
		document.getElementById('divPedido10').style.display = 'block';
        } else if (p.certificadoMatriculaEspecial){
                document.getElementById('divPedido11').style.display = 'block'; 
        }else if (p.transferenciaPropriedadeEspecial){
                document.getElementById('divPedido12').style.display = 'block';
        }else if(p.transferenciaPropriedadeALD){
                document.getElementById('divPedido13').style.display = 'block';
	} else if (p.transmissaoFusao){
		document.getElementById('divPedido2').style.display = 'block';
		document.getElementById('divPedido3').style.display = 'block';
	}
}

function allValues(){

	if(!FormCheckGeneric(document.init,'matricula','<fmt:message bundle="${content}" key="vd.matricula" />','matricula')){
		return void(0);
	}
	
	if(GetControlValue(document.init,'datanegocio')!=""){
		if(!VerifyDate(document.init,'datanegocio','<fmt:message bundle="${content}" key="pedido.datesale" />'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'datacontrato')!=""){
		if(!VerifyDate(document.init,'datacontrato','<fmt:message bundle="${content}" key="pedido.contratdate" />'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'quantia_reserva')!=""){
		if(!ValidateInput('decimal',document.init,'quantia_reserva','<fmt:message bundle="${content}" key="script.label1" />',0,15,2,false))
	 		return void(0);
	}
	if(GetControlValue(document.init,'clausulapenal_reserva')!=""){
		if(!ValidateInput('decimal',document.init,'clausulapenal_reserva','<fmt:message bundle="${content}" key="script.label2" />',0,15,2,false))
	 		return void(0);
	}
	if(GetControlValue(document.init,'datainicio_locacao')!=""){
		if(!VerifyDateSemLimite('datainicio_locacao','<fmt:message bundle="${content}" key="script.label3" />'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'datafim_locacao')!=""){
		if(!VerifyDateSemLimite('datafim_locacao','<fmt:message bundle="${content}" key="script.label4" />'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'datacontrato')!="" && GetControlValue(document.init,'datainicio_locacao')!=""){
		if(!VerifyDate2(GetControlValue(document.init,'datacontrato'),GetControlValue(document.init,'datainicio_locacao'))){
	 		alert("<fmt:message bundle="${content}" key="script.mandatory16" />");
	  		SetControlFocus(document.init,'datainicio_locacao');
	 		return void(0);
	 	}
	}
	if(GetControlValue(document.init,'datainicio_locacao')!="" && GetControlValue(document.init,'datafim_locacao')!=""){
		if(!VerifyDate2(GetControlValue(document.init,'datainicio_locacao'),GetControlValue(document.init,'datafim_locacao'))){
	 		alert("<fmt:message bundle="${content}" key="script.mandatory17" />");
	  		SetControlFocus(document.init,'datainicio_locacao');
	 		return void(0);
		}
	}
	if(GetControlValue(document.init,'dataAA')!=""){
		if(!VerifyDate(document.init,'dataAA','<fmt:message bundle="${content}" key="pedido.date" />'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'dataapresentacao_extincao')!=""){
		if(!VerifyDate(document.init,'dataapresentacao_extincao','<fmt:message bundle="${content}" key="script.label5" />'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'dataapresentacao_outro')!=""){
		if(!VerifyDate(document.init,'dataapresentacao_outro','<fmt:message bundle="${content}" key="script.label5" />'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'DataEmissao_repA')!=""){
		if(!VerifyDate(document.init,'DataEmissao_repA','<fmt:message bundle="${content}" key="interv.repsaemissiondate" />'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'email_repA')!=''){
	   if(!VerifyEmailAddress(document.init,'email_repA','<fmt:message bundle="${content}" key="interv.repsaemail" />'))
	   		return void(0);
	}
	if(GetControlValue(document.init,'DataEmissao_repP')!=""){
		if(!VerifyDate(document.init,'DataEmissao_repP','<fmt:message bundle="${content}" key="interv.repspemissiondate" />'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'email_repP')!=''){
	   if(!VerifyEmailAddress(document.init,'email_repP','<fmt:message bundle="${content}" key="interv.repspemail" />'))
	   		return void(0);
	}
	if(GetControlValue(document.init,'DataEmissao_repL')!=""){
		if(!VerifyDate(document.init,'DataEmissao_repL','<fmt:message bundle="${content}" key="interv.repslemissiondate" />'))
	 		return void(0);
	}
	if(GetControlValue(document.init,'email_repL')!=''){
	   if(!VerifyEmailAddress(document.init,'email_repL','<fmt:message bundle="${content}" key="interv.repslemail" />'))
	   		return void(0);
	}
		
	return true;
}

function makeAllReadOnlyExceptSubmit1(){

	if(document.getElementById('estadoPedido').value=="Correctivo" || 
			document.getElementById('estadoPedido2').value=="Correctivo"){
		
		var f = document.getElementById("init");
		var inputs = f.getElementsByTagName("input");
		for(var i = 0; i < inputs.length; i++){
			inputs[i].disabled = true;
		}
		inputs = f.getElementsByTagName("select");
		for(i = 0; i < inputs.length; i++){
			inputs[i].disabled = true;
		}

		//campos que podem ser alterados no estado correctivo
		if(p.compravenda || p.transmissaoFusao){
			document.getElementById('checkRentacar').disabled = false;	
		}
		if(p.compravenda && p.reserva){
			document.getElementById('quantia_reserva').disabled = false;
			document.getElementById('clausulapenal_reserva').disabled = false;	
		}
		if(p.locacao){
			document.getElementById('datainicio_locacao').disabled = false;
			document.getElementById('datafim_locacao').disabled = false;
		}
		if(p.extincaoReserva || p.extincaoLocacao || p.cancelamentoHipoteca || p.cancelamentoRegistoAccao || p.cancelamentoPenhora){
			document.getElementById('numordem_extincao').disabled = false;
			document.getElementById('dataapresentacao_extincao').disabled = false;
		}	
		if(p.alteracaoNomeMorada){
			document.getElementById('nome_anterior').disabled = false;
		}	
		if(p.transmissaoLocatario || p.alteracaoLocacao){
			document.getElementById('numordem_outro').disabled = false;
			document.getElementById('dataapresentacao_outro').disabled = false;
		}
		if(p.hipotecaLegal || p.hipotecaJudicial || p.hipotecaVoluntaria){
			document.getElementById('quantiaHPA').disabled = false;
			if (!p.hipotecaVoluntaria){
				document.getElementById('tribunalHPA').disabled = false;
			}
		}
		if(p.registoAccao || p.decisaoJudicial){
			document.getElementById('dataAA').disabled = false;
			document.getElementById('tribunalAA').disabled = false;
		}
		
	}
}

//--><!]]></script>