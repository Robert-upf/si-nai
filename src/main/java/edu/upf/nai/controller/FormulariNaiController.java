package edu.upf.nai.controller;
 
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.ServerProperties;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import edu.upf.nai.enums.FormulariNaiEnum;
import edu.upf.nai.form.FormulariNaiAltaForm;
import edu.upf.nai.model.Curs;
import edu.upf.nai.model.Edifici;
import edu.upf.nai.model.Peticio;
import edu.upf.nai.model.Professor;
import edu.upf.nai.model.Programari;
import edu.upf.nai.model.ProgramariSistemaOperatiu;
import edu.upf.nai.model.SistemaOperatiuCurs;
import edu.upf.nai.model.utils.DadesUsuari;
import edu.upf.nai.repository.ProfessorRepository;
import edu.upf.nai.repository.ProgramariRepository;
import edu.upf.nai.repository.ProgramariSistemaOperatiuRepository;
import edu.upf.nai.security.UserDetailsImpl;
//import edu.upf.nai.security.UserDetailsImpl;
import edu.upf.nai.service.interfaces.CursService;
import edu.upf.nai.service.interfaces.EdificiService;
import edu.upf.nai.service.interfaces.PeticioService;
import edu.upf.nai.service.interfaces.ProfessorService;
import edu.upf.nai.service.interfaces.ProgramariService;
import edu.upf.nai.service.interfaces.ProgramariSistemaOperatiuService;
import edu.upf.nai.service.interfaces.SistemaOperatiuCursService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/formNai"})
public class FormulariNaiController {
    	
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private ServerProperties serverProperties;
	
	@Autowired
	private CursService cursService;
	
	@Autowired
	private EdificiService edificiService;
	
	@Autowired
	private ProfessorService professorService;
	
	@Autowired
	private ProgramariService programariService;
	
	@Autowired
	private ProgramariSistemaOperatiuService programariSistemaOperatiuiService;
	
	@Autowired
	private SistemaOperatiuCursService sistemaOperatiuCursService;	
	
	@Autowired
	private PeticioService peticioService;
	
	@Autowired
	private ProfessorRepository professorRepository;
	
	@Autowired
	private ProgramariRepository programariRepository;
	
	@Autowired
	private ProgramariSistemaOperatiuRepository programariSistemaOperatiuRepository;
	
	@Autowired
	EnviarCorreuController enviarCorreu;
	
	
    @GetMapping("")
    public ModelAndView inici(HttpServletRequest request) {
    	
    	// Obtenim el paràmetre nova per saber si ja s'ha fet una petició i no mostrar de nou el missatge informatiu
    	String nova = request.getParameter("nova");
    	
    	// Obtenim el curs per defecte
    	Curs oCursDefecte = cursService.getCursDefecteSn("S");
    	
        // Obtenim els edificis visibles
    	List<Edifici> lEdificis = edificiService.getEdificisVisibles("S");

    	// Obtenim el formulari de petició
    	FormulariNaiAltaForm formulariNaiAltaForm = new FormulariNaiAltaForm();
    	formulariNaiAltaForm.setCodPeticio(0);
    	formulariNaiAltaForm.setEspaiServidorProfSN("N");
    	formulariNaiAltaForm.setEspaiServidorEstSN("N");
    	formulariNaiAltaForm.setMBEspaiServidorProf(0);
    	formulariNaiAltaForm.setMBEspaiServidorEst(0);
    	formulariNaiAltaForm.setTrimEspaiDisc1SN("N");
    	formulariNaiAltaForm.setTrimEspaiDisc2SN("N");
    	formulariNaiAltaForm.setTrimEspaiDisc3SN("N");
    	
    	// Obtenim usuari logat (nom i nis)
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl usuariLogat = (UserDetailsImpl) auth.getPrincipal();
        
        
        DadesUsuari dadesProf = new DadesUsuari();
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
    	vista.addObject("formulariForm", formulariNaiAltaForm);
    	vista.addObject("cursAcademic", oCursDefecte);
    	vista.addObject("edificis", lEdificis);
    	vista.addObject("dadesProf", dadesProf);
    	vista.addObject("SODisponibles", SODisponibles);
    	vista.addObject("novaPeticio", nova);
    		
    	//vista.addObject("dadesUsuariLogat", dadesUsuariLogat);
        return vista;
 
    }
    
