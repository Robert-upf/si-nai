$(document).ready(function() {
	//Instanciem les DataTables de cada menteniment
	$("#mantenimentTable[name='usuaris-table']").DataTable(dataTableMantenimentUsuarisOptions);
	$("#mantenimentTable[name='cursos-table']").DataTable(dataTableMantenimentCursosOptions);
	$("#mantenimentTable[name='sistemes-operatius-table']").DataTable(dataTableMantenimentSistemesOperatiusOptions);
	$("#mantenimentTable[name='edificis-table']").DataTable(dataTableMantenimentEdificisOptions);
	
	// Recuperem la taula i fem que esborri la classe .appear abans de cada cop que es reddibuixi
	var table = $("#mantenimentTable").DataTable();
	table.on('preDraw', function () {
        $(".appear").removeClass("appear");
    })
});

// Posem la imatge de carregar en iniciar el llistat d'entitats
// mentre que es genera la DataTable
$("#llistatEntitats .card-body").prepend(loadingImg);


//---------------------------------------//
// ---- Manteniments: Alta i Edició ---- //
//---------------------------------------//

$("body").on("click",".editar-btn, .alta-btn", function(){
		if($(this).hasClass("editar-btn")){
			$("#editarModalEditLabel").css("visibility","visible");
			$("#altaModalEditLabel").css("visibility","hidden");
			$("#errorModalErrorEditLabel").css("visibility","visible");
			$("#errorModalAltaLabel").css("visibility","hidden");		
			$("#errorModalEliminarLabel").css("visibility","hidden");		
		}else{
			$("#editarModalEditLabel").css("visibility","hidden");
			$("#altaModalEditLabel").css("visibility","visible");
			$("#errorModalErrorEditLabel").css("visibility","hidden");
			$("#errorModalAltaLabel").css("visibility","visible");
			$("#errorModalEliminarLabel").css("visibility","hidden");	
		}
		
		var url = $(this).attr("data-url");
		$("#modalEditar .modal-body").html(loadingImg);
		$.get(url, function(data){
			$("#modalEditar .modal-body").html(data);
		});		
});


/*
$("body").on("click", "#testMail", function(){
		let token = document.querySelector("meta[name='_csrf']").content;
		$.ajax({
			type: 'POST',
			headers: {'X-CSRF-TOKEN': token},
			url: "/nai/enviarCorreu/confirmacioPeticio/488",			
			success: function(data) {
				console.log("MAIL ENVIAT");
			}
		});
});
*/
$("body").on("click", "#guardarEntitatbtn", function(){
		$(".appear").removeClass("appear");
		var url = $(".form-edit").attr("action");
		var id = $(".form-edit").attr("data-id");
		var formId = $(".form-edit").attr("id");
		var formData = $('.form-edit').serialize();
		let token = document.querySelector("meta[name='_csrf']").content;
		$.ajax({
			type: 'POST',
			headers: {'X-CSRF-TOKEN': token},
			url: url,			
        	data: formData,
			success: function(data) {
				if($("#mantenimentTable").length == 1){
			 		var table = $("#mantenimentTable").DataTable();
		 		}else{
					 var table = $("#llistatTable").DataTable();
				 }

			 	if($(data).filter("form").length == 1){
					 // En intentar editar o afegir hi ha un error en les dades
					 // Llavors retornem els formulari amb els errors
					$("#modalEditar .modal-body").html(data);
				}else{
					$("#modalEditar").modal("toggle");
					if($("tr[data-id='"+ id +"']").length != 0){
						// Modificar fila
						// Preparem un array amb les dades rebudes
						var tds = $(data).filter("tr").find("td");
						var fila = [];
						$(tds).each(function(index){
							fila[index] = $(this).html();
						});

						// Mirem si tenim peculiaritats en funció del formulari
						switch (formId){
							case "formEditarCurs":  // Si es modifica el curs per defecte, recarreguem ja que modifica més d'una fila
													var idDefecte = $(data).filter("tr").attr("data-id-defecte");
													if (idDefecte != 0) location.reload();
													break;
							case "formEditarPeticioEspaiDisc":
													// Com partim d'una taula de llistat, hem de mirar si tenim la columna Edifici
													if($("#llistatTable th").length == 7){
														// Si tenim 7 columnes és que no mostrem l'edifici i llavors l'hem de treure del resultat
														let indexEdifici = 4
														var fila2 = [...fila.slice(0,indexEdifici), ...fila.slice(indexEdifici+=1, fila.lenght)]
														fila = fila2;
														fila[0] = "";
													} 
						}
						// Actualitzem la fila en la taula
						table.row("tr[data-id='"+ id +"']").data($(fila));
						$("tr[data-id='"+ id +"']").addClass("appear");
					}else{
						 // Afegir fila
						 var fila = $(data).filter("tr");
						 if($(fila).length != 0){ 
							table.row.add(fila);
							table.draw();
							$(fila).addClass("appear");
						 }else{// Hi ha hagut un error en guardar les dades
					 	 	$("#errorModalErrorEditLabel").css("visibility","hidden");
							$("#errorModalAltaLabel").css("visibility","visible");		
							$("#errorModalEliminarLabel").css("visibility","hidden");
							$("#modalError").modal("toggle");
						 }
					}					
				}
			}
		});
});

