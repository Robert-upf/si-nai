package edu.upf.nai.controller;
 
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.FormulariNaiEnum;
import edu.upf.nai.form.FormulariNaiAltaForm;
import edu.upf.nai.model.Curs;
import edu.upf.nai.model.Edifici;
import edu.upf.nai.security.UserDetailsImpl;
import edu.upf.nai.service.interfaces.CursService;
import edu.upf.nai.service.interfaces.EdificiService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/formNai"})
public class FormulariNaiController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private CursService cursService;
	
	@Autowired
	private EdificiService edificiService;
	
    @GetMapping("")
    public ModelAndView inici(HttpServletRequest request) {
    	
    	
    	log.info("Control·lador Formulari NAI");
    	
    	// Obtenim el curs per defecte
    	String cursDefecte ="";
    	Curs oCursDefecte = cursService.getCursDefecteSn("S");
        if(oCursDefecte != null) {
        	cursDefecte = oCursDefecte.getCursAcademic();
        };
    	
        // Obtenim els edificis visibles
    	List<Edifici> lEdificis = edificiService.getEdificisVisibles("S");

    	// Obtenim el formulari de petició
    	FormulariNaiAltaForm formulariNaiAltaForm = new FormulariNaiAltaForm();
    	
    	// Obtenim usuari logat
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl usuariLogat = (UserDetailsImpl) auth.getPrincipal();
    	
    	ModelAndView vista = new ModelAndView(FormulariNaiEnum.ALTA.getView());
    	vista.addObject("formulariNaiAltaForm", formulariNaiAltaForm);
    	vista.addObject("cursDefecte", cursDefecte);
    	vista.addObject("edificis", lEdificis);
    	vista.addObject("usuariLogat", usuariLogat);
        return vista;
 
    }
}