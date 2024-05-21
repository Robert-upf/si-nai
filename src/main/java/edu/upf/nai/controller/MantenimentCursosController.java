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
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.CursEnum;
import edu.upf.nai.enums.MantenimentEnum;
import edu.upf.nai.form.CursForm;
import edu.upf.nai.model.Curs;
import edu.upf.nai.service.interfaces.CursService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/mantCursos"})
public class MantenimentCursosController {
/*    
	@Value("#{messageProperties['error.curs.ja.existent']}")
	String errorAnyAcademic;
*/	
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private CursService cursService;
	
	@Autowired
	private MessageSource messageSource;
	
    @GetMapping()
    public ModelAndView inici() {
		
		// Obtenim els usuaris
    	List<Curs> llistaCursos = cursService.cercaTots();
    	
    	ModelAndView vista = new ModelAndView(MantenimentEnum.MANTENIMENT_INICI.getView());
    	vista.addObject("llistaCursos",llistaCursos);
    	vista.addObject("entitat", "cursos");
    	vista.addObject("entitatTable", "cursosTable");
    	vista.addObject("entitatForm", "cursosForm");
    	vista.addObject("urlController", "/mantCursos");
    	
    	return vista;
     }

    @GetMapping("/obtenir/{id}")
    public ModelAndView obtenirCurs(@PathVariable Integer id) {

    	CursForm cursForm = new CursForm();
    	if (id.equals(0)) { // Alta de curs
    		cursForm.setCodCurs(id);
    		cursForm.setAnyAcademic(null);
    		cursForm.setCursAcademic("");
    		cursForm.setCursDefecteSN("N");
    		cursForm.setVisibleSN("N");
    	}else { // Edició d'usuari
    		Curs curs = cursService.cercarCursPerCodCurs(id);
    		cursForm.setCodCurs(id);
    		cursForm.setAnyAcademic(curs.getAnyAcademic());
    		cursForm.setCursAcademic(curs.getCursAcademic());
    		cursForm.setCursDefecteSN(curs.getCursDefecteSn());
    		cursForm.setVisibleSN(curs.getVisibleSn());
    	}
    	
    	ModelAndView vista = new ModelAndView(CursEnum.CURS_FORM.getView());
    	vista.addObject("urlController", "/mantCursos");
    	vista.addObject("cursForm",cursForm);
    	
    	return vista;
    	
    }
    
    @PostMapping("/editar/{id}")
    public ModelAndView editarCurs(@PathVariable Integer id, @Valid CursForm cursForm, BindingResult bindingResult, Locale locale) {
    	// Hem de controlar que només hi hagi un curs per defecte
    	// El curs per defecte ha de ser visible
        
    	Curs curs;
    	if(bindingResult.hasErrors()){
    		// Primer tractem els errors anotats en la class CursForm
    		ModelAndView vista = new ModelAndView(CursEnum.CURS_FORM.getView());
        	vista.addObject("urlController", "/mantCursos");
        	vista.addObject("cursForm",cursForm);
        	return vista;
    	}else {
	        if (id.equals(0)){// Alta de curs
	        	Boolean errors = false;
	        	
	        	// Validem que no existeixi un curs amb aquest any
	        	if (cursService.cercarCursPerAnyAcademic(cursForm.getAnyAcademic()) != null) {
	        		errors = true;
	        		String errorAnyAcademic = messageSource.getMessage("error.curs.ja.existent",new Object[]{cursForm.getAnyAcademic()},locale);
	        		bindingResult.addError(new FieldError("formEditarCurs","anyAcademic",errorAnyAcademic));
	        	}
	        	
	        	// Validem el format del curs acadèmic
	        	
	        	
	        	// Validem si s'ha marcat per defecte i llavors exigim que sigui visible
	        	if (cursForm.getCursDefecteSN().equals("S") && cursForm.getVisibleSN().equals("N")) {
	        		errors = true;
	        		String errorCursVisible = messageSource.getMessage("error.curs.defecte.visible",new Object[]{},locale);
	        		bindingResult.addError(new FieldError("formEditarCurs","visibleSN",errorCursVisible));
	        	}
	        	
	        	if (!errors) {
		        	curs = new Curs();
		        	curs.setAnyAcademic(cursForm.getAnyAcademic());
		        	curs.setCursAcademic(cursForm.getCursAcademic());
		        	curs.setCursDefecteSn(cursForm.getCursDefecteSN());
		        	curs.setVisibleSn(cursForm.getVisibleSN());
		        	cursService.guardarCurs(curs);
	        	}else { // Si ja existeix retornem a la vista d'edició informant
	            	ModelAndView vista = new ModelAndView(CursEnum.CURS_FORM.getView());
	            	vista.addObject("urlController", "/mantCursos");
	            	vista.addObject("cursForm",cursForm);
	            	return vista;
	        	}
	        }else { // Edició de curs
	        	curs = cursService.cercarCursPerCodCurs(id);
	        	curs.setAnyAcademic(cursForm.getAnyAcademic());
	        	curs.setCursAcademic(cursForm.getCursAcademic());
	        	curs.setCursDefecteSn(cursForm.getCursDefecteSN());
	        	curs.setVisibleSn(cursForm.getVisibleSN());
	        	cursService.guardarCurs(curs);
	        }
	        ModelAndView vista = new ModelAndView(CursEnum.CURS_FILA.getView());
	    	vista.addObject("urlController", "/mantCursos");
	    	vista.addObject("curs",curs);
	    	
	    	return vista;
    	}
    	
	}
    
    
    @DeleteMapping("/eliminar/{id}")
    @ResponseStatus(value = HttpStatus.OK)
    public void altaCurs(@PathVariable Integer id) {
    	// Hem de validar que el curs no sigui el per defecte
    	Curs curs = cursService.cercarCursPerCodCurs(id);
    	   	
    	if(!curs.getCursDefecteSn().equals("S")) {
    		cursService.eliminarCurs(curs);
    	}
    }      	
	
}