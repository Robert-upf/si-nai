package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Rol;
import edu.upf.nai.model.Usuari;
import edu.upf.nai.model.UsuariRol;
 
 
/**
 * Queries per l'entity edu.upf.agendes.model.Usuaris
 * Mirar com es creen les queries a la documentació de Spring Data:
 *    https://docs.spring.io/spring-data/jpa/docs/current/reference/html/#repositories.query-methods.query-creation
 *
 * @see edu.upf.agendes.model.Usuari
 *
 */
@Repository
public interface UsuariRolsRepository extends JpaRepository< UsuariRol, Usuari> {
     
    /**
     * Query generada per Spring Data
     * @param nis
     * @return
     */
    @Transactional(readOnly = true)
	public List<UsuariRol> findByNis(@Param("nis") Usuari nis);
    
}
  