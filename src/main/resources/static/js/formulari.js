// Evitem que en donar a l'enter s'enviï el formulari
$("#assignaturaSearch").on({
	keypress: function(event) {
		var key = event.which;
		if (key == 13) { // Tecla Enter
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
	click: function(event) {
		event.preventDefault();
		var criteriCerca = $("#assignaturaSearch").val();
		var url = $(this).attr("data-url") + "?criteriCerca=" + criteriCerca;
		if (criteriCerca.length > 2) {
			$(".info-criteri-cerca-assig-curt").attr("hidden", "hidden");
			$.get(url, function(data) {
				var numResultats = $(data).filter("#total-assignatures").text();
				if (numResultats == "1") {
					// Omplim la ionformació per pantalla
					omplirDadesAssignatura(data);
					$(".info-cerca-assig").attr("hidden", "hidden");
					// Buidem el camp de cerca
					$("#assignaturaSearch").val("");
				} else if (numResultats == 0) {
					$(".info-cerca-assig").removeAttr("hidden");
				} else {
					$("#modalCercaAssig .modal-body").html($(data).filter("#lAssignatures").html());
					$("#lAssignaturesTable").DataTable(dataTableAssignaturesOptions);
					$(".info-cerca-assig").attr("hidden", "hidden");
					$("#modalCercaAssig").modal("toggle");
					// Buidem el camp de cerca
					$("#assignaturaSearch").val("");
				}

			});
		} else {
			$(".info-criteri-cerca-assig-curt").removeAttr("hidden");
		}
	}
});


// En fer clic en una assignatura del modal, s'omple automàticament la informació en el formulari i es tanca el modal
$("body").on("click", ".assignatura-seleccionable",
	function() {
		var id = $(this).attr("id");
		var selector = "#modalCercaAssig .modal-body #" + id;
		omplirDadesAssignatura(selector);
		$("#modalCercaAssig").modal("toggle");
	});


/* --- SUBMIT DEL FORMULARI ---*/
// Fem validació dels camps
$("#formFormulariAlta").on("submit", function(event) {
	event.preventDefault();
	var errors = false

	// Traiem tots els missatges d'error que s'estan mostran i validem de nou
	$(this).find(".info-form-error").attr("hidden", "hidden");
	$(this).find(".input-error").removeClass("input-error");
	$(this).find(".card-error").removeClass("card-error");

	// Validem assignatura seleccionada
	if ($("#codAssignatura").val() == "") {
		$(".info-assig-requerit").removeAttr("hidden");
		$("#assignaturaSearch").addClass("input-error");
		$("#cardAssignatura .card-body").addClass("card-error");

		errors = true;
	}

	// Validem edifici
	if ($("#edificiAssig").val() == 0) {
		$(".info-edifici-requerit").removeAttr("hidden");
		$("#edificiAssig").addClass("input-error");
		$("#cardAssignatura .card-body").addClass("card-error");

		errors = true;
	}

	// Validem edifici
	if ($(".professor").length == 0) {
		$(".info-llista-professors").removeAttr("hidden");
		$("#cardProfessors .card-body").addClass("card-error");
		errors = true;
	}

	// Validem programari
	$(".programari").each(function() {
		if ($(this).find(".nom-programari input").val() != "") {
			if ($(this).find("input[name=lTrim]").val() == "NNN") {
				$(".info-programari-demanat").removeAttr("hidden");
				$("#cardProgramari .card-body").addClass("card-error");
				errors = true;
			}
			if ($(this).find("input[name=lSOs]").val() == "") {
				$(".info-programari-demanat").removeAttr("hidden");
				$("#cardProgramari .card-body").addClass("card-error");
				errors = true;
			}
		}
	});

	// Validació d'espai
	if ($("#espaiProfessorS").is(":checked") || $("#espaiEstudiantsS").is(":checked")) {
		if (!$("input[name=trimEspaiDisc1SN]").is(":checked") &&
			!$("input[name=trimEspaiDisc2SN]").is(":checked") &&
			!$("input[name=trimEspaiDisc3SN]").is(":checked")) {

			$(".info-espi-demanat").removeAttr("hidden");
			$("#cardEspai .card-body").addClass("card-error");
			errors = true;
		}
	}

	if (!errors) {
		$("#formFormulariAlta")[0].submit();
	} else {
		// scroll up i missatge informatiu
		$(window).scrollTop(0);
	}
});

// Traiem la class appear-error quan fem clic en una card
// d'aquesta forma si li hem de tornar a assignar farà l'edefte.
$("#formFormulariAlta .card").on("click", function() {
	$(this).find(".appear-error").removeClass("appear-error");
});

/* --------------------------- */


function omplirDadesAssignatura(selector) {
	// Omplim dades que es veuen per pantalla
	$("#cod-assignatura").text($(selector).find(".cod-assignatura").text()).removeClass("appear").addClass("appear");
	$("#desc-assignatura").text($(selector).find(".desc-assignatura").text()).removeClass("appear").addClass("appear");
	$("#centre-assignatura").text($(selector).find(".centre-assignatura").text()).removeClass("appear").addClass("appear");
	$("#estudi-assignatura").text($(selector).find(".estudi-assignatura").text()).removeClass("appear").addClass("appear");

	// Els camps hidden que hem de recuperar després
	$("#codAssignatura").attr("value", $(selector).find(".cod-assignatura").text());
	$("#descAssignatura").attr("value", $(selector).find(".desc-assignatura").text());
	$("#descCentre").attr("value", $(selector).find(".centre-assignatura").text());
	$("#codCentre").attr("value", $(selector).find(".cod-centre").text());
	$("#descEstudi").attr("value", $(selector).find(".estudi-assignatura").text());
	$("#codEstudi").attr("value", $(selector).find(".cod-estudi").text());
}


//----AFEGIR NOU PROFESSOR ----

// 1.- Obrim el modal
// En fer clic en afegir un nou professor s'accedeix a la cerca i després s'afegeixen les dades en el formulari
$("#afegirProfessorBtn").on({
	click: function(event) {
		event.preventDefault();
		// Obrim modal per fer cerca
		$("#modalCercaProfessors").modal("toggle");
	}
});

// 2.- Fem la cerca amb les dadse introduides
$("#cercaProfeNisBtn").on({
	click: function(event) {
		event.preventDefault();
		// Posem animació de càrrega de dades
		$("#modalCercaProfessors .modal-body .resultats-cerca").html(loadingImg);
		var url = $(this).attr("data-url") + "?nis=" + $("#professorSearchNis").val() + "&nom=" + $("#professorSearchNom").val() + "&cogNom1=" + $("#professorSearchCognom1").val() + "&cogNom2=" + $("#professorSearchCognom2").val();
		$.get(url, function(data) {
			var numResultats = $(data).filter("#total-professors").text();
			console.info(numResultats);
			if (numResultats == 0) {
				// Mostrem missatge informariu
				$(".info-cerca-professors").removeAttr("hidden");
				// Traiem l'animació de càrrega de dades
				$("#modalCercaProfessors .modal-body .resultats-cerca").html('');
			} else {
				// omplim el modal amb el resultat en format DataTable
				$(".info-cerca-professors").attr("hidden", "hidden");
				$("#modalCercaProfessors .modal-body .resultats-cerca").html($(data).filter("#lProfessors").html());
				$("#lProfessorsTable").DataTable(dataTableProfessorsOptions);
			}
		});
	}
});

// 3.- En fer clic en una de les files resultants en el model, cridem l'api del directori per recuperar totes les dades
// Amb les dades s'omple una nova fila de professors
$("body").on("click", ".professor-seleccionable",
	function() {
		var nis = $(this).attr("data-nis");
		var url = $(this).parent().parent().attr("data-url") + "?nis=" + nis;
		$.get(url, function(data) {
			if (typeof data == "object") {
				var dadesProfessor = $(data)[0];

				// Si no hi havia cap professor, llavors mostrem de nou la capçalera i traiem el missatge informaiu
				// Abans d'eliminar mirem si només hi ha un professor
				if ($(".eliminarProfessorBtn").length == 0) {
					$("#professors .professor-head").removeAttr("hidden");
					$(".info-llista-professors").attr("hidden", "hidden");
				}

				// Afegim les dades del professor
				afegirProfessor(dadesProfessor);

				// Buidem els camps de cerca
				$("#professorSearchNis").val("");
				$("#professorSearchNom").val("");
				$("#professorSearchCognom1").val("");
				$("#professorSearchCognom2").val("");

				// Eliminem els resultats de cerca
				$("#modalCercaProfessors .modal-body .resultats-cerca").html("");

				// Tanquem el modal
				$("#modalCercaProfessors").modal("toggle");
			}
		})
	});


// 4.- Funció per afegir les dades
function afegirProfessor(dadesProfessor) {
	var nom = dadesProfessor.nomComplet;
	var nis = dadesProfessor.nis;
	var telefon = dadesProfessor.telefon;
	var despatx = dadesProfessor.despatx;
	var email = dadesProfessor.email;
	var nouProfessor = $('<div class="row professor">' +
		'<div class="col-3 nom-professor align-self-center"><span></span><input name="lNomProfessor" type="text" class="form-control d-none" value=""></div>' +
		'<div class="col-1 nis-professor align-self-center"><span></span><input name="lNisProfessor" type="text" class="form-control d-none" value=""></div>' +
		'<div class="col-2 telefon-professor align-self-center"><input name="lTelefonProfessor" type="text" class="form-control"></div>' +
		'<div class="col-2 despatx-professor align-self-center"><input name="lDespatxProfessor" type="text" class="form-control"></div>' +
		'<div class="col-3 email-professor align-self-center"><input name="lEmailProfessor" type="text" class="form-control"></div>' +
		'<div class="col-1 nis-professor align-self-center"><button class="btn btn-primary eliminarProfessorBtn">Eliminar</button></div>' +
		'</div>');

	$(nouProfessor).find(".nom-professor span").text(nom);
	$(nouProfessor).find(".nom-professor input").attr("value", nom)
	$(nouProfessor).find(".nis-professor span").text(nis);
	$(nouProfessor).find(".nis-professor input").attr("value", nis)
	$(nouProfessor).find(".telefon-professor input").attr("value", telefon).val(telefon)
	$(nouProfessor).find(".despatx-professor input").attr("value", despatx).val(despatx)
	$(nouProfessor).find(".email-professor input").attr("value", email).val(email)
	$(nouProfessor).appendTo("#professors").addClass("appear");

}

// En fer clic en el botó "Eliminar Professor traiem el professor corresponent"
$("body").on("click", ".eliminarProfessorBtn",
	function() {
		// Abans d'eliminar mirem si només hi ha un professor
		if ($(".eliminarProfessorBtn").length == 1) {
			// Si hi ha un, amaguem els labels de les columnes
			$("#professors .professor-head").attr("hidden", "hidden");
			// I mostrem missatge informatiu
			$(".info-llista-professors").removeAttr("hidden");
		}
		$(this).parent().parent().remove();
	});


//----AFEGIR NOU PROGRAMARI ----

$("#afegirProgramariBtn").on({
	click: function(event) {
		event.preventDefault();
		// Si encara no hi ha cap, llavors mostrem la capçalera
		if ($("#programari .programari-head").attr("hidden") == "hidden") {
			// Mostrem capçalera
			$("#programari .programari-head").removeAttr("hidden");

			// Mostrem una primera fila de programari
			$("#programari .programari").removeAttr("hidden");
			$("#programari .programari").addClass("appear");

			// Mostyrem les observacions del programari
			$("#programari .observacions-progr").removeAttr("hidden");
			$("#programari .observacions-progr").addClass("appear");

			// Amaguem missatge informatiu
			$("#programari .info-llista-programari").attr("hidden", "hidden");
		} else {
			// Si ja tenim algun, llavors afegim una nova fila de programari buida
			// 1.- Fem una còpia de l'últim programari introduit
			var nouProgramari = $('#programari .programari').last().clone();
			// 2.- Buidem els camps de la còpia
			buidarDadesProgramari(nouProgramari);
			// 3.- Afegim la fila
			$(nouProgramari).insertAfter($('#programari .programari').last()).addClass("appear");

		}
	}
});

// En fer clic en el botó "Eliminar Programari traiem el programari corresponent"
$("body").on("click", ".eliminarProgramariBtn",
	function(event) {
		event.preventDefault();
		// Abans d'eliminar mirem si només hi ha un programari
		if ($(".eliminarProgramariBtn").length == 1) {
			// Si hi ha un, amaguem els labels de les columnes
			$("#programari .programari-head").attr("hidden", "hidden");

			// Amaguem aquest únic programari
			$("#programari .programari").attr("hidden", "hidden");

			// Amaguem les observacions
			$("#programari .observacions-progr").attr("hidden", "hidden");

			// Buidem les seves dades
			buidarDadesProgramari($("#programari .programari"));
			$("#observacionsProgr").val("");


			// I mostrem missatge informatiu
			$("#programari .info-llista-programari").removeAttr("hidden");
		} else {
			// Si tenim més d'un, eliminem el seleccionat
			$(this).parent().parent().remove();
		}

	});

// Quan modifiqeum el trimrestre d'un programari modifiqeum l'input ocult que té la informació
$("body").on("change", ".trimestres-programari input",
	function() {
		var valorTrimestres = $(this).parent().find("input[name=lTrim]");
		$(valorTrimestres).attr("value", "");
		var nouValor = "";
		if ($(this).parent().find("input[name=lTrim1]").is(":checked")) {
			nouValor += "S";
		} else {
			nouValor += "N";
		}
		if ($(this).parent().find("input[name=lTrim2]").is(":checked")) {
			nouValor += "S";
		} else {
			nouValor += "N";
		}
		if ($(this).parent().find("input[name=lTrim3]").is(":checked")) {
			nouValor += "S";
		} else {
			nouValor += "N";
		}

		$(valorTrimestres).attr("value", nouValor);
		console.info("$(valorTrimestres).val(): " + $(valorTrimestres).attr("value"));
	});

// Quan modifiqeum el sistema operatiu d'un programari modifiqeum l'input ocult que té la informació
$("body").on("change", ".sos-programari input",
	function() {
		var valorSOs = $(this).parent().find("input[name=lSOs]");
		$(valorSOs).attr("value", "");
		var nouValor = "";

		$(this).parent().find("input[name=lSO]").each(function() {
			if ($(this).is(":checked")) {
				nouValor += $(this).attr("value") + "-"
			}
		});

		$(valorSOs).attr("value", nouValor);
		console.info("$(valorSOs).val(): " + $(valorSOs).attr("value"));
	});



function buidarDadesProgramari(programari) {
	$(programari).find(".nom-programari input").val("");
	$(programari).find(".trimestres-programari input").prop("checked", false);
	$(programari).find("input[name=lTrim]").attr("value", "NNN");
	$(programari).find(".sos-programari input").prop("checked", false);
	$(programari).find("input[name=lSOs]").attr("value", "");
}



//------------------------------------------------------


// ------- ESPAI DE DISC --------

// Si fem clic en SÍ volem espai de disc llavors activem el camp d'espai i de trimestre
$("#espaiProfessorS").on("click", function() {
	$("input[name=mBEespaiServidorProf]").attr("readonly", false);
	$(".trimestres-espai input").attr("disabled", false);
});
$("#espaiEstudiantsS").on("click", function() {
	$("input[name=mBEespaiServidorEst]").attr("readonly", false);
	$(".trimestres-espai input").attr("disabled", false);
});

// Si fem clic en NO volem espai de disc llavors desactivem el camp d'espai
// corresponent i el de trimestre sempre i quan no tinguem SÍ en l'altre radio
$("#espaiProfessorN").on("click", function() {
	$("input[name=mBEespaiServidorProf]").attr("readonly", true);
	$("input[name=mBEespaiServidorProf]").val(0);

	if (!$("#espaiEstudiantsS").is(":checked")) {
		$(".trimestres-espai input").attr("disabled", true).prop("checked", false);
	}
});
$("#espaiEstudiantsN").on("click", function() {
	$("input[name=mBEespaiServidorEst]").attr("readonly", true);
	$("input[name=mBEespaiServidorEst]").val(0);

	if (!$("#espaiProfessorS").is(":checked")) {
		$(".trimestres-espai input").attr("disabled", true).prop("checked", false);
	};
});
// ----------------------


// ----------- LLISTAT PROGRAMARI / ESPAI DE DISC FILTRAT -----------------------
// En fer clic al botó de llistar:
// 1.- Validarem qeu s'ha seleccionat algun trimestre
// 2.- Farem crida ajax per filtrar els resultats
$("#formFiltreLlistat").on({
	submit: function(event) {
		event.preventDefault();
		if (!$("input[name=trim1]").is(":checked") &&
			!$("input[name=trim2]").is(":checked") &&
			!$("input[name=trim3]").is(":checked")) {

			$(".info-filtre-llistat-trimestre").removeAttr("hidden").addClass("d-block");
		} else {
			// Posem logo de loading...
			$("#llistatInici").html(loadingImg);

			// Preparem les dades que hem d'enviar
			var formData = {
				codCurs: $("#codCurs").val(),
				codEdifici: $("#codEdifici").val(),
				trim1: $("#trim1").is(":checked")?"S":"-",
				trim2: $("#trim2").is(":checked")?"S":"-",
				trim3: $("#trim3").is(":checked")?"S":"-"
			};
			var url = $(this).attr("action");
			$.get(url, formData)
				.done(function(data) {
					$("#llistatInici").html($(data).filter("#llistat").html());
					var tipusLlistat = $(data).filter("#llistat").find("#llistatTable").attr("data-tipus-llistat");
					console.log("tipusLlistat: " + tipusLlistat);
					if (tipusLlistat == "espai"){
						$("#llistatTable").DataTable(dataTableEspaiDiscOptions);
					}else{ // tipusLlistat == "programari"
						$("#llistatTable").DataTable(dataTableProgramariOptions);
					}
				})
				.fail(function(data) {
					$("#llistatInici").html($(data));
				});
		}
	}
});

// --- Veure detall de la petició
// En fer clic en veure el detall de la petició farem una crida ajax
// per a obtenir la informació i obrirem un modal per mostrar-la

$("body").on("click", ".veure-peticio",
	function() {
		// Preparem les dades que hem d'enviar
		var formData = {
			codPeticio:$(this).attr("data-peticio")
		};
		$("#modalDetallPeticio .modal-body").html(loadingImg);
		$("#modalDetallPeticio").modal("toggle");
		var url = $(this).attr("data-url");
		$.get(url, formData)
			.done(function(data) {
				$("#modalDetallPeticio .modal-body").html($(data).filter("#detallPeticio").html());
			})
			.fail(function(data) {
				$("#modalDetallPeticio .modal-body").html("ERROR " + $(data));
			});
	});


// --------------------------------------------------------------



$(document).ready(function() {
	// Carregar les dades del directori de l'usuari logat
	if ($("#formFormulariAlta").length == 1) {
		carregaDadesUsuari($(".professor .nis-professor span").text(), $("#professors .professor").first());
	}

	// Mostrar missatge informatiu en obrir el formulari
	$("#modalMissatgeInformatiu").modal("toggle");

});


/* --- Imatge de loading --- */
var loadingImg = '<div class="div-loading text-center"><img src="/nai/img/loading.gif"></div>';


function carregaDadesUsuari(nis, desti) {
	var url = $("#professors").attr("data-url") + "?nis=" + nis;
	$.get(url, function(data) {
		if (typeof data == "object") {
			var dadesProfessor = $(data)[0];
			$(desti).find(".nom-professor span").text(dadesProfessor.nomComplet);
			$(desti).find(".nom-professor input").val(dadesProfessor.nomComplet);
			$(desti).find(".nis-professor span").text(dadesProfessor.nis);
			$(desti).find(".nis-professor input").val(dadesProfessor.nis);
			$(desti).find(".telefon-professor input").val(dadesProfessor.telefon);
			$(desti).find(".despatx-professor input").val(dadesProfessor.despatx);
			$(desti).find(".email-professor input").val(dadesProfessor.email);
		} else {
			console.info("No usuari amb nis: " + nis);
		}
	});

}


/* ------ Opcions de DataTables ------- */
var languageDataTables = {url: '/nai/js/dataTable/ca.json'};
var buttonsProgramari = [
                {
                    extend: 'excelHtml5',
                    exportOptions: {
                        columns: [0, 1, 2, 3]
                    }
                },
                {
                    extend: 'pdfHtml5',
                    exportOptions: {
                        columns: [0, 1, 2, 3]
                    }
                }
            ];
 
var buttonsEspaiDisc = [
                {
                    extend: 'excelHtml5',
                    exportOptions: {
                        columns: [0, 1, 2, 3, 4]
                    }
                },
                {
                    extend: 'pdfHtml5',
                    exportOptions: {
                        columns: [0, 1, 2, 3, 4]
                    }
                }
            ];
            
var dataTableAssignaturesOptions = {
	language: languageDataTables,

}
var dataTableProfessorsOptions = {
	language: languageDataTables
}
var dataTableProgramariOptions = {
	language: languageDataTables,
	layout: {
        bottom2: {
            buttons: buttonsProgramari
        }
    }
}
var dataTableEspaiDiscOptions = {
	language: languageDataTables,
	layout: {
        bottom2: {
            buttons: buttonsEspaiDisc
        }
    }
}
/* ----------------------------------- */