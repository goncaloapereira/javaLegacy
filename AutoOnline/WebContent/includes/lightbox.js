/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

jQuery(document).ready(function () {
    var browser = new browserDetector();
    if (!(browser.isMSIE() && browser.version < 7)) {
        jQuery(".submit-lightbox").click(function () {
            jQuery("div#lightbox").show();
            jQuery(body).load(jQuery(this).attr('onclick'));
            return false;
        });
    }
});


