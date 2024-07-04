package edu.upf.nai.controller;
 
import java.time.LocalDate;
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
import edu.upf.nai.form.FiltreProgramariForm;
import edu.upf.nai.model.Curs;
import edu.upf.nai.model.Edifici;
import edu.upf.nai.model.Peticio;
import edu.upf.nai.model.Programari;
import edu.upf.nai.model.ProgramariSistemaOperatiu;
import edu.upf.nai.model.utils.PeticioLlistat;
import edu.upf.nai.model.utils.PeticioLlistatCluster;
import edu.upf.nai.model.utils.PeticioLlistatVDI;
import edu.upf.nai.model.utils.ProgramariLlistat;
import edu.upf.nai.service.interfaces.CursService;
import edu.upf.nai.service.interfaces.EdificiService;
import edu.upf.nai.service.interfaces.PeticioService;
import edu.upf.nai.service.interfaces.ProgramariService;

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
	
	@Autowired
	private PeticioService peticioService;	
	

    @GetMapping("/programari")
    public ModelAndView llistatProgramari() {
    	// La pantalla inicial del llistat de programari tindrà un selector
    	// de cursos i un d'edificis que s'han d'omplir amb les dades de la BD
    	
    	// Obtenim els cursos visibles
    	List<Curs> lCursos = cursService.getCursosVisiblesSn("S");
    	
    	// Obtenim els edificis visibles
    	List<Edifici> lEdificis = edificiService.getEdificisVisibles("S");
    	
		
    	ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_INICI.getView());
    	vista.addObject("titol","llistat.programari.titol");
    	vista.addObject("tipusLlistat","programari");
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
	
    @GetMapping("/espai-disc")
    public ModelAndView llistatEspaiDisc() {
    	// La pantalla inicial del llistat d'espai de disc tindrà un selector
    	// de cursos i un d'edificis que s'han d'omplir amb les dades de la BD
    	
    	// Obtenim els cursos visibles
    	List<Curs> lCursos = cursService.getCursosVisiblesSn("S");
    	
    	// Obtenim els edificis visibles
    	List<Edifici> lEdificis = edificiService.getEdificisVisibles("S");
    	
		
    	ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_INICI.getView());
    	vista.addObject("titol","llistat.espa.disc.titol");
    	vista.addObject("tipusLlistat","espai-disc");
    	vista.addObject("lCursos", lCursos);
    	vista.addObject("lEdificis", lEdificis);
    	// Passem l'entitat que ens serà útil pel modal d'edició
    	vista.addObject("entitat", "peticions");

        return vista;
    }

	@GetMapping("/espai-disc/filtrat")
    public ModelAndView llistatEspaiDiscFiltrat(FiltreProgramariForm filtreProgramariForm) {
		
		Integer codCurs = filtreProgramariForm.getCodCurs();
		Integer codEdifici = filtreProgramariForm.getCodEdifici() != 0 ? filtreProgramariForm.getCodEdifici() : null ;
		String trim1 = filtreProgramariForm.getTrim1();
		String trim2 = filtreProgramariForm.getTrim2();
		String trim3 = filtreProgramariForm.getTrim3();

		List<Peticio> lPeticio = new ArrayList<Peticio>();
		
		lPeticio = peticioService.filtrarPerCursEdificiTrimestres(codCurs, codEdifici, trim1, trim2, trim3);
	
		List<PeticioLlistat> lPeticioLlistat= new ArrayList<PeticioLlistat>();
		
		for(Peticio peticio : lPeticio) {
			
			Integer codPeticio = peticio.getCodPeticio();
			String codAssignatura = peticio.getCodAssignatura();
			String descAssignatura = peticio.getDescAssignatura();
			String descEdifici = peticio.getEdifici().getDescEdifici();
			Integer mBProf = peticio.getMBEspaiServidorProf();
			Integer mBEst = peticio.getMBEspaiServidorEst();
			String observacionsEspai = peticio.getObservacionsEspaiServidor();

			if(trim1.equals("S") && peticio.getEspaiServidorTrimestre1SN().equalsIgnoreCase("S")) {
				PeticioLlistat peticioLlistat = new PeticioLlistat(codPeticio, 1, codAssignatura, descAssignatura, descEdifici, mBProf, mBEst, observacionsEspai);
				lPeticioLlistat.add(peticioLlistat);
			}
			if(trim2.equals("S") && peticio.getEspaiServidorTrimestre2SN().equalsIgnoreCase("S")) {
				PeticioLlistat peticioLlistat = new PeticioLlistat(codPeticio, 2, codAssignatura, descAssignatura, descEdifici, mBProf, mBEst, observacionsEspai);
				lPeticioLlistat.add(peticioLlistat);
			}
			if(trim3.equals("S") && peticio.getEspaiServidorTrimestre3SN().equalsIgnoreCase("S")) {
				PeticioLlistat peticioLlistat = new PeticioLlistat(codPeticio, 3, codAssignatura, descAssignatura, descEdifici, mBProf, mBEst, observacionsEspai);
				lPeticioLlistat.add(peticioLlistat);
			}
		}
	
				
		ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_ESPAI_DISC_FILTRAT.getView());
    	vista.addObject("lPeticio", lPeticioLlistat);
    	// Passem la url del controller que farà falta per l'edició
    	vista.addObject("urlController", "/peticio");
    	// Passem el codEdifici per saber si hem de mostrat la columna Edific
    	vista.addObject("codEdifici", codEdifici);

    	return vista;
	}
	
    @GetMapping("/formularis")
    public ModelAndView llistatFormularis() {
    	// La pantalla inicial del llistat de formularis tindrà un selector
    	// de cursos i un d'edificis que s'han d'omplir amb les dades de la BD
    	
    	// Obtenim els cursos visibles
    	List<Curs> lCursos = cursService.getCursosVisiblesSn("S");
    	
    	// Obtenim els edificis visibles
    	List<Edifici> lEdificis = edificiService.getEdificisVisibles("S");
    	
		
    	ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_INICI.getView());
    	vista.addObject("titol","llistat.formularis.titol");
    	vista.addObject("tipusLlistat","formularis");
    	//( Passem l'acció per fer-la servir en el modal
    	vista.addObject("accio", "reenviar.correu");
    	vista.addObject("lCursos", lCursos);
    	vista.addObject("lEdificis", lEdificis);

        return vista;
    }
	@GetMapping("/formularis/filtrat")
    public ModelAndView llistatFormularisFiltrat(FiltreProgramariForm filtreProgramariForm) {
		
		Integer codCurs = filtreProgramariForm.getCodCurs();
		Integer codEdifici = filtreProgramariForm.getCodEdifici() != 0 ? filtreProgramariForm.getCodEdifici() : null ;


		List<Peticio> lPeticio = peticioService.filtrarPerCursEdifici(codCurs, codEdifici);
		
		ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_FORMULARIS_FILTRAT.getView());
    	vista.addObject("lPeticio", lPeticio);
    	// Passem la url del controller que farà falta per l'edició
    	vista.addObject("urlController", "/peticio");
    	// Passem el codEdifici per saber si hem de mostrat la columna Edific
    	vista.addObject("codEdifici", codEdifici);

    	return vista;
	}

    @GetMapping("/vdi")
    public ModelAndView llistatVDI() {
    	// La pantalla inicial del llistat de programari tindrà un selector
    	// de cursos i un d'edificis que s'han d'omplir amb les dades de la BD
    	
    	// Obtenim els cursos visibles
    	List<Curs> lCursos = cursService.getCursosVisiblesSn("S");
    	
    	// Obtenim els edificis visibles
    	List<Edifici> lEdificis = edificiService.getEdificisVisibles("S");
    	
		
    	ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_INICI.getView());
    	vista.addObject("titol","llistat.vdi.titol");
    	vista.addObject("tipusLlistat","vdi");
    	vista.addObject("lCursos", lCursos);
    	vista.addObject("lEdificis", lEdificis);

        return vista;
    }
    
	@GetMapping("/vdi/filtrat")
    public ModelAndView llistatVDIFiltrat(FiltreProgramariForm filtreProgramariForm) {
		
		Integer codCurs = filtreProgramariForm.getCodCurs();
		Integer codEdifici = filtreProgramariForm.getCodEdifici() != 0 ? filtreProgramariForm.getCodEdifici() : null ;
		String trim1 = filtreProgramariForm.getTrim1();
		String trim2 = filtreProgramariForm.getTrim2();
		String trim3 = filtreProgramariForm.getTrim3();

		List<Peticio> lPeticio = new ArrayList<Peticio>();
		
		lPeticio = peticioService.filtrarPerVDICursEdificiTrimestres(codCurs, codEdifici, trim1, trim2, trim3);
	
		List<PeticioLlistatVDI> lPeticioLlistatVDI= new ArrayList<PeticioLlistatVDI>();
		
		for(Peticio peticio : lPeticio) {
			
			Integer codPeticio = peticio.getCodPeticio();
			String codAssignatura = peticio.getCodAssignatura();
			String descAssignatura = peticio.getDescAssignatura();
			String descEdifici = peticio.getEdifici().getDescEdifici();
			Integer numAlumnes = peticio.getNumAlumnesVDI();

			if(trim1.equals("S") && peticio.getVDITrimestre1SN().equalsIgnoreCase("S")) {
				PeticioLlistatVDI peticioLlistatVDI = new PeticioLlistatVDI(codPeticio, 1, codAssignatura, descAssignatura, descEdifici, numAlumnes);
				lPeticioLlistatVDI.add(peticioLlistatVDI);
			}
			if(trim2.equals("S") && peticio.getVDITrimestre2SN().equalsIgnoreCase("S")) {
				PeticioLlistatVDI peticioLlistatVDI = new PeticioLlistatVDI(codPeticio, 2, codAssignatura, descAssignatura, descEdifici, numAlumnes);
				lPeticioLlistatVDI.add(peticioLlistatVDI);
			}
			if(trim3.equals("S") && peticio.getVDITrimestre3SN().equalsIgnoreCase("S")) {
				PeticioLlistatVDI peticioLlistatVDI = new PeticioLlistatVDI(codPeticio, 3, codAssignatura, descAssignatura, descEdifici, numAlumnes);
				lPeticioLlistatVDI.add(peticioLlistatVDI);
			}

		}
	
				
		ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_VDI_FILTRAT.getView());
    	vista.addObject("lPeticio", lPeticioLlistatVDI);
    	// Passem el codEdifici per saber si hem de mostrat la columna Edific
    	vista.addObject("codEdifici", codEdifici);

    	return vista;
	}

    @GetMapping("/cluster")
    public ModelAndView llistatCluster() {
    	// La pantalla inicial del llistat de programari tindrà un selector
    	// de cursos i un d'edificis que s'han d'omplir amb les dades de la BD
    	
    	// Obtenim els cursos visibles
    	List<Curs> lCursos = cursService.getCursosVisiblesSn("S");
    	
    	// Obtenim els edificis visibles
    	List<Edifici> lEdificis = edificiService.getEdificisVisibles("S");
    	
		
    	ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_INICI.getView());
    	vista.addObject("titol","llistat.cluster.titol");
    	vista.addObject("tipusLlistat","cluster");
    	vista.addObject("lCursos", lCursos);
    	vista.addObject("lEdificis", lEdificis);

        return vista;
    }

	@GetMapping("/cluster/filtrat")
    public ModelAndView llistatClusterFiltrat(FiltreProgramariForm filtreProgramariForm) {
		
		Integer codCurs = filtreProgramariForm.getCodCurs();
		Integer codEdifici = filtreProgramariForm.getCodEdifici() != 0 ? filtreProgramariForm.getCodEdifici() : null ;
		String trim1 = filtreProgramariForm.getTrim1();
		String trim2 = filtreProgramariForm.getTrim2();
		String trim3 = filtreProgramariForm.getTrim3();

		List<Peticio> lPeticio = new ArrayList<Peticio>();
		
		lPeticio = peticioService.filtrarPerClusterCursEdificiTrimestres(codCurs, codEdifici, trim1, trim2, trim3);
	
		List<PeticioLlistatCluster> lPeticioLlistatCluster= new ArrayList<PeticioLlistatCluster>();
		
		for(Peticio peticio : lPeticio) {
			
			Integer codPeticio = peticio.getCodPeticio();
			String codAssignatura = peticio.getCodAssignatura();
			String descAssignatura = peticio.getDescAssignatura();
			String descEdifici = peticio.getEdifici().getDescEdifici();
			Integer numAlumnes = peticio.getNumAlumnesCluster();
			LocalDate dataIniCluster = peticio.getDataIniciCluster();
			LocalDate dataFiCluster = peticio.getDataFiCluster();
			LocalDate dataFiServeiCluster = peticio.getDataFiServeiCluster();

			if(trim1.equals("S") && peticio.getClusterTrimestre1SN().equalsIgnoreCase("S")) {
				PeticioLlistatCluster peticioLlistatCluster = new PeticioLlistatCluster(codPeticio, 1, codAssignatura, descAssignatura, descEdifici, numAlumnes, dataIniCluster, dataFiCluster, dataFiServeiCluster);
				lPeticioLlistatCluster.add(peticioLlistatCluster);
			}
			if(trim2.equals("S") && peticio.getClusterTrimestre2SN().equalsIgnoreCase("S")) {
				PeticioLlistatCluster peticioLlistatCluster = new PeticioLlistatCluster(codPeticio, 2, codAssignatura, descAssignatura, descEdifici, numAlumnes, dataIniCluster, dataFiCluster, dataFiServeiCluster);
				lPeticioLlistatCluster.add(peticioLlistatCluster);
			}
			if(trim3.equals("S") && peticio.getClusterTrimestre3SN().equalsIgnoreCase("S")) {
				PeticioLlistatCluster peticioLlistatCluster = new PeticioLlistatCluster(codPeticio, 3, codAssignatura, descAssignatura, descEdifici, numAlumnes, dataIniCluster, dataFiCluster, dataFiServeiCluster);
				lPeticioLlistatCluster.add(peticioLlistatCluster);
			}

		}
	
				
		ModelAndView vista = new ModelAndView(LlistatEnum.LLISTAT_CLUSTER_FILTRAT.getView());
    	vista.addObject("lPeticio", lPeticioLlistatCluster);
    	// Passem el codEdifici per saber si hem de mostrat la columna Edific
    	vista.addObject("codEdifici", codEdifici);

    	return vista;
	}
	
}