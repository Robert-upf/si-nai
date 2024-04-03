$('#aplicacio_burguer, .open-sidebar').click(function(){
	$('#burguerx').toggleClass('open');
    $(".container").toggleClass('open-sidebar');
    $("body").toggleClass('body-open');
    $(".swipe-area").toggleClass("open");
    $('.main-content').toggleClass('open');
});
    
$("#sidebar ul li a").click(function(){
	if(!$(this).hasClass("dropdown-toggle")){
		$(".container").removeClass("open-sidebar");
		$('#burguerx').removeClass('open');
		$('.main-content').removeClass('open');
		$("body").removeClass('body-open');
		$(".swipe-area").removeClass("open");
	}
});

$(".swipe-area , #sidebar").swipe({
	swipeStatus:function(event, phase, direction, distance, duration, fingers){
		if (phase=="move" && direction =="right") {
			$(".container").addClass("open-sidebar");
			$('#burguerx').addClass('open');
			$('.main-content').addClass('open');
			$("body").addClass('body-open');
			$(".swipe-area").addClass("open");
			return false;
		}
		if (phase=="move" && direction =="left") {
			$(".container").removeClass("open-sidebar");
			$('#burguerx').removeClass('open');
			$('.main-content').removeClass('open');
			$("body").removeClass('body-open');
			$(".swipe-area").removeClass("open");
			return false;
		}
	}
});
  
$(window).on("scroll", function(e) {
	var scrollTop = $(window).scrollTop();
	if (scrollTop > 50) {
		$('#aplicacio_burguer').css("background-color","#fff");
	} else {
		$('#aplicacio_burguer').css("background-color","#eee");
	}
});
  
/*Posar les table a dins del div-table-responsive*/
$("table").wrap("<div class='table-responsive'></div>");

