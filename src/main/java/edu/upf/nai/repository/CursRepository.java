package edu.upf.nai.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Curs;
import java.util.List;

 

@Repository
public interface CursRepository extends JpaRepository<Curs, Long> {
     
    @Transactional(readOnly = true)
    public Curs findOneByCodCurs(@Param("codCurs") Integer codCurs);
    
    @Transactional(readOnly = true)
    public Curs findOneByCursDefecteSN(@Param("cursDefecteSN") String cursDefecte);
	
}