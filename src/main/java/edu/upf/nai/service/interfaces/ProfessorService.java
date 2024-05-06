package edu.upf.nai.service.interfaces;
 
 
import java.util.List;

import edu.upf.nai.model.Professor;
 
public interface ProfessorService {
     
    public Professor cercarProfessorPerCodProfessor(Integer codProfessor);
    
    public List<Professor> cercarProfessorPerCodPeticio(Integer codPeticio);

}