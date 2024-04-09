package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Assignatura;
import edu.upf.nai.model.id.AssignaturaPK;
 

@Repository
public interface AssignaturaRepository extends JpaRepository<Assignatura, AssignaturaPK> {
     
    @Transactional(readOnly = true)
    public Assignatura findOneByAnyAcademicAndCodCentreAndCodEstudiAndCodAssignatura(@Param("anyAcademic") Integer anyAcademic, @Param("codCentre") Integer codCentre, @Param("codEstudi") Integer codEstudi, @Param("codAssignatura") Integer codAssignatura);
    
    @Transactional(readOnly = true)
    public List<Assignatura> findByCodAssignatura(@Param("codAssignatura") Integer codAssignatura);
    
    @Transactional(readOnly = true)
    public List<Assignatura> findByCodAssignaturaOrDescAssignaturaIgnoreCaseContaining(@Param("codAssignatura") Integer codAssignatura,@Param("descAssignatura") String descdAssignatura);
    
}
