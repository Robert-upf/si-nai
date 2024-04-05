package edu.upf.nai.service;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.Peticio;
import edu.upf.nai.repository.PeticioRepository;
import edu.upf.nai.service.interfaces.PeticioService;
 
/**
 * Implementació de la interfície PeticioService.
 * Conté la lògica de negoci relacionada amb l'objecte Peticio.
 *
 * @see upf.edu.nai.model.Peticio
 * @see upf.edu.nai.repository.PeticioRepository
 *
 */

@Service
@Configurable
public class PeticioServiceImpl implements PeticioService {
     
    @Autowired
    private PeticioRepository peticioRepository; 
     
    @Override
    public Peticio cercarPeticioPerCodPeticio(Integer codPeticio) {   
    	return peticioRepository.findOneByCodPeticio(codPeticio);
    }
    
}