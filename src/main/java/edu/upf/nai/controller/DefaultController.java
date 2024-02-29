package edu.upf.nai.controller;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
 
@Controller
@RequestMapping(value = {"/"})
public class DefaultController {
    
    @RequestMapping()
    public ModelAndView inici() {
         
    	String hola = "hola";
    	
        return new ModelAndView("inici");
 
    }
}