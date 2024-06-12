package edu.upf.nai.controller;
 
import java.util.List;
import java.util.Locale;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.MantenimentEnum;
import edu.upf.nai.enums.SistemaOperatiuEnum;
import edu.upf.nai.enums.UtilsEnum;
import edu.upf.nai.form.SistemaOperatiuForm;
import edu.upf.nai.model.SistemaOperatiu;
import edu.upf.nai.service.interfaces.SistemaOperatiuCursService;
import edu.upf.nai.service.interfaces.SistemaOperatiuService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/mantSistemesOperatius"})
public class MantenimentSistemesOperatiusController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private SistemaOperatiuService sistemaOperatiuService;
	
	@Autowired
	private SistemaOperatiuCursService sistemaOperatiuCursService;
	
	@Autowired
	private MessageSource messageSource;
	
    @GetMapping()
    public ModelAndView inici() {
		
		// Obtenim els sistemes operatius
    	List<SistemaOperatiu> llistaSistemesOperatius = sistemaOperatiuService.cercaTots();
   	
    	ModelAndView vista = new ModelAndView(MantenimentEnum.MANTENIMENT_INICI.getView());
    	vista.addObject("llistaSistemesOperatius",llistaSistemesOperatius);
    	vista.addObject("entitat", "sistemesOperatius");
    	vista.addObject("entitatTable", "sistemesOperatiusTable");
    	vista.addObject("entitatForm", "sistemesOperatiusForm");
    	vista.addObject("urlController", "/mantSistemesOperatius");
    	
    	return vista;
     }
    
    @GetMapping("/obtenir/{id}")
    public ModelAndView obtenirSistemaOperatiu(@PathVariable Integer id) {

    	SistemaOperatiuForm sistemaOperatiuForm = new SistemaOperatiuForm();
    	if (id.equals(0)) { // Alta de sistema operatiu
    		sistemaOperatiuForm.setCodSistemaOperatiu(id);
    		sistemaOperatiuForm.setDescSistemaOperatiu("");
    		sistemaOperatiuForm.setVisibleSN("N");
    	}else { // Edició de sistema operatiu
    		SistemaOperatiu sisOp = sistemaOperatiuService.cercarSistemaOperatiuPerCodSistemaOperatiu(id);
    		sistemaOperatiuForm.setCodSistemaOperatiu(id);
    		sistemaOperatiuForm.setDescSistemaOperatiu(sisOp.getDescSistemaOperatiu());
    		sistemaOperatiuForm.setVisibleSN(sisOp.getVisibleSN());
    	}
    	
    	ModelAndView vista = new ModelAndView(SistemaOperatiuEnum.SIS_OP_FORM.getView());
    	vista.addObject("urlController", "/mantSistemesOperatius");
    	vista.addObject("sistemaOperatiuForm",sistemaOperatiuForm);
    	
    	return vista;
    }

    @Transactional
    @PostMapping("/editar/{id}")
    public ModelAndView editarSistemaOperatiu(@PathVariable Integer id, @Valid SistemaOperatiuForm sistemaOperatiuForm, BindingResult bindingResult, Locale locale) {
    	    	
        // ===== Validacions tant per alta com per modificació =====
    	// Hem de validar que el nom sigui únic
    	if(sistemaOperatiuService.cercarSistemaOperatiuPerDescripcioIgnoreCase(sistemaOperatiuForm.getDescSistemaOperatiu()) != null
			&& (id.equals(0) || !sistemaOperatiuService.cercarSistemaOperatiuPerCodSistemaOperatiu(id).getDescSistemaOperatiu().toLowerCase().equals(sistemaOperatiuForm.getDescSistemaOperatiu().toLowerCase()))) {
    		String errorDescSistemaOperatiu = messageSource.getMessage("error.sistema.operatiu.ja.existent",new Object[]{sistemaOperatiuForm.getDescSistemaOperatiu()},locale);
    		bindingResult.addError(new FieldError("formEditarSistemaOperatiu","descSistemaOperatiu",errorDescSistemaOperatiu));
    	}
    	// ===== FI Validacions tant per alta com per modificació =====
    	
    	if (bindingResult.hasErrors()){
    		ModelAndView vista = new ModelAndView(SistemaOperatiuEnum.SIS_OP_FORM.getView());
        	vista.addObject("urlController", "/mantSistemesOperatius");
        	vista.addObject("sistemaOperatiuForm",sistemaOperatiuForm);
        	return vista;
        }else {
        	SistemaOperatiu sistemaOperatiu;
        	if (id.equals(0)){// Alta de sistema operatiu
        		sistemaOperatiu = new SistemaOperatiu();
            }else { // Modificació sistema operatiu
            	sistemaOperatiu = sistemaOperatiuService.cercarSistemaOperatiuPerCodSistemaOperatiu(id);
            }
        	
        	sistemaOperatiu.setDescSistemaOperatiu(sistemaOperatiuForm.getDescSistemaOperatiu());
        	sistemaOperatiu.setVisibleSN(sistemaOperatiuForm.getVisibleSN());
        	sistemaOperatiuService.guardarSistemaOperatiu(sistemaOperatiu);
        	
        	ModelAndView vista = new ModelAndView(SistemaOperatiuEnum.SIS_OP_FILA.getView());
	    	vista.addObject("urlController", "/mantSistemesOperatius");
	    	vista.addObject("sistemaOperatiu",sistemaOperatiu);
        	
	    	return vista;
        }
    }
    
    @DeleteMapping("/eliminar/{id}")
    @ResponseStatus(value = HttpStatus.OK)
    public ModelAndView eliminarSistemaOperatiu(@PathVariable Integer id) {
    	// Primer hem de fer unes validacions abans d'eliminar
   	
    	ModelAndView vista = new ModelAndView(UtilsEnum.MISSATGE_INFORMATIU.getView());
    	
    	// Hem de validar que no hi hagi algun SistemaOperatiuCurs qu el tingui assignat
    	if(!sistemaOperatiuCursService.countPerCodSistemaOperatiu(id).equals(0)) {
    		vista.addObject("missatge","manteniment.error.sistema.operatiu.eliminar");
    		return vista;
    	}
    	SistemaOperatiu sistemaoperatiu = sistemaOperatiuService.cercarSistemaOperatiuPerCodSistemaOperatiu(id);
    	sistemaOperatiuService.eliminarSistemaOperatiu(sistemaoperatiu);
    	
		// Retornem la vista amb el missatge null
    	vista.addObject("missatge", null);
		return vista;
    }
    	
}
    