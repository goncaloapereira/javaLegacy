/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
$(document).ready(function() {
    
    tinymce.init({
        selector: "#conteudo",
//        height: "200",
        plugins: [
            "advlist autolink lists link image charmap print preview anchor",
            "searchreplace visualblocks code fullscreen",
            "insertdatetime media table contextmenu paste textcolor"
        ],
        toolbar: "undo redo | styleselect | bold italic | forecolor backcolor |alignleft aligncenter alignright alignjustify | bullist numlist outdent indent | link image"
    });
    
});