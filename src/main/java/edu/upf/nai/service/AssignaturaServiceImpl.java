package edu.upf.nai.service;
 
import java.util.List;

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
    public Assignatura cercarAssignatura(Integer anyAcademic, Integer codCentre, Integer codEstudi, Integer codAssignatura) {
    	return assignaturaRepository.findOneByAnyAcademicAndCodCentreAndCodEstudiAndCodAssignatura(anyAcademic, codCentre, codEstudi, codAssignatura);
    }
    
    @Override
    public List<Assignatura> cercarAssignaturesPerCodAssignatura(Integer codAssignatura) {   
    	return assignaturaRepository.findByCodAssignatura(codAssignatura);
    }

	@Override
	public List<Assignatura> cercarAssignaturesPerCodiODescripcio(Integer codAssignatura, String descAssignatura) {
		return assignaturaRepository.findByCodAssignaturaOrDescAssignaturaIgnoreCaseContaining(codAssignatura, descAssignatura);
	}
    
}