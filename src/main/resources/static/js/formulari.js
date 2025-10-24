// Habilitar botó d'acceptació de condicions
$("#check-agree-terms").on({
	change: function (event){
		if ($(this).is(":checked")){
			$("#btn-agree-terms").removeAttr("disabled")
		}else{
			$("#btn-agree-terms").attr("disabled","disabled")
		}
	}
})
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
		$(".assig-appear").removeClass("appear");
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
// Per controlar que no s'enviï el formulari més d'una vegada.
var enviantFormulari = false;
// Fem validació dels camps
$("#formFormulariAlta").on("submit", function(event) {
	event.preventDefault();

	if(!enviantFormulari){
		enviantFormulari = true;	
		var errors = false;
		var errorNoPeticio = false;
	
		// Traiem tots els missatges d'error que s'estan mostran i validem de nou
		$(this).find(".info-form-error").attr("hidden", "hidden");
		$(".info-error-validacio-formulari").attr("hidden", "hidden");
		$(".info-error-validacio-formulari-no-peticio").attr("hidden", "hidden");
		$(this).find(".input-error").removeClass("input-error");
		$(this).find(".card-error").removeClass("card-error");
		$(this).find(".info-form-error").removeClass("d-block");
	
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
	
		// Validem professor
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
		if (!validarEspaiDisc()){
			errors = true;
		}
	
		// Validació de VDI
		if (!validarVDI()){
			errors = true;
		}
	
		// Validació de Clúster
		if (!validarCluster()){
			errors = true;
		}
	
		// Validació alguna necessitat demanada
		if (!validarNecessitats()){
			$(".info-error-validacio-formulari-no-peticio").removeAttr("hidden");
			errorNoPeticio = true;
		}
			
		if (!errors && !errorNoPeticio) {
			$("#formFormulariAlta")[0].submit();
		} else {
			// scroll up i missatge informatiu
			if(errors){
				$(".info-error-validacio-formulari").removeAttr("hidden");
			}
			$(window).scrollTop(0);
			enviantFormulari = false;
		}
	}
});

// Funció per validar la petició d'espai
// Fem funció ja que validem tant en formulari de petició com en edició d'espai
function validarEspaiDisc(){
	var valid = true;
	if ($("#espaiProfessorS").is(":checked") || $("#espaiEstudiantsS").is(":checked")) {
		if (!$("input[name=trimEspaiDisc1SN]").is(":checked") &&
			!$("input[name=trimEspaiDisc2SN]").is(":checked") &&
			!$("input[name=trimEspaiDisc3SN]").is(":checked")) {

			$(".info-espi-demanat").removeAttr("hidden");
			$("#cardEspai .card-body").addClass("card-error");
			valid = false;
		}
	}
	return valid;
}


// Funció per validar la petició de VDI
function validarVDI(){
	var valid = true;
	var numEdifici = $("#edificiAssig").val();
	var mostrarVdiCluster = $("#edificiAssig option[value=" + numEdifici + "]").attr("data-vdi-cluster");
	if(mostrarVdiCluster == "S"){ // Només fem validació si l'edifici demana VID i Clúster
		if ($("#numAlumnesVDI").val() < 0) {
			$(".info-vdi-demanat-num").removeAttr("hidden");
			$(".info-vdi-demanat-num").addClass("d-block");
			$("#cardVDI .card-body").addClass("card-error");
			valid = false;
		}
		if ($("#numAlumnesVDI").val() != 0) {
			if (!$("input[name=trimVDI1SN]").is(":checked") &&
				!$("input[name=trimVDI2SN]").is(":checked") &&
				!$("input[name=trimVDI3SN]").is(":checked")) {
	
				$(".info-vdi-demanat-trimestre").removeAttr("hidden");
				$(".info-vdi-demanat-trimestre").addClass("d-block");
				$("#cardVDI .card-body").addClass("card-error");
				valid = false;
			}
		}
	}
	return valid;
}

