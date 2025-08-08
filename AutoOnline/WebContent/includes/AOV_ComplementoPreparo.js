
var cmp = {
    msgs: {
        confirm: function () {
            return window.confirm("Ir\u00E1 ser criado um pedido de complemento de preparo. Pretende continuar?");
        },
        requiredField: function (field, request) {
            return 'O campo "' + field + '" \u00E9 de preenchimento obrigat\u00F3rio (' + request + ')';
        },
        moneyFormat: function (field, request) {
            return 'O campo "' + field + '" apenas admite valores com o m\u00E1ximo de 2 casas decimais. (' + request + ')';
        },
        higherThanZero: function (field, request) {
            return 'O campo "' + field + '" apenas admite valores superiores a 0. (' + request + ')';
        },
        requiredCmp: function () {
            return 'O prenchimento dos campos do complemento de preparo s\u00E3o obrigat\u00F3rios.';
        },
        requiredAtLeastOneCmp: function () {
            return 'Pelo menos um acto dever\u00E1 ter preenchido na \u00EDntegra um complemento de preparo.';
        }
    },
    compound: {
        type: function () {
            return jQuery("input[name=tipoPedidoActo2]").val();
        },
        isReserve: function () {
            return "RE" === cmp.compound.type();
        }
    },
    regex: {
        matchDecimal: function (val) {
            return new RegExp(/^\d+(\,\d{0,2})?$/).test(val);
        }
    }
};

jQuery(document).ready(function () {

    var requestStatus = jQuery("select[name=estadoPedido]").val();
    var requestStatus2 = jQuery("select[name=estadoPedidoActo2]").val();

    window.history.forward();

    init();

    // on form submit
    jQuery("form#pedidoDetalhe").on("submit", function () {
        jQuery("div#lightbox").show();
    });
    jQuery("li span.cmp-criar").click(function (e) {

        e.preventDefault();

        jQuery("div.cmp-form").fadeIn('slow', function () {

            // temporary persistence
            if (jQuery("select[name=estadoPedido]")) {
                jQuery("select[name=estadoPedido]").val(requestStatus);
            }
            if (jQuery("select[name=estadoPedidoActo2]")) {
                jQuery("select[name=estadoPedidoActo2]").val(requestStatus2);
            }

            jQuery(".not-cmp").prop("disabled", true);
            jQuery("li.cmp-criar-li").css("display", "none");
            jQuery("li.cmp-cancel-li").css("display", "block");
            reset();
            jQuery("input[name=cmp_artigo]").focus();
            // set form action
            jQuery("form[name=init]").attr("action", "ConservatoriasController?action=doComplementoPreparo");
            // disable for RE(Reserva) Requests
            if (cmp.compound.isReserve()) {
                jQuery('textarea[name=observacoesActo2]').prop("disabled", true);
                if (jQuery("div.cmp-form")[1]) {
                    jQuery(jQuery("div.cmp-form")[1]).css("display", "none");
                }
            }
        });
        // only one msg div
        if (jQuery("input[name=cmp_artigo2]").is(":visible")) {
            jQuery("textarea[name=observacoesActo2]").css("disabled", false);
        }

    });
    jQuery("li span.cmp-cancel").click(function (e) {

        e.preventDefault();
        /*ªjQuery("div.cmp-form").fadeOut('slow', function () {
         //jQuery("select.request-status, input#descricao_acerto, input#valor_acerto, textarea#observacoesActo2").prop("disabled", false);
         jQuery(".not-cmp").prop("disabled", false);
         jQuery("li.cmp-criar-li").css("display", "block");
         jQuery("li.cmp-cancel-li").css("display", "none");
         
         // set normal form action
         jQuery("form[name=init]").attr("action", "ConservatoriasController?action=alteradetalhe");
         
         reset();
         
         });*/

        jQuery("form[name=init]").attr("action", "ConservatoriasController?numPedido=" + jQuery("input[name=numPedido]").val() + "&action=pedidodetalhe").submit();
    });
    jQuery("li span.cmp-submit").click(function (e) {

        e.preventDefault();

        var validation = showValidation();
        if (validation) {
            alert(validation);
            return;
        }

        if (!cmp.msgs.confirm()) {
            return;
        }

        jQuery("form[name=init]").submit();
    });

    // tooltip
    jQuery("tr.tooltip-row").tooltipster({
        theme: ['tooltipster-sidetip', 'tooltipster-sidetip-customized']
    });

    jQuery("tr.tooltip-row").hover(
            function () {
                jQuery(this).css('background-color', '#ccf5ff');
            },
            function () {
                jQuery(this).css('background-color', '#FFFFFF');
            }
    );

});

