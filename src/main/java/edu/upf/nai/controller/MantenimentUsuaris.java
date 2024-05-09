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
import edu.upf.nai.model.Usuari;
import edu.upf.nai.service.interfaces.UsuariService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/mantUsuaris"})
public class MantenimentUsuaris {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private UsuariService usuariService;
	
    @GetMapping()
    public ModelAndView inici() {
		
		// Obtenim els usuaris
    	List<Usuari> llistaUsuaris = usuariService.cercaTots();
    	
    	ModelAndView vista = new ModelAndView(MantenimentEnum.MANTENIMENT_INICI.getView());
    	vista.addObject("llistaUsuaris",llistaUsuaris);
    	vista.addObject("entitat", "usuaris");
    	vista.addObject("entitatTable", "usuarisTable");
    	
    	return vista;
 
    }
}