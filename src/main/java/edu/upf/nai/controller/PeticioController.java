package edu.upf.nai.controller;
 
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.PeticioEnum;
import edu.upf.nai.model.Peticio;
import edu.upf.nai.service.interfaces.PeticioService;

@Controller
@RequestMapping(value = {"/peticio"})
public class PeticioController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private PeticioService peticioService;
	
		
    @GetMapping("/veure")
    public ModelAndView inici(@RequestParam Integer codPeticio) {

    	Peticio peticio = peticioService.cercarPeticioPerCodPeticio(codPeticio);
    	
    	ModelAndView vista = new ModelAndView(PeticioEnum.VEURE.getView());
    	vista.addObject("peticio", peticio);
  

    	return vista;
 
    }
}