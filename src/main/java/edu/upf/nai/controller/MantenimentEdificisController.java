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

import edu.upf.nai.enums.EdificisEnum;
import edu.upf.nai.enums.MantenimentEnum;
import edu.upf.nai.enums.UtilsEnum;
import edu.upf.nai.form.EdificiForm;
import edu.upf.nai.model.Edifici;
import edu.upf.nai.service.interfaces.EdificiService;
import edu.upf.nai.service.interfaces.PeticioService;

@Controller
@RequestMapping(value = {"/mantEdificis"})
public class MantenimentEdificisController {
    
	// Serveix per donar mètodes per interaccionar amb JPA
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private EdificiService edificiService;
	
	@Autowired
	private PeticioService peticioService;
	
	@Autowired
	private MessageSource messageSource;
	
	@GetMapping()
	public ModelAndView inici() {
		
		// Obtenim els edificis
    	List<Edifici> llistaEdificis = edificiService.cercarEdificis();
    	ModelAndView vista = new ModelAndView(MantenimentEnum.MANTENIMENT_INICI.getView());
    	vista.addObject("llistaEdificis", llistaEdificis);
    	vista.addObject("entitat", "edificis");
    	vista.addObject("entitatTable", "edificisTable");
    	vista.addObject("entitatForm", "edificisForm");
    	vista.addObject("urlController", "/mantEdificis");
		
		return vista;
	}
	
	@GetMapping("/obtenir/{id}")
    public ModelAndView obtenirEdifici(@PathVariable Integer id) {

    	EdificiForm edificiForm = new EdificiForm();
    	if (id.equals(0)) { // Alta d'edifici""
    		edificiForm.setCodEdifici(id);
    		edificiForm.setDescEdifici("");
    		edificiForm.setCorreu("");
    		edificiForm.setVisibleSN("N");
    		edificiForm.setMostrarVDIIClusterSN("N");
    	}else { // Edició d'edifici
    		Edifici ed = edificiService.cercarEdificiPerCod(id);
    		edificiForm.setCodEdifici(id);
    		edificiForm.setDescEdifici(ed.getDescEdifici());
    		edificiForm.setCorreu(ed.getCorreu());
    		edificiForm.setVisibleSN(ed.getVisibleSn());
    		edificiForm.setMostrarVDIIClusterSN(ed.getMostrarVDIIClusterSN());
    	}
    	
    	ModelAndView vista = new ModelAndView(EdificisEnum.EDI_FORM.getView());

    	vista.addObject("urlController", "/mantEdificis");
    	vista.addObject("edificiForm", edificiForm);
    	
    	return vista;
    }
	
	@Transactional
    @PostMapping("/editar/{id}")
    public ModelAndView editarEdifici(@PathVariable Integer id, @Valid EdificiForm edificiForm, BindingResult bindingResult, Locale locale) {
    	    	
        // ===== Validacions tant per alta com per modificació =====
    	// Hem de validar que el nom sigui únic
    	if(edificiService.cercarEdificiPerDescricpioIgnoreCase(edificiForm.getDescEdifici()) != null
			&& (id.equals(0) 
			|| !edificiService.cercarEdificiPerCod(id).getDescEdifici().toLowerCase().equals(edificiForm.getDescEdifici().toLowerCase()))) {
    		String errorDescEdifici = messageSource.getMessage("error.edifici.ja.existent",new Object[]{edificiForm.getDescEdifici()},locale);
    		bindingResult.addError(new FieldError("formEditarEdifici","descEdifici",errorDescEdifici));
    	}
    	// ===== FI Validacions tant per alta com per modificació =====
    	
    	if (bindingResult.hasErrors()){
    		ModelAndView vista = new ModelAndView(EdificisEnum.EDI_FORM.getView());
        	vista.addObject("urlController", "/mantEdificis");
        	vista.addObject("edificiForm", edificiForm);
        	return vista;
        }else {
        	Edifici edifici;
        	if (id.equals(0)){// Alta edifici
        		edifici = new Edifici();
            }else {edifici = edificiService.cercarEdificiPerCod(id);
            	}
        	
        	edifici.setDescEdifici(edificiForm.getDescEdifici());
        	edifici.setCorreu(edificiForm.getCorreu());
        	edifici.setVisibleSn(edificiForm.getVisibleSN());
        	edifici.setMostrarVDIIClusterSN(edificiForm.getMostrarVDIIClusterSN());
        	edificiService.guardarEdifici(edifici);
        	
        	ModelAndView vista = new ModelAndView(EdificisEnum.EDI_FILA.getView());
	    	vista.addObject("urlController", "/mantEdificis");
	    	vista.addObject("edifici",edifici);
        	
	    	return vista;
        }
    }
    
	
	  @DeleteMapping("/eliminar/{id}")
	  
	  @ResponseStatus(value = HttpStatus.OK) 
	  public ModelAndView eliminarEdifici(@PathVariable Integer id) { 
	  // Primer hem de fer unes validacions abans d'eliminar
	  
	  ModelAndView vista = new ModelAndView(UtilsEnum.MISSATGE_INFORMATIU.getView());
	  
	  // Hem de validar que no hi hagi cap Edifici que estigui assignat
	  if(!peticioService.countPerEdifici(id).equals(0)) {
		  vista.addObject("missatge","manteniment.error.sistema.operatiu.eliminar");
		  return vista; 
	  } 
	  
	  Edifici edifici = edificiService.cercarEdificiPerCod(id);
	  edificiService.eliminarEdifici(edifici);
	  
	  // Retornem la vista amb el missatge null vista.addObject("missatge", null);
	  return vista; }
	 
	
}