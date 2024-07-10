package edu.upf.nai.controller;



import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServerOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import edu.upf.nai.model.Curs;
import edu.upf.nai.model.Edifici;
import edu.upf.nai.model.Peticio;
import edu.upf.nai.model.Professor;
import edu.upf.nai.model.Programari;
import edu.upf.nai.model.ProgramariSistemaOperatiu;
import edu.upf.nai.model.SistemaOperatiuCurs;
import edu.upf.nai.model.utils.EmailBody;
import edu.upf.nai.properties.ApiUrlsProperties;
import edu.upf.nai.properties.CorreuProperties;
import edu.upf.nai.properties.OAuthProperties;
import edu.upf.nai.security.UserDetailsImpl;
import edu.upf.nai.service.interfaces.CursService;
import edu.upf.nai.service.interfaces.EdificiService;
import edu.upf.nai.service.interfaces.PeticioService;
import edu.upf.nai.service.interfaces.ProfessorService;
import edu.upf.nai.service.interfaces.ProgramariService;
import edu.upf.nai.service.interfaces.ProgramariSistemaOperatiuService;
import edu.upf.nai.service.interfaces.SistemaOperatiuCursService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(path = "/enviarCorreu")
public class EnviarCorreuController {
	
	@Autowired
	private ApiUrlsProperties apiUrlsProperties;
	
	@Autowired
	private OAuthProperties oauthProperties;
	
	@Autowired
	WebClient webClient;
	
	@Autowired
	PeticioService peticioService;
	
	@Autowired
	CorreuProperties correuProperties;

	@Autowired
	ProfessorService professorService;
	
	@Autowired
	CursService cursService;
	
	@Autowired
	EdificiService edificiService;

	@Autowired
	ProgramariService programariService;

	@Autowired
	ProgramariSistemaOperatiuService programariSistemaOperatiuService;
	
	@Autowired
	SistemaOperatiuCursService sistemaOperatiuCursService;
	
	@Autowired
	private Environment environment;
	
