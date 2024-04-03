package edu.upf.nai.controller;
 
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import edu.upf.nai.enums.ErrorEnum;
import edu.upf.nai.form.ErrorForm;
import edu.upf.nai.controller.ErrorController;
import lombok.extern.slf4j.Slf4j;
 
@ControllerAdvice
@Controller
@RequestMapping(value = {"/error"})
@Slf4j
public class ErrorController {
         
private static final String ERROR_FORM = "errorForm";
    
	/**
	 * Controller de gestió d'errors
	 * @param exception
	 * @return
	 */
    @ExceptionHandler(Exception.class)
    public ModelAndView  mostrarExcepcio(Exception exception) {
    	
    	log.error("***** ErrorController.mostrarExcepcio INICI ****");
    	
    	ErrorForm errorForm = new ErrorForm();
		errorForm.setExcepcio(exception);
		errorForm.setMissatge(exception.getMessage());
		
		log.error(exception.getMessage() + " -- ( " + exception.getClass() + " )");
		
		log.error("***** ErrorController.mostrarExcepcio FI ****");
		
		return new ModelAndView(ErrorEnum.ERROR_GENERAL.getView(), ERROR_FORM, errorForm);
    }
 
}