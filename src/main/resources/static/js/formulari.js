// Evitem que en donar a l'enter s'enviï el formulari
$("#assignaturaSearch").on({
	keypress: function(event){
		var key = event.which;
	 	if(key == 13)  { // Tecla Enter
	 		event.preventDefault();
			$("#cercaAssig").click();	
			return false;  
		}
	}
});

// En fer clic en el botó de cerca d'assignatura recuperem les assignatures que coincideixen
// Si només hi ha una, automàticament es posen les seves dades.
// Si hi ha més d'una es mostra un modal per triar una d'elles.
// Si no hi ha cap ...
$("#cercaAssigBtn").on({
	click: function(event){
		event.preventDefault();
		var url = "assignatura/cerca?criteriCerca=" + $("#assignaturaSearch").val();
		$.get(url, function(data){
			var numResultats = $(data).filter("#total-assignatures").text();
			if (numResultats == "1"){
				$("#codAssignatura span").text($(data).find(".cod-assignatura").text());
				$("#codAssignatura input").attr("value",$(data).find(".cod-assignatura").text());
				$("#desc-assignatura").text($(data).find(".desc-assignatura").text());
				$("#centre-assignatura").text($(data).find(".centre-assignatura").text());
				$("#estudi-assignatura").text($(data).find(".estudi-assignatura").text());
			}else{
				$("#modalCercaAssig .modal-body").html($(data).filter("#lAssignatures").html());
				$("#modalCercaAssig").modal("toggle");
			}
			// Buidem el camp de cerca
			$("#assignaturaSearch").val("");
		});
	}
});

// En fer clic en una assignatura del modal, s'omple automàticament la informació en el formulari i es tanca el modal
$("body").on("click",".assignatura-seleccionable",
	function(){
		var id = $(this).attr("id");
		var selector = "#modalCercaAssig .modal-body #" + id;
		$("#codAssignatura span").text($(selector).find(".cod-assignatura").text());
		$("#codAssignatura input").attr("value",$(selector).find(".cod-assignatura").text());
		$("#desc-assignatura").text($(selector).find(".desc-assignatura").text());
		$("#centre-assignatura").text($(selector).find(".centre-assignatura").text());
		$("#estudi-assignatura").text($(selector).find(".estudi-assignatura").text());
		$("#modalCercaAssig").modal("toggle");
});

// En fer clic en afegir un nou professor s'accedeix a la cerca i després s'afegeixen les dades en el formulari
$("#afegirProfessorBtn").on({
	click: function (event){
		event.preventDefault();
		// Implementar modal amb cerca
		// Omplir dades
		
		var nom = "Cognom1 Cognom2, Nom";
		var nis = Math.floor(Math.random() * (99999 - 10000 + 1) + 10000);
		var telefon = "93 555 55 55";
		var despatx = "80.001";
		var email = "nom.cognom1@upf.edu";
		var nouProfessor = $("#professors .professor").first().clone();
		$(nouProfessor).find(".nom-professor").text(nom);
		$(nouProfessor).find(".nis-professor span").text(nis);
		$(nouProfessor).find(".nis-professor input").attr("value",nis)
		$(nouProfessor).find(".telefon-professor input").attr("value",telefon).val(telefon)
		$(nouProfessor).find(".despatx-professor input").attr("value",despatx).val(despatx)
		$(nouProfessor).find(".email-professor input").attr("value",email).val(email)
		$(nouProfessor).find(".canviarProfessorBtn").removeClass("canviarProfessorBtn").removeClass("btn-success").addClass("btn-primary").addClass("eliminarProfessorBtn").text("Eliminar")
		$(nouProfessor).appendTo("#professors");
	}
});

// En fer clic en el botó "Eliminar Professor treiem el professor corresponent"
$("body").on("click", ".eliminarProfessorBtn",
	function(){
		$(this).parent().parent().remove();
});