	@PostMapping("/confirmacioPeticio/{id}")
    @ResponseStatus(value = HttpStatus.OK)
	public void confirmacioPeticio(@PathVariable Integer id, List<String> lCorreusElectronics) {
		Peticio peticio = peticioService.cercarPeticioPerCodPeticio(id);
		
		// Si venim de l'alta del formulari. Les relacions encara són null
		// Per això les obtenim sense "navegar" des de la petició 
		List<Professor> lProfPet = professorService.cercarProfessorPerCodPeticio(id);
		List<Programari> lProgramari = programariService.cercarProgramariPerCodPeticio(id);
		Curs cursPeticio = cursService.cercarCursPerCodCurs(peticio.getCodCurs());
		Edifici edificiPeticio = edificiService.cercarEdificiPerCod(peticio.getCodEdifici());
	

		EmailBody body = new EmailBody();
		
		body.setSource(correuProperties.getSource());
		body.setDetailType(correuProperties.getDetailType());
		
		// L'adreça d'enviament i de replay és la de l'edifici a on s'imparteix l'assignatura		
		body.setSender(edificiPeticio.getCorreu());
		
//		List<String> lcorreusReplay = new ArrayList<String>();
//		lcorreusReplay.add(edificiPeticio.getCorreu());
//		body.setReplyToAddresses(lcorreusReplay);

		// Preparem la llista de destinataris
		if(lCorreusElectronics == null) {
			// Estem enviant la confirmació directament en omplir el formulari
		
			List<String> lcorreusProfessors = new ArrayList<String>();
	
			// El correu s'envia a la persona que ha omplert el formulari
			// Serà la persona que faci login a l'aplicació
	        // Obtenim usuari logat (nom i nis)
			 
	        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	        UserDetailsImpl usuariLogat = (UserDetailsImpl) auth.getPrincipal();
			lcorreusProfessors.add(usuariLogat.getCorreu());

			// També s'ha d'enviar a l'edifici només si estem en PRO
			if(this.environment.getActiveProfiles().length > 0) {
				String entorn = environment.getActiveProfiles()[0];
				log.warn("ENTORN enviament correu: " + entorn);
				if (entorn.equals("PRO")) {
					log.warn("Afegim com a destinatari l'edifici");
				}
			}
			
			// Enviem el missatge a tots els professors responsables
			// Si qui està omplint el formulari és un dels professors responsables
			// no passa res si el tornem a afegir. Només s'envia un correu.

			for (Professor professor : lProfPet) {
				lcorreusProfessors.add(professor.getCorreu());
			}	
		
	
			body.setToAddresses(lcorreusProfessors);
		}else {
			body.setToAddresses(lCorreusElectronics);
		}

		
		body.setTemplate(correuProperties.getTemplateConfirmacioPeticio());

		// Preparem les variables que passarem a la plantilla de correu d'AWS
		String cod_peticio = Integer.toString(peticio.getCodPeticio());
		String curs = cursPeticio.getCursAcademic();
		String assignatura = "<b>Codi: </b>" + peticio.getCodAssignatura() + "<br/>" +
							 "<b>Nom: </b>" + peticio.getDescAssignatura() + "<br/>" +
							 "<b>Centre: </b>" + peticio.getDescCentre() + "<br/>" +
							 "<b>Estudi: </b>" + peticio.getDescEstudi() + "<br/>" +
							 "<b>Edifici: </b>" + edificiPeticio.getDescEdifici();
		
		String professors = "";
		for (Professor professor : lProfPet) {
			professors += professor.getNomComplet() + " (" + professor.getNis() + ") - " + professor.getCorreu() + " - Despatx: " + professor.getDespatx() + " - Telèfon: " + professor.getTelefon() + "<br/>";
		}

		String programari = "";
		if (lProgramari.size() == 0) {
			programari += "<b>No s'ha demanat cap programari</b>";
		}else {
			for (Programari p : lProgramari) {
				programari += "<b>" + p.getDescProgramari() + "</b><br/><i>&nbsp;&nbsp;&nbsp;Trimestres: </i>"; 
				programari += p.getTrimestre1SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>1</span>&nbsp;" : "";
				programari += p.getTrimestre2SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>2</span>&nbsp;" : "";
				programari += p.getTrimestre3SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>3</span>&nbsp;" : "";
				
				programari += "<br/><i>&nbsp;&nbsp;&nbsp;Sistemes operatius: </i>";
				List<ProgramariSistemaOperatiu> lProgSO = programariSistemaOperatiuService.cercarProgramariSistemaOperatiuPerCodProgramari(p.getCodProgramari());
				for(ProgramariSistemaOperatiu pSO : lProgSO) {
					SistemaOperatiuCurs sOCurs = sistemaOperatiuCursService.cercarSistemaOperatiuCursPerCodSistemaOperatiuCurs(pSO.getCodSistemaOperatiuCurs());
					programari += "<span style='background-color: rgba(0, 0, 0, 0.1)'>" + sOCurs.getSistemaOperatiu().getDescSistemaOperatiu() + "</span>&nbsp;&nbsp;";
				}
				
				programari += "<br/>";
				
			}
			programari += "<br/><i>Observacions:</i>&nbsp;" + (!peticio.getObservacionsProgramari().equals("")? peticio.getObservacionsProgramari() : "No s'ha fet cap observació del programari.<br/>");
		}

		String espai = "";
		espai += "<b>Espai de disc pel professor: </b> " + (peticio.getEspaiServidorProfSN().equals("S")? peticio.getMBEspaiServidorProf() + "MB<br/>" : "</b> No s'ha demanat.<br/>"); 
		espai += "<b>Espai de disc pels estudiants: </b> " + (peticio.getEspaiServidorEstSN().equals("S")? peticio.getMBEspaiServidorEst() + "MB<br/>" : "</b> No s'ha demanat.<br/>");
		
		if(peticio.getEspaiServidorProfSN().equals("S") || peticio.getEspaiServidorEstSN().equals("S")){
			espai += "<i>Trimestres: </i>";
			espai += peticio.getEspaiServidorTrimestre1SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>1</span>&nbsp;" : "";
			espai += peticio.getEspaiServidorTrimestre2SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>2</span>&nbsp;" : "";
			espai += peticio.getEspaiServidorTrimestre3SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>3</span>&nbsp;" : "";
		}
		espai+= "<br/><i>Observacions:</i>&nbsp;" + (!peticio.getObservacionsEspaiServidor().equals("")? peticio.getObservacionsEspaiServidor() : "No s'ha fet cap observació de l'espai de disc.<br/>");
		
		String vDIICluster = "";
		if(edificiPeticio.getMostrarVDIIClusterSN().equals("S") || peticio.getNumAlumnesVDI() != 0 || peticio.getNumAlumnesCluster() != 0 ) {
			vDIICluster += "<h2>DVI</h2>";
			
			if (peticio.getNumAlumnesVDI() == 0){
				vDIICluster += "<b>No s'ha demanat cap requeriment de VDI</b>";
			}else {
				vDIICluster += "<b>Nombre d'alumnes simultanis (màxim): </b> " + peticio.getNumAlumnesVDI() + "<br>"; 
				vDIICluster += "<i>Trimestres: </i>";
				vDIICluster += peticio.getVDITrimestre1SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>1</span>&nbsp;" : "";
				vDIICluster += peticio.getVDITrimestre2SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>2</span>&nbsp;" : "";
				vDIICluster += peticio.getVDITrimestre3SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>3</span>&nbsp;" : "";
			}
			
			vDIICluster += "<h2>CLÚSTER</h2>";
			if (peticio.getNumAlumnesCluster() == 0){
				vDIICluster += "<b>No s'ha demanat cap requeriment de Clúster</b>";
			}else {
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
				vDIICluster += "<b>Nombre d'alumnes simultanis (màxim): </b> " + peticio.getNumAlumnesCluster() + "<br>";
				vDIICluster += "<b>Data d'inici tasaques supercomputador: </b> " + peticio.getDataIniciCluster().format(formatter) + "<br>";
				vDIICluster += "<b>Data de finalització tasaques supercomputador: </b> " + peticio.getDataFiCluster().format(formatter) + "<br>";
				vDIICluster += "<b>Data de finalització del servei: </b> " + peticio.getDataFiServeiCluster().format(formatter) + "<br>";
				vDIICluster += "<i>Trimestres: </i>";
				vDIICluster += peticio.getClusterTrimestre1SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>1</span>&nbsp;" : "";
				vDIICluster += peticio.getClusterTrimestre2SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>2</span>&nbsp;" : "";
				vDIICluster += peticio.getClusterTrimestre3SN().equals("S")? "&nbsp;<span style='background-color: rgba(0, 0, 0, 0.1)'>3</span>&nbsp;" : "";				
			}
		}
		
		Map<String, String> values = new HashMap<String, String>();
		values.put("cod_peticio",cod_peticio);
		values.put("curs",curs);
		values.put("assignatura",assignatura);
		values.put("professors",professors);
		values.put("programari",programari);
		values.put("espai",espai);
		values.put("VDIICluster",vDIICluster);
		body.setValues(values);
	
		Map<String, String> extraInfo = new HashMap<String, String>();
		extraInfo.put("peticio", cod_peticio);
		body.setExtraInfo(extraInfo);
		
		log.warn("--------------> Abans d'enviar correu.");
		String resposta = webClient.post().uri(apiUrlsProperties.getUriNotification())
		.attributes(ServerOAuth2AuthorizedClientExchangeFilterFunction.clientRegistrationId(oauthProperties.getClientRegistrationId()))
		.bodyValue(body).retrieve().bodyToMono(String.class).block();
		log.warn("--------------> Després d'enviar correu. Resposta: " + resposta);
	}
}
