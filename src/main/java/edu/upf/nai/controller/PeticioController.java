package edu.upf.nai.controller;
 
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.PeticioEnum;
import edu.upf.nai.enums.UtilsEnum;
import edu.upf.nai.form.CorreusPeticioForm;
import edu.upf.nai.form.PeticioEspaiDiscForm;
import edu.upf.nai.model.Peticio;
import edu.upf.nai.model.Professor;
import edu.upf.nai.model.utils.PeticioLlistat;
import edu.upf.nai.service.interfaces.PeticioService;
import edu.upf.nai.service.interfaces.ProfessorService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/peticio"})
public class PeticioController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private PeticioService peticioService;
	
	@Autowired
	private MessageSource messageSource;	
	
	@Autowired
	private ProfessorService professorService;
	
	@Autowired
	private EnviarCorreuController enviarCorreuController;
		
    @GetMapping("/veure")
    public ModelAndView inici(@RequestParam Integer codPeticio) {

    	Peticio peticio = peticioService.cercarPeticioPerCodPeticio(codPeticio);
    	
    	ModelAndView vista = new ModelAndView(PeticioEnum.VEURE.getView());
    	vista.addObject("peticio", peticio);
  
    	return vista;
    }

    @GetMapping("/obtenir/{id}")
    public ModelAndView obtenirCurs(@PathVariable Integer id) {

    	PeticioEspaiDiscForm peticioEspaiDiscForm = new PeticioEspaiDiscForm();
    	Peticio peticio = peticioService.cercarPeticioPerCodPeticio(id);
    	
    	peticioEspaiDiscForm.setCodPeticio(id);
    	peticioEspaiDiscForm.setCodAssignatura(peticio.getCodAssignatura());
    	peticioEspaiDiscForm.setDescAssignatura(peticio.getDescAssignatura());
    	peticioEspaiDiscForm.setEspaiServidorProfSN(peticio.getEspaiServidorProfSN());
    	peticioEspaiDiscForm.setMBEspaiServidorProf(peticio.getMBEspaiServidorProf());
    	peticioEspaiDiscForm.setEspaiServidorEstSN(peticio.getEspaiServidorEstSN());
    	peticioEspaiDiscForm.setMBEspaiServidorEst(peticio.getMBEspaiServidorEst());
    	peticioEspaiDiscForm.setTrimEspaiDisc1SN(peticio.getEspaiServidorTrimestre1SN());
    	peticioEspaiDiscForm.setTrimEspaiDisc2SN(peticio.getEspaiServidorTrimestre2SN());
    	peticioEspaiDiscForm.setTrimEspaiDisc3SN(peticio.getEspaiServidorTrimestre3SN());
    	peticioEspaiDiscForm.setObservacionsEspai(peticio.getObservacionsEspaiServidor());
    	
    	ModelAndView vista = new ModelAndView(PeticioEnum.PETICIO_ESPAI_DISC_FORM.getView());
    	vista.addObject("urlController", "/peticio");
    	vista.addObject("peticioEspaiDiscForm",peticioEspaiDiscForm);
    	
    	return vista;
    }
    

    @Transactional
    @PostMapping("/editar-espai-disc/{id}")
    public ModelAndView editarEspaiDisc(@PathVariable Integer id, @Valid PeticioEspaiDiscForm peticioEspaiDiscForm, BindingResult bindingResult, Locale locale) {

    	Peticio peticio = peticioService.cercarPeticioPerCodPeticio(id);

    	
    	// ===== Validem la modificació =====
    	// Hem de validar que s'hagi seleccionat algun trimestre sí s'ha dit que es vol espai de disc

    	if((peticioEspaiDiscForm.getEspaiServidorProfSN().equals("S") || peticioEspaiDiscForm.getEspaiServidorEstSN().equals("S"))
    		&& (peticioEspaiDiscForm.getTrimEspaiDisc1SN() == null
				&& peticioEspaiDiscForm.getTrimEspaiDisc2SN() == null 
				&& peticioEspaiDiscForm.getTrimEspaiDisc3SN() == null)) {
    		String errorTrimestre = messageSource.getMessage("formulari.espai.error",new Object[]{},locale);
    		bindingResult.addError(new FieldError("formEditarPeticioEspaiDisc","trimEspaiDisc1SN",errorTrimestre));
    		
    		if(peticioEspaiDiscForm.getTrimEspaiDisc1SN() == null) {
    			peticioEspaiDiscForm.setTrimEspaiDisc1SN("N");	
    		}
    		if(peticioEspaiDiscForm.getTrimEspaiDisc2SN() == null) {
    			peticioEspaiDiscForm.setTrimEspaiDisc2SN("N");	
    		}
    		if(peticioEspaiDiscForm.getTrimEspaiDisc3SN() == null) {
    			peticioEspaiDiscForm.setTrimEspaiDisc3SN("N");	
    		}
    		
    		peticioEspaiDiscForm.setCodAssignatura(peticio.getCodAssignatura());
    		peticioEspaiDiscForm.setDescAssignatura(peticio.getDescAssignatura());
    	}

    	if (bindingResult.hasErrors()){

    	    ModelAndView vista = new ModelAndView(PeticioEnum.PETICIO_ESPAI_DISC_FORM.getView());
        	vista.addObject("urlController", "/peticio");
        	vista.addObject("peticioEspaiDiscForm",peticioEspaiDiscForm);
        	return vista;
    	}else {
    	
	    	peticio.setEspaiServidorProfSN(peticioEspaiDiscForm.getEspaiServidorProfSN());
	    	peticio.setMBEspaiServidorProf(peticioEspaiDiscForm.getMBEspaiServidorProf());
	    	peticio.setEspaiServidorEstSN(peticioEspaiDiscForm.getEspaiServidorEstSN());
	    	peticio.setMBEspaiServidorEst(peticioEspaiDiscForm.getMBEspaiServidorEst());

	    	if(peticioEspaiDiscForm.getTrimEspaiDisc1SN() == null) {
	    		peticio.setEspaiServidorTrimestre1SN("N");
	    	}else {
	    		peticio.setEspaiServidorTrimestre1SN(peticioEspaiDiscForm.getTrimEspaiDisc1SN());
	    	}
	    	if(peticioEspaiDiscForm.getTrimEspaiDisc2SN() == null) {
	    		peticio.setEspaiServidorTrimestre2SN("N");
	    	}else {
	    		peticio.setEspaiServidorTrimestre2SN(peticioEspaiDiscForm.getTrimEspaiDisc2SN());
	    	}
	    	if(peticioEspaiDiscForm.getTrimEspaiDisc3SN() == null) {
	    		peticio.setEspaiServidorTrimestre3SN("N");
	    	}else {
	    		peticio.setEspaiServidorTrimestre3SN(peticioEspaiDiscForm.getTrimEspaiDisc3SN());
	    	}
	    	peticio.setObservacionsEspaiServidor(peticioEspaiDiscForm.getObservacionsEspai());
	    	
	    	peticioService.guardarPeticio(peticio);
	    	
	    	Integer trimestre = 0;
	    	PeticioLlistat peticioLlistat = new PeticioLlistat(peticio.getCodPeticio(), trimestre, peticio.getCodAssignatura(), peticio.getDescAssignatura(), peticio.getEdifici().getDescEdifici(), peticio.getMBEspaiServidorProf(), peticio.getMBEspaiServidorEst(), peticio.getObservacionsEspaiServidor());
	    	
	    	ModelAndView vista = new ModelAndView(PeticioEnum.PETICIO_ESPAI_DISC_FILA.getView());
	    	vista.addObject("urlController", "/peticio");
	    	vista.addObject("peticio",peticioLlistat);
	
	    	return vista;
	    	
	    }
	}
    @GetMapping("/obtenir-correus/{id}")
    public ModelAndView obtenirCorreus(@PathVariable Integer id) {
 	
    	CorreusPeticioForm correusPeticioForm = new CorreusPeticioForm();
    	correusPeticioForm.setCodPeticio(id);
 	
		correusPeticioForm.setLCorreuElectronic(getCorreusPeticio(id));
		
    	ModelAndView vista = new ModelAndView(PeticioEnum.CORREUS_FORM.getView());
    	vista.addObject("urlController", "/peticio");
      	vista.addObject("correusPeticioForm",correusPeticioForm);
    	
    	return vista;
    }    


    @PostMapping("/reenviar-missatge/{id}")
    public ModelAndView reenviarMissatge(@PathVariable Integer id, @Valid CorreusPeticioForm correusPeticioForm, BindingResult bindingResult, Locale locale) {
    	// Validem el formulari, en aquest cas que hi hagi mínim una adreça
    	if (bindingResult.hasErrors()){
    		// En aquest cas no tenim correus selccionat, així que passem al formulari els correus possibles
    		correusPeticioForm.setLCorreuElectronic(getCorreusPeticio(id));
    		
    		ModelAndView vista = new ModelAndView(PeticioEnum.CORREUS_FORM.getView());
        	vista.addObject("urlController", "/peticio");
          	vista.addObject("correusPeticioForm",correusPeticioForm);
        	return vista;
        }else {
        	// Enviem els missatges
        	ModelAndView vista = new ModelAndView(UtilsEnum.MISSATGE_INFORMATIU.getView());
        	try {
        		enviarCorreuController.confirmacioPeticio(id, correusPeticioForm.getLCorreuElectronic());
        		vista.addObject("missatge", "peticio.reenviament.correu.correcte");	
        	}catch(Exception e) {
        		log.error(e.getMessage());
        		vista.addObject("missatge", "peticio.reenviament.correu.error");
	    		log.error("Error enviant missatge de la petició " + id);
        	}

    		return vista;
        }
    }
    
    private List<String> getCorreusPeticio(Integer codPeticio){
    	List<String> lCorreus = new ArrayList<String>();
    	
    	// Obtenim els professors de la petició
    	List<Professor> lProfPet = professorService.cercarProfessorPerCodPeticio(codPeticio);
    	
    	// Afegim els correus dels professors a la llista de correus
		for (Professor professor : lProfPet) {
			lCorreus.add(professor.getCorreu());
		}
    			
		// Afegim el correu corresponent a l'edifici de la petició
		Peticio peticio = peticioService.cercarPeticioPerCodPeticio(codPeticio);
		lCorreus.add(peticio.getEdifici().getCorreu());
		
		return lCorreus;
    }
    
}