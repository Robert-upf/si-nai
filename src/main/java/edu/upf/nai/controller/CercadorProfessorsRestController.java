package edu.upf.nai.controller;



import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.servlet.ModelAndView;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import edu.upf.nai.enums.CercaProfessorsEnum;
import edu.upf.nai.model.utils.DadesProfessor;
import edu.upf.nai.properties.ApiUrlsProperties;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
//@RequestMapping(path = "/cercadorProfessorsRest", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
@RequestMapping(path = "/cercadorProfessorsRest")
public class CercadorProfessorsRestController {
	
	@Autowired
	private ApiUrlsProperties apiUrlsProperties;
	
	@Autowired
	WebClient webClient;
	
	@GetMapping("cercaDirectori")
	public DadesProfessor cercaDirectori(@RequestParam Integer nis) {
		
		String respostaDirectori = webClient.get().uri(apiUrlsProperties.getUriDirectori() + nis).retrieve().bodyToMono(String.class).block();

		return extreuDadesProfessor(respostaDirectori);
	}
	
	@GetMapping("cercaProfessor")
	public ModelAndView cercaProfessor(@RequestParam String nis, @RequestParam String nom, @RequestParam String cogNom1, @RequestParam String cogNom2) {

		List<DadesProfessor> llistaProfessors = new ArrayList<DadesProfessor>();

    	// Primer mirem si fem la crida per nom i/o cognoms
    	if(!nom.equals("") || !cogNom1.equals("") || !cogNom2.equals("")) {
    		String criteriCerca = "?nom=" + nom + "&cognom1=" + cogNom1 + "&cognom2=" + cogNom2;
    		try {
    			String respostaCercaNomCognoms = webClient.get().uri(apiUrlsProperties.getUriCercaPerNom() + criteriCerca).retrieve().bodyToMono(String.class).block();
    			llistaProfessors = extreuDadesCercaProfessor(respostaCercaNomCognoms,true);
    		}catch(Exception e) {
    			// Un possible error es que el criteri de cerca és molt ampli i retorni més de 100 resultats.
    			log.error("Crida: " + apiUrlsProperties.getUriCercaPerNom() + criteriCerca);
    			log.error("Resposta: " + e.getMessage());
    			log.error("Segurament el criteri de cerca és molt ampli i retorna més de 100 resultats.");
    		}
    	}
		
		// Ara mirem si fem la crida per cercar per NIS que com a molt retorna un resultat
    	// Ho fiquem enun try-catch per si falla la conversió del nis i per si retorna null la
    	// crida a extreureDadesCercaProfessor().get(0);
    	if(!nis.equals("")){
    		String criteriCerca = "?nis=" + nis;
	    	try {
	    		String respostaCercaNis = webClient.get().uri(apiUrlsProperties.getUriCercaPerNis() + criteriCerca).retrieve().bodyToMono(String.class).block();
	    		DadesProfessor dadesProfessor = extreuDadesCercaProfessor(respostaCercaNis,false).get(0);
	    		//Mirem que el professor cercat per NIS no s'hagi afegit amb la cerca per nom per evitar duplicar-lo
	    		if(!existeixEnLlistat(dadesProfessor.getNis(), llistaProfessors)) {
	    			llistaProfessors.add(dadesProfessor);
	    		}
	    	}catch(Exception e) {
	    		log.error("Crida: " + apiUrlsProperties.getUriCercaPerNis() + criteriCerca);
				log.error("Resposta: " + e.getMessage());
				log.error("Revisar que el NIS sigui numèric o bé que no hi hagin resultats");
	    	}
    	}

    	//return llistaProfessors;
    	ModelAndView vista = new ModelAndView(CercaProfessorsEnum.CERCA_DIRECTORI.getView());
    	vista.addObject("numResultats", llistaProfessors.size());
    	vista.addObject("llistaProfessors", llistaProfessors);
    	
    	return vista;
    	
	}
	
