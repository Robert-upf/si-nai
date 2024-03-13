package edu.upf.nai.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

/*import edu.upf.agendes.constants.Constants;
import edu.upf.agendes.model.Agenda;*/
import edu.upf.nai.model.Rol;
import edu.upf.nai.repository.RolRepository;
import edu.upf.nai.service.interfaces.RolsService;
 
/**
 * Implementació de la interfície RolService.
 * Conté la lògica de negoci relacionada amb l'objecte Rol.
 *
 * @see edu.upf.agendes.model.Rol
 * @see edu.upf.agendes.repository.RolRepository
 *
 */

@Service
@Configurable
public class RolsServiceImpl implements RolsService {
     
    @Autowired
    private RolRepository rolRepository; 
     
    @Override
    public Rol cercarRolPerPk(String idrol) {   

    	return rolRepository.findOneByIdRol(idrol);
    }

    @Override
    public List<Rol> cercarRolsPerAdmSN(String AdmSN) {
        
        return rolRepository.findByAdmSN(AdmSN);
    }
    
}