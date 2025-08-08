<%@page import="application.properties.Constants"%>
<%@page import="application.properties.AppProperties"%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%AppProperties props2 = new AppProperties();%>
<script type="text/javascript"><!--//--><![CDATA[//><!--
    
jQuery(document).ready(function () {
        var e = jQuery("div.path span.request-description");
        e.html(e.text().replace(/ALD/g,'<span style="text-transform: uppercase;">ald</span>')); 
});    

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
// FUNCOES GENERICAS
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function GetControlValue(form,controlname){
	if (!form.elements[controlname]) return "";
	return(form.elements[controlname].value);
}

function SetControlValue(form,controlname,controlvalue){
  form.elements[controlname].value = controlvalue;
}

function SetControlFocus(form,controlname){
	form.elements[controlname].focus();
}

function FormCheckGeneric(form,controlname,fieldName,controlsetfocus){
	
	if(GetControlValue(form,controlname)==""){
		alert("<fmt:message bundle="${content}" key="script.mandatory"><fmt:param>"+fieldName+"</fmt:param></fmt:message>");
		SetControlFocus(form,controlsetfocus);
		return(false);
	}else{
		return(true);
	}
}

function changeComboValue(formname, selectname, hiddenname){
var e;
var ed;
var estado;  

    e = document.getElementById(selectname);
    ed = document.getElementById(hiddenname);
    estado = (e.value=="")?"":e[e.selectedIndex].text;
    ed.value = estado;
}

//////////////////////////////////////////////////////////////////////////////////////////////////////////
// inputype = "decimal","integer","string"
//
// runtime = "true","false" - Se for true significa que está a validar no momento do input.
//				Se for false está a validar à posteiori

//KeyPressMaxLength('FieldAmount2',15)
/////////////////////////////////////////////////////

