package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Assignatura;
import edu.upf.nai.model.id.AssignaturaPK;
 

@Repository
public interface AssignaturaRepository extends JpaRepository<Assignatura, AssignaturaPK> {
     
    @Transactional(readOnly = true)
    public Assignatura findOneByAnyAcademicAndCodCentreAndCodEstudiAndCodAssignatura(@Param("anyAcademic") Integer anyAcademic, @Param("codCentre") String codCentre, @Param("codEstudi") String codEstudi, @Param("codAssignatura") String codAssignatura);
    
    @Transactional(readOnly = true)
    public List<Assignatura> findByAnyAcademicAndCodAssignatura(@Param("anyAcademic") Integer anyAcademic, @Param("codAssignatura") String codAssignatura);
    
	@Query("select distinct a " + 
			"from Assignatura a " + 
			"where a.anyAcademic = :anyAcademic and " + 
			"(UPPER(a.codAssignatura) like UPPER(concat('%', :codAssignatura, '%')) or UPPER(a.descAssignatura) like UPPER(concat('%', :descAssignatura, '%')))")
    @Transactional(readOnly = true)
    public List<Assignatura> cercarPerAnyAcademicCodAssignaturaDescAssignatura(@Param("anyAcademic") Integer anyAcademic, @Param("codAssignatura") String codAssignatura, @Param("descAssignatura") String descAssignatura);
  
}

