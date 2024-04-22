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
import edu.upf.nai.model.Programari;
import edu.upf.nai.model.ProgramariSistemaOperatiu;
import edu.upf.nai.model.SistemaOperatiuCurs;
import edu.upf.nai.model.utils.DadesProfessor;
import edu.upf.nai.repository.PeticioRepository;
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
	
	@Autowired
	private PeticioRepository peticioRepository;
	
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
    	// 3.- ProgramarisistemaOperatiu(s) Fa falta haver creat primer el programari
    
    	
    	// Crreem la petició
    	Integer cod_peticio = crearPeticio(formulariNaiAltaForm);

    	// Creem els professors
    	crearProfessor(formulariNaiAltaForm, cod_peticio);
    	
    	// Creem els programaris
    	crearProgramaris(formulariNaiAltaForm, cod_peticio);
    	
    	
    	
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
    
    private Integer crearPeticio(FormulariNaiAltaForm formulariNaiAltaForm) {
    	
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
    	if(formulariNaiAltaForm.getTrimEspaiDisc1SN() == null) {
    		peticio.setEspaiServidorTrimestre1SN("n");
    	}else {
    		peticio.setEspaiServidorTrimestre1SN(formulariNaiAltaForm.getTrimEspaiDisc1SN());
    	}
    	if(formulariNaiAltaForm.getTrimEspaiDisc2SN() == null) {
    		peticio.setEspaiServidorTrimestre2SN("n");
    	}else {
    		peticio.setEspaiServidorTrimestre2SN(formulariNaiAltaForm.getTrimEspaiDisc2SN());
    	}
    	if(formulariNaiAltaForm.getTrimEspaiDisc3SN() == null) {
    		peticio.setEspaiServidorTrimestre3SN("n");
    	}else {
    		peticio.setEspaiServidorTrimestre3SN(formulariNaiAltaForm.getTrimEspaiDisc3SN());
    	}
    	peticio.setObservacionsEspaiServidor(formulariNaiAltaForm.getObservacionsEspai());
    	
    	
    	// Guardem la petició i obtenim el seu cod_peticio
    	// per donar després d'alta la resta d'entitats
    	Integer cod_peticio = peticioRepository.save(peticio).getCodPeticio();
    	//Integer cod_peticio = 1;
    	Gson gsonObj = new Gson();
    	log.info("PETICIÓ:");
    	log.info(gsonObj.toJson(peticio));
    	
    	return cod_peticio;
    }
    
    private void crearProgramaris(FormulariNaiAltaForm formulariNaiAltaForm, Integer cod_peticio) {
    	
    	for(Integer i=0 ; i<formulariNaiAltaForm.getLProgramari().size() ; i++) {
    		Programari programari = new Programari();
    		programari.setCodCurs(formulariNaiAltaForm.getCodCurs());
    		programari.setCodPeticio(cod_peticio);
    		programari.setDescProgramari(formulariNaiAltaForm.getLProgramari().get(i));
    		programari.setTrimestre1SN(formulariNaiAltaForm.getLTrim().get(i).substring(0,1));
    		programari.setTrimestre2SN(formulariNaiAltaForm.getLTrim().get(i).substring(1,2));
    		programari.setTrimestre3SN(formulariNaiAltaForm.getLTrim().get(i).substring(2,3));
    		
        	Gson gsonObj = new Gson();
        	log.info("PROGRAMARI:");
        	log.info(gsonObj.toJson(programari));
    		
        	Integer cod_programari = 1;
        	
    		//Ara creem el ProgramaraiSistemaOperatiu
        	log.info("LSO: " + formulariNaiAltaForm.getLSOs().get(i));
    		String[] sos = formulariNaiAltaForm.getLSOs().get(i).split("-");
    		for(Integer j=0 ; j< sos.length ; j++) {
    			log.info("sos j: " + sos[j]);
    			crearProgramaraiSistemaOperatiu(cod_programari, Integer.valueOf(sos[j]));
    		}
    	}
    }
    
    private void crearProgramaraiSistemaOperatiu(Integer cod_programari, Integer cod_sistema_operatiu_curs) {
    	
    	ProgramariSistemaOperatiu programariSistemaOperatiu = new ProgramariSistemaOperatiu();
    	programariSistemaOperatiu.setCodProgramari(cod_programari);
    	programariSistemaOperatiu.setCodSistemaOperatiuCurs(cod_sistema_operatiu_curs);
    	Gson gsonObj = new Gson();
    	log.info("    PROGRAMARI SO:");
    	log.info(gsonObj.toJson(programariSistemaOperatiu));
    	
    }
    
    private void crearProfessor(FormulariNaiAltaForm formulariNaiAltaForm, Integer cod_peticio) {
    	// Primer mirem si només tenim un professor. El motiu és que en rebre les dades del nom, la coma "," que
    	// separa els cognoms del nom fa que ho interpreti com dos elements, quan en veritat només en tenim un.
    	// Si tenim més d'un professor, sí que s'interpreta bé la coma.

    	 // Fem servir el nombre de NIS per saber els professors qeu tenim
    	Integer numProfessors = formulariNaiAltaForm.getLNisProfessor().size();
   	
    	if(numProfessors == 1) {
    		Professor professor = new Professor();
    		professor.setCodPeticio(cod_peticio);
    		professor.setNis(Integer.getInteger(formulariNaiAltaForm.getLNisProfessor().get(0)));
    		
    		if(numProfessors == 1) {
    			professor.setNomComplet(formulariNaiAltaForm.getLNomProfessor().get(0) + ", " +
    						 			formulariNaiAltaForm.getLNomProfessor().get(1));
    		}else {
    			professor.setNomComplet(formulariNaiAltaForm.getLNomProfessor().get(0));
    		}
    		
    		if(formulariNaiAltaForm.getLTelefonProfessor().size() == 1) {
    			professor.setTelefon(formulariNaiAltaForm.getLTelefonProfessor().get(0));
    		}else {
    			professor.setTelefon("");
    		}

    		if(formulariNaiAltaForm.getLDespatxProfessor().size() == 1) {
    			professor.setDespatx(formulariNaiAltaForm.getLDespatxProfessor().get(0));
    		}else {
    			professor.setDespatx("");
    		}

    		if(formulariNaiAltaForm.getLEmailProfessor().size() == 1) {
    			professor.setCorreu(formulariNaiAltaForm.getLEmailProfessor().get(0));
    		}else {
    			professor.setCorreu("");
    		}
  		
        	Gson gsonObj = new Gson();
        	log.info("PROFESSOR: ");
        	log.info(gsonObj.toJson(professor));
    	}else {
	
	    	for(Integer i=0 ; i<numProfessors ; i++) {
	    		Professor professor = new Professor();
	    		professor.setCodPeticio(cod_peticio);
	    		professor.setNis(Integer.getInteger(formulariNaiAltaForm.getLNisProfessor().get(i)));
    			professor.setNomComplet(formulariNaiAltaForm.getLNomProfessor().get(i));
    			professor.setTelefon(formulariNaiAltaForm.getLTelefonProfessor().get(i));
	    		professor.setDespatx(formulariNaiAltaForm.getLDespatxProfessor().get(i));
	    		professor.setCorreu(formulariNaiAltaForm.getLEmailProfessor().get(i));
	    		
	        	Gson gsonObj = new Gson();
	        	log.info("PROFESSOR "+ i + ": ");
	        	log.info(gsonObj.toJson(professor));
	    	}
    	}
    }
}