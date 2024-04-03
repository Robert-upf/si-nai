package edu.upf.nai.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.Edifici;
import edu.upf.nai.repository.EdificiRepository;
import edu.upf.nai.service.interfaces.EdificiService;
 
/**
 * Implementació de la interfície EdificiService.
 * Conté la lògica de negoci relacionada amb l'objecte Edifici.
 *
 * @see upf.edu.nai.model.Edifici
 * @see upf.edu.nai.repository.EdificiRepository
 *
 */
@Service
public class EdificiServiceImpl implements EdificiService {
     
    @Autowired
    EdificiRepository edificiRepository; 
    
    @Override     
    public List<Edifici> cercarEdificis() {
    	return edificiRepository.findAll();
    }
    
    @Override
    public Edifici cercarEdificiPerCod(Integer codEdifici) {   
        Edifici edifici = edificiRepository.findOneByCodEdifici(codEdifici);
        return edifici;
    }
    
	@Override
	public List<Edifici> getEdificisVisibles(String visibleSN) {
		return edificiRepository.findByVisibleSN(visibleSN);
	}
 
}