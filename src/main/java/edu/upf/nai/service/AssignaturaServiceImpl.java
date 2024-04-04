package edu.upf.nai.service;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.Assignatura;
import edu.upf.nai.repository.AssignaturaRepository;
import edu.upf.nai.service.interfaces.AssignaturaService;
 
/**
 * Implementació de la interfície AssignaturaService.
 * Conté la lògica de negoci relacionada amb l'objecte Assignatura.
 *
 * @see upf.edu.nai.model.Assignatura
 * @see upf.edu.nai.repository.AssignaturaRepository
 *
 */

@Service
@Configurable
public class AssignaturaServiceImpl implements AssignaturaService {
     
    @Autowired
    private AssignaturaRepository assignaturaRepository; 
     
    @Override
    public Assignatura cercarAssignaturaPerCodAssignatura(Integer codAssignatura) {   
    	return assignaturaRepository.findOneByCodAssignatura(codAssignatura);
    }
    
}