function init() {
    if (cmp.compound.isReserve()) {
        if (jQuery("div.cmp-form-compound").is(":visible")) {
            jQuery('textarea[name=observacoesActo2]').prop("disabled", true);
        }
        jQuery("div.cmp-form-compound").css("display", "none");
    }
}

function reset() {
// clean values
    jQuery(".cmp-input-string,textarea[name=observacoesActo2]").val("");
    jQuery("input[name=cmp_valor],input[name=cmp_valor2]").val("0,00");
    // hide elements
    jQuery("div.warning,div.goodMessage").css("display", "none");
    // readonly false
    jQuery('textarea[name=observacoes],textarea[name=observacoesActo2]').prop('readOnly', false);
}

function validate(article, value, reason, request) {

    // article
    if (!article) {
        return cmp.msgs.requiredField("Artigo", request);
    }

    // value
    if (!value) {
        return cmp.msgs.requiredField("Valor", request);
    } else if (!cmp.regex.matchDecimal(value)) {
        return cmp.msgs.moneyFormat("Valor", request);
    } else if (parseFloat(value) <= 0) {
        return cmp.msgs.higherThanZero("Valor", request);
    }

    // reason
    if (!reason) {
        return cmp.msgs.requiredField("Motivo", request);
    }

}

function showValidation() {

    var validation;

    var isCompound = cmp.compound.type() ? true : false;

    for (i = 0; i < jQuery("div.cmp-form").length; i++) {

        var article = jQuery("input[name=cmp_artigo" + (i > 0 ? "2" : "") + "]").val();
        var value = jQuery("input[name=cmp_valor" + (i > 0 ? "2" : "") + "]").val();
        var reason = jQuery("textarea[name=observacoes" + (i > 0 ? "Acto2" : "") + "]").val();
        var request = trim(jQuery("h2.request-desc" + (i > 0 ? "2" : "")).text());

        if ((article + reason) || (cmp.regex.matchDecimal(value) ? parseFloat(value) : 0) > 0) {
            validation = validate(article, value, reason, request);
        }

    }

    if (!validation && (!isCompound || cmp.compound.isReserve()) && !(jQuery("input[name=cmp_artigo]").val())) {
        validation = cmp.msgs.requiredCmp();
    } else if (!validation && !(jQuery("input[name=cmp_artigo]").val() + jQuery("input[name=cmp_artigo2]").val())) {
        validation = cmp.msgs.requiredAtLeastOneCmp();
    }

    return validation;

}

function CMP(showSubmitCmp, article, value, reason, isCompound) {

    // graphical
    this.showSubmitCmp = showSubmitCmp;
    this.isCompound = isCompound;

    // values
    this.article = trim(article);
    this.value = value;
    this.reason = trim(reason);

    this.validate = function () {

        // only one msg div
        if (jQuery("div.goodMessage").is(":visible")) {
            jQuery("div.warning").css("display", "none");
        }

        if (this.showSubmitCmp) {

            // graphical
            jQuery("div.warning").css("display", "none");
            jQuery("div.cmp-form").css("display", "block");
            jQuery(".not-cmp").prop("disabled", true);
            jQuery("li.cmp-criar-li").css("display", "none");
            jQuery("li.cmp-cancel-li").css("display", "block");
            // set form action
            jQuery("form[name=init]").attr("action", "ConservatoriasController?action=doComplementoPreparo");
            // set values
            jQuery("input[name=cmp_artigo" + (this.isCompound ? "2" : "") + "]").val(this.article);
            jQuery("input[name=cmp_valor" + (this.isCompound ? "2" : "") + "]").val(this.value);
            jQuery("textarea[name=observacoes" + (this.isCompound ? "Acto2" : "") + "]").val(this.reason).prop('readOnly', false);
        }
    };
}