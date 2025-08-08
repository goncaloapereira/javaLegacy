jQuery(document).ready(function () {

    var browser = new browserDetector();

    jQuery("div.artigos").width(function () {
        var width = jQuery("div.header_box").width() / 2;
	var hasAccount = jQuery("div#account span").text() !== "----";		
        if (browser.isMSIE()) {
            return width + (hasAccount ? 79 : 80);
        } else if (browser.isFF()) {
            return width + (hasAccount ? 76 : 82);
        }
        return width + 73;//(hasAccount ? 73 : 73);
    });

});