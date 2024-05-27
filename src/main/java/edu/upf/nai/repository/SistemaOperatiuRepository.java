package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.SistemaOperatiu;

 

@Repository
public interface SistemaOperatiuRepository extends JpaRepository<SistemaOperatiu, Integer> {
     
    @Transactional(readOnly = true)
    public SistemaOperatiu findOneByCodSistemaOperatiu(@Param("codSistemaOperatiu") Integer codSistemaOperatiu);

    @Transactional(readOnly = true)
    public List<SistemaOperatiu> findAll();
    
    @Transactional(readOnly = true)
    public SistemaOperatiu findOneByDescSistemaOperatiuIgnoreCase(@Param("descSistemaOperatiu") String descSistemaOperatiu);
    
}