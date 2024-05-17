package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Rol;
 
 
@Repository
public interface RolRepository extends JpaRepository<Rol, String> {
     
    @Transactional(readOnly = true)
	public Rol findOneById(@Param("id") String id);
    
    @Transactional(readOnly = true)
	public List<Rol> findAll();
    
}