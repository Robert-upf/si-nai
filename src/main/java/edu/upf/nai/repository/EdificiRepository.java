package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Edifici;
 
/**
 * Queries per l'entity edu.upf.model.model.Alumne
 * Mirar com es creen les queries a la documentació de Spring Data:
 *    https://docs.spring.io/spring-data/jpa/docs/current/reference/html/#repositories.query-methods.query-creation
 *
 * @see edu.upf.model.model.Alumne
 *
 */
@Repository
public interface EdificiRepository extends JpaRepository< Edifici, Integer> {
     
    @Transactional(readOnly = true)
    public Edifici findOneByCodEdifici(@Param("codEdifici") Integer codEdifici);
    
    @Transactional(readOnly = true)
    public List<Edifici> findByVisibleSn(@Param("visibleSn") String visibleSn);
    
    @Transactional(readOnly = true)
    public Edifici findOneByDescEdificiIgnoreCase(@Param("descEdifici") String descEdifici);
     
}