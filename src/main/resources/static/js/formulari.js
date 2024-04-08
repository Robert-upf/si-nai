$("#cercaAssig").on({
	click: function(){
		var url = "assignatura/cerca?criteriCerca=" + $("#assignaturaSearch").val();
		$.get(url, function(data){
			//$("#nom-assignatura").text($(data).filter("#lAssignatures").text());
			var numResultats = $(data).filter("#total-assignatures").text();
			if (numResultats == "1"){
				console.info("1 resultat");
				$("#cod-assignatura").text($(data).find(".cod-assignatura").text());
				$("#desc-assignatura").text($(data).find(".desc-assignatura").text());
				$("#centre-assignatura").text($(data).find(".centre-assignatura").text());
				$("#estudi-assignatura").text($(data).find(".estudi-assignatura").text());
			}else{
				$("#modalCercaAssig .modal-body").html($(data).text());
				console.info($(data).html());
				console.info($(data).text());
				$("#modal-cerca-assig-button").click();
			}
		});
		
	},
	mouseenter: function(){
		$(this).css({cursor:'pointer'});
	},
	mouseleave: function(){
		$(this).css({cursor:'default'});
	}
});