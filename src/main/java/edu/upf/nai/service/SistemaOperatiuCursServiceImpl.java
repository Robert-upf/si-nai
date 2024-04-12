package edu.upf.nai.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.SistemaOperatiuCurs;
import edu.upf.nai.repository.SistemaOperatiuCursRepository;
import edu.upf.nai.service.interfaces.SistemaOperatiuCursService;
 
/**
 * Implementació de la interfície SistemaOperatiuCursService.
 * Conté la lògica de negoci relacionada amb l'objecte SistemaOperatiuCurs.
 *
 * @see upf.edu.nai.model.SistemaOperatiuCurs
 * @see upf.edu.nai.repository.SistemaOperatiuCursRepository
 *
 */

@Service
@Configurable
public class SistemaOperatiuCursServiceImpl implements SistemaOperatiuCursService {
     
    @Autowired
    private SistemaOperatiuCursRepository sistemaOperatiuCursRepository; 
     
    @Override
    public SistemaOperatiuCurs cercarSistemaOperatiuCursPerCodSistemaOperatiuCurs(Integer codSistemaOperatiuCurs) {   
    	return sistemaOperatiuCursRepository.findOneByCodSistemaOperatiuCurs(codSistemaOperatiuCurs);
    }

	@Override
	public List<SistemaOperatiuCurs> cercarSistemaOperatiuCursPerCodCurs(Integer codSistemaOperatiuCurs) {
		return sistemaOperatiuCursRepository.findByCodCursOrderByOrdreAsc(codSistemaOperatiuCurs);
	}
    
}