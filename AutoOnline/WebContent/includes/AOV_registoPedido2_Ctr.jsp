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

function validaRegistoPedido2(){

	if(!allValues2()){
		return void(0);
	}	
	
	document.forms.init.submit();
}

function ValidacaoSujeitos(sujA, divSujA, sujP, divSujP, sujL, divSujL, sujUDisabled, divSujU, sujU, sujUName, divCheckSujU) {

	this.sujA=sujA;	
	this.divSujA=divSujA;
	this.sujP=sujP;
	this.divSujP=divSujP;
	this.sujL=sujL;
	this.divSujL=divSujL;
	this.sujUDisabled=sujUDisabled;	
	this.divSujU=divSujU;
	this.sujU=sujU;
	this.sujUName=sujUName;
	this.divCheckSujU=divCheckSujU;
}

function setSujeitos(p, v, i){
		
	//Certificado de Cidadao
	if(p.tipoCertificado=="C"){
		
		if(p.cancelamentoMatricula){
			defaultCidadao('A');		
		
		} else if(p.alteracaoLocacao){
			defaultCidadao('A');		
		
		} else if(p.transmissaoLocador){
			defaultCidadao('L');		
		
		} else if(p.transmissaoLocatario){
			defaultCidadao('A');		
		
		} else if(p.alteracaoNomeMorada){
			defaultCidadao('A');		
		
		} else if(p.extincaoReserva || p.extincaoLocacao){
			defaultCidadao('A');		
		
		} else if(p.compravenda && p.locacao){
			defaultCidadao('L');		
		
		} else if(p.compravenda){
			defaultCidadao('A');		
		
		} else if(p.locacao){
			defaultCidadao('A');
		
		} else if(p.hipotecaLegal || p.hipotecaJudicial || p.hipotecaVoluntaria){
			defaultCidadao('A');
		
		} else if(p.cancelamentoHipoteca || p.cancelamentoRegistoAccao || p.cancelamentoPenhora){
			defaultCidadao('A');
			
		} else if(p.transmissaoPartilhaHeranca || p.transmissaoPartilhaDivorcio || p.transmissaoDoacao || p.transmissaoFusao){
			defaultCidadao('A');
			
		} else if(p.segundaViaMatricula || p.registoAccao || p.decisaoJudicial){
			defaultCidadao('A');
                        
		}else if(p.transferenciaPropriedadeEspecial || p.transferenciaPropriedadeALD){
                        defaultCidadao('P');
                                           
                }else if(p.certificadoMatriculaEspecial){
                        defaultCidadao('A');                                          
                }
	}
	
	//Certificado de Revendedor
	if(p.tipoCertificado=="R"){
		
		if(p.cancelamentoMatricula){
			defaultRevendedor('A');		
		
		} else if(p.alteracaoLocacao){
			defaultRevendedor('A');		
		
		} else if(p.transmissaoLocador){
			defaultRevendedor('L');		
		
		} else if(p.transmissaoLocatario){
			defaultRevendedor('A');		
		
		} else if(p.alteracaoNomeMorada){
			defaultRevendedor('A');		
		
		} else if(p.extincaoReserva || p.extincaoLocacao){
			defaultRevendedor('A');		
		
		} else if(p.compravenda && p.locacao){
			defaultRevendedor('P');		
		
		} else if(p.locacao){
			defaultRevendedor('A');		
		
		} else if(p.compravenda && p.hipotecaVoluntaria){
			if(v.repA && v.repAcert){
				defaultRevendedor('A');			
			}			
			if(v.repP && v.repPcert){
				defaultRevendedor('P');	
			}
			if(v.repL && v.repLcert){
				defaultRevendedor('L');	
			}
			
		} else if(p.compravenda){
			if(v.repA && v.repAcert){
				defaultRevendedor('A');			
			}			
			if(v.repP && v.repPcert){
				defaultRevendedor('P');	
			}		

		} else if(p.hipotecaLegal || p.hipotecaJudicial || p.hipotecaVoluntaria){
			if(v.repA && v.repAcert){
				defaultRevendedor('A');			
			}			
			if(v.repP && v.repPcert){
				defaultRevendedor('P');	
			}
		
		} else if(p.cancelamentoHipoteca || p.cancelamentoRegistoAccao || p.cancelamentoPenhora){
			defaultRevendedor('A');
		
		} else if(p.transmissaoDoacao || p.transmissaoFusao){
			if(v.repA && v.repAcert){
				defaultRevendedor('A');			
			}			
			if(v.repP && v.repPcert){
				defaultRevendedor('P');	
			}
			
		} else if(p.segundaViaMatricula || p.registoAccao || p.decisaoJudicial){
			defaultRevendedor('A');
                        
		}else if(p.transferenciaPropriedadeEspecial || p.transferenciaPropriedadeALD){
                        if(v.repA && v.repAcert){
				defaultRevendedor('A');			
			}			
			if(v.repP && v.repPcert){
				defaultRevendedor('P');	
			}                     
                }else if(p.certificadoMatriculaEspecial){
                        defaultRevendedor('A'); 
                }
	}
		
	
	//divs dos sujeitos
	if(i.sujA){
		document.getElementById(i.divSujA).style.display = 'block';
	}else{
		document.getElementById(i.divSujA).style.display = 'none';
	}
	if(i.sujP){
		document.getElementById(i.divSujP).style.display = 'block';
	}else{
		document.getElementById(i.divSujP).style.display = 'none';
	}
	if(i.sujL){
		document.getElementById(i.divSujL).style.display = 'block';
	}else{
		document.getElementById(i.divSujL).style.display = 'none';
	}
	if(i.sujUDisabled){
		document.getElementById(i.divSujU).style.display = 'none';
	}else{
		document.getElementById(i.divSujU).style.display = 'block';
		document.getElementById(i.sujUName).checked = !i.sujU;
		if(i.sujU){
			document.getElementById(i.divCheckSujU).style.display = 'block';
		}else{
			document.getElementById(i.divCheckSujU).style.display = 'none';
		}
	}
        
              // new feature  
              if(p.transferenciaPropriedadeEspecial && p.tipoCertificado!=="R" && jQuery("input[name=numid_sujA]").val() === '000000000'){                    
                   jQuery("input[name=numid_sujA]").val('');
                   jQuery("input[name=tipoid_sujA]").prop('checked',false);      
              }
              
}

