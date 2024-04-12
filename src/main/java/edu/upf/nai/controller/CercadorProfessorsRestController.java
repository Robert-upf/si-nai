package edu.upf.nai.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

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
	public DadesProfessor cercaDirectori(@RequestParam Integer criteriCerca) {
		
		log.info("uriDirectori: " + apiUrlsProperties.getUriDirectori() + criteriCerca);

		String respostaDirectori = webClient.get().uri(apiUrlsProperties.getUriDirectori() + criteriCerca).retrieve().bodyToMono(String.class).block();
		JsonObject jsonResp = JsonParser.parseString(respostaDirectori).getAsJsonObject();
			
		JsonObject item = jsonResp.get("Item").getAsJsonObject();
		String nomComplet = item.get("cognoms") + ", " + item.get("correu");
//		String eMail = item.get("correu");
//		Integer nis = item.getAsInt("nis");
//		String eMail = item.get("correu");
		
		
		
		
		DadesProfessor dadesProfessor = new DadesProfessor();
		dadesProfessor.setNomComplet(nomComplet);
		dadesProfessor.setNis(criteriCerca);
		dadesProfessor.setTelefon("93 123 45 67");
		dadesProfessor.setDespatx("80.033");
		dadesProfessor.setEMail("nom.cognom@upf.edu");
		
		return dadesProfessor;
	}
}
