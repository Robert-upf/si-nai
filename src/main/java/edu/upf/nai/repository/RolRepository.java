package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Rol;
 
 
/**
 * Queries per l'entity edu.upf.agendes.model.Rol
 * Mirar com es creen les queries a la documentació de Spring Data:
 *    https://docs.spring.io/spring-data/jpa/docs/current/reference/html/#repositories.query-methods.query-creation
 *
 * @see edu.upf.agendes.model.Rol
 *
 */
@Repository
public interface RolRepository extends JpaRepository< Rol, String> {
     
    @Transactional(readOnly = true)
	public Rol findOneByIdRol(@Param("idrol") String idrol);
    
    @Transactional(readOnly = true)
    public List<Rol> findByAdmSN(@Param("AdmSN") String AdmSN);
    
}