function defaultCidadao(sujeito){
	
	SetControlValue(document.init,'nome_suj'+sujeito,GetControlValue(document.init,'certificadoNome'));
	document.getElementById('nome_suj'+sujeito).disabled = true;
	SetControlValue(document.init,'numid_suj'+sujeito,GetControlValue(document.init,'certificadoDocumento'));
	document.getElementById('numid_suj'+sujeito).disabled = true;			
	document.getElementById('tipoid1_suj'+sujeito).checked = true;
	document.getElementById('tipoid1_suj'+sujeito).disabled = true;
	document.getElementById('tipoid2_suj'+sujeito).disabled = true;
	document.getElementById('tipoid3_suj'+sujeito).disabled = true;
	document.getElementById('outroid_suj'+sujeito).disabled = true;
}

function defaultRevendedor(sujeito){

	var nifIndividual = GetControlValue(document.init,'certificadoNif');
	
	SetControlValue(document.init,'nome_suj'+sujeito,GetControlValue(document.init,'certificadoNomeEmpresa'));	
	document.getElementById('nome_suj'+sujeito).disabled = true;
	if(nifIndividual.charAt(0) != "1" && nifIndividual.charAt(0)!="2"){
		SetControlValue(document.init,'numid_suj'+sujeito,GetControlValue(document.init,'certificadoNif'));
		document.getElementById('numid_suj'+sujeito).disabled = true;
		document.getElementById('tipoid2_suj'+sujeito).checked = true;
		document.getElementById('tipoid1_suj'+sujeito).disabled = true;
		document.getElementById('tipoid2_suj'+sujeito).disabled = true;
		document.getElementById('tipoid3_suj'+sujeito).disabled = true;
		document.getElementById('outroid_suj'+sujeito).disabled = true;					
	}else{
		document.getElementById('tipoid2_suj'+sujeito).checked = false;
		document.getElementById('tipoid2_suj'+sujeito).disabled = true;
	}
	SetControlValue(document.init,'nif_suj'+sujeito,GetControlValue(document.init,'certificadoNif'));
	document.getElementById('nif_suj'+sujeito).disabled = true;
	if(GetControlValue(document.init,'morada_suj'+sujeito)==""){
		SetControlValue(document.init,'morada_suj'+sujeito,GetControlValue(document.init,'certificadoMorada'));
	}
	if(GetControlValue(document.init,'codpostal4_suj'+sujeito)==""){
		SetControlValue(document.init,'codpostal4_suj'+sujeito,GetControlValue(document.init,'certificadoCP4'));
	}
	if(GetControlValue(document.init,'codpostal3_suj'+sujeito)==""){
		SetControlValue(document.init,'codpostal3_suj'+sujeito,GetControlValue(document.init,'certificadoCP3'));
	}
	if(GetControlValue(document.init,'localidade_suj'+sujeito)==""){
		SetControlValue(document.init,'localidade_suj'+sujeito,GetControlValue(document.init,'certificadoLocalidade'));
	}
}