function ValidateInput(inputype,form,controlname,fieldname,minlen,maxlen,decimalplaces,runtime,evt){
var elem = new String();
var fieldvalue = new String();
var fieldvalueaux = new String();
var re;


	fieldvalue = GetControlValue(form,controlname)

	if(runtime){
		if(inputype == "decimal")
			if(navigator.appName == "Netscape")
				return (((evt.which >=48 && evt.which <= 57) || evt.which == 44 || evt.which == 0 || evt.which == 8)
				       && (fieldvalue.length<maxlen || maxlen==0));
			else
				if(((window.event.keyCode < 48 || window.event.keyCode > 57) && window.event.keyCode != 44) || (fieldvalue.length>=maxlen && maxlen>0))
					window.event.keyCode = "";
	    
	    if(inputype == "decimalNeg")
			if(navigator.appName == "Netscape")
				return (((evt.which >=48 && evt.which <= 57) || evt.which == 44 || evt.which == 45 || evt.which == 0 || evt.which == 8)
				       && (fieldvalue.length<maxlen || maxlen==0));
			else
				if(((window.event.keyCode < 48 || window.event.keyCode > 57) && (window.event.keyCode != 44 && window.event.keyCode != 45)) || (fieldvalue.length>=maxlen && maxlen>0))
					window.event.keyCode = "";
	    	    
		if(inputype == "integer")
			if(navigator.appName == "Netscape")
				return (((evt.which >= 48 && evt.which <= 57) || evt.which == 0 || evt.which == 8)
				       && (fieldvalue.length<maxlen || maxlen==0));
			else
		  		if((window.event.keyCode < 48 || window.event.keyCode > 57) || (fieldvalue.length>=maxlen && maxlen>0))
		        		window.event.keyCode = "";
		
	}else{

		fieldvalue = fieldvalue.replace(" ","");
	
		if((minlen>0 && fieldvalue.length<minlen) || fieldvalue.length>maxlen){
			if(minlen == maxlen){
				alert("<fmt:message bundle="${content}" key="script.mandatory1"><fmt:param>"+fieldname+"</fmt:param><fmt:param>"+minlen+"</fmt:param></fmt:message>");
			}else{
				alert("<fmt:message bundle="${content}" key="script.mandatory2"><fmt:param>"+fieldname+"</fmt:param><fmt:param>"+minlen+"</fmt:param><fmt:param>"+maxlen+"</fmt:param></fmt:message>");
			}
			SetControlFocus(form,controlname);
			return(false);
	
		}
		
		if(inputype == "decimal" || inputype == "integer" || inputype == "decimalNeg"){
			re = /[0-9 . , . -]*/g;
			fieldvalueaux = fieldvalue.replace(re,"");
			if (fieldvalueaux.length != 0){
				alert("<fmt:message bundle="${content}" key="script.mandatory3"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
				SetControlFocus(form,controlname);
				return(false);
			}
	
			if(decimalplaces<=0) decimalplaces = 1;
			fieldvalueaux = fieldvalue.replace(eval("/(-){0,1}\\d+(,\\d{1," + decimalplaces +"})?/"),"");
		
			if ((fieldvalue.length == 0)||(fieldvalueaux.length != 0))
			{
		   	  alert("<fmt:message bundle="${content}" key="script.mandatory4"><fmt:param>"+fieldname+"</fmt:param><fmt:param>"+decimalplaces+"</fmt:param></fmt:message>");
		   	  SetControlFocus(form,controlname);
			  return(false);
			}
		}	
		return(true);
	}
}

function VerifyEmailAddress(form,controlname,fieldname){
var fieldvalue = new String();

	fieldvalue = GetControlValue(form,controlname);
	var regex = new RegExp("^[\\w\\-]+(\\.[\\w\\-]+)*@([A-Za-z0-9-]+\\.)+[A-Za-z]{2,4}$");
     
	if(!regex.test(fieldvalue)){
		alert("<fmt:message bundle="${content}" key="script.mandatory5"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
		return(false);
	}
	return(true);
}

function VerifyQuotaParte(form,controlname,fieldname){
var fieldvalue = "";

	fieldvalue = GetControlValue(form,controlname);
	var regex = new RegExp("[0-9]+/[0-9]+");
	
	if(!regex.test(fieldvalue)){
		alert("<fmt:message bundle="${content}" key="script.mandatory5"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
		//regex ="";
		return(false);
	}
	return(true);
}

function FieldFocusGeneric(form,controlname, tamanho, focuscontrolname){
var fieldvalue = new String();

	fieldvalue = GetControlValue(form,controlname);
	if(fieldvalue.length >= tamanho) SetControlFocus(form,focuscontrolname);
}

function numbersOnly(myfield, e, dec)
{
var key;
var keychar;

if (window.event)
   key = window.event.keyCode;
else if (e)
   key = e.which;
else
   return true;
keychar = String.fromCharCode(key);

// control keys
if ((key==null) || (key==0) || (key==8) ||
    (key==9) || (key==13) || (key==27) )
   return true;

// numbers
else if ((("0123456789").indexOf(keychar) > -1))
   return true;

// decimal point jump
/*
else if (dec && (keychar == "."))
   {
   myfield.form.elements[dec].focus();
   return false;
   }
*/
else if (((keychar == ".")||(keychar == ",")) && dec && (dec==true))
   {
   return true;
   }
else
   return false;
}

function ValidateTaxNumber(form,controlname,fieldname,type)
{
	var intCounter = new Number();
	var intNumber = new Number();
	var strTempFiscalNumber = new String();
	var strFiscalNumber = new String();
	
	strFiscalNumber = GetControlValue(form,controlname);
	
	if(type=='S'){
		if(strFiscalNumber.charAt(0) != "1" && strFiscalNumber.charAt(0)!="2" && strFiscalNumber.charAt(0)!="9"){
			alert("<fmt:message bundle="${content}" key="script.taxnumber1"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
			SetControlFocus(form,controlname);
			return false;
		}
	}else if(type=='C'){
		if(strFiscalNumber.charAt(0)=="1" || strFiscalNumber.charAt(0)=="2" || strFiscalNumber.charAt(0)=="3" || strFiscalNumber.charAt(0)=="4"){
			alert("<fmt:message bundle="${content}" key="script.taxnumber2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
			SetControlFocus(form,controlname);
			return false;
		}
	}
	
	intNumber = 0;
	strTempFiscalNumber = strFiscalNumber;
	
	for (intCounter=0; intCounter<=7; intCounter++){
		intNumber +=(strTempFiscalNumber.substr(intCounter, 1)!="")?parseInt(strTempFiscalNumber.substr(intCounter, 1), 10) * (9-intCounter):0;
	}
	
	intNumber = 11 - (intNumber % 11);
	if (intNumber>9)
		intNumber = 0;

	if (intNumber != parseInt(strTempFiscalNumber.substr(8,1), 10)){
		alert("<fmt:message bundle="${content}" key="script.taxnumber3"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
		SetControlFocus(form,controlname);
		return false;
	}

	return true;	
}

function VerifyDate(form,controlname,fieldname){
var today = new Date();
var auxStr = new String(),
dateStr = new String();
var dateArray;
var numDay = new Number();
var numMonth = new Number();
var numYear = new Number();
var day, month, year;

	dateStr = GetControlValue(form,controlname);

	if (dateStr.length != 10) {
		alert("<fmt:message bundle="${content}" key="script.date1"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
		SetControlFocus(form,controlname);
	  	return false;
	}

	auxStr = dateStr.replace(/[0-9]|-*/g,"");
	if (auxStr.length != 0){
		alert("<fmt:message bundle="${content}" key="script.date1"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}

	dateArray = dateStr.split("-");
	if (dateArray.length != 3){
		alert("<fmt:message bundle="${content}" key="script.date1"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	  
	numDay = parseInt(dateArray[0], 10);
	if ((numDay<=0) || (numDay>=32)) {
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  	SetControlFocus(form,controlname);
	  	return false;
	}
	
	numMonth = parseInt(dateArray[1], 10);
	if ((numMonth<=0) || (numMonth>=13)){
		alert("<fmt:message bundle="${content}" key="script.date3"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
		SetControlFocus(form,controlname);
	  	return false;
	}
	
	numYear = parseInt(dateArray[2], 10);
	if (numYear<=1900){
		alert("<fmt:message bundle="${content}" key="script.date4"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
	  	SetControlFocus(form,controlname);
	  return false;
	}
	
	if(((numMonth==4) || (numMonth==6) || (numMonth==9) || (numMonth==11)) && (numDay==31)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
	  	SetControlFocus(form,controlname);
		return false;
	}
	if((numMonth==2) && (numDay==30)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  	SetControlFocus(form,controlname);
		return false;
	}
	if((!((numYear%4)==0)) && (numMonth==2) && (numDay==29)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  	SetControlFocus(form,controlname);
		return false;
	}
		
	day = numDay;
	month = numMonth;
	year = numYear;
			
	if ( (today.getFullYear() < year) ||
	     ((today.getFullYear() == year) && (today.getMonth()+1 < month)) || 
	     ((today.getFullYear() == year) && (today.getMonth()+1 == month) && (today.getDate() < day))){

		alert("<fmt:message bundle="${content}" key="script.date6"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
		SetControlFocus(form,controlname);
	  	return false;
	}
	return true;	
}

function validateTel(form,controlname){
	var numberStr;
	var r=true;
	
	numberStr=GetControlValue(form,controlname);
	if(numberStr.charAt(0)!=9)
		r=false;

	return r;
}

function VerifyDate2(dateInicio, dateFim){

var dateArray1;
var dateArray2;
var numDay1 = new Number();
var numMonth1 = new Number();
var numYear1 = new Number();
var numDay2 = new Number();
var numMonth2 = new Number();
var numYear2 = new Number();

	//dateInicio = GetControlValue(init,data_inicio);
	//dateFim = GetControlValue(init,data_fim);
	
	dateArray1 = dateInicio.split("-");
	dateArray2 = dateFim.split("-");
	numDay1 = parseInt(dateArray1[0], 10);
	numDay2 = parseInt(dateArray2[0], 10);
	numMonth1 = parseInt(dateArray1[1], 10);
	numMonth2 = parseInt(dateArray2[1], 10);
	numYear1 = parseInt(dateArray1[2], 10);
	numYear2 = parseInt(dateArray2[2], 10);
	
	if(numYear1<numYear2)
		return true;
	else if((numYear1==numYear2) && (numMonth1<numMonth2))
		return true;
	else if((numYear1==numYear2) && (numMonth1==numMonth2) && (numDay1<=numDay2))
		return true;
		
	return false;
	 		
}

function VerifyDate3(form,controlname,fieldname){
var today = new Date();
var auxStr = new String(),
dateStr = new String();
var dateArray, dateArrayData, dateArrayHora;
var numDay = new Number();
var numMonth = new Number();
var numYear = new Number();
var numHora = new Number();
var numMin = new Number();
var day, month, year;

	dateStr = GetControlValue(form,controlname);

	if (dateStr.length != 16) {
		alert("<fmt:message bundle="${content}" key="script.date5"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}

	auxStr = dateStr.replace(/[0-9]|-*/g,"");
	if (auxStr.length != 2){
		alert("<fmt:message bundle="${content}" key="script.date5"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	dateArray = dateStr.split(" ");
	if (dateArray.length != 2){
		alert("<fmt:message bundle="${content}" key="script.date5"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	dateArrayData = dateArray[0].split("-");
	if (dateArrayData.length != 3){
		alert("<fmt:message bundle="${content}" key="script.date5"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	dateArrayHora = dateArray[1].split(":");
	if (dateArrayHora.length != 2){
		alert("<fmt:message bundle="${content}" key="script.date5"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	} 
	  
	numDay = parseInt(dateArrayData[0], 10);
	if ((numDay<=0) || (numDay>=32)) {
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	numMonth = parseInt(dateArrayData[1], 10);
	if ((numMonth<=0) || (numMonth>=13)){
		alert("<fmt:message bundle="${content}" key="script.date3"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	numYear = parseInt(dateArrayData[2], 10);
	if (numYear<=1900){
		alert("<fmt:message bundle="${content}" key="script.date4"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	numHora = parseInt(dateArrayHora[0], 10);
	if ((numHora<0) || (numHora>=24)){
		alert("<fmt:message bundle="${content}" key="script.date7"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	numMin = parseInt(dateArrayHora[1], 10);
	if ((numMin<0) || (numMin>=60)){
		alert("<fmt:message bundle="${content}" key="script.date8"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
		
	if(((numMonth==4) || (numMonth==6) || (numMonth==9) || (numMonth==11)) && (numDay==31)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
	  	SetControlFocus(form,controlname);
		return false;
	}
	if((numMonth==2) && (numDay==30)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  	SetControlFocus(form,controlname);
		return false;
	}
	if((!((numYear%4)==0)) && (numMonth==2) && (numDay==29)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  	SetControlFocus(form,controlname);
		return false;
	}
		
	day = numDay;
	month = numMonth;
	year = numYear;

	if(!(controlname=="dataInicialValidade" || controlname=="dataFinalValidade")){
		
		if ( (today.getFullYear() < year) ||
		     ((today.getFullYear() == year) && (today.getMonth()+1 < month)) || 
		     ((today.getFullYear() == year) && (today.getMonth()+1 == month) && (today.getDate() < day))){
	
			alert("<fmt:message bundle="${content}" key="script.date6"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
		  SetControlFocus(form,controlname);
		  return false;
		}
	}
		
	return true;	
}

function VerifyDate4(form,controlname,fieldname){
var today = new Date();
var auxStr = new String(),
dateStr = new String();
var dateArray, dateArrayData, dateArrayHora;
var numDay = new Number();
var numMonth = new Number();
var numYear = new Number();
var numHora = new Number();
var numMin = new Number();
var day, month, year;

	dateStr = GetControlValue(form,controlname);

	if (dateStr.length != 19) {
		alert("<fmt:message bundle="${content}" key="script.date11"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}

	auxStr = dateStr.replace(/[0-9]|-*/g,"");
	if (auxStr.length != 3){
		alert("<fmt:message bundle="${content}" key="script.date11"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	dateArray = dateStr.split(" ");
	if (dateArray.length != 2){
		alert("<fmt:message bundle="${content}" key="script.date11"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	dateArrayData = dateArray[0].split("-");
	if (dateArrayData.length != 3){
		alert("<fmt:message bundle="${content}" key="script.date11"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	dateArrayHora = dateArray[1].split(":");
	if (dateArrayHora.length != 3){
		alert("<fmt:message bundle="${content}" key="script.date11"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	} 
	  
	numDay = parseInt(dateArrayData[0], 10);
	if ((numDay<=0) || (numDay>=32)) {
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	numMonth = parseInt(dateArrayData[1], 10);
	if ((numMonth<=0) || (numMonth>=13)){
		alert("<fmt:message bundle="${content}" key="script.date3"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	numYear = parseInt(dateArrayData[2], 10);
	if (numYear<=1900){
		alert("<fmt:message bundle="${content}" key="script.date4"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	numHora = parseInt(dateArrayHora[0], 10);
	if ((numHora<0) || (numHora>=24)){
		alert("<fmt:message bundle="${content}" key="script.date7"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
	
	numMin = parseInt(dateArrayHora[1], 10);
	if ((numMin<0) || (numMin>=60)){
		alert("<fmt:message bundle="${content}" key="script.date8"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}

	numSeg = parseInt(dateArrayHora[2], 10);
	if ((numSeg<0) || (numSeg>=60)){
	  alert("<fmt:message bundle="${content}" key="script.date12"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(form,controlname);
	  return false;
	}
		
	if(((numMonth==4) || (numMonth==6) || (numMonth==9) || (numMonth==11)) && (numDay==31)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
	  	SetControlFocus(form,controlname);
		return false;
	}
	if((numMonth==2) && (numDay==30)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  	SetControlFocus(form,controlname);
		return false;
	}
	if((!((numYear%4)==0)) && (numMonth==2) && (numDay==29)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  	SetControlFocus(form,controlname);
		return false;
	}
		
	day = numDay;
	month = numMonth;
	year = numYear;
			
	if ( (today.getFullYear() < year) ||
	     ((today.getFullYear() == year) && (today.getMonth()+1 < month)) || 
	     ((today.getFullYear() == year) && (today.getMonth()+1 == month) && (today.getDate() < day))){

		alert("<fmt:message bundle="${content}" key="script.date6"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
	  SetControlFocus(form,controlname);
	  return false;
	}
		
	return true;	
}

function VerifyDateSemLimite(controlname,fieldname){
var today = new Date();
var auxStr = new String(),
dateStr = new String();
var dateArray;
var numDay = new Number();
var numMonth = new Number();
var numYear = new Number();
var day, month, year;

	dateStr = GetControlValue(document.init, controlname);

	if (dateStr.length != 10) {
		alert("<fmt:message bundle="${content}" key="script.date1"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(document.init, controlname);
	  return false;
	}

	auxStr = dateStr.replace(/[0-9]|-*/g,"");
	if (auxStr.length != 0){
		alert("<fmt:message bundle="${content}" key="script.date1"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(document.init,controlname);
	  return false;
	}

	dateArray = dateStr.split("-");
	if (dateArray.length != 3){
		alert("<fmt:message bundle="${content}" key="script.date1"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(document.init,controlname);
	  return false;
	}
	  
	numDay = parseInt(dateArray[0], 10);
	if ((numDay<=0) || (numDay>=32)) {
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(document.init,controlname);
	  return false;
	}
	
	numMonth = parseInt(dateArray[1], 10);
	if ((numMonth<=0) || (numMonth>=13)){
		alert("<fmt:message bundle="${content}" key="script.date3"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(document.init,controlname);
	  return false;
	}
	
	numYear = parseInt(dateArray[2], 10);
	if (numYear<=1900){
		alert("<fmt:message bundle="${content}" key="script.date4"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  SetControlFocus(document.init,controlname);
	  return false;
	}
	
	if(((numMonth==4) || (numMonth==6) || (numMonth==9) || (numMonth==11)) && (numDay==31)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
	  	SetControlFocus(document.init,controlname);
		return false;
	}
	if((numMonth==2) && (numDay==30)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  	SetControlFocus(document.init,controlname);
		return false;
	}
	if((!((numYear%4)==0)) && (numMonth==2) && (numDay==29)){
		alert("<fmt:message bundle="${content}" key="script.date2"><fmt:param>"+fieldname+"</fmt:param></fmt:message>");
   	  	SetControlFocus(document.init,controlname);
		return false;
	}	
	return true;	
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Perfil de Utilizador
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function validateAllValuesPU(){
var cp;
var cont;

	if (!FormCheckGeneric(document.init,'nome_utilizador','Nome do Utilizador','nome_utilizador'))
		return void(0);
	
	if(GetControlValue(document.init,'email_utilizador')!=""){
		if(!VerifyEmailAddress(document.init,'email_utilizador','E-mail do utilizador'))
			return void(0);
	}
	
	cp=false;
	if(GetControlValue(document.init,'password_actual')!="" || GetControlValue(document.init,'nova_password')!="" || GetControlValue(document.init,'nova_password_conf')!=""){
		cp=true;
		if (!FormCheckGeneric(document.init,'password_actual','Password Actual','password_actual'))
			return void(0);
	
		if (!FormCheckGeneric(document.init,'nova_password','Nova Password','nova_password'))
			return void(0);

		if(!ValidateInput('string',document.init,'nova_password','Nova Password',8,15,0,false))
			return void(0);

		if (!FormCheckGeneric(document.init,'nova_password_conf','Confirma\347\343o de Nova Password','nova_password_conf'))
			return void(0);

		if(!ValidateInput('string',document.init,'nova_password_conf','Confirma\347\343o de Nova Password',8,15,0,false))
			return void(0);
	
		if(GetControlValue(document.init,'nova_password')!=GetControlValue(document.init,'nova_password_conf')){
			alert("O campo 'Nova Password' e ' Confirma\347\343o de Nova Password' n\343o coincidem.");
			return void(0);
		}
		
		if(GetControlValue(document.init,'nova_password')==GetControlValue(document.init,'password_actual')){
			alert("A nova password dever\341 ser diferente da password actual.");
			return void(0);
		}
		
		if(GetControlValue(document.init,'nova_password')==GetControlValue(document.init,'login_utilizador')){
			alert("A nova password dever\341 ser diferente do Username.");
			return void(0);
		}
	}
	
	
	if(cp)
		cont=confirm("Tem a certeza que pretende alterar os dados do utilizador incluindo nova password?");
	else
		cont=confirm("Tem a certeza que pretende alterar os dados do utilizador?");
	
	if(!cont)
		return void(0);
	
	document.forms.init.submit();	
}

function validateAllValuesEditUser(){
	var cont;

	if (!FormCheckGeneric(document.init,'nome_utilizador','Nome do Utilizador','nome_utilizador'))
		return void(0);
	
	if(GetControlValue(document.init,'email_utilizador')!=""){
		if(!VerifyEmailAddress(document.init,'email_utilizador','E-mail do utilizador'))
			return void(0);
	}

	cont=confirm("Tem a certeza que pretende alterar os dados do utilizador?");
	
	if(!cont)
		return void(0);
	
	document.forms.init.submit();	
}

function validateAllValuesNU(){
var cp;
var cont;

	if (!FormCheckGeneric(document.init,'codigo_utilizador','C\363digo de Utilizador','codigo_utilizador'))
		return void(0);

	if(!ValidateInput('string',document.init,'codigo_utilizador','C\363digo de Utilizador',8,15,0,false))
		return void(0);

	if (!FormCheckGeneric(document.init,'nome_utilizador','Nome do Utilizador','nome_utilizador'))
		return void(0);
	
	if(GetControlValue(document.init,'email_utilizador')!=""){
		if(!VerifyEmailAddress(document.init,'email_utilizador','E-mail do utilizador'))
			return void(0);
	}
	
	if (!FormCheckGeneric(document.init,'nova_password','Password','nova_password'))
		return void(0);

	if(!ValidateInput('string',document.init,'nova_password','Password',8,15,0,false))
		return void(0);

	if (!FormCheckGeneric(document.init,'nova_password_conf','Confirma\347\343o de Password','nova_password_conf'))
		return void(0);

	if(!ValidateInput('string',document.init,'nova_password_conf','Confirma\347\343o de Password',8,15,0,false))
		return void(0);
	
	if(GetControlValue(document.init,'nova_password')!=GetControlValue(document.init,'nova_password_conf')){
		alert("O campo 'Password' e ' Confirma\347\343o de Password' n\343o coincidem.");
		return void(0);
	}
	
	cont=confirm("Tem a certeza que pretende criar o utilizador?");
	
	if(!cont){
		return void(0);
	}
	
	document.forms.init.submit();
}

function validateAllValuesAU(codigoUser){

	/*if(GetControlValue(document.init,'listaUtilizadores')==''){
		alert("Por favor, indique o utilizador que pretende apagar.");
		return void(0);
	}*/
	
	cont=confirm("Tem a certeza que pretende apagar o utilizador?");
	
	if(!cont){
		return void(0);
	}
	
	SetControlValue(document.init,'action','usersApaga');
	SetControlValue(document.init,'codigoUser',codigoUser);
	
	document.forms.init.submit();
}

function eliminarFeriado(id){

	/*if(GetControlValue(document.init,'listaUtilizadores')==''){
		alert("Por favor, indique o utilizador que pretende apagar.");
		return void(0);
	}*/
	
	cont=confirm("Tem a certeza que pretende eliminar a inactivação?");

	if(!cont){
		return void(0);
	}

	SetControlValue(document.init,'action','eliminaInactivacao');
	SetControlValue(document.init,'idFeriado',id);
	
	document.forms.init.submit();
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Estatística
////////////////////////////////////////////////////////////////////////////////////////////////////////////
function formBackoffice(){
    
        if(!FormCheckGeneric(document.init,'conservatoria','Conservat\363ria','conservatoria'))
		return void(0);	
	
	if(!FormCheckGeneric(document.init,'data_inicio','Data de In\355cio','data_inicio'))
		return void(0);
	if(!VerifyDate3(document.init,'data_inicio','Data de In\355cio'))
 		return void(0);
 			
 	if(!FormCheckGeneric(document.init,'data_fim','Data de Fim','data_fim'))
		return void(0);
	if(!VerifyDate3(document.init,'data_fim','Data de Fim'))
 		return void(0);
            
        Remote.validateDates("Data de In\355cio", jQuery("input[name=data_inicio]").val(), "Data de Fim", jQuery("input[name=data_fim]").val(),60,function(data){
        
            if (data){
                alert(data);
                return void(0);   
            }
            
            document.forms.init.submit();
    
        });    
            
}

function formEstatistica(){
	
	if(!FormCheckGeneric(document.init,'conservatoria','Conservat\363ria','conservatoria'))
		return void(0);	
	
	if(!FormCheckGeneric(document.init,'data_inicio','Data de In\355cio','data_inicio'))
		return void(0);
	if(!VerifyDate(document.init,'data_inicio','Data de In\355cio'))
 		return void(0);
 			
 	if(!FormCheckGeneric(document.init,'data_fim','Data de Fim','data_fim'))
		return void(0);
	if(!VerifyDate(document.init,'data_fim','Data de Fim'))
 		return void(0);
	
	document.forms.init.submit();
}

function formContabilidade(){

	if(!FormCheckGeneric(document.init,'conservatoria','Conservat\363ria','conservatoria'))
		return void(0);	
		
	if(!FormCheckGeneric(document.init,'data_inicio','Data de In\355cio','data_inicio'))
		return void(0);
	if(!VerifyDate3(document.init,'data_inicio','Data de In\355cio'))
 		return void(0);
 			
 	if(!FormCheckGeneric(document.init,'data_fim','Data de Fim','data_fim'))
		return void(0);
	if(!VerifyDate3(document.init,'data_fim','Data de Fim'))
 		return void(0);
		
	document.forms.init.submit();
}

function stripHTML(){
	var re= /<\S[^><]*>/g
	for (i=0; i<arguments.length; i++)
	arguments[i].value=arguments[i].value.replace(re, "")
}

function copiaNIF(flag){
var numID;
	
	if(GetControlValue(document.init,'certificadoTipo')!='R'){
		
		numID = GetControlValue(document.init,'num_identificacao'+flag);
		if(flag=='C'){
			if(document.init.tipo_documentoC[1].checked){
				/*if(!ValidateTaxNumber(document.init,'num_identificacaoC','Comprador','C')){
					return void(0);
				}*/
				if(numID.length!=9 && numID!=''){
					SetControlValue(document.init,'num_identificacao'+flag,'');
					SetControlValue(document.init,'nif','');
					alert("<fmt:message bundle="${content}" key="script.nif" />");
					return void(0);
				}
				SetControlValue(document.init,'nif',numID);							
			}
		}else if(flag=='V'){
			if(document.init.tipo_documentoV[1].checked){
				/*if(!ValidateTaxNumber(document.init,'num_identificacaoV','Comprador','C')){
					return void(0);
				}*/
				if(numID.length!=9 && numID!=''){
					SetControlValue(document.init,'num_identificacao'+flag,'');
					SetControlValue(document.init,'nif','');
					alert("<fmt:message bundle="${content}" key="script.nif" />");
					return void(0);
				}
				SetControlValue(document.init,'nif',numID);
			}
		}else if(flag=='P'){
			if(document.init.tipo_documentoP[1].checked){
				if(numID.length!=9 && numID!=''){
					SetControlValue(document.init,'num_identificacao'+flag,'');
					SetControlValue(document.init,'nif','');
					alert("<fmt:message bundle="${content}" key="script.nif" />");
					return void(0);
				}
				SetControlValue(document.init,'nif',numID);
			}
		}
	}
}

function validaPesquisa(){

	var fieldvalue = GetControlValue(document.init,'numPedido');
	var referencia = GetControlValue(document.init,'referencia');
	var entidade = GetControlValue(document.init,'entidade');
	var aux;	
		if(fieldvalue!=""){
			aux = fieldvalue.replace("/","");
			if((aux.replace(/[0-9]*/g,""))!=""){
				alert("O N\272 de Pedido \351 inv\341lido.");
				SetControlFocus(document.init,'numPedido');
			  	return void(0);
			}
			
			aux = fieldvalue.split("/");
			if (aux.length != 2){
		   	  	alert("Por favor preencha o N\272 de Pedido no formato 'N\272/AAAA'.");
		   	  	SetControlFocus(document.init,'numPedido');
			  	return void(0);
			}
			if(aux[1].length != 4){
				alert("Por favor preencha o N\272 de Pedido no formato 'N\272/AAAA'.");
		   	  	SetControlFocus(document.init,'numPedido');
			  	return void(0);
			}
		}else if((referencia!="") || (entidade!="")){
				if((referencia!="") && (entidade=="")){
					alert("Por favor preencha a Entidade");
					SetControlFocus(document.init,'entidade');
					return void(0);
				}
				if((referencia=="") && (entidade!="")){
					alert("Por favor preencha a Referência MB");
					SetControlFocus(document.init,'referencia');
					return void(0);
				}
				if((referencia!="") && (entidade!="")){
					if(referencia.length != 9){
						alert("A Referência MB tem o tamanho incorrecto.");
						SetControlFocus(document.init,'referencia');
						return void(0);
					}
					if(entidade.length != 5){
						alert("A Entidade tem o tamanho incorrecto.");
						SetControlFocus(document.init,'entidade');
						return void(0);
					}
					if(isNaN(referencia)){
						alert("A Referência MB tem de ser numérica.");
						SetControlFocus(document.init,'referencia');
						return void(0);
					}
					if(isNaN(entidade)){
						alert("A Entidade tem de ser numérica.");
						SetControlFocus(document.init,'entidade');
						return void(0);
					}
				}
		}else{
			if(GetControlValue(document.init,'data_inicio')!=""){
				if(!VerifyDate(document.init,'data_inicio','"Data de Pedido posterior a:"'))
		 			return void(0);
		 	}
		 	if(GetControlValue(document.init,'data_fim')!=""){
				if(!VerifyDate(document.init,'data_fim','"Data de Pedido anterior a:"'))
		 			return void(0);
		 	}
		}
		
		document.forms.init.submit();
	}

function validaPesquisaFO(){
	var fieldvalue = GetControlValue(document.init,'numPedido');
	var aux;
				
		if(fieldvalue!=""){
			aux = fieldvalue.replace("/","");
			if((aux.replace(/[0-9]*/g,""))!=""){

				alert("<fmt:message bundle="${content}" key="script.search1" />");
				SetControlFocus(document.init,'numPedido');
			  	return void(0);
			}
			
			aux = fieldvalue.split("/");
			if (aux.length != 2){
		   	  	alert("<fmt:message bundle="${content}" key="script.search2" />");
		   	  	SetControlFocus(document.init,'numPedido');
			  	return void(0);
			}
			if(aux[1].length != 4){
				alert("<fmt:message bundle="${content}" key="script.search2" />");
		   	  	SetControlFocus(document.init,'numPedido');
			  	return void(0);
			}
		}
		else{
			if(GetControlValue(document.init,'data_inicio')!=""){
				if(!VerifyDate(document.init,'data_inicio','<fmt:message bundle="${content}" key="pedido.datereqafter" />'))
		 			return void(0);
		 	}
		 	if(GetControlValue(document.init,'data_fim')!=""){
				if(!VerifyDate(document.init,'data_fim','<fmt:message bundle="${content}" key="pedido.datereqbefore" />'))
		 			return void(0);
		 	}
		}
		
		document.forms.init.submit();
	}

function validaBI(radioButtonName, numDocName){
var f = document.init.elements[radioButtonName];
var fieldNumber = GetControlValue(document.init,numDocName);	
	
	if(f[0].checked){
		if(isNaN(fieldNumber)){
			alert("<fmt:message bundle="${content}" key="script.bi" />");
			SetControlValue(document.init,numDocName,'')
			return void(0);
		}
		else if(fieldNumber>999999999){
			alert("<fmt:message bundle="${content}" key="script.bi" />");
			SetControlValue(document.init,numDocName,'')
			return void(0);
		}
	}
	return true;
}

function pesquisaDefaultAll(numCheckBoxs, area){
var i;
var e = document.init.elements['tipoPedido'];
var f = document.init.elements['estadosPedido'];

	for(i=0;i<numCheckBoxs;i++){
		if (f[i]) {
			f[i].checked=false;
			f[i].disabled=false;
		}
	}
	
	if(area=="conserv"){
		if(e.value=="A" || e.value=="C"){
			f[1].checked=true;
		}else {
			f[3].checked=true;
		}
		pesquisaDisableEstados();
	
	} else if(area=="certif"){
		if(e.value=="P" || e.value=="CM"){
			f[3].checked=true;
		} else {
			f[1].checked=true;
		}
		pesquisaDisableEstadosCert();
	}
}

function pesquisaDisableEstados(){

	var e = document.init.elements['tipoPedido'];
	var f = document.init.elements['estadosPedido'];
	
	//restricao de pesquisa para utilizadores da conservatoria 
	if(document.init.elements['perfilPesquisa'].value=="" || document.init.elements['perfilPesquisa'].value=="A"){	
		//pendentes,pagos,cancelados,arquivados sempre disabled	
		f[0].disabled=true;f[2].disabled=true;f[6].disabled=true;f[7].disabled=true;

		if(e.value=="R" || e.value=="RRE" || e.value=="RL" || e.value=="RERE" || e.value=="REL" ||
			e.value=="RE" || e.value=="L" || e.value=="RL" || e.value=="ERE" || e.value=="EL" ||
			e.value=="ANM" || e.value=="TLD" || e.value=="TLT" || e.value=="AL" ||
			e.value=="HL" || e.value=="HJ" || e.value=="HV" || e.value=="CH" || 
			e.value=="RHV" || e.value=="RCH" || e.value=="TD" || e.value=="TPH" || 
			e.value=="TPD" || e.value=="SVM" || e.value=="RA" || e.value=="CRA" || 
			e.value=="DJ" || e.value=="CP" || e.value=="TF"){
			f[1].disabled=true;f[9].disabled=true;
		}else if(e.value=="P" || e.value=="RI" || e.value=="CM"){
			f[1].disabled=true;f[8].disabled=true;f[9].disabled=true;
		}else if(e.value=="T"){
			f[1].disabled=true;f[8].disabled=true;
		}else if(e.value=="C" || e.value=="A"){
			f[3].disabled=true;f[4].disabled=true;f[8].disabled=true;f[9].disabled=true;
		}
	
	} else if(document.init.elements['perfilPesquisa'].value=="IM"){
		
		f[0].disabled=true;f[2].disabled=true;f[3].disabled=true;f[4].disabled=true;
		f[6].disabled=true;f[7].disabled=true;f[8].disabled=true;f[9].disabled=true;	

	}	
}

function pesquisaDisableEstadosCert(){
var e = document.init.elements['tipoPedido'];
	
	//document.getElementById('estadosPendentes').disabled = true;
	//document.getElementById('estadosNotificados').disabled = true;
	
	if(e.value=="R" || e.value=="RRE" || e.value=="RL" || e.value=="RERE" || e.value=="REL" || 
		e.value=="RHV" || e.value=="RCH" || e.value=="TD" || e.value=="TF" || e.value=="P"){
		if (document.getElementById('estadosTodos')) {
			if(!document.getElementById('estadosTodos').checked){
				document.getElementById('estadosPendentes').disabled = false;
			}
		}
	} else if(e.value=="CM"){
		document.getElementById('estadosRequeridos').disabled = true;
	} else if(e.value=="T"){
		if (document.getElementById('estadosTodos')) {
			if(!document.getElementById('estadosTodos').checked){
				document.getElementById('estadosNotificados').disabled = false;
			}
		}
	} else if(e.value=="C" || e.value=="A"){
		document.getElementById('estadosPagos').disabled = true;
		document.getElementById('estadosApresentados').disabled = true;
		document.getElementById('estadosRecusados').disabled = true;
		if(e.value=="A"){
			document.getElementById('estadosCancelados').disabled = true;
		}
	}
}

function pesquisaTodosEstados(area){
	
	if(document.getElementById('estadosTodos') && document.getElementById('estadosTodos').checked){
		document.getElementById('estadosPendentes').checked = false;document.getElementById('estadosPendentes').disabled = true;
		document.getElementById('estadosRequeridos').checked = false;document.getElementById('estadosRequeridos').disabled = true;
		document.getElementById('estadosPagos').checked = false;document.getElementById('estadosPagos').disabled = true;
		document.getElementById('estadosRecusados').checked = false;document.getElementById('estadosRecusados').disabled = true;
		document.getElementById('estadosConcluidos').checked = false;document.getElementById('estadosConcluidos').disabled = true;
		document.getElementById('estadosCancelados').checked = false;document.getElementById('estadosCancelados').disabled = true;
		document.getElementById('estadosNotificados').checked = false;document.getElementById('estadosNotificados').disabled = true;
		document.getElementById('estadosApresentados').checked = false;document.getElementById('estadosApresentados').disabled = true;
		if(area=="conserv"){
			document.getElementById('estadosArquivados').checked = false;document.getElementById('estadosArquivados').disabled = true;
			document.getElementById('estadosCorrectivos').checked = false;document.getElementById('estadosCorrectivos').disabled = true;
		}
	}else{
		if(area=="conserv"){
			pesquisaDefaultAll('11',area);
		}else if(area=="certif"){
			pesquisaDefaultAll('9',area);
		}
	}
}

function validaMatricula(codigoActo, revendedor, transitorio, timestamp) {

	function errh(msg) {
		dwr.util.setValue("marca", "");
		dwr.util.setValue("quadro", "");

		if(msg=="error.message8"){
			alert("<fmt:message bundle="${content}" key="error.message8" />");
		} else if(msg=="error.message9"){
			alert("<fmt:message bundle="${content}" key="error.message9" />");
		} else if(msg=="error.message10"){
			alert("<fmt:message bundle="${content}" key="error.message10" />");
		} else if(msg=="error.message11"){
			alert("<fmt:message bundle="${content}" key="error.message11" />");
		} else if(msg=="error.message39"){
			alert("<fmt:message bundle="${content}" key="error.message39" />");
		} else {
			alert(msg);
		}
	}
	
	dwr.engine.setErrorHandler(errh);	
	
	if(dwr.util.getValue("matricula") != ""){

		Remote.validaMatriculaObtemImposto(dwr.util.getValue("matricula"), codigoActo, revendedor, transitorio, timestamp, function handleReturn(data) {
			
			dwr.util.setValue("matricula", data.matricula);
			dwr.util.setValue("marca", data.marca);
			dwr.util.setValue("quadro", data.numQuadro);
			
		});
	} else {
		dwr.util.setValue("marca", "");
		dwr.util.setValue("quadro", "");
	}
}

function validaCodigoPostal(locName, cp4Name, cp3Name) {
			
	function errh(msg) {
		dwr.util.setValue(locName, "");
		
		if(msg=="error.message33"){
			alert("<fmt:message bundle="${content}" key="error.message33" />");
		} else {
			alert(msg);
		}
	}
	
	if(dwr.util.getValue(cp4Name)!='' && dwr.util.getValue(cp3Name)!=''){
		dwr.engine.setErrorHandler(errh);	
		
		Remote.getLocalidade(dwr.util.getValue(cp4Name), dwr.util.getValue(cp3Name), function handleReturn(data) {
			
			dwr.util.setValue(locName, data);
			
		});
	}		
}	

function validaCertidaoComercial(cert1, cert2, cert3) {
	
	function errh(msg) {
		dwr.util.setValue(cert1, "");
		dwr.util.setValue(cert2, "");
		dwr.util.setValue(cert3, "");
		
		if(msg=="error.message34"){
			alert("<fmt:message bundle="${content}" key="error.message34" />");
		} else {
			alert(msg);
		}
	}
	
	if(dwr.util.getValue(cert1)!='' && dwr.util.getValue(cert2)!='' && dwr.util.getValue(cert3)!=''){
		dwr.engine.setErrorHandler(errh);	
		
		Remote.validaCertidaoComercial(dwr.util.getValue(cert1)+"-"+dwr.util.getValue(cert2)+"-"+dwr.util.getValue(cert3));
	}		
}

function validaTamanhoCertidaoComercial(cert1, cert2, cert3) {	

	if(dwr.util.getValue(cert1).length>0 || dwr.util.getValue(cert2).length>0 || dwr.util.getValue(cert3).length>0 ){
		if(!(dwr.util.getValue(cert1).length>0 && dwr.util.getValue(cert1).length==4) || 
				!(dwr.util.getValue(cert2).length>0 && dwr.util.getValue(cert2).length==4) || 
				!(dwr.util.getValue(cert3).length>0 && dwr.util.getValue(cert3).length==4)){
			alert("<fmt:message bundle="${content}" key="error.message34" />");	
			SetControlFocus(form,controlname);
			return(false);
		}
	}
}

function linkToPost(formName, action) {
	document.getElementById(formName).action.value = action;
	document.getElementById(formName).submit();
}

function linkToPostTipoPedido(formName, action, tipopedido) {
	document.getElementById('tipopedido').value = tipopedido;
	
	linkToPost(formName, action);
}

function validaNumId(sujeito){
	
	if(document.getElementById('tipoid1_suj'+sujeito).checked){
		validaBIregisto('tipoid1_suj'+sujeito, 'numid_suj'+sujeito);
	}
	
	if(document.getElementById('tipoid2_suj'+sujeito).checked){
		copiaNIFregisto('numid_suj'+sujeito, 'tipoid2_suj'+sujeito, 'nif_suj'+sujeito);
	}else{
		if(document.getElementById('certidao1_suj'+sujeito).value!=null){
			document.getElementById('certidao1_suj'+sujeito).value = "";
			document.getElementById('certidao2_suj'+sujeito).value = "";
			document.getElementById('certidao3_suj'+sujeito).value = "";
		}	
	}
}

function copiaNIPCregisto(nifName, numidName, tipoidName){
	
	var numNIPC = document.getElementById(nifName).value;
	if(!isNaN(numNIPC) && (((numNIPC >= 500000000) && (numNIPC < 700000000)) || ((numNIPC >= 800000000) && (numNIPC < 1000000000)))){
		document.getElementById(numidName).value = numNIPC;
		document.getElementById(tipoidName).checked = true;
	}
	
	if(isNaN(numNIPC)){
		alert("<fmt:message bundle="${content}" key="interv.nifnipc" />" + " Inválido.");
		document.getElementById(nifName).value = "";
		return void(0);		
	}
	return true;
}

function copiaNIFregisto(numidName, tipoid2Name, nifName){

	var numID = document.getElementById(numidName).value;
	
	if(document.getElementById(tipoid2Name).checked){
		if(numID.length!=9 && numID!=''){
			document.getElementById(numidName).value = "";
			document.getElementById(nifName).value = "";
			alert("<fmt:message bundle="${content}" key="script.nif" />");
			return void(0);
		}else{
			document.getElementById(nifName).value = document.getElementById(numidName).value;
		}
	}	
	return true;	
}

function validaBIregisto(tipoid1Name, numidName){

	var fieldNumber = document.getElementById(numidName).value;
	
	if(document.getElementById(tipoid1Name).checked){
		if(isNaN(fieldNumber) || fieldNumber>999999999 || (parseInt(fieldNumber)!=fieldNumber-0)){
			alert("<fmt:message bundle="${content}" key="script.bi" />");
			document.getElementById(numidName).value = "";
			return void(0);		
		}
	}
	return true;
}

function aprovaPedidoRegisto(){
	if(!document.getElementById('checkAprova').checked){
		alert("<fmt:message bundle="${content}" key="script.confirmation" />");
		return void(0);
	}

	document.getElementById("continuar").onclick = function(){};
	document.getElementById("continuar").onkeypress = function(){};

	document.forms.init.submit();
}

function textFieldsDisabled() {
	var x = document.init;
	
	for (var i=0; x != null && i < x.length; i++) {
		if(x.elements[i].type == 'text' && x.elements[i].disabled) {
			x.elements[i].className = "disabled";
		
		} else if(x.elements[i].type == 'text'){
			x.elements[i].className = "";
		
		}
	}
}

function submitFormPedido()
{	
	document.getElementById("continuar").onclick = function(){};
	document.getElementById("continuar").onkeypress = function(){};
		
	document.forms.init.submit();
}

function validaPesquisaRefMB()
{				
	if(GetControlValue(document.init,'data')!=""){
		if(!VerifyDate(document.init,'data','<fmt:message bundle="${content}" key="pedido.datereq" />'))
 			return void(0);
	}
	document.forms.init.submit();
}
function validaMatriculaShift(codigoActo, revendedor, transitorio, timestamp, forwardUrl) {

	function errh(msg) {
            if("error.message89" == msg){//mostra erro
                alert("<fmt:message bundle="${content}" key="error.message89" />");
            } else if("error.message11" == msg){
                alert("<fmt:message bundle="${content}" key="error.message11" />");
            } else if("error.message39" == msg){
                alert("<fmt:message bundle="${content}" key="error.message39" />");
            }else{
                window.location.href = "/AutoOnlineProd/Certificados/"+ forwardUrl;
            }
	} 
	dwr.engine.setErrorHandler(errh);
        
        Remote.validaMatriculaPR(dwr.util.getValue("matricula"), timestamp, function handleReturn(data) {
            dwr.util.setValue("matricula", data.matricula);
            if(data.matricula != null){
                Remote.encriptaString(data.matricula, function handleReturn(data2) {
                    window.location.href = '<%=props2.getPropertyValue(Constants.AO_PR) %>'+'/'+forwardUrl+'&mat='+data2;
                });
            }else{
                Remote.encriptaString(data.matricula, function handleReturn(data2) {
                    window.location.href = '/AutoOnlineProd/Certificados/'+forwardUrl+'&mat='+data2;
                });
            }
        });
}
//--><!]]></script>