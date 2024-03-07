package edu.upf.nai.controller;
 
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import lombok.extern.slf4j.Slf4j;
 
@Controller
@RequestMapping(value = {"/"})
@Slf4j
public class DefaultController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
    @RequestMapping()
    public ModelAndView inici() {
       
    	log.debug("Provant els logs");
        return new ModelAndView("inici");
 
    }
}