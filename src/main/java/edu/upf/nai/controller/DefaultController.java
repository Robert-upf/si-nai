package edu.upf.nai.controller;
 
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.ServerProperties;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import edu.upf.nai.security.UserDetailsImpl;

@Controller
@RequestMapping(value = {"/"})
public class DefaultController {
    
	@PersistenceContext
    private EntityManager entityManager;

	@Autowired
	private ServerProperties serverProperties;
	
    @GetMapping("")
    public ModelAndView inici() {

        // Obtenim usuari logat (nom i nis)
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl usuariLogat = (UserDetailsImpl) auth.getPrincipal();
        
        if(usuariLogat.getIdRolActual().equals("")) {
        	String urlToRedirect = serverProperties.getServlet().getContextPath() + "/formNai";
        	return new ModelAndView(new RedirectView(urlToRedirect));
        }else {
        	return new ModelAndView("inici");	
        }
    }
}