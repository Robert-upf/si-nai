package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Curs;
 

@Repository
public interface CursRepository extends JpaRepository<Curs, Integer> {
     
    @Transactional(readOnly = true)
    public Curs findOneByCodCurs(@Param("codCurs") Integer codCurs);

    @Transactional(readOnly = true)
    public Curs findOneByAnyAcademic(@Param("anyAcedemic") Integer anyAcademic);
    
    @Transactional(readOnly = true)
    public Curs findOneByCursDefecteSn(@Param("cursDefecteSn") String cursDefecteSn);
    
    @Transactional(readOnly = true)
    public List<Curs> findByVisibleSnOrderByCodCursDesc(@Param("visibleSn") String visibleSn);
	
}