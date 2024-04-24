package edu.upf.nai.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.Professor;
import edu.upf.nai.repository.ProfessorRepository;
import edu.upf.nai.service.interfaces.ProfessorService;
 
/**
 * Implementació de la interfície ProfessorService.
 * Conté la lògica de negoci relacionada amb l'objecte Professor.
 *
 * @see upf.edu.nai.model.Professor
 * @see upf.edu.nai.repository.ProfessorRepository
 *
 */

@Service
@Configurable
public class ProfessorServiceImpl implements ProfessorService {
     
    @Autowired
    private ProfessorRepository professorRepository; 
     
    @Override
    public Professor cercarProfessorPerCodProfessor(Integer codPropfessor) {   
    	return professorRepository.findOneByCodProfessor(codPropfessor);
    }

	@Override
	public List<Professor> cercarProfessorPerCodPeticio(Integer codPeticio) {
		return professorRepository.findByCodPeticio(codPeticio);
	}
    
}