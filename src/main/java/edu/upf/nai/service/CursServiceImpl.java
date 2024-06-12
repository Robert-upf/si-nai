package edu.upf.nai.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.Curs;
import edu.upf.nai.model.Usuari;
import edu.upf.nai.repository.CursRepository;
import edu.upf.nai.service.interfaces.CursService;
 
/**
 * Implementació de la interfície CursService.
 * Conté la lògica de negoci relacionada amb l'objecte Curs.
 *
 * @see upf.edu.nai.model.Curs
 * @see upf.edu.nai.repository.CursRepository
 *
 */

@Service
@Configurable
public class CursServiceImpl implements CursService {
     
    @Autowired
    private CursRepository cursRepository; 
     
    @Override
    public Curs cercarCursPerCodCurs(Integer codCurs) {   
    	return cursRepository.findOneByCodCurs(codCurs);
    }

	@Override
	public Curs cercarCursPerAnyAcademic(Integer anyAcademic) {
		return cursRepository.findOneByAnyAcademic(anyAcademic);
	}    
    
	@Override
	public Curs getCursDefecteSn(String cursDefecte) {
		return cursRepository.findOneByCursDefecteSn(cursDefecte);
	}

	@Override
	public List<Curs> getCursosVisiblesSn(String visibleSn) {
		return cursRepository.findByVisibleSnOrderByCodCursDesc(visibleSn);
	}

	@Override
	public List<Curs> cercaTots() {
		return cursRepository.findAll();
	}
    
	@Override
	public Curs guardarCurs(Curs curs) {
		return cursRepository.save(curs); 
	}

	@Override
	public void eliminarCurs(Curs curs) {
		cursRepository.delete(curs);
	}
	
}