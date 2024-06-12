package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.ProgramariSistemaOperatiu;

 

@Repository
public interface ProgramariSistemaOperatiuRepository extends JpaRepository<ProgramariSistemaOperatiu, Integer> {
     
    @Transactional(readOnly = true)
    public ProgramariSistemaOperatiu findOneByCodProgramariSistemaOperatiu(@Param("codProgramariSistemaOperatiu") Integer codProgramariSistemaOperatiu);
    
    @Transactional(readOnly = true)
    public List<ProgramariSistemaOperatiu> findByCodProgramari(@Param("codProgramar") Integer codProgramari);

    @Transactional(readOnly = true)
    public List<ProgramariSistemaOperatiu> findByCodSistemaOperatiuCurs(@Param("codSistemaOperatiuCurs") Integer codSistemaOperatiuCurs);
    
    @Transactional(readOnly = true)
    public Integer countByCodSistemaOperatiuCurs(@Param("codSistemaOperatiuCurs") Integer codSistemaOperatiuCurs);
    
    
}