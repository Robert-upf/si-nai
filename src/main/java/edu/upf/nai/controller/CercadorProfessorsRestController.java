package edu.upf.nai.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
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
	public DadesProfessor cercaDirectori(@RequestParam Integer nis) {
		
		log.info("uriDirectori: " + apiUrlsProperties.getUriDirectori() + nis);

		String respostaDirectori = webClient.get().uri(apiUrlsProperties.getUriDirectori() + nis).retrieve().bodyToMono(String.class).block();

		return extreuDadesProfessor(respostaDirectori);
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
}
