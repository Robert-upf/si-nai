package edu.upf.nai.controller;
 
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/mantUsuaris"})
public class MantenimentUsuaris {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	/*private CursosService cursosService;*/
	
    @GetMapping()
    public ModelAndView inici() {
    	
    	log.info("Control·lador Manteniment Usuaris");
    	
        return new ModelAndView("usuaris/mantUsuaris");
 
    }
}