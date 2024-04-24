package edu.upf.nai.controller;
 
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.LlistatEnum;
import edu.upf.nai.model.Curs;
import edu.upf.nai.model.Programari;
import edu.upf.nai.model.ProgramariSistemaOperatiu;
import edu.upf.nai.model.utils.ProgramariLlistat;
import edu.upf.nai.service.interfaces.CursService;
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
	private ProgramariService programariService;
	
    @GetMapping()
    public ModelAndView inici() {
    	
    	log.info("Control·lador Llistat");
    	
        return new ModelAndView("llistat");
 
    }
	
	@GetMapping("/programari")
    public ModelAndView llistatProgramari() {
		
		// Per defecte retornem el programari del curs actual
		// Així que busquem el curs actual
		Curs cursDefecte = cursService.getCursDefecteSn("S");
		log.info("CURS PER DEFECTE: " + cursDefecte.getCodCurs());
		List<Programari> lProgramari = programariService.cercarProgramariPerCodCurs(cursDefecte.getCodCurs());
		
		List<ProgramariLlistat> lProgramariLlistat= new ArrayList<ProgramariLlistat>();
		
		for(Programari programari : lProgramari) {
			ProgramariLlistat programariLlistat = new ProgramariLlistat();
			
			programariLlistat.setCodProgramari(programari.getCodProgramari());
			programariLlistat.setDescProgramari(programari.getDescProgramari());
			programariLlistat.setCodPeticio(programari.getCodPeticio());
			programariLlistat.setObservacionsPeticio(programari.getPeticio().getObservacionsProgramari());
			
			for(ProgramariSistemaOperatiu progSO : programari.getLProgramariSistemaOperatiu()) {
				programariLlistat.setDescSistemaOperatiu(progSO.getSistemaOperatiuCurs().getSistemaOperatiu().getDescSistemaOperatiu());
				if(programari.getTrimestre1SN().equalsIgnoreCase("S")) {
					programariLlistat.setTrimestre(1);
					lProgramariLlistat.add(programariLlistat);
				}
				if(programari.getTrimestre2SN().equalsIgnoreCase("S")) {
					programariLlistat.setTrimestre(2);
					lProgramariLlistat.add(programariLlistat);
				}
				if(programari.getTrimestre3SN().equalsIgnoreCase("S")) {
					programariLlistat.setTrimestre(3);
					lProgramariLlistat.add(programariLlistat);
				}
			}
		}
				
		ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_PROGRAMARI.getView());
    	vista.addObject("lProgramari", lProgramariLlistat);
    	

        return vista;
 		
	}
}