    @PostMapping("/alta")
    public ModelAndView alta(FormulariNaiAltaForm formulariNaiAltaForm) {
    	// Amb les dades rebudes hem de crear diferents entitats
    	// 1.- Petició
    	// 2.- Programari(s) + Professor(s) S'ha de crear abans la petició per  aobtenir el codi de la mateixa
    	// 3.- ProgramarisistemaOperatiu(s) Fa falta haver creat primer el programari
    
    	// Hem de controlar que es donin d'alta correctament totes les entitats
    	// En cas contrari haurem d'eliminar les que s'hagin creat prèviament
    	// A més haurem d'informar si no s'ha pogut processar la petició
    	
    	// La variable novaPeticio la passem en el redirect
    	// Si té valor "s" és que ha anat bé
    	// Si té valor "e" és que hi ha hagut un error
    	String novaPeticio = "s";
    	
    	// Crreem la petició
    	Integer cod_peticio = crearPeticio(formulariNaiAltaForm);

    	try {
        	// Creem els professors
    		crearProfessor(formulariNaiAltaForm, cod_peticio);
        	// Creem els programaris
    		crearProgramaris(formulariNaiAltaForm, cod_peticio);
    	}catch(Exception e) {
    		novaPeticio = "e";
    		eliminarEntitats(cod_peticio);
    	}
    	
    	// Enviem el missatge de confirmació a l'usuari que ha emplenat el formulari
    	// i a la bústia de correu d'informàtica de l'edifici en qüestió
    	if(novaPeticio.equals("s")) {
	    	try {
	    		enviarCorreu.confirmacioPeticio(cod_peticio, null);	
	    	}catch(Exception e) {
	    		log.error(e.toString());
	    		novaPeticio = "em";
	    		log.error("Error enviant missatge de la petició " + cod_peticio);
	    	}
    	}
    	
    	
    	// Redirigm a la vista de nova petició
    	String urlToRedirect = serverProperties.getServlet().getContextPath() + "/formNai";
    	ModelAndView vista = new ModelAndView(new RedirectView(urlToRedirect),"nova",novaPeticio);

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
    	peticio.setMBEspaiServidorProf(formulariNaiAltaForm.getMBEspaiServidorProf());
    	peticio.setEspaiServidorEstSN(formulariNaiAltaForm.getEspaiServidorEstSN());
    	peticio.setMBEspaiServidorEst(formulariNaiAltaForm.getMBEspaiServidorEst());
    	if(formulariNaiAltaForm.getTrimEspaiDisc1SN() == null) {
    		peticio.setEspaiServidorTrimestre1SN("N");
    	}else {
    		peticio.setEspaiServidorTrimestre1SN(formulariNaiAltaForm.getTrimEspaiDisc1SN());
    	}
    	if(formulariNaiAltaForm.getTrimEspaiDisc2SN() == null) {
    		peticio.setEspaiServidorTrimestre2SN("N");
    	}else {
    		peticio.setEspaiServidorTrimestre2SN(formulariNaiAltaForm.getTrimEspaiDisc2SN());
    	}
    	if(formulariNaiAltaForm.getTrimEspaiDisc3SN() == null) {
    		peticio.setEspaiServidorTrimestre3SN("N");
    	}else {
    		peticio.setEspaiServidorTrimestre3SN(formulariNaiAltaForm.getTrimEspaiDisc3SN());
    	}
    	peticio.setObservacionsEspaiServidor(formulariNaiAltaForm.getObservacionsEspai());
    	
    	peticio.setNumAlumnesVDI(formulariNaiAltaForm.getNumAlumnesVDI());
    	if(formulariNaiAltaForm.getTrimVDI1SN() == null) {
    		peticio.setVDITrimestre1SN("N");
    	}else {
    		peticio.setVDITrimestre1SN(formulariNaiAltaForm.getTrimVDI1SN());
    	}
    	if(formulariNaiAltaForm.getTrimVDI2SN() == null) {
    		peticio.setVDITrimestre2SN("N");
    	}else {
    		peticio.setVDITrimestre2SN(formulariNaiAltaForm.getTrimVDI2SN());
    	}
    	if(formulariNaiAltaForm.getTrimVDI3SN() == null) {
    		peticio.setVDITrimestre3SN("N");
    	}else {
    		peticio.setVDITrimestre3SN(formulariNaiAltaForm.getTrimVDI3SN());
    	}
    	peticio.setNumAlumnesCluster(formulariNaiAltaForm.getNumAlumnesCluster());
    	if(formulariNaiAltaForm.getNumAlumnesCluster() != 0) {
    		peticio.setDataIniciCluster(formulariNaiAltaForm.getDataIniCluster());
    		peticio.setDataFiCluster(formulariNaiAltaForm.getDataFiCluster());
    		peticio.setDataFiServeiCluster(formulariNaiAltaForm.getDataFiServeiCluster());
    	}
    	if(formulariNaiAltaForm.getTrimCluster1SN() == null) {
    		peticio.setClusterTrimestre1SN("N");
    	}else {
    		peticio.setClusterTrimestre1SN(formulariNaiAltaForm.getTrimCluster1SN());
    	}
    	if(formulariNaiAltaForm.getTrimCluster2SN() == null) {
    		peticio.setClusterTrimestre2SN("N");
    	}else {
    		peticio.setClusterTrimestre2SN(formulariNaiAltaForm.getTrimCluster2SN());
    	}
    	if(formulariNaiAltaForm.getTrimCluster3SN() == null) {
    		peticio.setClusterTrimestre3SN("N");
    	}else {
    		peticio.setClusterTrimestre3SN(formulariNaiAltaForm.getTrimCluster3SN());
    	}
    	
    	// Guardem la petició i obtenim el seu cod_peticio
    	// per donar després d'alta la resta d'entitats
    	Integer cod_peticio = peticioService.guardarPeticio(peticio).getCodPeticio();
    	
    	return cod_peticio;
    }
    
