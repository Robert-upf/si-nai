package edu.upf.nai.controller;



import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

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
	public List<DadesProfessor> cercaProfessorNis(@RequestParam String nis, @RequestParam String nom, @RequestParam String cogNom1, @RequestParam String cogNom2) {
		Integer iNis;
		List<DadesProfessor> llistaProfessors = new ArrayList<DadesProfessor>();
		
		// Mirem primer si fem la crida per cercar per NIS que com a molt retorna un resultat
		String respostaCercaNis ="";
    	try {
    		iNis = Integer.valueOf(nis);
    		String criteriCerca = "?nis=" + iNis;
    		respostaCercaNis = webClient.get().uri(apiUrlsProperties.getUriCercaPerNis() + criteriCerca).retrieve().bodyToMono(String.class).block();
    	}catch(NumberFormatException e) {
    		log.info("NIS: " + nis);
    	}
		
    	
    	// Ara mirem si fem la crida per nom i/o cognoms
    	String respostaCercaNomCognoms ="";
    	if(!nom.equals("") || !cogNom1.equals("") || !cogNom2.equals("")) {
    		String criteriCerca = "?nom=" + nom + "&cognom1=" + cogNom1 + "&cognom2=" + cogNom2;
    		log.info(apiUrlsProperties.getUriCercaPerNom() + criteriCerca);
    		 respostaCercaNomCognoms = webClient.get().uri(apiUrlsProperties.getUriCercaPerNom() + criteriCerca).retrieve().bodyToMono(String.class).block();
    	}


    	//return extreuDadesCercaProfessor(respostaCercaNomCognoms,true);
    	return extreuDadesCercaProfessor(respostaCercaNis,false);
    	
	}
	
	private DadesProfessor extreuDadesProfessor(String dadesCridaApi) {
		
		JsonObject jsonResp = JsonParser.parseString(dadesCridaApi).getAsJsonObject();
		
		JsonObject itemPpal = jsonResp.get("Item").getAsJsonObject();

		String nomComplet = itemPpal.get("cognoms").getAsString() + ", " + itemPpal.get("nom").getAsString();
		Integer nis = itemPpal.get("nis").getAsInt();
		String eMail = itemPpal.get("correu").getAsString();
		
		//JsonElement itemDirectori = jsonResp.get("directori");
		JsonObject itemDirectori = (JsonObject) itemPpal.getAsJsonArray("directori").get(0);
		
		String telefon = itemDirectori.get("telefon").getAsString();
		String despatx = itemDirectori.get("edifici").getAsString() + "." +	itemDirectori.get("despatx").getAsString().trim();
		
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
			JsonArray jsonResp = JsonParser.parseString(dadesCridaApi).getAsJsonArray();
			log.info("Elements: " + jsonResp.size());
			for(Integer i = 0 ; i<jsonResp.size() ; i++) {
				DadesProfessor dadesProfessor = objectJsonToDadesProfessor((JsonObject)jsonResp.get(i));
				if(dadesProfessor != null) {
					log.info("Element " + i + " not null.");
					llistaProfessors.add(dadesProfessor);
				}
			}
			return llistaProfessors;
		}else {
			JsonObject jsonResp = JsonParser.parseString(dadesCridaApi).getAsJsonObject();
			llistaProfessors.add(objectJsonToDadesProfessor(jsonResp));
			return llistaProfessors;
		}
	}
	
	private DadesProfessor objectJsonToDadesProfessor(JsonObject objPersona) {

		DadesProfessor dadesProfessor = new DadesProfessor();

		if (objPersona.get("perfil").getAsString().equals("D")) {

			String nomComplet = objPersona.get("cognom1").getAsString() + objPersona.get("cognom1").getAsString() + 
								", " + objPersona.get("nom").getAsString(); 
			Integer nis = objPersona.get("nis").getAsInt();
		
			dadesProfessor.setNomComplet(nomComplet);
			dadesProfessor.setNis(nis);
			log.info(dadesProfessor.toString());
			return dadesProfessor;
		}
		
		return null;
	}

}
