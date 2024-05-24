package edu.upf.nai.controller;
 
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.CursEnum;
import edu.upf.nai.enums.MantenimentEnum;
import edu.upf.nai.enums.UtilsEnum;
import edu.upf.nai.form.CursForm;
import edu.upf.nai.model.Curs;
import edu.upf.nai.model.SistemaOperatiu;
import edu.upf.nai.model.SistemaOperatiuCurs;
import edu.upf.nai.service.interfaces.CursService;
import edu.upf.nai.service.interfaces.PeticioService;
import edu.upf.nai.service.interfaces.ProgramariSistemaOperatiuService;
import edu.upf.nai.service.interfaces.SistemaOperatiuCursService;
import edu.upf.nai.service.interfaces.SistemaOperatiuService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/mantCursos"})
public class MantenimentCursosController {
/*    
	@Value("#{messageProperties['error.curs.ja.existent']}")
	String errorAnyAcademic;
*/	
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private CursService cursService;

	@Autowired
	private SistemaOperatiuService sistemaOperatiuService;

	@Autowired
	private SistemaOperatiuCursService sistemaOperatiuCursService;

	@Autowired
	private ProgramariSistemaOperatiuService programariSistemaOperatiuService;
	
	@Autowired
	private PeticioService peticioService;
	
	@Autowired
	private MessageSource messageSource;
	
    @GetMapping()
    public ModelAndView inici() {
		
		// Obtenim els usuaris
    	List<Curs> llistaCursos = cursService.cercaTots();
    	// Passem el id els curs per defecte que ens serà útil quan "repintem" la data table.   	
    	Integer codCursDefecte = cursService.getCursDefecteSn("S").getCodCurs();
    	
    	ModelAndView vista = new ModelAndView(MantenimentEnum.MANTENIMENT_INICI.getView());
    	vista.addObject("llistaCursos",llistaCursos);
    	vista.addObject("entitat", "cursos");
    	vista.addObject("entitatTable", "cursosTable");
    	vista.addObject("entitatForm", "cursosForm");
    	vista.addObject("urlController", "/mantCursos");
    	vista.addObject("codCursDefecte",codCursDefecte);
    	
    	return vista;
     }

    @GetMapping("/obtenir/{id}")
    public ModelAndView obtenirCurs(@PathVariable Integer id) {

    	CursForm cursForm = new CursForm();
    	if (id.equals(0)) { // Alta de curs
    		cursForm.setCodCurs(id);
    		cursForm.setAnyAcademic(null);
    		cursForm.setCursAcademic("");
    		cursForm.setCursDefecteSN("N");
    		cursForm.setVisibleSN("N");
    	}else { // Edició d'usuari
    		Curs curs = cursService.cercarCursPerCodCurs(id);
    		cursForm.setCodCurs(id);
    		cursForm.setAnyAcademic(curs.getAnyAcademic());
    		cursForm.setCursAcademic(curs.getCursAcademic());
    		cursForm.setCursDefecteSN(curs.getCursDefecteSn());
    		cursForm.setVisibleSN(curs.getVisibleSn());
    		cursForm.setLCodSistemaOperatiu(sistemaOperatiuCursService.cercarCodSistemaOperatiuPerCodCurs(id));
    	}
    	// Obtenim els sistemes operatius
    	List<SistemaOperatiu> lSistemaOperatiu = sistemaOperatiuService.cercaTots();
    	
    	ModelAndView vista = new ModelAndView(CursEnum.CURS_FORM.getView());
    	vista.addObject("urlController", "/mantCursos");
    	vista.addObject("lSistemaOperatiu", lSistemaOperatiu);
    	vista.addObject("cursForm",cursForm);
    	
    	return vista;
    }
    
