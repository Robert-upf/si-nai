package edu.upf.nai.service;
 
import java.util.ArrayList;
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
		return sistemaOperatiuCursRepository.findByCodCurs(codSistemaOperatiuCurs);
	}
 
	@Override
	public List<Integer> cercarCodSistemaOperatiuPerCodCurs(Integer codSistemaOperatiuCurs) {
		List<SistemaOperatiuCurs> lSistemaOperatiuCurs = this.cercarSistemaOperatiuCursPerCodCurs(codSistemaOperatiuCurs);
		List<Integer> lCodSistemaOperatiuCurs = new ArrayList<Integer>();
		for (SistemaOperatiuCurs soc : lSistemaOperatiuCurs) {
			lCodSistemaOperatiuCurs.add(soc.getCodSistemaOperatiu());
		}
		return lCodSistemaOperatiuCurs;
	}

	@Override
	public SistemaOperatiuCurs cercarSistemaOperatiuCursPerCodSistemaOperatiuICodCurs(Integer codSistemaOperatiuCurs,
			Integer codCurs) {
		return sistemaOperatiuCursRepository.findOneByCodSistemaOperatiuAndCodCurs(codSistemaOperatiuCurs, codCurs);
	}

	@Override
	public Integer countPerCodSistemaOperatiu(Integer codSistemaOperatiu) {
		return sistemaOperatiuCursRepository.countByCodSistemaOperatiu(codSistemaOperatiu);
	}
	
	
	@Override
	public SistemaOperatiuCurs guardar(SistemaOperatiuCurs sistemaOperatiuCurs) {
		return sistemaOperatiuCursRepository.save(sistemaOperatiuCurs);
	}

	@Override
	public void eliminar(SistemaOperatiuCurs sistemaOperatiuCurs) {
		sistemaOperatiuCursRepository.delete(sistemaOperatiuCurs);	
	}
	
	
}