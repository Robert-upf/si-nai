package edu.upf.nai.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.Usuari;
import edu.upf.nai.repository.UsuariRepository;
import edu.upf.nai.service.interfaces.UsuariService;
 
@Service
public class UsuariServiceImpl implements UsuariService {
     
    @Autowired
    private UsuariRepository usuariRepository; 
   
    public Usuari cercarUsuariPerPk(Integer nis) {   

    	return usuariRepository.findOneByNis(nis);
    }
    
     
}