    @Transactional
    @PostMapping("/editar/{id}")
    public ModelAndView editarCurs(@PathVariable Integer id, @Valid CursForm cursForm, BindingResult bindingResult, Locale locale) {
    	// Hem de controlar que només hi hagi un curs per defecte
    	// El curs per defecte ha de ser visible
    	

        // ===== Validacions tant per alta com per modificació =====

    	// Validem que el curs no existeixi en una alta o en una modificació
        if((cursService.cercarCursPerAnyAcademic(cursForm.getAnyAcademic()) != null)
        	&& (id.equals(0) || !cursService.cercarCursPerCodCurs(id).getAnyAcademic().equals(cursForm.getAnyAcademic()))){
    		String errorAnyAcademic = messageSource.getMessage("error.curs.ja.existent",new Object[]{cursForm.getAnyAcademic()},locale);
    		bindingResult.addError(new FieldError("formEditarCurs","anyAcademic",errorAnyAcademic));
        }
        
        // Validem el format del curs acadèmic
        
    	// Validem si s'ha marcat per defecte i llavors exigim que sigui visible
    	if (cursForm.getCursDefecteSN().equals("S") && cursForm.getVisibleSN().equals("N")) {
    		String errorCursVisible = messageSource.getMessage("error.curs.defecte.visible",new Object[]{},locale);
    		bindingResult.addError(new FieldError("formEditarCurs","visibleSN",errorCursVisible));
    	}
    	
        // ===== FI validacions tant per alta com per modificació =====
    	
    	// ===== Validacions només per modificació de curs =====
        if (!id.equals(0)){
        	Curs cursActual = cursService.cercarCursPerCodCurs(id);
        	
        	// Validem que si el curs era el per defecte, no se li pot posar que NO
        	if (cursActual.getCursDefecteSn().equals("S") && cursForm.getCursDefecteSN().equals("N")) {
        		String errorCursDefeceSN = messageSource.getMessage("error.curs.ha.d.haver.curs.defecte",new Object[]{},locale);
        		bindingResult.addError(new FieldError("formEditarCurs","cursDefecteSN",errorCursDefeceSN));
        	}
        	
        	// Validem els sistemes operatius
        	if (cursForm.getLCodSistemaOperatiu()!= null) {
        		// Mirem si s'ha tret algun sistema operatiu que abans estava assignat al curs
        		// En cas d'haver-se desmarcat algun, mirem si tenia associat algun programariSistemaOperatiu
        		// En cas afirmatiu no el podrem desassignar i informem de l'error
        		
        		for(SistemaOperatiuCurs sistemaOperatiuCursActual : cursActual.getLSistemaOperatiuCurs()) {
    				if(!cursForm.getLCodSistemaOperatiu().contains(sistemaOperatiuCursActual.getCodSistemaOperatiu())){
    					if(programariSistemaOperatiuService.countPerCodSistemaOperatiuCurs(sistemaOperatiuCursActual.getCodSistemaOperatiuCurs())!= 0) {
    						String errorSistemaOperatiuCurs = messageSource.getMessage("error.curs.sistema.operatiu.no.es.pot.desasignar",new Object[]{sistemaOperatiuCursActual.getSistemaOperatiu().getDescSistemaOperatiu()},locale);
    						bindingResult.addError(new FieldError("formEditarCurs","lCodSistemaOperatiu",errorSistemaOperatiuCurs));
    					}
					}
        		}
        	}
        }
    	// ===== FI Validacions només per modificació de curs =====
        
        if (bindingResult.hasErrors()){
        	List<SistemaOperatiu> lSistemaOperatiu = sistemaOperatiuService.cercaTots();
    		ModelAndView vista = new ModelAndView(CursEnum.CURS_FORM.getView());
        	vista.addObject("urlController", "/mantCursos");
        	vista.addObject("lSistemaOperatiu", lSistemaOperatiu);
        	vista.addObject("cursForm",cursForm);
        	return vista;
        }else {
        	// Recuperem el curs per defecte actual per si hem de modificar-lo
        	Curs cursDefecteActual = cursService.getCursDefecteSn("S");
        	Boolean cursDefecteCanviat = false;

        	Curs curs;
        	if (id.equals(0)){// Alta de curs
        		curs = new Curs();
            }else { // Modificació curs
            	curs = cursService.cercarCursPerCodCurs(id);
            }
        	
        	curs.setAnyAcademic(cursForm.getAnyAcademic());
        	curs.setCursAcademic(cursForm.getCursAcademic());
        	curs.setCursDefecteSn(cursForm.getCursDefecteSN());
        	curs.setVisibleSn(cursForm.getVisibleSN());
        	Integer codCurs = cursService.guardarCurs(curs).getCodCurs();
        	
        	// Ara que hem creat el curs ens toca crear els SistemaOperatiuCurs que correspongui
        	if (id.equals(0)){// Alta de curs
        		// Si el nou curs és el per defecte, al que ho era abans li traiem
        		if (curs.getCursDefecteSn().equals("S")) {
        			cursDefecteActual.setCursDefecteSn("N");
        			cursService.guardarCurs(cursDefecteActual);
        			cursDefecteCanviat = true;
        		}
        		try {
	        		for(Integer codSistemaOperatiu : cursForm.getLCodSistemaOperatiu()) {
	        			SistemaOperatiuCurs sistemaOperatiuCurs = new SistemaOperatiuCurs();
	        			sistemaOperatiuCurs.setCodCurs(codCurs);
	        			sistemaOperatiuCurs.setCodSistemaOperatiu(codSistemaOperatiu);
	        			sistemaOperatiuCursService.guardar(sistemaOperatiuCurs);
	        		}
        		}catch(Exception e) {// Si falla la creació dels Sistemes Operatiu Curs
        			// Hem d'esborrar el curs
        			cursService.eliminarCurs(curs);
        			// Hem d'esborrar els possibles Sistemes Operatius Curs creats
        			for (SistemaOperatiuCurs sisOpCurs : sistemaOperatiuCursService.cercarSistemaOperatiuCursPerCodCurs(codCurs)) {
        				sistemaOperatiuCursService.eliminar(sisOpCurs);
        			}
        			// Si el curs per defecte havia canviat, hem de tornar a posar el que era abans
        			if(cursDefecteActual.getCursDefecteSn().equals("N")) {
        				cursDefecteActual.setCursDefecteSn("S");
            			cursService.guardarCurs(cursDefecteActual);
            			cursDefecteCanviat = false;
        			}
        			// Pasem un curs null a la vista ja que no s'ha pogut crear
        			curs = null;
        		}
        	}else { // Modificació curs
        		// Mirem els sistemes operatius que s'han afegit i els donem d'alta
        		for (Integer codSisOperCurs : cursForm.getLCodSistemaOperatiu()) {
        			if(sistemaOperatiuCursService.cercarSistemaOperatiuCursPerCodSistemaOperatiuICodCurs(codSisOperCurs, curs.getCodCurs()) == null){
        				SistemaOperatiuCurs sistemaOperatiuCurs = new SistemaOperatiuCurs();
	        			sistemaOperatiuCurs.setCodCurs(curs.getCodCurs());
	        			sistemaOperatiuCurs.setCodSistemaOperatiu(codSisOperCurs);
	        			sistemaOperatiuCursService.guardar(sistemaOperatiuCurs);
        			}
        		}
        		
        		// Mirem els que s'han tret i els eliminem (recordem que ja hem validat abans
        		// que no deixem desmarcar sistemes operatius que tenen programari associat)
        		for(SistemaOperatiuCurs sistemaOperatiuCursActual : curs.getLSistemaOperatiuCurs()) {
        			if(!cursForm.getLCodSistemaOperatiu().contains(sistemaOperatiuCursActual.getCodSistemaOperatiu())){
        				// Eliminem el SistemaCursOperatiuActual
        				sistemaOperatiuCursService.eliminar(sistemaOperatiuCursActual);
        			}
        		}
        		// Si el curs que acabem de modificar ara serà el per defecte, al que ho era abans li traiem
        		// A no serque sigui ell mateix
        		if (curs.getCursDefecteSn().equals("S")) {
        			if (!cursDefecteActual.getCodCurs().equals(id)) {
        				cursDefecteActual.setCursDefecteSn("N");
        				cursService.guardarCurs(cursDefecteActual);
        				cursDefecteCanviat = true;
        			}
        		}
        	}


        	// Hem de passar els sistemes operatius cursos a banda ja que encarano està fet el binding
        	List<SistemaOperatiuCurs> lSistemaOperatiuCurs = sistemaOperatiuCursService.cercarSistemaOperatiuCursPerCodCurs(curs.getCodCurs());
        	List<String> lNomsSistemaOperatiuCurs = new ArrayList<>();
        	for (SistemaOperatiuCurs sisOpCurs : lSistemaOperatiuCurs) {
        		lNomsSistemaOperatiuCurs.add(sistemaOperatiuService.cercarSistemaOperatiuPerCodSistemaOperatiu(sisOpCurs.getCodSistemaOperatiu()).getDescSistemaOperatiu());
        	}

	        ModelAndView vista = new ModelAndView(CursEnum.CURS_FILA.getView());
	    	vista.addObject("urlController", "/mantCursos");
	    	vista.addObject("lNomsSistemaOperatiuCurs", lNomsSistemaOperatiuCurs);
	    	vista.addObject("curs",curs);
	    	
	    	if(cursDefecteCanviat) {
	        	// Passem el id els curs per defecte que ens serà útil quan "repintem" la data table.   	
	        	Integer codCursDefecte = cursService.getCursDefecteSn("S").getCodCurs();
	    		vista.addObject("codCursDefecte", codCursDefecte);
	    	}else {
	    		vista.addObject("codCursDefecte",0);
	    	}
	    	
	    	return vista;
        }
	}
    
    
    @DeleteMapping("/eliminar/{id}")
    @ResponseStatus(value = HttpStatus.OK)
    public ModelAndView eliminarCurs(@PathVariable Integer id) {
    	// Primer hem de fer unes validacions abans d'eliminar
   	
    	ModelAndView vista = new ModelAndView(UtilsEnum.MISSATGE_INFORMATIU.getView());
    	
    	// Hem de validar que el curs no sigui el per defecte
    	Curs curs = cursService.cercarCursPerCodCurs(id);
    	if(curs.getCursDefecteSn().equals("S")) {
    		vista.addObject("missatge","manteniment.error.cursos.eliminar.defecte");
    		return vista;
    	}

    	// Hem de validar que no h hi hagi peticions fetes pel curs seleccionat
    	if(!peticioService.countPerCodCurs(id).equals(0)) {
    		vista.addObject("missatge","manteniment.error.cursos.eliminar.so.associats");
    		return vista;
    	}
    	
    	// Si hem arribat aquí és que podem eliminar
    	// Lavors eliminem els SistemaOperatiuCurs i el Curs
		for (SistemaOperatiuCurs sOpCurs : curs.getLSistemaOperatiuCurs()) {
			sistemaOperatiuCursService.eliminar(sOpCurs);
		}
		cursService.eliminarCurs(curs);
    	
		// Retornem la vista amb el missatge null
    	vista.addObject("missatge", null);
		return vista;
/*    	
    	// Hem d'eliminar també els SistemaOperatiuCurs associats
    	// però si tenen ProgramariSistemaOperatiu associat no podrem
    	// eliminar ni els SistemesOperatiusCurs ni el curs
    	for (SistemaOperatiuCurs sOpCurs : curs.getLSistemaOperatiuCurs()) {
    		if (!programariSistemaOperatiuService.countPerCodSistemaOperatiuCurs(sOpCurs.getCodSistemaOperatiuCurs()).equals(0)) {
    			esPotEliminar = false;
    			break;
    		}
    	}
    	
    	if (esPotEliminar) {
    		// eliminem SistemaOperatiCurs i Curs
    		for (SistemaOperatiuCurs sOpCurs : curs.getLSistemaOperatiuCurs()) {
    			log.info("Eliminem Sisopercurs: " + sOpCurs.getCodSistemaOperatiuCurs());
    			sistemaOperatiuCursService.eliminar(sOpCurs);
    		}
    		log.info("Eliminem Curs: " + curs.getCodCurs());
    		cursService.eliminarCurs(curs);
    	}

*/		
    }      	
	
}