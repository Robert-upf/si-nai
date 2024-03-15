package edu.upf.nai.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.Usuari;
import edu.upf.nai.model.UsuariRol;
import edu.upf.nai.repository.UsuariRolsRepository;
import edu.upf.nai.service.interfaces.UsuariRolsService;
 
/**
 * Implementació de la interfície UsuariService.
 * Conté la lògica de negoci relacionada amb l'objecte Usuari.
 *
 * @see edu.upf.agendes.model.Usuari
 * @see edu.upf.agendes.repository.UsuariRepository
 *
 */

@Service
public class UsuariRolsServiceImpl implements UsuariRolsService {
	
	
	 @Autowired
	 private UsuariRolsRepository usuariRolsRepository;
	
	public  List<UsuariRol> cercarRolsPerUsuari(String nis) {
	
		
		Usuari usu = new Usuari();
		usu.setNis(Integer.parseInt(nis));
		
		return usuariRolsRepository.findByNis(usu);
	}

    
}