//----------------------------------//
// ---- Manteniments: Eliminar ---- //
//----------------------------------//

$("body").on("click", ".eliminar-btn", function(){
		var url = $(this).attr("data-url");
		var id = $(this).attr("data-id");
		$("tr[data-id='"+ id +"'").addClass("filaDestacada");
		$("#eliminarEntitatBtn").attr("data-url",url);
		$("#eliminarEntitatBtn").attr("data-id",id);
});

$("body").on("click", "#eliminarEntitatBtn", function(){
		$(".appear").removeClass("appear");
		let token = document.querySelector("meta[name='_csrf']").content;
		var url = $(this).attr("data-url");
		var id = $(this).attr("data-id");
		$.ajax({
			type: 'DELETE',
			headers: {'X-CSRF-TOKEN': token},
			url: url,
			success: function(data) {
				$("#modalEsborrar").modal("toggle");

				if(data==""){
					// Actualizar taula
					// Obtenim la taula de manteniment
					var table = $("#mantenimentTable").DataTable();
					// Amaguem la fila a esborrar
					$("tr[data-id='"+ id +"']").fadeOut(1000, function(){
						// Ara esborremla fila del DataTable i actualitzem
						table.row($("tr[data-id='"+ id +"']")).remove().draw();
					});
				}else{
					$("#errorModalErrorEditLabel").css("visibility","hidden");
					$("#errorModalAltaLabel").css("visibility","hidden");		
					$("#errorModalEliminarLabel").css("visibility","visible");
					$("#modalError").modal("toggle");
					$("#modalError .modal-body").html(data);	
				}
			}
		});
});

//-------------------//
// ---- Accions ---- //
//-------------------//

$("body").on("click",".accio-btn", function(){
		var id = $(this).attr("data-id");
		$("tr[data-id='"+ id +"'").addClass("filaDestacada");
		var url = $(this).attr("data-url");
		$("#modalAccio .modal-body").html(loadingImg);
		$.get(url, function(data){
			$("#modalAccio .modal-body").html(data);
		});		
});

$("body").on("click", "#accioEntitatBtn", function(){
		$(".appear").removeClass("appear");
		let token = document.querySelector("meta[name='_csrf']").content;
		var url = $(".form-edit").attr("action");
		var formData = $('.form-edit').serialize();
		console.info(formData);
		$.ajax({
			type: 'POST',
			headers: {'X-CSRF-TOKEN': token},
			url: url,
	       	data: formData,
			success: function(data) {
				if($(data).filter("form").length == 1){
					 // El formulari té errors
					$("#modalAccio .modal-body").html(data);
				}else{
					$("#modalAccio").modal("toggle");
					$("#modalMissatgeAccio .modal-body").html(data);
					$("#modalMissatgeAccio").modal("toggle");
				}
			}
		});
});
//-------------------//



$("#modalEsborrar, #modalAccio").on("hidden.bs.modal", function () {
    $(".filaDestacada").removeClass("filaDestacada");
});

$("body").on("click", "#modalEditar .usuari-seleccionable",
	function() {
		var nis = $(this).attr("data-nis");
		var nom = $(this).find("td.nom-usuari").text();
		$("#formEditarUsuari input[name='nis']").val(nis);
		$("#formEditarUsuari input[name='nom']").val(nom);
		$("#modalEditar .resultats-cerca").html("");
		$("#formEditarUsuari").removeClass("d-none");
});

/* ------ Opcions de DataTables ------- */
var languageDataTables = {url: '/nai/js/dataTable/ca.json'};

var dataTableMantenimentUsuarisOptions = {
	language: languageDataTables,
	columns: [null, null, null, { width: '5%' }],
	order: [[1, 'asc']],
	initComplete: function(){
		$(".div-loading").remove();
		$("#mantenimentTable").css('visibility','visible');
	}
}

var dataTableMantenimentCursosOptions = {
	language: languageDataTables,
	columns: [null, null, null, null, null, { width: '5%' }],
	order: [[0, 'desc']],
	initComplete: function(){
		$(".div-loading").remove();
		$("#mantenimentTable").css('visibility','visible');
	}
}

var dataTableMantenimentSistemesOperatiusOptions = {
	language: languageDataTables,
	columns: [null, { width: '30%' }, { width: '5%' }],
	order: [[1, 'desc']],
	initComplete: function(){
		$(".div-loading").remove();
		$("#mantenimentTable").css('visibility','visible');
	}
}

var dataTableMantenimentEdificisOptions = {
	language: languageDataTables,
	columns: [null, null, null, { width: '5%' }],
	order: [[1, 'desc']],
	initComplete: function(){
		$(".div-loading").remove();
		$("#mantenimentTable").css('visibility','visible');
	}
}
