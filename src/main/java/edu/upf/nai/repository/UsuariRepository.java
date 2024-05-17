package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Usuari;
 
 
@Repository
public interface UsuariRepository extends JpaRepository<Usuari, Integer> {
	     
	    @Transactional(readOnly = true)
	    public Usuari findOneByNis(@Param("nis") Integer nis);
	    
	    @Transactional(readOnly = true)
	    public List<Usuari> findAll();
	     
}