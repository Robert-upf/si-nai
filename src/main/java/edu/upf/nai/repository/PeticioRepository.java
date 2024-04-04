package edu.upf.nai.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Peticio;

 

@Repository
public interface PeticioRepository extends JpaRepository<Peticio, Integer> {
     
    @Transactional(readOnly = true)
    public Peticio findOneByCodPeticio(@Param("codPeticio") Integer codPeticio);
	
}