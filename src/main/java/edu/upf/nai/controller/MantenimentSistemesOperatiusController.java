package edu.upf.nai.controller;
 
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.MantenimentEnum;
import edu.upf.nai.enums.SistemaOperatiuEnum;
import edu.upf.nai.form.SistemaOperatiuForm;
import edu.upf.nai.model.SistemaOperatiu;
import edu.upf.nai.service.interfaces.SistemaOperatiuService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/mantSistemesOperatius"})
public class MantenimentSistemesOperatiusController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private SistemaOperatiuService sistemaOperatiuService;
	
    @GetMapping()
    public ModelAndView inici() {
		
		// Obtenim els sistemes operatius
    	List<SistemaOperatiu> llistaSistemesOperatius = sistemaOperatiuService.cercaTots();
   	
    	ModelAndView vista = new ModelAndView(MantenimentEnum.MANTENIMENT_INICI.getView());
    	vista.addObject("llistaSistemesOperatius",llistaSistemesOperatius);
    	vista.addObject("entitat", "sistemesOperatius");
    	vista.addObject("entitatTable", "sistemesOperatiusTable");
    	vista.addObject("entitatForm", "sistemesOperatiusForm");
    	vista.addObject("urlController", "/mantSistemesOperatius");
    	
    	return vista;
     }
    
    @GetMapping("/obtenir/{id}")
    public ModelAndView obtenirCurs(@PathVariable Integer id) {

    	SistemaOperatiuForm sistemaOperatiuForm = new SistemaOperatiuForm();
    	if (id.equals(0)) { // Alta de sistema operatiu
    		sistemaOperatiuForm.setDescSistemaOperatiu("");
    	}else { // Edició de sistema operatiu
    		SistemaOperatiu sisOp = sistemaOperatiuService.cercarSistemaOperatiuPerCodSistemaOperatiu(id);
    		sistemaOperatiuForm.setCodSistemaOperatiu(id);
    		sistemaOperatiuForm.setDescSistemaOperatiu(sisOp.getDescSistemaOperatiu());
    	}
    	
    	ModelAndView vista = new ModelAndView(SistemaOperatiuEnum.SIS_OP_FORM.getView());
    	vista.addObject("urlController", "/mantSistemesOperatius");
    	vista.addObject("sistemaOperatiuForm",sistemaOperatiuForm);
    	
    	return vista;
    }    
}