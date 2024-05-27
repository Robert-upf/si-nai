package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.SistemaOperatiuCurs;

 

@Repository
public interface SistemaOperatiuCursRepository extends JpaRepository<SistemaOperatiuCurs, Integer> {
     
    @Transactional(readOnly = true)
    public SistemaOperatiuCurs findOneByCodSistemaOperatiuCurs(@Param("codSistemaOperatiuCurs") Integer codSistemaOperatiuCurs);
    
    @Transactional(readOnly = true)
    public List<SistemaOperatiuCurs> findByCodCurs(@Param("codCurs") Integer codCurs);
    
    @Transactional(readOnly = true)
    public SistemaOperatiuCurs findOneByCodSistemaOperatiuAndCodCurs(@Param("codSistemaOperatiu") Integer codSistemaOperatiu, @Param("codCurs") Integer codCurs);

    @Transactional(readOnly = true)
    public Integer countByCodSistemaOperatiu(@Param("codSistemaOperatiu") Integer codSistemaOperatiu);

}