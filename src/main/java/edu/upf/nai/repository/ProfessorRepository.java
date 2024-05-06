package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Professor;

 

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Integer> {
     
    @Transactional(readOnly = true)
    public Professor findOneByCodProfessor(@Param("codProfessor") Integer codProfessor);
    
    @Transactional(readOnly = true)
    public List<Professor> findByCodPeticio(@Param("codPeticio") Integer codPeticio);
	
}