// Funció per validar la petició de Clúster
function validarCluster(){
	var valid = true;
	var numEdifici = $("#edificiAssig").val();
	var mostrarVdiCluster = $("#edificiAssig option[value=" + numEdifici + "]").attr("data-vdi-cluster");
	if(mostrarVdiCluster == "S"){ // Només fem validació si l'edifici demana VID i Clúster
		if ($("#numAlumnesCluster").val() < 0) {
			$(".info-cluster-demanat-num").removeAttr("hidden");
			valid = false;
		}
		if ($("#numAlumnesCluster").val() != 0) {
			if (!$("input[name=trimCluster1SN]").is(":checked") &&
				!$("input[name=trimCluster2SN]").is(":checked") &&
				!$("input[name=trimCluster3SN]").is(":checked")) {
	
				$(".info-cluster-demanat-trimestre").removeAttr("hidden");

				valid = false;
			}
			
			var dataAvui = new Date();
			var any = dataAvui.getFullYear();
			var mes = dataAvui.getMonth() + 1;
			var dia = dataAvui.getDate();
			var dataAvuiCurta = new Date(any + "-" + mes + "-" + dia);
			var dataIni = new Date($("#dataIniCluster").val());
			var dataFi = new Date($("#dataFiCluster").val());
			var dataFiServei = new Date($("#dataFiServeiCluster").val());

			if (!isValidDate(dataIni) || dataIni < dataAvuiCurta ){
				$(".info-cluster-demanat-data-ini").removeAttr("hidden");
				$(".info-cluster-demanat-data-ini").addClass("d-block");
				valid = false;
			}
			if (!isValidDate(dataFi) || dataFi <= dataIni ){
				$(".info-cluster-demanat-data-fi").removeAttr("hidden");
				$(".info-cluster-demanat-data-fi").addClass("d-block");
				valid = false;
			}
			if (!isValidDate(dataFiServei) || dataFiServei < dataFi ){
				$(".info-cluster-demanat-data-fi-servei").removeAttr("hidden");
				$(".info-cluster-demanat-data-fi-servei").addClass("d-block");
				valid = false;
			}
			
		}
		
	}
	if(!valid){
		$("#cardCluster .card-body").addClass("card-error");
	}
	return valid;
}

// Traiem la class appear-error quan fem clic en una card
// d'aquesta forma si li hem de tornar a assignar farà l'edefte.
$("#formFormulariAlta .card").on("click", function() {
	$(this).find(".appear-error").removeClass("appear-error");
});

// Validem que com a mínim s'ha demanat alguna cosa: o bé programari, o bé
// espai de disc, o bé DI o bé Clúster
function validarNecessitats(){
	var programari = false;
	$(".nom-programari input").each(function(){
		if ($(this).val() != ""){
			programari = true;
		}	
	});
	
	var espaiDisc = false;
	if ($("#espaiProfessorS").is(":checked") || $("#espaiEstudiantsS").is(":checked")) {
		espaiDisc = true;	
	}	
	
	var numAlumnesVDI = false;
	if($("#numAlumnesVDI").val() != 0){
		numAlumnesVDI = true;
	}

	var numAlumnesCluster = false;
	if($("#numAlumnesCluster").val() != 0){
		numAlumnesCluster = true;
	}
	
	return (programari || espaiDisc || numAlumnesVDI || numAlumnesCluster);
	
}

/* --------------------------- */

function isValidDate(d) {
	console.info(d instanceof Date && !isNaN(d));
  return d instanceof Date && !isNaN(d);
}


