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

// Posar les table a dins del div-table-responsive
$("table").wrap("<div class='table-responsive'></div>");


//-----------------------------//
// ---- Imatge de loading ---- // 
//-----------------------------//
var loadingImg = '<div class="div-loading text-center"><img src="/nai/img/loading.gif"></div>';

//---------------------------------//
// ---- Opcions de DataTables ---- // 
//---------------------------------//

// Preparem l'idioma dels literals de dataTable
var languageDataTables = getLanguageDataTables();

function getLanguageDataTables(){
	// falta lògica per detectar idioma
	return {url: '/nai/js/dataTable/ca.json'};
}