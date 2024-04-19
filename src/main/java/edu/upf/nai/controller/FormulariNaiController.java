package edu.upf.nai.controller;
 
import java.util.HashMap;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.google.gson.Gson;

import edu.upf.nai.enums.FormulariNaiEnum;
import edu.upf.nai.form.FormulariNaiAltaForm;
import edu.upf.nai.model.Curs;
import edu.upf.nai.model.Edifici;
import edu.upf.nai.model.Peticio;
import edu.upf.nai.model.Professor;
import edu.upf.nai.model.SistemaOperatiuCurs;
import edu.upf.nai.model.utils.DadesProfessor;
import edu.upf.nai.security.UserDetailsImpl;
//import edu.upf.nai.security.UserDetailsImpl;
import edu.upf.nai.service.interfaces.CursService;
import edu.upf.nai.service.interfaces.EdificiService;
import edu.upf.nai.service.interfaces.SistemaOperatiuCursService;
import edu.upf.nai.service.interfaces.SistemaOperatiuService;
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
	
	@Autowired
	private SistemaOperatiuCursService sistemaOperatiuCursService;	
	
	@Autowired
	private SistemaOperatiuService sistemaOperatiuService;
	
    @GetMapping("")
    public ModelAndView inici(HttpServletRequest request) {
    	
    	// Obtenim el curs per defecte
    	Curs oCursDefecte = cursService.getCursDefecteSn("S");
    	
        // Obtenim els edificis visibles
    	List<Edifici> lEdificis = edificiService.getEdificisVisibles("S");

    	// Obtenim el formulari de petició
    	FormulariNaiAltaForm formulariNaiAltaForm = new FormulariNaiAltaForm();
    	
    	// Obtenim usuari logat (nom i nis)
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl usuariLogat = (UserDetailsImpl) auth.getPrincipal();
        
        
        DadesProfessor dadesProf = new DadesProfessor();
        dadesProf.setNomComplet("");
        dadesProf.setNis(usuariLogat.getNis());
        dadesProf.setTelefon("");
        dadesProf.setDespatx("");
        dadesProf.setEMail("");
    	// Obtenim els sistemes operatius del curs per defecte
    	List<SistemaOperatiuCurs> lSistemaOperatiuCurs = sistemaOperatiuCursService.cercarSistemaOperatiuCursPerCodCurs(oCursDefecte.getCodCurs());
    	HashMap<Integer, String> SODisponibles = new HashMap<>();
  	
    	for(SistemaOperatiuCurs SOCurs : lSistemaOperatiuCurs) {
        	SODisponibles.put(SOCurs.getCodSistemaOperatiuCurs(), SOCurs.getSistemaOperatiu().getDescSistemaOperatiu());
    	}
    	
    	ModelAndView vista = new ModelAndView(FormulariNaiEnum.ALTA.getView());
    	vista.addObject("formulariNaiAltaForm", formulariNaiAltaForm);
    	vista.addObject("cursAcademic", oCursDefecte);
    	vista.addObject("edificis", lEdificis);
    	vista.addObject("dadesProf", dadesProf);
    	vista.addObject("SODisponibles", SODisponibles);
    	//vista.addObject("dadesUsuariLogat", dadesUsuariLogat);
        return vista;
 
    }
    
    @PostMapping("/alta")
    public ModelAndView alta(FormulariNaiAltaForm formulariNaiAltaForm) {
    	
    	// Amb les dades rebudes hem de crear diferents entitats
    	// 1.- Petició
    	// 2.- Programari(s) + Professor(s) S'ha de crear abans la petició per  aobtenir el codi de la mateixa
    
    	
    	// Crreem la petició
    	Peticio peticio = new Peticio();
    	peticio.setCodCurs(formulariNaiAltaForm.getCodCurs());
    	peticio.setCodEdifici(formulariNaiAltaForm.getCodEdificiAssig());
    	peticio.setCodCentre(formulariNaiAltaForm.getCodCentre());
    	peticio.setDescCentre(formulariNaiAltaForm.getDescCentre());
    	peticio.setCodEstudi(formulariNaiAltaForm.getCodEstudi());
    	peticio.setDescEstudi(formulariNaiAltaForm.getDescEstudi());
    	peticio.setCodAssignatura(formulariNaiAltaForm.getCodAssignatura());
    	peticio.setDescAssignatura(formulariNaiAltaForm.getDescAssignatura());
    	peticio.setObservacionsProgramari(formulariNaiAltaForm.getObservacionsProgr());    	
    	peticio.setEspaiServidorProfSN(formulariNaiAltaForm.getEspaiServidorProfSN());
    	peticio.setMBEspaiServidorProf(formulariNaiAltaForm.getMBEespaiServidorProf());
    	peticio.setEspaiServidorEstSN(formulariNaiAltaForm.getEspaiServidorEstSN());
    	peticio.setMBEspaiServidorEst(formulariNaiAltaForm.getMBEespaiServidorEst());
    	peticio.setEspaiServidorTrimestre1SN(formulariNaiAltaForm.getTrimEspaiDisc1SN());
    	peticio.setEspaiServidorTrimestre2SN(formulariNaiAltaForm.getTrimEspaiDisc2SN());
    	peticio.setEspaiServidorTrimestre3SN(formulariNaiAltaForm.getTrimEspaiDisc3SN());
    	peticio.setObservacionsEspaiServidor(formulariNaiAltaForm.getObservacionsEspai());

    	
    	Gson gsonObj = new Gson();
    	log.info("PETICIÓ:");
    	log.info(gsonObj.toJson(peticio));
    	
    	// Un cop creada la petició ja podem fer servir el seu cod per crear els
    	// professors i els programaris
    	Integer cod_peticio = peticio.getCodPeticio();
    	cod_peticio = 1;
    	
    	// Creem els professors
    	for(Integer i=0 ; i<formulariNaiAltaForm.getLNomProfessor().size() ; i++) {
    		Professor professor = new Professor();
    		professor.setCodPeticio(cod_peticio);
    		professor.setNis(Integer.getInteger(formulariNaiAltaForm.getLNisProfessor().get(i)));
    		professor.setNomComplet(formulariNaiAltaForm.getLNomProfessor().get(i));
    		professor.setTelefon(formulariNaiAltaForm.getLTelefonProfessor().get(i));
    		professor.setDespatx(formulariNaiAltaForm.getLDespatxProfessor().get(i));
    		professor.setCorreu(formulariNaiAltaForm.getLEmailProfessor().get(i));
    		log.info(gsonObj.toJson(professor));
    	}
    	
    	
    	
    	String missatge = "";
    	missatge += "CodCurs: " + formulariNaiAltaForm.getCodCurs() + " ----- ";
    	missatge += "CodAssignatura: " + formulariNaiAltaForm.getCodAssignatura() + " ----- ";
    	missatge += "DescAssignatura: " + formulariNaiAltaForm.getDescAssignatura() + " ----- ";
    	missatge += "CodCentre: " + formulariNaiAltaForm.getCodCentre() + " ----- ";
    	missatge += "DescCentre: " + formulariNaiAltaForm.getDescCentre() + " ----- ";
    	missatge += "CodEstudi: " + formulariNaiAltaForm.getCodEstudi() + " ----- ";
    	missatge += "DescEstudi: " + formulariNaiAltaForm.getDescEstudi() + " ----- ";
    	missatge += "CodEdificiAssig: " + formulariNaiAltaForm.getCodEdificiAssig() + " ----- ";
/*
    	log.info("formulariNaiAltaForm.getLNomProfessor().size(): " + formulariNaiAltaForm.getLNomProfessor().size());
    	log.info("PROF 1: " + formulariNaiAltaForm.getLNomProfessor().get(0));
    	log.info("PROF 2: " + formulariNaiAltaForm.getLNomProfessor().get(1));
    	log.info("formulariNaiAltaForm.getLNisProfessor().size(): " + formulariNaiAltaForm.getLNisProfessor().size());
    	log.info("NIS 1: " + formulariNaiAltaForm.getLNisProfessor().get(0));
    	log.info("formulariNaiAltaForm.getLTelefonProfessor().size(): " + formulariNaiAltaForm.getLTelefonProfessor().size());
    	log.info("formulariNaiAltaForm.getLDespatxProfessor().size(): " + formulariNaiAltaForm.getLDespatxProfessor().size());
    	log.info("formulariNaiAltaForm.getLEmailProfessor().size(): " + formulariNaiAltaForm.getLEmailProfessor().size());
*/
    	if (formulariNaiAltaForm.getLNisProfessor().size() == 1) {
    		missatge += "PROFESSOR: " + formulariNaiAltaForm.getLNomProfessor().get(0) + ", " + formulariNaiAltaForm.getLNomProfessor().get(1) + 
					", " + formulariNaiAltaForm.getLNisProfessor().get(0);
    		if(formulariNaiAltaForm.getLTelefonProfessor().size() == 0) {
    			missatge += ", telbuit" + " ----- "; 
    		}else {
    			missatge += ", " + formulariNaiAltaForm.getLTelefonProfessor().get(0);
    		}
    		if(formulariNaiAltaForm.getLDespatxProfessor().size() == 0) {
    			missatge += ", despatxbuit" + " ----- "; 
    		}else {
    			missatge += ", " + formulariNaiAltaForm.getLDespatxProfessor().get(0);
    		}
    		if(formulariNaiAltaForm.getLEmailProfessor().size() == 0) {
    			missatge += ", emailbuit" + " ----- "; 
    		}else {
    			missatge += ", " + formulariNaiAltaForm.getLEmailProfessor().get(0);
    		}
    	}else {
	    	for(Integer i=0; i<formulariNaiAltaForm.getLNomProfessor().size(); i++) {
	    		missatge += "PROFESSOR: " + formulariNaiAltaForm.getLNomProfessor().get(i) +
	    					", " + formulariNaiAltaForm.getLNisProfessor().get(i) + 
	    					", " + formulariNaiAltaForm.getLTelefonProfessor().get(i) +
	    					", " + formulariNaiAltaForm.getLDespatxProfessor().get(i) +
	    					", " + formulariNaiAltaForm.getLEmailProfessor().get(i) + " ----- ";
	    	}
    	}
/*    	
    	log.info("formulariNaiAltaForm.lProgramari().size(): " + formulariNaiAltaForm.getLProgramari().size());
    	log.info("PROGR 1: " + formulariNaiAltaForm.getLProgramari().get(0));
    	log.info("PRGR 2: " + formulariNaiAltaForm.getLProgramari().get(1));
    	log.info("formulariNaiAltaForm.getLTrim().size(): " + formulariNaiAltaForm.getLTrim().size());
*/    	
//    	log.info("formulariNaiAltaForm.getLTrim2().size(): " + formulariNaiAltaForm.getLTrim2().size());
//    	log.info("formulariNaiAltaForm.getLTrim3().size(): " + formulariNaiAltaForm.getLTrim3().size());
//    	log.info("formulariNaiAltaForm.getLSO1().size(): " + formulariNaiAltaForm.getLSO1().size());
//    	log.info("formulariNaiAltaForm.getLSO2().size(): " + formulariNaiAltaForm.getLSO2().size());
//    	log.info("formulariNaiAltaForm.getLSO3().size(): " + formulariNaiAltaForm.getLSO3().size());
  
    	

    	
    	ModelAndView vista = new ModelAndView(FormulariNaiEnum.DESAR_PETICIO.getView(),"missatge", missatge);

        return vista;
    }
}