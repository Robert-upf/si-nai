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
				// Omplim la ionformació per pantalla
				omplirDadesAssignatura(data);
				$(".info-cerca-assig").attr("hidden","hidden");
				// Buidem el camp de cerca
				$("#assignaturaSearch").val("");
			}else if(numResultats == 0){
				$(".info-cerca-assig").removeAttr("hidden");	
			}else{
				$("#modalCercaAssig .modal-body").html($(data).filter("#lAssignatures").html());
				$("#lAssignaturesTable").DataTable();
				$(".info-cerca-assig").attr("hidden","hidden");
				$("#modalCercaAssig").modal("toggle");
				// Buidem el camp de cerca
				$("#assignaturaSearch").val("");
			}
			
		});
	}
});

//--------------------------------------------

$("#cercaProfeNisBtn").on({
	click: function(event){
		event.preventDefault();
		var url = "cercadorProfessorsRest/cercaProfessor?nis=" + $("#professorSearchNis").val() + "&nom=" + $("#professorSearchNom").val() + "&cogNom1=" + $("#professorSearchCognom1").val() + "&cogNom2=" + $("#professorSearchCognom2").val();
		$.get(url, function(data){
			var numResultats = $(data).filter("#total-professors").val();
			if (numResultats == 0){
				// Mostrem missatge informariu
			}else{
				// omplim el modal amb el resultat en format DataTable
			}
		});
	}
});
//--------------------------------------------


// En fer clic en una assignatura del modal, s'omple automàticament la informació en el formulari i es tanca el modal
$("body").on("click",".assignatura-seleccionable",
	function(){
		var id = $(this).attr("id");
		var selector = "#modalCercaAssig .modal-body #" + id;
		omplirDadesAssignatura(selector);
		$("#modalCercaAssig").modal("toggle");
});

function omplirDadesAssignatura(selector){
	// Omplim dades que es veuen per pantalla
	$("#cod-assignatura").text($(selector).find(".cod-assignatura").text()).removeClass("appear").addClass("appear");
	$("#desc-assignatura").text($(selector).find(".desc-assignatura").text()).removeClass("appear").addClass("appear");
	$("#centre-assignatura").text($(selector).find(".centre-assignatura").text()).removeClass("appear").addClass("appear");
	$("#estudi-assignatura").text($(selector).find(".estudi-assignatura").text()).removeClass("appear").addClass("appear");
	
	// Els camps hidden que hem de recuperar després
	$("#codAssignatura").attr("value",$(selector).find(".cod-assignatura").text());
	$("#descAssignatura").attr("value",$(selector).find(".desc-assignatura").text());
	$("#descCentre").attr("value",$(selector).find(".centre-assignatura").text());
	$("#codCentre").attr("value",$(selector).find(".cod-centre").text());
	$("#descEstudi").attr("value",$(selector).find(".estudi-assignatura").text());
	$("#codEstudi").attr("value",$(selector).find(".cod-estudi").text());
}


// En fer clic en afegir un progrmari es crea una nova fila amb els camps de formulari necessaris

$("#afegirProgramariBtn").on({
	click: function (event){
		event.preventDefault();
		var nouProgramari = $('');
	}
});

// En fer clic en afegir un nou professor s'accedeix a la cerca i després s'afegeixen les dades en el formulari
$("#afegirProfessorBtn").on({
	click: function (event){
		event.preventDefault();
		// Obrim modal per fer cerca
		$("#modalCercaProfessors").modal("toggle");
		// Omplir dades
		
		var nom = "Cognom1 Cognom2, Nom";
		var nis = Math.floor(Math.random() * (99999 - 10000 + 1) + 10000);
		var telefon = "93 555 55 55";
		var despatx = "80.001";
		var email = "nom.cognom1@upf.edu";
		var nouProfessor = $('<div class="row professor">'+
								'<div class="col-3 nom-professor"><span></span><input name="lNomProfessor" type="text" class="form-control d-none" value=""></div>'+
								'<div class="col-1 nis-professor"><span></span><input name="lNisProfessor" type="text" class="form-control d-none" value=""></div>'+
								'<div class="col-2 telefon-professor"><input name="lTelefonProfessor" type="text" class="form-control"></div>'+
								'<div class="col-2 despatx-professor"><input name="lDespatxProfessor" type="text" class="form-control"></div>'+
								'<div class="col-3 email-professor"><input name="lEmailProfessor" type="text" class="form-control"></div>'+
								'<div class="col-1 nis-professor"><button class="btn btn-primary eliminarProfessorBtn">Eliminar</button></div>'+
							'</div>');

		$(nouProfessor).find(".nom-professor span").text(nom);
		$(nouProfessor).find(".nom-professor input").attr("value",nom)
		$(nouProfessor).find(".nis-professor span").text(nis);
		$(nouProfessor).find(".nis-professor input").attr("value",nis)
		$(nouProfessor).find(".telefon-professor input").attr("value",telefon).val(telefon)
		$(nouProfessor).find(".despatx-professor input").attr("value",despatx).val(despatx)
		$(nouProfessor).find(".email-professor input").attr("value",email).val(email)
		$(nouProfessor).appendTo("#professors").addClass("appear");
	}
});

// En fer clic en el botó "Eliminar Professor treiem el professor corresponent"
$("body").on("click", ".eliminarProfessorBtn",
	function(){
		$(this).parent().parent().remove();
});

$(document).ready(function(){
	// Carregar les dades del directori de l'usuari logat
	carregaDadesUsuari($(".professor .nis-professor span").text(), $("#professors .professor").first());
});


function carregaDadesUsuari(nis, desti){
		var url = "cercadorProfessorsRest/cercaDirectori?nis=" + nis;
		$.get(url, function(data){
			if(typeof data == "object"){
				var dadesProfessor = $(data)[0];
				$(desti).find(".nom-professor span").text(dadesProfessor.nomComplet);
				$(desti).find(".nom-professor input").val(dadesProfessor.nomComplet);
				$(desti).find(".nis-professor span").text(dadesProfessor.nis);
				$(desti).find(".nis-professor input").val(dadesProfessor.nis);
				$(desti).find(".telefon-professor input").val(dadesProfessor.telefon);
				$(desti).find(".despatx-professor input").val(dadesProfessor.despatx);
				$(desti).find(".email-professor input").val(dadesProfessor.email);
			}else{
				console.info("No usuari amb nis: " + nis);
			}			
		});

	}