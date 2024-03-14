package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Usuari;
 
 
/**
 * Queries per l'entity edu.upf.agendes.model.Usuaris
 * Mirar com es creen les queries a la documentació de Spring Data:
 *    https://docs.spring.io/spring-data/jpa/docs/current/reference/html/#repositories.query-methods.query-creation
 *
 * @see edu.upf.agendes.model.Usuari
 *
 */
@Repository
public interface UsuarisRepository extends JpaRepository< Usuari, String> {
     
    /**
     * Query generada per Spring Data
     * @param nis
     * @return
     */
    @Transactional(readOnly = true)
	public Usuari findOneByNis(@Param("nis") Integer nis);
    
    @Transactional(readOnly = true)
    @Query("select m from Usuari m left join fetch m.rols r where m.nis = :nis")
	public Usuari getUsuariAmbRols(@Param("nis") Integer nis);
    
    @Transactional(readOnly = true)
    @Query("select distinct u from Usuari u left join fetch u.rols r where "
                + "(coalesce(:nis, null) is null or u.nis = :nis) and "
                + "(    (coalesce(:idRolAdm, null) is null and (coalesce(:idRolAgenda, null) is null or r.idRol = :idRolAgenda))"
                        + "or (r.idRol = :idRolAdm and (coalesce(:idRolAgenda, null) is null or (u.nis in ( select u2 from Usuari u2 join u2.rols r2 where r2.idRol = :idRolAgenda)))))")
    public List<Usuari> findByNisAndIdRols(@Param("nis") String nis, @Param("idRolAdm") String idRolAdm, @Param("idRolAgenda") String idRolAgenda);
    
}