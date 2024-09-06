package edu.upf.nai.controller;



import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.servlet.ModelAndView;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import edu.upf.nai.enums.CercaUsuarisEnum;
import edu.upf.nai.model.utils.DadesUsuari;
import edu.upf.nai.properties.ApiUrlsProperties;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(path = "/cercadorUsuaris")
public class CercadorUsuarisController {
	
	@Autowired
	private ApiUrlsProperties apiUrlsProperties;
	
	@Autowired
	WebClient webClient;
	
	@GetMapping("cercaDirectori")
	public DadesUsuari cercaDirectori(@RequestParam Integer nis) {
		
		String respostaDirectori = webClient.get().uri(apiUrlsProperties.getUriDirectori() + nis).retrieve().bodyToMono(String.class).block();

		return extreuDadesUsuari(respostaDirectori);
	}
	
	@GetMapping("/cercaIdentitat/{perfil}")
	public ModelAndView cercaIdentitat(@PathVariable String perfil, @RequestParam String nis, @RequestParam String nom, @RequestParam String cogNom1, @RequestParam String cogNom2) {

		List<DadesUsuari> llistaUsuaris = new ArrayList<DadesUsuari>();

    	// Primer mirem si fem la crida per nom i/o cognoms
    	if(!nom.equals("") || !cogNom1.equals("") || !cogNom2.equals("")) {
    		String criteriCerca = "?nom=" + nom + "&cognom1=" + cogNom1 + "&cognom2=" + cogNom2;
    		try {
    			String respostaCercaNomCognoms = webClient.get().uri(apiUrlsProperties.getUriCercaPerNom() + criteriCerca).retrieve().bodyToMono(String.class).block();
    			llistaUsuaris = extreuDadesCercaIdentitat(respostaCercaNomCognoms,true, perfil);
    		}catch(Exception e) {
    			// Un possible error es que el criteri de cerca és molt ampli i retorni més de 100 resultats.
    			log.error("Crida: " + apiUrlsProperties.getUriCercaPerNom() + criteriCerca);
    			log.error("Resposta: " + e.getMessage());
    			log.error("Segurament el criteri de cerca és molt ampli i retorna més de 100 resultats.");
    		}
    	}
		
		// Ara mirem si fem la crida per cercar per NIS que com a molt retorna un resultat
    	// Ho fiquem enun try-catch per si falla la conversió del nis i per si retorna null la
    	// crida a extreureDadesCercaIdentitat().get(0);
    	if(!nis.equals("")){
	    	try {
	    		String respostaCercaNis = webClient.get().uri(apiUrlsProperties.getUriCercaPerNis() + nis).retrieve().bodyToMono(String.class).block();
	    		DadesUsuari dadesUsuari = extreuDadesCercaIdentitat(respostaCercaNis, false, perfil).get(0);
	    		//Mirem que el professor cercat per NIS no s'hagi afegit amb la cerca per nom per evitar duplicar-lo
	    		if(!existeixEnLlistat(dadesUsuari.getNis(), llistaUsuaris)) {
	    			llistaUsuaris.add(dadesUsuari);
	    		}
	    	}catch(Exception e) {
	    		log.error("Crida: " + apiUrlsProperties.getUriCercaPerNis() + nis);
				log.error("Resposta: " + e.getMessage());
				log.error("Revisar que el NIS sigui numèric o bé que no hi hagin resultats");
	    	}
    	}

    	//return llistaUsuaris;
    	ModelAndView vista = new ModelAndView(CercaUsuarisEnum.CERCA_DIRECTORI.getView());
    	vista.addObject("numResultats", llistaUsuaris.size());
    	vista.addObject("llistaUsuaris", llistaUsuaris);
    	
    	return vista;
    	
	}
	
	public DadesUsuari getUsuariAIdentitatPerNis(Integer nis) {
		String dadesUsuari = webClient.get().uri(apiUrlsProperties.getUriCercaPerNis() + nis).retrieve().bodyToMono(String.class).block();
		try {
			return extreuDadesCercaIdentitat(dadesUsuari, false, "paspdi").get(0);
		}catch (Exception e) {
			return null;
		}
	}
	
	private DadesUsuari extreuDadesUsuari(String dadesCridaApi) {
		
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
			
		DadesUsuari dadesUsuari = new DadesUsuari();
		dadesUsuari.setNomComplet(nomComplet);
		dadesUsuari.setNis(nis);
		dadesUsuari.setTelefon(telefon);
		dadesUsuari.setDespatx(despatx);
		dadesUsuari.setEMail(eMail);
		
		return dadesUsuari;
	}
	
	private List<DadesUsuari> extreuDadesCercaIdentitat(String dadesCridaApi, boolean isArray, String perfil) {
		List<DadesUsuari> llistaUsuaris = new ArrayList<DadesUsuari>();
		if(isArray) {
			//Tractem els resultats de la crida de cerca per nom i dcognoms que retorna un array
			JsonArray jsonResp = JsonParser.parseString(dadesCridaApi).getAsJsonArray();

			for(Integer i = 0 ; i<jsonResp.size() ; i++) {
				DadesUsuari dadesUsuari = objectJsonToDadesUsuari((JsonObject)jsonResp.get(i), perfil);
				if(dadesUsuari != null) {
					llistaUsuaris.add(dadesUsuari);
				}
			}
			return llistaUsuaris;
		}else {
			// Tractem els resultats de la crida de cerca per nis que només retorna un resultat
			JsonObject jsonResp = JsonParser.parseString(dadesCridaApi).getAsJsonObject();
			llistaUsuaris.add(objectJsonToDadesUsuari(jsonResp, perfil));
			return llistaUsuaris;
		}
	}
	
	private DadesUsuari objectJsonToDadesUsuari(JsonObject objPersona, String perfil) {

		DadesUsuari dadesUsuari = new DadesUsuari();
		String perfilCerca = "";
		switch (perfil) {
			case "pdi": perfilCerca = "D";
						break;
			case "pas": perfilCerca = "P";
						break;						
		}

		if (objPersona.get("perfil").getAsString().equals(perfilCerca) || perfil.equals("paspdi")) {
			
			String cognom2;
			try {
				cognom2= " " + objPersona.get("cognom2").getAsString();
			}catch(Exception e) {
				cognom2 = "";
			}

			String nomComplet = objPersona.get("cognom1").getAsString() + cognom2 + 
								", " + objPersona.get("nom").getAsString(); 
			Integer nis = objPersona.get("nis").getAsInt();
			String correu = objPersona.get("email").getAsString();
		
			dadesUsuari.setNomComplet(nomComplet);
			dadesUsuari.setNis(nis);
			dadesUsuari.setEMail(correu);

			return dadesUsuari;
		}
		
		return null;
	}
	
	private boolean existeixEnLlistat(Integer nis, List<DadesUsuari> llistaUsuaris){
		boolean existeix = false;
		for(Integer i=0 ; i<llistaUsuaris.size() ; i++) {
			if(llistaUsuaris.get(i).getNis().equals(nis)) {
				existeix = true;
				break;
			}
		}
		return existeix;
	}
}
