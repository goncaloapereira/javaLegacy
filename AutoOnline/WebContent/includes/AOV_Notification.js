/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

var Constants = {
    'dateRegExp': /^\d{2}([-])\d{2}\1\d{4}$/,
    'mailRegExp': /^([a-z0-9_\.-]+)@([\da-z\.-]+)\.([a-z\.]{2,6})$/
};

jQuery(document).ready(function () {

    window.history.forward();

    // operations for admin
    jQuery("input[name=operation]").click(function () {
        jQuery("div#inactivationCause,div#confirmationDate,input[name=confirmNotification],input[name=disableNotification]").css("display", "none");
        if (jQuery(this).val() === "I") {
            jQuery("div#inactivationCause").show("slow", function () {
                jQuery("input[name=disableNotification]").show();
                jQuery("input[name=action]").val("inativarNotificacao");
                jQuery("div#inactivationCause input").focus();
            });
            return;
        }
        jQuery("div#confirmationDate input,div#confirmationDate img").prop("disabled", false);
        jQuery("div#confirmationDate").show("slow", function () {
            jQuery("input[name=confirmNotification]").show();
            jQuery("input[name=action]").val("confirmarNotificacao");
            jQuery("div#confirmationDate input").focus();
        });
    });

    //  btn CRIAR
    jQuery("input[name=newNotification]").click(function (e) {

        jQuery("span.usermsg").text("");

        // [name]
        // not empty
        if (!jQuery("input[name=nome]").val()) {
            jQuery("div#name span.usermsg").text("Campo de preenchimento obrigat\u00f3rio.");
        }

        // [email]
        // format
        if (jQuery("input[name=email]").val() && !jQuery("input[name=email]").val().match(Constants.mailRegExp)) {
            /*jQuery("div#email span.usermsg").text("O endere\u00e7o de email inserido n\u00e3o \u00e9 v\u00e1lido.");*/
            jQuery("div#email span.usermsg").text("Endere\u00e7o de email inv\u00e1lido.");
        }
        //--

        // [tipo notificacao]
        // not empty
        if (!jQuery("select[name=tipoNotificacao]").val()) {
            jQuery("div#notificationType span.usermsg").text("Campo de preenchimento obrigat\u00f3rio.");
        }

        if (jQuery("span.usermsg").text().length > 0) {
            e.preventDefault();
            return;
        }

        // create
        if (!window.confirm('Tem a certeza que pretende criar a notifica\u00e7\u00e3o?')) {
            e.preventDefault();
            return;
        }

    });

    // btn CONFIRMAR
    jQuery("input[name=confirmNotification]").click(function (e) {

        // not empty
        if (!jQuery("input[name=dataConfirmacao]").val()) {
            //alert("Por favor insira uma data de confirma\u00e7\u00e3o.");
            jQuery("div#confirmationDate span").text("Campo de preenchimento obrigat\u00f3rio.");
            jQuery("input[name=dataConfirmacao]").focus();
            e.preventDefault();
            return;
        }

        // format
        if (!jQuery("input[name=dataConfirmacao]").val().match(Constants.dateRegExp)) {
            //alert("Por favor insira uma data de confirma\u00e7\u00e3o válida.");
            jQuery("div#confirmationDate span").text("Formato de data Inv\u00e1lido.");
            jQuery("input[name=dataConfirmacao]").focus();
            e.preventDefault();
            return;
        }

        jQuery.ajax({
            url: "../Conservatorias/notificacaoAjax.jsp",
            type: "GET",
            data: {confirmationDate: jQuery("input[name=dataConfirmacao]").val(), presentationDate: jQuery("input[name=dataApresentacao]").val()},
            async: false
        }).done(function (data) {
            //var obj = jQuery.parseJSON(data);
            if (data.msg) {
                jQuery("div#confirmationDate span").text(data.msg);
                jQuery("input[name=dataConfirmacao]").focus();
                e.preventDefault();
            } else {
                //   confirm notification
                if (!window.confirm('Tem a certeza que pretende confirmar a notifica\u00e7\u00e3o?')) {
                    e.preventDefault();
                }
            }
        });

    });

    // btn INATIVAR
    jQuery("input[name=disableNotification]").click(function (e) {

        // not empty
        if (!(jQuery("input[name=motivoInactivacao]").val() && jQuery("input[name=motivoInactivacao]").val().trim())) {
            //alert("Por favor insira o motivo da inactiva\u00e7\u00e3o.");
            jQuery("div#inactivationCause span").text("Campo de preenchimento obrigat\u00f3rio.");
            jQuery("input[name=motivoInactivacao]").focus();
            e.preventDefault();
            return;
        }

        // length
        if (jQuery("input[name=motivoInactivacao]").val().length > 50) {
            jQuery("div#inactivationCause span").text("O motivo de inativa\u00e7\u00e3o n\u00e3o pode exceder os 50 carateres.");
            jQuery("input[name=motivoInactivacao]").focus();
            e.preventDefault();
            return;
        }

        // confirm inactivation
        if (!window.confirm('Tem a certeza que pretende inativar a notifica\u00e7\u00e3o?')) {
            e.preventDefault();
            return;
        }

    });

    // textarea char counter
    jQuery("textarea[name=elementosFalta]").jqEasyCounter({
        'maxChars': 4000,
        'maxCharsWarning': 3900,
        'msgFontSize': '100%',
        'msgFontColor': '#005878',
        'msgFontFamily': 'Verdana',
        'msgTextAlign': 'right',
        'msgWarningColor': 'orange',
        'msgAppendMethod': 'insertAfter',
        'width': jQuery("textarea[name=elementosFalta]").width() + 6
    });

});

