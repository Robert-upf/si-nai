package edu.upf.nai.controller;
 
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.LlistatEnum;
import edu.upf.nai.form.FiltreProgramariForm;
import edu.upf.nai.model.Curs;
import edu.upf.nai.model.Edifici;
import edu.upf.nai.model.Programari;
import edu.upf.nai.model.ProgramariSistemaOperatiu;
import edu.upf.nai.model.utils.ProgramariLlistat;
import edu.upf.nai.service.interfaces.CursService;
import edu.upf.nai.service.interfaces.EdificiService;
import edu.upf.nai.service.interfaces.ProgramariService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/llistat"})
public class LlistatController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private CursService cursService;
	
	@Autowired
	private EdificiService edificiService;
	
	@Autowired
	private ProgramariService programariService;
	
    @GetMapping()
    public ModelAndView inici() {
    	
    	log.info("Control·lador Llistat");
    	
        return new ModelAndView("llistat");
 
    }
	
    @GetMapping("/programari")
    public ModelAndView llistatProgramari() {
    	// La pantalla inicial del llistat de programari tindrà un selector
    	// de cursos i un d'edificis que s'han d'omplir amb les dades de la BD
    	
    	// Obtenim els cursos visibles
    	List<Curs> lCursos = cursService.getCursosVisiblesSn("S");
    	
    	// Obtenim els edificis visibles
    	List<Edifici> lEdificis = edificiService.getEdificisVisibles("S");
    	
		
    	ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_PROGRAMARI_INICI.getView());
    	vista.addObject("lCursos", lCursos);
    	vista.addObject("lEdificis", lEdificis);

        return vista;
    }
    
	@GetMapping("/programari/filtrat")
    public ModelAndView llistatProgramariFiltrat(FiltreProgramariForm filtreProgramariForm) {
		
		Integer codCurs = filtreProgramariForm.getCodCurs();
		Integer codEdifici = filtreProgramariForm.getCodEdifici() != 0 ? filtreProgramariForm.getCodEdifici() : null ;
		String trim1 = filtreProgramariForm.getTrim1();
		String trim2 = filtreProgramariForm.getTrim2();
		String trim3 = filtreProgramariForm.getTrim3();

		List<Programari> lProgramari = new ArrayList<Programari>();
		
		lProgramari = programariService.filtrarPerCursEdificiTrimestres(codCurs, codEdifici, trim1, trim2, trim3);
	
		List<ProgramariLlistat> lProgramariLlistat= new ArrayList<ProgramariLlistat>();
		
		for(Programari programari : lProgramari) {
				Integer codProgramari = programari.getCodProgramari();
				String descProgramari = programari.getDescProgramari();
				String descEdifici = programari.getPeticio().getEdifici().getDescEdifici();
				Integer codPeticio = programari.getCodPeticio();
				String observacionsPeticio = programari.getPeticio().getObservacionsProgramari();
				for(ProgramariSistemaOperatiu progSO : programari.getLProgramariSistemaOperatiu()) {
					String descSistemaOperatiu = progSO.getSistemaOperatiuCurs().getSistemaOperatiu().getDescSistemaOperatiu();

					if(trim1.equals("S") && programari.getTrimestre1SN().equalsIgnoreCase("S")) {
						ProgramariLlistat programariLlistat = new ProgramariLlistat(codProgramari, 1, descProgramari, descSistemaOperatiu, descEdifici, codPeticio, observacionsPeticio);
						lProgramariLlistat.add(programariLlistat);
					}
					if(trim2.equals("S") && programari.getTrimestre2SN().equalsIgnoreCase("S")) {
						ProgramariLlistat programariLlistat = new ProgramariLlistat(codProgramari, 2, descProgramari, descSistemaOperatiu, descEdifici, codPeticio, observacionsPeticio);
						lProgramariLlistat.add(programariLlistat);
					}
					if(trim3.equals("S") && programari.getTrimestre3SN().equalsIgnoreCase("S")) {
						ProgramariLlistat programariLlistat = new ProgramariLlistat(codProgramari, 3, descProgramari, descSistemaOperatiu, descEdifici, codPeticio, observacionsPeticio);
						lProgramariLlistat.add(programariLlistat);
					}
				}
		}
				
		ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_PROGRAMARI_FILTRAT.getView());
    	vista.addObject("lProgramari", lProgramariLlistat);
    	// Passem el codEdifici per saber si hem de mostrat la columna Edific
    	vista.addObject("codEdifici", codEdifici);

    	return vista;
	}
	
}