package edu.upf.nai.controller;
 
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.ServerProperties;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.MantenimentEnum;
import edu.upf.nai.enums.UsuariEnum;
import edu.upf.nai.form.UsuariForm;
import edu.upf.nai.model.Rol;
import edu.upf.nai.model.Usuari;
import edu.upf.nai.security.UserDetailsImpl;
import edu.upf.nai.service.interfaces.RolsService;
import edu.upf.nai.service.interfaces.UsuariService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping(value = {"/mantUsuaris"})
public class MantenimentUsuarisController {
    
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private ServerProperties serverProperties;
	
	@Autowired
	private UsuariService usuariService;
	
	@Autowired
	private RolsService rolsService;	
	
    @GetMapping()
    public ModelAndView inici() {
		
		// Obtenim els usuaris
    	List<Usuari> llistaUsuaris = usuariService.cercaTots();
    	
    	ModelAndView vista = new ModelAndView(MantenimentEnum.MANTENIMENT_INICI.getView());
    	vista.addObject("llistaUsuaris",llistaUsuaris);
    	vista.addObject("entitat", "usuaris");
    	vista.addObject("entitatTable", "usuarisTable");
    	vista.addObject("entitatForm", "usuarisForm");
    	vista.addObject("urlController", "/mantUsuaris");
    	
    	return vista;
     }
    
    
    @GetMapping("/obtenir/{id}")
    public ModelAndView obtenirUsuari(@PathVariable Integer id) {

    	Usuari usuari = new Usuari();
    	if (id.equals(0)) { // Alta d'usuari
    		usuari.setNis(0);
    		usuari.setNom("");
    		usuari.setRol("FO");
    	}else { // Edició d'usuari
    		usuari = usuariService.cercarUsuariPerPk(id);
    	}
    	
    	List<Rol> lRols = rolsService.cercarTots();
    	ModelAndView vista = new ModelAndView(UsuariEnum.USUARI_FORM.getView());
    	vista.addObject("urlController", "/mantUsuaris");
    	vista.addObject("lRols", lRols);
    	vista.addObject("usuari",usuari);
    	
    	return vista;
    	
    }
    
    @PostMapping("/editar/{id}")
    public ModelAndView editarUsuari(@PathVariable Integer id, UsuariForm usuariForm) {
    	// Només podem modificar el rol ja que el nis i el nom s'obté del webervice
    	// Validem però, que no sigui el mateix usuari que ha fet login el que s'està modificant
    	// Així garantim que sempre hi hagi un admin i un usuari
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl usuariLogat = (UserDetailsImpl) auth.getPrincipal();

        Usuari usuari;
        
        if (id.equals(0)){// Alta d'usuari
        	// Validem que no existeixi
        	if (usuariService.cercarUsuariPerPk(id) == null) {
	        	usuari = new Usuari();
	        	usuari.setNis(usuariForm.getNis());
	        	usuari.setNom(usuariForm.getNom());
	        	usuari.setRol(usuariForm.getRol());
	        	usuariService.guardarUsuari(usuari);
        	}else { // Si ja existeix no el tornem a donar d'alta i retornem un usuari null
        		usuari = null;
        	}
        }else { // Edició d'usuari
        	usuari = usuariService.cercarUsuariPerPk(id);

          	if (!usuariLogat.getNis().equals(usuari.getNis())) {
          		usuari.setRol(usuariForm.getRol());
          		usuariService.guardarUsuari(usuari);
          	}	
        }

    	ModelAndView vista = new ModelAndView(UsuariEnum.USUARI_FILA.getView());
    	vista.addObject("urlController", "/mantUsuaris");
    	vista.addObject("usuari",usuari);
    	
    	return vista;
	}

    @DeleteMapping("/eliminar/{id}")
    @ResponseStatus(value = HttpStatus.OK)
    public void altaUsuari(@PathVariable Integer id) {
    	// Hem de validar que l'usuari a eliminar no és el que ha fet login
    	Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl usuariLogat = (UserDetailsImpl) auth.getPrincipal();
        
        if (!usuariLogat.getNis().equals(id)) {
        	// Si l'usuaria eliminar no és el qeu ha fet login el recuperem
        	Usuari usuari = usuariService.cercarUsuariPerPk(id);
        	if(usuari!=null) {
        		usuariService.eliminarUsuari(usuari);
        	}
        }      	
    	
	}
    
    
}