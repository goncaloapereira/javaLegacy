
plateImg = {
    ok: '<img src="includes/images/ok_16x16.png" title="Matricula V&aacute;lida" alt="Matricula V&aacute;lida"></img>',
    notOk: '<img src="includes/images/nok_16x16.png" title="Erro Valida&ccedil;&atilde;o Matricula" alt="Erro Valida&ccedil;&atilde;o Matricula"></img>'
};

validationMsgs = [
    {name: "required", msg: function (lang) {
            return lang === 'en_EN' ? "mandatory field" : "campo de preenchimento obrigat&oacute;rio";
        }},
    {name: "emailFormat", msg: function (lang) {
            return lang === 'en_EN' ? "Email address invalid" : "Endere&ccedil;o de Email inv&aacute;lido";
        }}
];

requiredControls = [
    {field: "captchaImage"},
    {field: "matricula"},
    {field: "nome_requerente"},
    {field: "email_requerente"}
];


function fetchMat() {
	if ($("#matricula").val()=="" || $('#captchaImage').val()=="" || 
	    $('#nome_requerente').val()=="" || $('#email_requerente').val()=="" ||
		$('#g-recaptcha-response').val()=="") return;
	jQuery("div.js-plate img, div.js-plate span.input-warning").remove();
	jQuery.post("Utils/validaMatricuIaAjax.jsp", {plate: $("#matricula").val().toUpperCase(), gRecaptchaResponse:$('#g-recaptcha-response').val(), nome_requerente:$('#nome_requerente').val(), email_requerente:$('#email_requerente').val() }, function () {
		// spinning gif
		jQuery('<img src="includes/images/spinning.gif"></img>').insertAfter("div.js-plate input[name=matricula]");
	}).done(function (data) {

		if (data.msg) {
			jQuery("div.error").show(400, function () {
				jQuery("div.error span").empty();
				jQuery("div.error span").html(data.msg);
				emptyIt();
				jQuery("div.js-plate img").remove();
				jQuery(plateImg.notOk).insertAfter("div.js-plate input[name=matricula]");
			});
			return;
		}

		//var json = JSON.parse(data);
		// set values
		jQuery("input[name=matricula]").val(data.values.matricula);
		jQuery("input[name=marca]").val(data.values.marca);
		jQuery("input[name=quadro]").val(data.values.numQuadro);

		reset();

		jQuery(plateImg.ok).insertAfter("div.js-plate input[name=matricula]");

	});
}


jQuery(document).ready(function () {

    // when from server comes already the message in proper format
    jQuery("div.error span").html(jQuery("div.error span").html().replaceAll("?", ""));

    jQuery("input[name=matricula],input[name=nome_requerente],input[name=email_requerente]").change(function() {
	    fetchMat()
	});

	jQuery("input[name=matricula],input[name=nome_requerente],input[name=email_requerente]").focus(function() {	grecaptcha.reset();});

    jQuery("span#continuar label,span#continuar img").click(function () {
           
        jQuery("span.input-warning, div.js-plate img").remove();

        // required controls
        jQuery.each(requiredControls, function (i, item) {
            
            // email format            
            if (item.field === "email_requerente" && jQuery("input[name=" + item.field + "]").val() && !validateEmail(jQuery("input[name=" + item.field + "]").val())) {
                jQuery("<span class=\"input-warning\">" + validationMsgs[1].msg(jQuery("input[name=lang]").val()) + "</span>").insertAfter("input[name=" + item.field + "]");
                //return true;
            }
            // required
            if (!jQuery("input[name=" + item.field + "]").val()) {
                jQuery("<span class=\"input-warning\">" + validationMsgs[0].msg(jQuery("input[name=lang]").val()) + "</span>").insertAfter("input[name=" + item.field + "]");
            }
        }); 
        
		if ($('#g-recaptcha-response').length==0 || $('#g-recaptcha-response').val()=="") {
			jQuery("<span class=\"input-warning\">" + validationMsgs[0].msg(jQuery("input[name=lang]").val()) + "</span>").insertAfter("div[class=g-recaptcha]");
			//return true;
                }
                
    	if(!confirm("Este pedido tem custos associados. Quer continuar?"))
    		return;
    	
        // submit
        if (!(jQuery("span.input-warning").length > 0)) {
            jQuery("form[name=certidao1]").submit();
        }


    });

    // on form submit
    jQuery("form[name=certidao1]").on("submit", function () {
        jQuery("div#lightbox").show();
    });


});

function reset() {
    jQuery("div.error").hide("slow");
    jQuery("div.error span").empty();
    jQuery("div.js-plate img").remove();
}

function emptyIt() {
    jQuery("input[name=marca]").val("");
    jQuery("input[name=quadro]").val("");
}