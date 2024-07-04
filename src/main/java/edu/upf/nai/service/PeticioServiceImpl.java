package edu.upf.nai.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.Peticio;
import edu.upf.nai.repository.PeticioRepository;
import edu.upf.nai.service.interfaces.PeticioService;
 
/**
 * Implementació de la interfície PeticioService.
 * Conté la lògica de negoci relacionada amb l'objecte Peticio.
 *
 * @see upf.edu.nai.model.Peticio
 * @see upf.edu.nai.repository.PeticioRepository
 *
 */

@Service
@Configurable
public class PeticioServiceImpl implements PeticioService {
     
    @Autowired
    private PeticioRepository peticioRepository; 
     
    @Override
    public Peticio cercarPeticioPerCodPeticio(Integer codPeticio) {   
    	return peticioRepository.findOneByCodPeticio(codPeticio);
    }
    
	@Override
	public List<Peticio> filtrarPerCursEdificiTrimestres(Integer codCurs, Integer codEdifici, String trim1,
			String trim2, String trim3) {
		return peticioRepository.filtrarCursEdificiTrimestres(codCurs, codEdifici, trim1, trim2, trim3);
	}    
    
	@Override
	public List<Peticio> filtrarPerVDICursEdificiTrimestres(Integer codCurs, Integer codEdifici, String trim1,
			String trim2, String trim3) {
		return peticioRepository.filtrarVDICursEdificiTrimestres(codCurs, codEdifici, trim1, trim2, trim3);
	}    
	
	@Override
	public List<Peticio> filtrarPerClusterCursEdificiTrimestres(Integer codCurs, Integer codEdifici, String trim1,
			String trim2, String trim3) {
		return peticioRepository.filtrarClusterCursEdificiTrimestres(codCurs, codEdifici, trim1, trim2, trim3);
	}    
	
	@Override
	public List<Peticio> filtrarPerCursEdifici(Integer codCurs, Integer codEdifici) {
		return peticioRepository.filtrarCursEdifici(codCurs, codEdifici);
	}   
	
	@Override
	public Integer countPerCodCurs(Integer codCurs) {
		return peticioRepository.countByCodCurs(codCurs);
	}
	
	@Override
	public Peticio guardarPeticio(Peticio peticio) {
		return peticioRepository.save(peticio); 
	}

	@Override
	public void eliminarPeticio(Peticio peticio) {
		peticioRepository.delete(peticio);
		
	}
	
	@Override
	public Integer countPerEdifici(Integer codEdifici) {
		return peticioRepository.countByCodEdifici(codEdifici);
	}
	
}