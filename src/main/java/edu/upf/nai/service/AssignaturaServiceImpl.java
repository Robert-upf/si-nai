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
    public Assignatura cercarAssignatura(Integer anyAcademic, String codCentre, String codEstudi, String codAssignatura) {
    	return assignaturaRepository.findOneByAnyAcademicAndCodCentreAndCodEstudiAndCodAssignatura(anyAcademic, codCentre, codEstudi, codAssignatura);
    }
    
    @Override
    public List<Assignatura> cercarAssignaturesPerCodAssignatura(Integer anyAcademic, String codAssignatura) {   
    	return assignaturaRepository.findByAnyAcademicAndCodAssignatura(anyAcademic, codAssignatura);
    }

	@Override
	public List<Assignatura> cercarAssignaturesPerCodiODescripcio(Integer anyAcademic, String codAssignatura, String descAssignatura) {
		return assignaturaRepository.cercarPerAnyAcademicCodAssignaturaDescAssignatura(anyAcademic, codAssignatura, descAssignatura);
	}
    
}