	public boolean estaUsuariAIdentitat(Integer nis) {
		String criteriCerca = "?nis=" + nis;
		String dadesUsuari = webClient.get().uri(apiUrlsProperties.getUriCercaPerNis() + criteriCerca).retrieve().bodyToMono(String.class).block();
		try {
			extreuDadesCercaProfessor(dadesUsuari,false).get(0);
		}catch (Exception e) {
			return  false;
		}
	
		return true;
	}
	
	private DadesProfessor extreuDadesProfessor(String dadesCridaApi) {
		
		JsonObject jsonResp = JsonParser.parseString(dadesCridaApi).getAsJsonObject();
		
		JsonObject itemPpal = jsonResp.get("Item").getAsJsonObject();

		String nomComplet = itemPpal.get("cognoms").getAsString() + ", " + itemPpal.get("nom").getAsString();
		Integer nis = itemPpal.get("nis").getAsInt();
		
		String eMail = "";
		if (itemPpal.get("correu") != null) {
			eMail = itemPpal.get("correu").getAsString();
		}
		
		String telefon = "";
		String despatx = "";

		if(itemPpal.getAsJsonArray("directori").size() != 0) {
			for (Integer i=0 ; i<itemPpal.getAsJsonArray("directori").size() ; i++) {
				JsonObject itemDirectori = (JsonObject) itemPpal.getAsJsonArray("directori").get(i);
				if(itemDirectori.get("principal").getAsBoolean()) {
					telefon = itemDirectori.get("telefon").getAsString();
					despatx = itemDirectori.get("edifici").getAsString() + "." +	itemDirectori.get("despatx").getAsString().trim();
					break;
				}
			}
		}
			
		DadesProfessor dadesProfessor = new DadesProfessor();
		dadesProfessor.setNomComplet(nomComplet);
		dadesProfessor.setNis(nis);
		dadesProfessor.setTelefon(telefon);
		dadesProfessor.setDespatx(despatx);
		dadesProfessor.setEMail(eMail);
		
		return dadesProfessor;
	}
	
	private List<DadesProfessor> extreuDadesCercaProfessor(String dadesCridaApi, boolean isArray) {
		List<DadesProfessor> llistaProfessors = new ArrayList<DadesProfessor>();
		

		if(isArray) {
			//Tractem els resultats de la crida de cerca per nom i dcognoms que retorna un array
			JsonArray jsonResp = JsonParser.parseString(dadesCridaApi).getAsJsonArray();

			for(Integer i = 0 ; i<jsonResp.size() ; i++) {
				DadesProfessor dadesProfessor = objectJsonToDadesProfessor((JsonObject)jsonResp.get(i));
				if(dadesProfessor != null) {
					llistaProfessors.add(dadesProfessor);
				}
			}
			return llistaProfessors;
		}else {
			// Tractem els resultats de la crida de cerca per nis que només retorna un resultat
			JsonObject jsonResp = JsonParser.parseString(dadesCridaApi).getAsJsonObject();
			llistaProfessors.add(objectJsonToDadesProfessor(jsonResp));
			return llistaProfessors;
		}
	}
	
	private DadesProfessor objectJsonToDadesProfessor(JsonObject objPersona) {

		DadesProfessor dadesProfessor = new DadesProfessor();

		if (objPersona.get("perfil").getAsString().equals("D")) {

			String nomComplet = objPersona.get("cognom1").getAsString() + " " + objPersona.get("cognom2").getAsString() + 
								", " + objPersona.get("nom").getAsString(); 
			Integer nis = objPersona.get("nis").getAsInt();
		
			dadesProfessor.setNomComplet(nomComplet);
			dadesProfessor.setNis(nis);

			return dadesProfessor;
		}
		
		return null;
	}
	
	private boolean existeixEnLlistat(Integer nis, List<DadesProfessor> llistaProfessors){
		boolean existeix = false;
		for(Integer i=0 ; i<llistaProfessors.size() ; i++) {
			if(llistaProfessors.get(i).getNis().equals(nis)) {
				existeix = true;
				break;
			}
		}
		return existeix;
	}
}
