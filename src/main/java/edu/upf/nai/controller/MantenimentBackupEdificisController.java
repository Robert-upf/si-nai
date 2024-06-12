/*
 * package edu.upf.nai.controller;
 * 
 * import java.util.List;
 * 
 * import javax.persistence.EntityManager; import
 * javax.persistence.PersistenceContext;
 * 
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.stereotype.Controller; import
 * org.springframework.web.bind.annotation.GetMapping; import
 * org.springframework.web.bind.annotation.RequestMapping; import
 * org.springframework.web.servlet.ModelAndView;
 * 
 * import edu.upf.nai.enums.EdificisEnum; import edu.upf.nai.form.EdificisForm;
 * import edu.upf.nai.model.Edifici; import
 * edu.upf.nai.service.interfaces.EdificiService; import
 * lombok.extern.slf4j.Slf4j;
 * 
 * @Slf4j
 * 
 * @Controller
 * 
 * @RequestMapping(value = {"/mantEdificis"}) public class
 * MantenimentBackupEdificisController {
 * 
 * private static final String EDIFICIS_FORM = "edificisForm";
 * 
 * @PersistenceContext private EntityManager entityManager;
 * 
 * @Autowired private EdificiService edificiService;
 * 
 * 
 * @GetMapping() public ModelAndView inici() {
 * 
 * log.info("Control·lador Manteniment Edificis");
 * 
 * // Creo el formulari EdificisForm edificisForm = new EdificisForm();
 * 
 * 
 * // Vaig a agafar les dades d'edificis de la bdd List<Edifici> llistaEdificis
 * = edificiService.cercarEdificis();
 * 
 * // Afegeixo en el form els edificis
 * edificisForm.setLlistaEdificis(llistaEdificis);
 * 
 * return new ModelAndView(EdificisEnum.EDIFICIS_HTML.getView(), EDIFICIS_FORM,
 * edificisForm);
 * 
 * } }
 */