function omplirDadesAssignatura(selector) {
	// Omplim dades que es veuen per pantalla
	$(".assig-appear").addClass("appear");

	$("#cod-assignatura").text($(selector).find(".cod-assignatura").text());
	$("#desc-assignatura").text($(selector).find(".desc-assignatura").text());
	$("#centre-assignatura").text($(selector).find(".centre-assignatura").text());
	$("#estudi-assignatura").text($(selector).find(".estudi-assignatura").text());
	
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
$("body").on("click","#cercaUsuariNisBtn",
	function(event){
		event.preventDefault();
		// Posem animació de càrrega de dades
		$("#modalBodyCercausuaris .resultats-cerca").html(loadingImg);
		var url = $(this).attr("data-url") + "?nis=" + $("#usuariSearchNis").val() + "&nom=" + $("#usuariSearchNom").val() + "&cogNom1=" + $("#usuariSearchCognom1").val() + "&cogNom2=" + $("#usuariSearchCognom2").val();
		$.get(url, function(data) {
			var numResultats = $(data).filter("#total-usuaris").text();
			if (numResultats == 0) {
				// Mostrem missatge informariu
				$(".info-cerca-usuaris").removeAttr("hidden");
				// Traiem l'animació de càrrega de dades
				$(".div-loading").remove();
			} else {
				// omplim el modal amb el resultat en format DataTable
				$(".info-cerca-usuaris").attr("hidden", "hidden");
				$("#modalBodyCercausuaris .resultats-cerca").html($(data).filter("#lUsuaris").html());
				$("#lUsuarisTable").DataTable(dataTableUsuarisOptions);
			}
		});
	});


// 3.- En fer clic en una de les files resultants en el model, cridem l'api del directori per recuperar totes les dades
// Amb les dades s'omple una nova fila de professors
$("body").on("click", "#modalCercaProfessors .usuari-seleccionable",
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
				$("#usuariSearchNis").val("");
				$("#usuariSearchNom").val("");
				$("#usuariSearchCognom1").val("");
				$("#usuariSearchCognom2").val("");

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
	var nouProfessor = $('<div class="row professor pt-3 pb-2 pr-lg-3">' +
		'<div class="col-12 col-lg-3 nom-professor align-self-center pb-2"><div class="row"><div class="col-4 d-lg-none font-weight-bold align-self-center">Cognoms, Nom</div><div class="col-8 col-lg-12 d-lg-flex p-0 align-self-center"><span></span><input name="lNomProfessor"	type="text" class="form-control d-none" value=""></div></div></div>' +
		'<div class="col-12 col-lg-1 nis-professor align-self-center pb-2"><div class="row"><div class="col-4 d-lg-none font-weight-bold align-self-center">NIS</div><div class="col-8 col-lg-12 d-lg-flex p-0 align-self-center"><span></span><input name="lNisProfessor" type="text" class="form-control d-none" value=""></div></div></div>' +
		'<div class="col-12 col-lg-2 telefon-professor align-self-center pb-2"><div class="row"><div class="col-4 d-lg-none font-weight-bold align-self-center">Telèfon</div><div class="col-8 col-lg-12 d-lg-flex p-0 align-self-center"><input name="lTelefonProfessor" type="text" class="form-control" value=""></div></div></div>' +
		'<div class="col-12 col-lg-2 despatx-professor align-self-center pb-2"><div class="row"><div class="col-4 d-lg-none font-weight-bold align-self-center">Despatx</div><div class="col-8 col-lg-12 d-lg-flex p-0 align-self-center"><input name="lDespatxProfessor" type="text" class="form-control" value=""></div></div></div>' +
		'<div class="col-12 col-lg-3 email-professor align-self-center pb-2"><div class="row"><div class="col-4 d-lg-none font-weight-bold align-self-center">Adreça electrònica</div><div class="col-8 col-lg-12 d-lg-flex p-0 align-self-center"><input name="lEmailProfessor" type="text" class="form-control" value=""></div></div></div>' +
		'<div class="col-12 col-lg-1 align-self-center pb-2 pt-0 pl-4 pl-lg-0 pl-xl-3"><div class="row"><div class="col-4 p-0"><button class="btn btn-primary eliminarProfessorBtn">Eliminar</button></div></div></div>' +     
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
		indexBtn = $(this).index('.eliminarProfessorBtn');
		$(".professor").get(indexBtn).remove();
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
		var valorTrimestres = $(this).parent().parent().parent().find("input[name=lTrim]");
		$(valorTrimestres).attr("value", "");
		var nouValor = "";
		if ($(this).parent().parent().parent().find("input[name=lTrim1]").is(":checked")) {
			nouValor += "S";
		} else {
			nouValor += "N";
		}
		if ($(this).parent().parent().parent().find("input[name=lTrim2]").is(":checked")) {
			nouValor += "S";
		} else {
			nouValor += "N";
		}
		if ($(this).parent().parent().parent().find("input[name=lTrim3]").is(":checked")) {
			nouValor += "S";
		} else {
			nouValor += "N";
		}

		$(valorTrimestres).attr("value", nouValor);
	});

// Quan modifiqeum el sistema operatiu d'un programari modifiqeum l'input ocult que té la informació
$("body").on("change", ".sos-programari input",
	function() {
		var valorSOs = $(this).parent().parent().parent().find("input[name=lSOs]");
		$(valorSOs).attr("value", "");
		var nouValor = "";

		$(this).parent().parent().parent().find("input[name=lSO]").each(function() {
			if ($(this).is(":checked")) {
				nouValor += $(this).attr("value") + "-"
			}
		});

		$(valorSOs).attr("value", nouValor);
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
$("body").on("click", "#espaiProfessorS", function(){
	$("input[name=mBEspaiServidorProf]").attr("readonly", false);
	$(".trimestres-espai input").attr("disabled", false);
});

$("body").on("click", "#espaiEstudiantsS", function(){
	$("input[name=mBEspaiServidorEst]").attr("readonly", false);
	$(".trimestres-espai input").attr("disabled", false);
});


// Si fem clic en NO volem espai de disc llavors desactivem el camp d'espai
// corresponent i el de trimestre sempre i quan no tinguem SÍ en l'altre radio

$("body").on("click", "#espaiProfessorN", function(){
	$("input[name=mBEspaiServidorProf]").attr("readonly", true);
	$("input[name=mBEspaiServidorProf]").val(0);

	if (!$("#espaiEstudiantsS").is(":checked")) {
		$(".trimestres-espai input").attr("disabled", true).prop("checked", false);
	}	
});

$("body").on("click", "#espaiEstudiantsN", function(){
	$("input[name=mBEspaiServidorEst]").attr("readonly", true);
	$("input[name=mBEspaiServidorEst]").val(0);

	if (!$("#espaiProfessorS").is(":checked")) {
		$(".trimestres-espai input").attr("disabled", true).prop("checked", false);
	};	
});

// ----------------------

// ------- VDI i CLÚSTER --------

$("body").on("change", "#edificiAssig", function(){
	var numEdifici = $(this).val();
	var mostrarVdiCluster = $("#edificiAssig option[value=" + numEdifici + "]").attr("data-vdi-cluster");
	if(mostrarVdiCluster == "S"){
		$(".vdi-cluster").removeAttr("hidden");
	}else{
		// Amaguem els formularis VDI i Clúster i posem les dades a "zero"
		$(".vdi-cluster").attr("hidden","hidden");
		$("input[name=numAlumnesVDI]").attr("readonly",true);
		$(".trimestres-vdi input").attr("disabled", true).prop("checked", false);
		$(".vdi-cluster input[type='number']").val(0);
		$(".vdi-cluster input[type='date']").val("");
		$(".vdi-cluster input").prop("checked", false);
		$(".vdi-cluster input#disposarVDIN").attr("checked", true).trigger("click");
	}
});

// --- VDI ---
// Si fem clic en SÍ volem VDI llavors activem el camp de nombre d'alumnes màxim
$("body").on("click", "#disposarVDIS", function(){
	$("input[name=numAlumnesVDI]").attr("readonly", false);
});
// Si fem clic en NO volem VDI llavors desactivem el camp de nombre d'alumnes màxim i trimestre-vdi i resetegem els valors
$("body").on("click", "#disposarVDIN", function(){
	$("input[name=numAlumnesVDI]").attr("readonly",true);
	$("input[name=numAlumnesVDI]").val(0);
	$(".trimestres-vdi input").attr("disabled", true).prop("checked", false);
});


$("body").on("keyup", "#numAlumnesVDI", function(){
	if($(this).val() != 0){
		$(".trimestres-vdi input").attr("disabled", false);
	}else{
		$(".trimestres-vdi input").attr("disabled", true).prop("checked", false);
	}
});

// --- CLÚSTER ---
$("body").on("keyup", "#numAlumnesCluster", function(){
	if($(this).val() != 0){
		$(".trimestres-cluster input").attr("disabled", false);
	}else{
		$(".trimestres-cluster input").attr("disabled", true).prop("checked", false);
	}
});

// ----------------------

// ----------- LLISTAT FORMULARIS / PROGRAMARI / ESPAI DE DISC FILTRAT -----------------------
// En fer clic al botó de llistar:
// 1.- Validarem qeu s'ha seleccionat algun trimestre
// 2.- Farem crida ajax per filtrar els resultats
$("#formFiltreLlistat").on({
	submit: function(event) {
		event.preventDefault();
		var tipusLlistat = $("#formFiltreLlistat").attr("data-tipus");
		var validForm = true;
		
		// amaguem el missatge d'error si s'està mostrant
		$(".info-filtre-llistat-trimestre").attr("hidden","hidden").removeClass("d-block");
		

		if (tipusLlistat != "formularis"){
			if (!$("input[name=trim1]").is(":checked") &&
				!$("input[name=trim2]").is(":checked") &&
				!$("input[name=trim3]").is(":checked")) {
	
				$(".info-filtre-llistat-trimestre").removeAttr("hidden").addClass("d-block");
				validForm = false;
			}	
		}
	
		if (validForm) {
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
//					var table = $("#llistatTable").DataTable(dataTableOptions(tipusLlistat));
					iniDataTableDate(tipusLlistat);
					DataTable.datetime('dd-MM-yyyy HH:mm:ss');
					new DataTable("#llistatTable",{language:languageDataTables,
												  columns: getColumns(tipusLlistat),
												  layout: {bottom2: {buttons: getButtonsDataTable(tipusLlistat)}},
												  order: getOrderColumns(tipusLlistat)});
/*					$("#llistatTable").DataTable({language:languageDataTables,
												  columns: getColumns(tipusLlistat),
												  layout: {bottom2: {buttons: getButtonsDataTable(tipusLlistat)}},
												  order: getOrderColumns(tipusLlistat)});
	*/				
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
	$("#modalMissatgeInformatiu").modal({backdrop: "static",keyboard: false}).modal("toggle");

});


function carregaDadesUsuari(nis, desti) {
	var url = $("#professors").attr("data-url") + "?nis=" + nis;
	$.get(url, function(data) {
		if (typeof data == "object") {
			var dadesUsuari = $(data)[0];
			$(desti).find(".nom-professor span").text(dadesUsuari.nomComplet);
			$(desti).find(".nom-professor input").val(dadesUsuari.nomComplet);
			$(desti).find(".nis-professor span").text(dadesUsuari.nis);
			$(desti).find(".nis-professor input").val(dadesUsuari.nis);
			$(desti).find(".telefon-professor input").val(dadesUsuari.telefon);
			$(desti).find(".despatx-professor input").val(dadesUsuari.despatx);
			$(desti).find(".email-professor input").val(dadesUsuari.email);
		} else {
			console.info("No usuari amb nis: " + nis);
		}
	});

}


/* ------ Opcions de DataTables ------- */

function iniDataTableDate(tipusLlistat){
	switch (tipusLlistat){
		case "formularis": DataTable.datetime('dd-MM-yyyy HH:mm:ss');
		//case "programari": return [];
		//case "espai": return [];
		//case "vdi": return [];
		case "cluster": DataTable.datetime('dd-MM-yyyy');
	}
	
}

            
var dataTableAssignaturesOptions = {
	language: languageDataTables,

}
var dataTableUsuarisOptions = {
	language: languageDataTables,
	initComplete: function(){
		$(".div-loading").remove();
		$("#lUsuarisTable").css('visibility','visible');
	}
}

function getButtonsDataTable(tipusLlistat){
	// Calculem quantes colunes hem de mostrar
	var columns = [];
	$("table[data-tipus-llistat='" + tipusLlistat + "']").find("th.col-print").each(function(index){
		columns[index] = $(this).index("table[data-tipus-llistat='" + tipusLlistat + "'] th");
	});
	
	var buttons = [{extend: 'excelHtml5', exportOptions: {columns: columns}},
                   {extend: 'pdfHtml5', exportOptions: {columns: columns}}];

	return buttons;
}

function getColumns(descTaula){
	if($(".col-edifici").length == 0 ){
		switch (descTaula){
			case "formularis": return [null, null, null, null, {width: '5%'}];
			case "programari": return [{width: '5%'}, null, {width: '15%'}, {width: '25%'}, {width: '5%'}];
			case "espai": return [{width: '5%'}, null, {width: '5%'}, {width: '5%'}, {width: '25%'}, {width: '5%'}];
			case "vdi": return [{width: '5%'}, null, null, {width: '5%'}];
			case "cluster": return [{ width: '5%' }, null, { width: '5%' }, { width: '10%' }, { width: '10%' }, { width: '10%' }, { width: '5%' }];
		}
	}else{
		switch (descTaula){
			case "formularis": return [null, null, null, null, {width: '5%'},{width: '5%'}];
			case "programari": return [{width: '5%'}, null, {width: '15%'}, {width: '25%'}, {width: '5%'}, {width: '5%'}];
			case "espai": return [{width: '5%'}, null, {width: '5%'}, {width: '5%'}, {width: '25%'}, {width: '5%'}, {width: '5%'}];
			case "vdi": return [{width: '5%'}, null, null, {width: '5%'}, {width: '5%'}];
			case "cluster": return [{ width: '5%' }, null, { width: '5%' }, { width: '10%' }, { width: '10%' }, { width: '10%' }, { width: '5%' }, { width: '5%' }];
		}
	}
}
function getOrderColumns(descTaula){
	switch (descTaula){
		case "formularis": return [[0, 'desc']];
		case "programari": return [[1, 'asc']];
		case "espai": return [[1, 'asc']];
		case "vdi": return [[1, 'asc']];
		case "cluster": return [[1, 'asc']];
	}
}
/* ----------------------------------- */