    private void crearProgramaris(FormulariNaiAltaForm formulariNaiAltaForm, Integer cod_peticio) {
    	
    	for(Integer i=0 ; i<formulariNaiAltaForm.getLProgramari().size() ; i++) {
    		// Validem que el programari tingui nom
    		if(formulariNaiAltaForm.getLProgramari().get(i) != "") {
	    		Programari programari = new Programari();
	    		programari.setCodCurs(formulariNaiAltaForm.getCodCurs());
	    		programari.setCodPeticio(cod_peticio);
	    		programari.setDescProgramari(formulariNaiAltaForm.getLProgramari().get(i));
	    		programari.setTrimestre1SN(formulariNaiAltaForm.getLTrim().get(i).substring(0,1));
	    		programari.setTrimestre2SN(formulariNaiAltaForm.getLTrim().get(i).substring(1,2));
	    		programari.setTrimestre3SN(formulariNaiAltaForm.getLTrim().get(i).substring(2,3));
	    		
	    		// Guardem el programari i recuperem el cod_programari
	    		// per poder crrear els programariSistemaOperatius
	    		Integer cod_programari = programariRepository.save(programari).getCodProgramari();
       	
	    		//Ara creem els ProgramaraiSistemaOperatiu
	    		String[] sos = formulariNaiAltaForm.getLSOs().get(i).split("-");
	    		for(Integer j=0 ; j< sos.length ; j++) {
	    			crearProgramaraiSistemaOperatiu(cod_programari, Integer.valueOf(sos[j]));
	    		}
    		}
    	}
    }
    
    private void crearProgramaraiSistemaOperatiu(Integer cod_programari, Integer cod_sistema_operatiu_curs) {
    	
    	ProgramariSistemaOperatiu programariSistemaOperatiu = new ProgramariSistemaOperatiu();
    	programariSistemaOperatiu.setCodProgramari(cod_programari);
    	programariSistemaOperatiu.setCodSistemaOperatiuCurs(cod_sistema_operatiu_curs);
    	
    	// Guardem el programariSistemaOperatiu
    	programariSistemaOperatiuRepository.save(programariSistemaOperatiu);
    	
    	//Gson gsonObj = new Gson();
    	//log.info("    PROGRAMARI SO:");
    	//log.info(gsonObj.toJson(programariSistemaOperatiu));
    	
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
    		professor.setNis(Integer.valueOf(formulariNaiAltaForm.getLNisProfessor().get(0)));
    		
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
  		
    		// Guardem el professor
    		professorRepository.save(professor);

    	}else {
	
	    	for(Integer i=0 ; i<numProfessors ; i++) {
	    		Professor professor = new Professor();
	    		professor.setCodPeticio(cod_peticio);
	    		professor.setNis(Integer.valueOf(formulariNaiAltaForm.getLNisProfessor().get(i)));
    			professor.setNomComplet(formulariNaiAltaForm.getLNomProfessor().get(i));
    			professor.setTelefon(formulariNaiAltaForm.getLTelefonProfessor().get(i));
	    		professor.setDespatx(formulariNaiAltaForm.getLDespatxProfessor().get(i));
	    		professor.setCorreu(formulariNaiAltaForm.getLEmailProfessor().get(i));
	    		
	    		// Guardem el professor
	    		professorRepository.save(professor);

	    	}
    	}
    }
    
    private void eliminarEntitats(Integer codPeticio) {
    	
    	Peticio peticio = peticioService.cercarPeticioPerCodPeticio(codPeticio);
    	// Eliminem la petició
		peticioService.eliminarPeticio(peticio);
		
		// Eliminem els professors creats
		for(Professor professor : professorService.cercarProfessorPerCodPeticio(codPeticio)) {
			professorRepository.delete(professor);
		}
		
		// Eliminem els programaris, anirem guardant una llista amb els cod_programaris eliminats
		// que ens farà falta per a eliminar els ProgramariSistemaOperatiu
		List<Integer> lCodProgramaris = new ArrayList<Integer>();
		for (Programari programari : programariService.cercarProgramariPerCodPeticio(codPeticio)) {
			lCodProgramaris.add(programari.getCodProgramari());
			programariRepository.delete(programari);
		}
		
		// Eliminem els ProgramariSistemaOperatiu
		for(Integer codProgramari : lCodProgramaris) {
			for(ProgramariSistemaOperatiu progrSisOper : programariSistemaOperatiuiService.cercarProgramariSistemaOperatiuPerCodProgramari(codProgramari)) {
				programariSistemaOperatiuRepository.delete(progrSisOper);
			}
		}   	
    }
}