function Notification(disableStatus, status, hideConfirmationDate, disableConfirmationDate, hideInactivationCause, type, hideBtnNew, hideBtnConfirm, hideBtnDisable, hideOperations) {

    // status
    this.disableStatus = disableStatus;
    this.status = status;
    // confirmation date
    this.hideConfirmationDate = hideConfirmationDate;
    this.disableConfirmationDate = disableConfirmationDate;
    this.hideInactivationCause = hideInactivationCause;
    // type ctt/email/personal
    this.type = type;
    // btns (submit)
    this.hideBtnNew = hideBtnNew;
    this.hideBtnConfirm = hideBtnConfirm;
    this.hideBtnDisable = hideBtnDisable;
    // operations div (confirm/disable) - admin
    this.hideOperations = hideOperations;

    this.validate = function () {
        // status
        jQuery("select[name=estadoNotificacao]").val(this.status).prop("disabled", this.disableStatus);
        // confirmation date
        if (this.hideConfirmationDate) {
            jQuery("div#confirmationDate").css("display", "none");
        }
        if (this.disableConfirmationDate) {
            jQuery("div#confirmationDate input,div#confirmationDate img").prop("disabled", true);
        }
        // inactivation cause
        if (!this.hideInactivationCause) {
            jQuery("div#inactivationCause").css("display", "block");
            jQuery("div#inactivationCause input").prop("disabled", true);
        }
        // type (!= forced)
        if (this.type != -1) {
            jQuery("select[name=tipoNotificacao]").val(this.type).prop("disabled", true);
            jQuery("div#notificationAdrress input").prop("disabled", true);
            jQuery("div#missingElements textarea").prop("disabled", true);
        }
        // btns (submit)
        if (this.hideBtnNew) {
            jQuery("input[name=newNotification]").css("display", "none");
        }
        if (!this.hideBtnConfirm) {
            jQuery("input[name=confirmNotification]").css("display", "inline");
            jQuery("input[name=action]").val("confirmarNotificacao");
        }
        if (this.hideBtnDisable) {
            jQuery("input[name=disableNotification]").css("display", "none");
        }
        if (this.hideOperations) {
            jQuery("div#operations").css("display", "none");
        }
    };

}