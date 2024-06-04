package edu.upf.nai.controller;
 
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.MantenimentEnum;
import edu.upf.nai.model.Edifici;
import edu.upf.nai.service.interfaces.EdificiService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/mantEdificis"})
public class MantenimentEdificisController {
    
	// Serveix per donar mètodes per interaccionar amb JPA
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private EdificiService edificiService;
	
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
	
}