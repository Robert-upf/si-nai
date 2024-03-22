$('#aplicacio_burguer').click(function(){
        $(this).toggleClass('open');
        $('#burguerx').toggleClass('open');
        $(".container").toggleClass('open-sidebar');
         $("body").toggleClass('body-open');
          $('.main-content').toggleClass('open');
          $('.main-content2').toggleClass('open');
          $(".contingut").toggleClass('contingut-open');
    });
  $(window).on("scroll", function(e) {
  var scrollTop = $(window).scrollTop();
  if (scrollTop > 50) {
    $('.contingut-app').css("margin-top","50px");
    $('.content.barra-grisa, .fixed').css("position","fixed");
    
  } else {
    $('.contingut-app').css("margin-top","0");
    $('.content.barra-grisa, .fixed').css("position","relative")
    
  }
});
/*Posar les table a dins del div-table-responsive*/
$("table").wrap("<div class='table-responsive'></div>");

function resetForm($form) {
    $form.find('input:text, input:password, input:file, input[type="date"], input[type="number"], input[type="email"], select, textarea').val('');
    $form.find('input:radio, input:checkbox')
         .removeAttr('checked').removeAttr('selected');
    $form.find('.error, .alert').hide();
}

function resetErrors($form) {
    $form.find('.error, .alert').hide();
}

const sleep = (milliseconds) => {
	return new Promise(resolve => setTimeout(resolve, milliseconds))
}

/*Posicionar el peu sempre al bottom
$(".contingut-app").css("min-height", $(window).height()-30-$("footer").height()-$(".barra-grisa").height());
*/