function allValues2(){
	
	//sujeito activo
	if(document.getElementById('nif_sujA').value!=""){
		if(document.getElementById('tipoid2_sujA').checked){
			if(!ValidateTaxNumber(document.init,'nif_sujA','<fmt:message bundle="${content}" key="interv.satitle2" />','C'))
					return void(0);
		} else {
			if(!ValidateTaxNumber(document.init,'nif_sujA','<fmt:message bundle="${content}" key="interv.satitle2" />','S'))
					return void(0);
		}
	}	
	if(GetControlValue(document.init,'email_sujA')!=''){
	   if(!VerifyEmailAddress(document.init,'email_sujA','<fmt:message bundle="${content}" key="interv.saemail" />'))
	   		return void(0);
	}
	
	//sujeito passivo
	if(document.getElementById('nif_sujP').value!=""){
		if(document.getElementById('tipoid2_sujP').checked){
			if(!ValidateTaxNumber(document.init,'nif_sujP','<fmt:message bundle="${content}" key="interv.sptitle2" />','C'))
					return void(0);
		} else {
			if(!ValidateTaxNumber(document.init,'nif_sujP','<fmt:message bundle="${content}" key="interv.sptitle2" />','S'))
					return void(0);
		}
	}
	if(GetControlValue(document.init,'email_sujP')!=''){
	   if(!VerifyEmailAddress(document.init,'email_sujP','<fmt:message bundle="${content}" key="interv.spemail" />'))
	   		return void(0);
	}
	
	//locatario
	if(document.getElementById('nif_sujL').value!=""){
		if(document.getElementById('tipoid2_sujL').checked){
			if(!ValidateTaxNumber(document.init,'nif_sujL','<fmt:message bundle="${content}" key="interv.sltitle" />','C'))
					return void(0);
		} else {
			if(!ValidateTaxNumber(document.init,'nif_sujL','<fmt:message bundle="${content}" key="interv.sltitle" />','S'))
					return void(0);
		}
	}
	if(GetControlValue(document.init,'email_sujL')!=''){
	   if(!VerifyEmailAddress(document.init,'email_sujL','<fmt:message bundle="${content}" key="interv.slemail" />'))
	   		return void(0);
	}
	
	//utilizador
	if(document.getElementById('nif_sujU').value!=""){
		if(document.getElementById('tipoid2_sujU').checked){
			if(!ValidateTaxNumber(document.init,'nif_sujU','<fmt:message bundle="${content}" key="interv.sutitle" />','C'))
					return void(0);
		} else {
			if(!ValidateTaxNumber(document.init,'nif_sujU','<fmt:message bundle="${content}" key="interv.sutitle" />','S'))
					return void(0);
		}
	}

	//certidão comercial para pessoas colectivas
		
	if(document.getElementById('tipoid2_sujA').checked)
		validaTamanhoCertidaoComercial('certidao1_sujA','certidao2_sujA','certidao3_sujA');
	
	if(document.getElementById('tipoid2_sujP').checked)
		validaTamanhoCertidaoComercial('certidao1_sujP','certidao2_sujP','certidao3_sujP');  

	if(document.getElementById('tipoid2_sujL').checked)
		validaTamanhoCertidaoComercial('certidao1_sujL','certidao2_sujL','certidao3_sujL'); 
		
	return true;
}

//--><!]]></script>