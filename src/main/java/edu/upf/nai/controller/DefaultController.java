package edu.upf.nai.controller;
 
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.model.Curs;
import edu.upf.nai.model.Edifici;
import edu.upf.nai.service.interfaces.CursService;
import edu.upf.nai.service.interfaces.EdificiService;
import lombok.extern.slf4j.Slf4j;
 
@Slf4j
@Controller
@RequestMapping(value = {"/"})
public class DefaultController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private EdificiService edificiService;
	
	@Autowired
	private CursService cursService;
	
    @RequestMapping()
    public ModelAndView inici() {
       
    	/*
         * Per provar que funciona la connexió a la base de dades, fem unes queries i imprimim resultat per consola
         *
         */
    	
    	Edifici oEdifici = edificiService.cercarEdificiPerCod(12);
    	log.info("************ PROVA ****************");
    	if (oEdifici != null) {
    		log.info("Prova connexió a base de dades i query: edifici = " + oEdifici.getDescEdifici());
    	}
    	
    	
    	Curs oCurs = cursService.cercarCursPerCodCurs(1);
        log.info("*********************** PROVA *************************");
        if(oCurs != null) {
            log.info("Curs amb cod_curs 1 = " + oCurs.getCursAcademic());
        };
        log.info("*******************************************************");
        
    	Curs oCursDefecte = cursService.getCursDefecteSN("S");
        log.info("*********************** PROVA *************************");
        if(oCursDefecte != null) {
            log.info("Curs per defecte = " + oCursDefecte.getCursAcademic());
        };
        log.info("*******************************************************");
        
    	List<Edifici> lEdificis = edificiService.getEdificisVisibles("S");
    	log.info("************ PROVA ****************");
    	if (lEdificis != null) {
    		log.info("Edificis Visibles");
    		for(Edifici edifici : lEdificis) {
    			log.info("  -->  " + edifici.getDescEdifici());
    		}
    	}
 
        return new ModelAndView("inici");
 
    }
}