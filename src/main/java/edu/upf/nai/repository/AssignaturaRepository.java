/*package edu.upf.nai.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Assignatura;
 

@Repository
public interface AssignaturaRepository extends JpaRepository<Assignatura, Assignatura.PkAssignatura> {
     
    @Transactional(readOnly = true)
    public Assignatura findOneByPkAssignatura(@Param("codAssignatura") Integer codAssignatura, @Param("descCentre") String descCentre);
    
	
}
*/