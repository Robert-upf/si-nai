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
import edu.upf.nai.model.Curs;
import edu.upf.nai.service.interfaces.AssignaturaService;
import edu.upf.nai.service.interfaces.CursService;
import lombok.extern.slf4j.Slf4j;
@Slf4j
@Controller
@RequestMapping(value = {"/assignatura"})
public class AssignaturaController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private AssignaturaService assignaturaService;
	
	@Autowired
	private CursService cursService;
	
		
    @GetMapping("/cerca")
    public ModelAndView inici(@RequestParam String criteriCerca) {

    	// Obtenim l'any acadèmic del curs per defecte
    	Curs oCursDefecte = cursService.getCursDefecteSn("S");
    	Integer anyAcademic = oCursDefecte.getAnyAcademic();
    	log.info("ABANS: " + criteriCerca);
    	List<Assignatura> lAssignatures = assignaturaService.cercarAssignaturesPerCodiODescripcio(anyAcademic, criteriCerca, criteriCerca);
    	log.info("DESPRÉS");
    	ModelAndView vista = new ModelAndView(AssignaturaEnum.CERCA.getView());
    	vista.addObject("numAssignatures", lAssignatures.size());
    	vista.addObject("lAssignatures", lAssignatures);

    	return vista;
 
    }
}