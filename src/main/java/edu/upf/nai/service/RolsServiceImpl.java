package edu.upf.nai.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.Rol;
import edu.upf.nai.repository.RolRepository;
import edu.upf.nai.service.interfaces.RolsService;
 
@Service
@Configurable
public class RolsServiceImpl implements RolsService {
     
    @Autowired
    private RolRepository rolRepository; 
     
    @Override
    public Rol cercarRolPerPk(String idrol) {   
    	return rolRepository.findOneById(idrol);
    }

	@Override
	public List<Rol> cercarTots() {
		return rolRepository.findAll();
	}
}