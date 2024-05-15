package edu.upf.nai.service;

import java.util.List;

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

	@Override
	public List<Usuari> cercaTots() {
		return usuariRepository.findAll();
	}

	@Override
	public Usuari guardarUsuari(Usuari usuari) {
		return usuariRepository.save(usuari); 
	}

	@Override
	public void eliminarUsuari(Usuari usuari) {
		usuariRepository.delete(usuari);
	}
    
}