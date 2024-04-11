package edu.upf.nai.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.model.utils.DadesProfessorDirectori;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(path = "/cercadorProfessorsRest", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
@Slf4j
public class CercadorProfessorsRestController {
	
	@GetMapping("cercaDirectori")
	public DadesProfessorDirectori cercaDirectori(@RequestParam String criteriCerca) {
		
		DadesProfessorDirectori dadesProfessorDirectori = new DadesProfessorDirectori();
		dadesProfessorDirectori.setTelefon("93 123 45 67");
		dadesProfessorDirectori.setDespatx("80.033");
		dadesProfessorDirectori.setEMail("nom.cognom@upf.edu");
		
		return dadesProfessorDirectori;
	}

}
