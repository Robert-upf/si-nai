package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Programari;

 

@Repository
public interface ProgramariRepository extends JpaRepository<Programari, Integer> {
     
    @Transactional(readOnly = true)
    public Programari findOneByCodProgramari(@Param("codProgramari") Integer codProgramari);
    
    @Transactional(readOnly = true)
    public List<Programari> findByCodPeticio(@Param("codPeticio") Integer codPeticio);
    
    @Transactional(readOnly = true)
    public List<Programari> findByCodCurs(@Param("codCurs") Integer codCurs);
	
}