$(document).ready(function() {
	$("#mantenimentTable").DataTable(dataTableMantenimentOptions);
});

// Posem la imatge de carregar en iniciar el llistat d'entitats
// mentre que es genera la DataTable
$("#llistatEntitats .card-body").prepend(loadingImg);

$(".editar-btn").on({
	click: function() {
		var url = $(this).attr("data-url");
		$("#modalEditar .modal-body").html(loadingImg);
		$.get(url, function(data){
			$("#modalEditar .modal-body").html(data);
		});		
	}
});

$(".alta-btn").on({
	click: function() {
		var url = $(this).attr("data-url");
		$("#modalEditar .modal-body").html(loadingImg);
		$.get(url, function(data){
			$("#modalEditar .modal-body").html(data);
		});		
	}
});

$("#guardarEntitatbtn").on({
	click: function() {
		$(".appear").removeClass("appear");
		var url = $(".form-edit").attr("action");
		var id = $(".form-edit").attr("data-id");
		var formData = $('.form-edit').serialize();

		$.ajax({
			type: 'POST',
			url: url,			
        	data: formData,
			success: function(data) {
				$("#modalEditar").modal("toggle");
				$("tr[data-id='"+ id +"'").html($(data).filter("tr").html());
				$("tr[data-id='"+ id +"'").addClass("appear");
			}
		});
	}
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
var dataTableMantenimentOptions = {
	language: languageDataTables,
	columns: [null, null, null, { width: '5%' }],
	initComplete: function(){
		$(".div-loading").remove();
		$("#mantenimentTable").css('visibility','visible');
	}
}



function aplicarTaulaDataTable() {
	/* Opcions de la taula amb DataTable */
	let dataTableOptions = {
		pageLength: 10,
		order: [[2, 'desc'], [1, 'asc']],
		language: {
        	"lengthMenu": "Mostra _MENU_ registres per pàgina",
            "zeroRecords": "Res trobat - perdó",
            "info": "Mostrant pàgina _PAGE_ de _PAGES_",
            "infoEmpty": "Registres no disponibles",
            "infoFiltered": "(filtered from _MAX_ total records)",
            "search": "Cerca:"
        },
        columns: [null, null, null, { width: '5%' }],
        columnDefs: [{
                    	orderable: false,
                    	className: 'select-checkbox', //checked
                    	targets: 3, // columna 3 de la taula. El camp Opcions
                    	sortable: false
                    	}
            ],
		layout: {
			        topStart: 'paging',
			        topEnd: {
			            search: {
			                text: '_INPUT_',
			                placeholder: 'Rechercher dans la liste'
			            },
			        },         
			        bottomStart: 'info',
			        bottomEnd: 'pageLength'
    		},
	}
    new DataTable('#taula', dataTableOptions);
}