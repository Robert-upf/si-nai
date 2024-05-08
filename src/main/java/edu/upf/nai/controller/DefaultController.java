package edu.upf.nai.controller;
 
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.ServerProperties;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import edu.upf.nai.model.Assignatura;
import edu.upf.nai.model.Curs;
import edu.upf.nai.model.Edifici;
import edu.upf.nai.model.Peticio;
import edu.upf.nai.model.Professor;
import edu.upf.nai.model.Programari;
import edu.upf.nai.model.ProgramariSistemaOperatiu;
import edu.upf.nai.model.SistemaOperatiu;
import edu.upf.nai.model.SistemaOperatiuCurs;
import edu.upf.nai.security.UserDetailsImpl;
import edu.upf.nai.service.interfaces.AssignaturaService;
import edu.upf.nai.service.interfaces.CursService;
import edu.upf.nai.service.interfaces.EdificiService;
import edu.upf.nai.service.interfaces.PeticioService;
import edu.upf.nai.service.interfaces.ProfessorService;
import edu.upf.nai.service.interfaces.ProgramariService;
import edu.upf.nai.service.interfaces.ProgramariSistemaOperatiuService;
import edu.upf.nai.service.interfaces.SistemaOperatiuCursService;
import edu.upf.nai.service.interfaces.SistemaOperatiuService;
import lombok.extern.slf4j.Slf4j;
 
@Slf4j
@Controller
@RequestMapping(value = {"/"})
public class DefaultController {
    
	@PersistenceContext
    private EntityManager entityManager;

	@Autowired
	private ServerProperties serverProperties;
	
	@Autowired
	private EdificiService edificiService;
	
	@Autowired
	private CursService cursService;
	
	@Autowired
	private ProfessorService professorService;
	
	@Autowired
	private PeticioService peticioService;

	@Autowired
	private SistemaOperatiuCursService sistemaOperatiuCursService;	
	
	@Autowired
	private SistemaOperatiuService sistemaOperatiuService;
	
	@Autowired
	private ProgramariSistemaOperatiuService programariSistemaOperatiuService;	
	
	@Autowired
	private ProgramariService programariService;	
	
	@Autowired
	private AssignaturaService assignaturaService;	
	
    @RequestMapping()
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
        
    	/*
         * Per provar que funciona la connexió a la base de dades, fem unes queries i imprimim resultat per consola
         *
         */
    	/*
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
        
    	Curs oCursDefecte = cursService.getCursDefecteSn("S");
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
    	
       	Professor oProfessor = professorService.cercarProfessorPerCodProfessor(1);
    	log.info("*********************** PROVA PROFESSOR *************************");
        if(oProfessor != null) {
            log.info("Professor amb cod_professor 1 = " + oProfessor.getNomComplet());
        };
        log.info("*******************************************************");

        
        Peticio oPeticio = peticioService.cercarPeticioPerCodPeticio(1);
        log.info("*********************** PROVA PETICIÓ *************************");
        if(oPeticio != null) {
            log.info("Peticio amb cod_peticio 1 = Assig:" + oPeticio.getDescAssignatura() + ", Centre: " + oPeticio.getDescEstudi() + ", codAssignatura: " + oPeticio.getCodAssignatura());
        };
        log.info("*******************************************************");
        
        
        SistemaOperatiuCurs oSistemaOperatiuCurs = sistemaOperatiuCursService.cercarSistemaOperatiuCursPerCodSistemaOperatiuCurs(1);
    	log.info("*********************** PROVA SISTEMA OPERATIU CURS *************************");
        if(oSistemaOperatiuCurs != null) {
            log.info("SistemaOperatiuCurs amb cod_sistema_operatiu_curs 1 = " + oSistemaOperatiuCurs.getSistemaOperatiu().getDescSistemaOperatiu() + ", " + oSistemaOperatiuCurs.getCurs().getCursAcademic());
        };
        log.info("*******************************************************");

        SistemaOperatiu oSistemaOperatiu = sistemaOperatiuService.cercarSistemaOperatiuPerCodSistemaOperatiu(1);
    	log.info("*********************** PROVA SISTEMA OPERATIU  *************************");
        if(oSistemaOperatiu != null) {
            log.info("SistemaOperatiu amb cod_sistema_operatiu 1 = " + oSistemaOperatiu.getDescSistemaOperatiu());
        };
        log.info("*******************************************************");
 
        ProgramariSistemaOperatiu oProgramariSistemaOperatiu = programariSistemaOperatiuService.cercarProgramariSistemaOperatiuPerCodProgramariSistemaOperatiu(1);
    	log.info("*********************** PROVA PROGRAMARI SISTEMA OPERATIU  *************************");
        if(oProgramariSistemaOperatiu != null) {
            log.info("ProgramariSistemaOperatiu amb cod_programari_sistema_oeratiu 1 = " + oProgramariSistemaOperatiu.getProgramari().getDescProgramari() + ", " + oProgramariSistemaOperatiu.getSistemaOperatiuCurs().getSistemaOperatiu().getDescSistemaOperatiu());
        };
        log.info("*******************************************************");        
        
        Programari oProgramari = programariService.cercarProgramariPerCodProgramari(1);
    	log.info("*********************** PROVA PROGRAMARI SISTEMA OPERATIU  *************************");
        if(oProgramari != null) {
            log.info("Programari amb cod_programari 1 = " + oProgramari.getDescProgramari() + ", " + oProgramari.getCurs().getCursAcademic());
        };
        log.info("*******************************************************");   
        
        List<Assignatura> lAssignatures = assignaturaService.cercarAssignaturesPerCodAssignatura("20853");
    	log.info("*********************** PROVA ASSIGNATURA 1 *************************");
        if(lAssignatures != null) {
        	log.info("Assignatures amb cod_assignatura 20853"); 
        	for(Assignatura oAssignatura : lAssignatures) {
        		log.info(oAssignatura.getDescAssignatura() + ", " + oAssignatura.getDescEstudi() + ", " + oAssignatura.getDescCentre());
        	}
        };
        log.info("*******************************************************");  
        
        
        Assignatura oAssignatura = assignaturaService.cercarAssignatura(2023, "335", "3353", "20027");
    	log.info("*********************** PROVA ASSIGNATURA 2 *************************");
        if(oAssignatura != null) {
            log.info("Assignatura amb cod_assignatura 20001 = " + oAssignatura.getDescAssignatura() + ", " + oAssignatura.getDescEstudi());
        };
        log.info("*******************************************************");
        */
    }
}