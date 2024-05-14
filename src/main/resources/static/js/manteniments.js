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


//* Això vol dir que un cop el DOM estigui carregat faig les acions */
/*
$(document).ready(function() {
	aplicarTaulaDataTable();
	altaEdifici();
	esborraEdifici();
});

*/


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

function altaEdifici() {
	$("#guardarEdificiBtn").click(function() {

		// Recuperem les dades que ens venen del HTML
		var formData = $('#formAltaEdifici').serialize();

		$.ajax({
			type: "POST",
			url: "/mantEdificis/altaEdifici",
			data: formData,
			success: function(response) {
				$("#modalAltaEdifici").modal("hide");
				// Recarga la página después de ocultar el modal
				location.reload();
			},
			error: function(xhr, status, error) {
				var errorMessage = xhr.status + ': ' + xhr.statusText;
				console.error('Error al realizar la solicitud:', errorMessage);
				// Aquí puedes agregar el manejo del error, como mostrar un mensaje al usuario
			}
		});
	});
}


function esborraEdifici() {

	// Obtinc l'ID i el guardo mitjançant data-id.			
	
	$('.eliminar-btn').click(function() {
	
		var codedifici = $(this).data('codedifici'); // Obté l'ID del registre a eliminar
		console.log(codedifici);
		$('#modalEsborrarEdifici').data('codedifici', codedifici); // Guarda l'ID a la modal
	
	});
	
	
	$(".btnEliminarEdifici").click(function() {
		
		var codedifici = $('#modalEsborrarEdifici').data('codedifici'); // Obté l'ID guardat a la modal
		console.log(codedifici);
		
		let token = document.querySelector("meta[name='_csrf']").content;
		$.ajax({
			type: 'DELETE',
			headers: {'X-CSRF-TOKEN': token},
			url: '/nai/mantEdificis/eliminarEdifici/' + codedifici,
			success: function(response) {
				$("#modalEsborrarEdifici").modal("hide");
				// Recarrega la pàgina
				location.reload();
			},
			error: function(xhr, status, error) {

				// Maneja qualsevol error que pugui ocórrer durant la sol·licitud AJAX

				console.error("XHR:", xhr);
			    console.error("XHR status:", xhr.status);
    			console.error("Status:", status);
    			console.error("Error:", error);
			}
	});
});

}