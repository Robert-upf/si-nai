package edu.upf.nai.controller;
 
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.AssignaturaEnum;
import edu.upf.nai.model.Assignatura;
import edu.upf.nai.service.interfaces.AssignaturaService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/assignatura"})
public class AssignaturaController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private AssignaturaService assignaturaService;
	
		
    @GetMapping("/cerca")
    public ModelAndView inici(@RequestParam String criteriCerca) {
        //List<Assignatura> lAssignatures = assignaturaService.cercarAssignaturesPerCodAssignatura(criteriCerca);
    	Integer codAssignatura;
    	try {
    		codAssignatura = Integer.valueOf(criteriCerca);
    	}catch(NumberFormatException e) {
    		codAssignatura = 0;
    	}
    	List<Assignatura> lAssignatures = assignaturaService.cercarAssignaturesPerCodiODescripcio(codAssignatura, criteriCerca);

    	ModelAndView vista = new ModelAndView(AssignaturaEnum.CERCA.getView());
    	vista.addObject("numAssignatures", lAssignatures.size());
    	vista.addObject("lAssignatures", lAssignatures);

    	return vista;
 
    }
}