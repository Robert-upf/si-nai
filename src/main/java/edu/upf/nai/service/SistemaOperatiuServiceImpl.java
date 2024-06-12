package edu.upf.nai.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.SistemaOperatiu;
import edu.upf.nai.model.Usuari;
import edu.upf.nai.repository.SistemaOperatiuRepository;
import edu.upf.nai.service.interfaces.SistemaOperatiuService;
 
/**
 * Implementació de la interfície SistemaOperatiuService.
 * Conté la lògica de negoci relacionada amb l'objecte SistemaOperatiu.
 *
 * @see upf.edu.nai.model.SistemaOperatiu
 * @see upf.edu.nai.repository.SistemaOperatiuRepository
 *
 */

@Service
@Configurable
public class SistemaOperatiuServiceImpl implements SistemaOperatiuService {
     
    @Autowired
    private SistemaOperatiuRepository sistemaOperatiuRepository; 
     
    @Override
    public SistemaOperatiu cercarSistemaOperatiuPerCodSistemaOperatiu(Integer codSistemaOperatiu) {   
    	return sistemaOperatiuRepository.findOneByCodSistemaOperatiu(codSistemaOperatiu);
    }

	@Override
	public List<SistemaOperatiu> cercaTots() {
		return sistemaOperatiuRepository.findAll();
	}

	@Override
	public SistemaOperatiu guardarSistemaOperatiu(SistemaOperatiu sistemaOperatiu) {
		return sistemaOperatiuRepository.save(sistemaOperatiu);
	}

	@Override
	public void eliminarSistemaOperatiu(SistemaOperatiu sistemaOperatiu) {
		sistemaOperatiuRepository.delete(sistemaOperatiu);
		
	}

	@Override
	public SistemaOperatiu cercarSistemaOperatiuPerDescripcioIgnoreCase(String descSistemaOperatiu) {
		return sistemaOperatiuRepository.findOneByDescSistemaOperatiuIgnoreCase(descSistemaOperatiu);
	}
    
}