package edu.upf.nai.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.ProgramariSistemaOperatiu;
import edu.upf.nai.repository.ProgramariSistemaOperatiuRepository;
import edu.upf.nai.service.interfaces.ProgramariSistemaOperatiuService;
 
/**
 * Implementació de la interfície ProgramariSistemaOperatiuService.
 * Conté la lògica de negoci relacionada amb l'objecte ProgramariSistemaOperatiu.
 *
 * @see upf.edu.nai.model.ProgramariSistemaOperatiu
 * @see upf.edu.nai.repository.ProgramariSistemaOperatiuRepository
 *
 */

@Service
@Configurable
public class ProgramariSistemaOperatiuServiceImpl implements ProgramariSistemaOperatiuService {
     
    @Autowired
    private ProgramariSistemaOperatiuRepository programariSistemaOperatiuRepository; 
     
    @Override
    public ProgramariSistemaOperatiu cercarProgramariSistemaOperatiuPerCodProgramariSistemaOperatiu(Integer codProgramariSistemaOperatiu) {   
    	return programariSistemaOperatiuRepository.findOneByCodProgramariSistemaOperatiu(codProgramariSistemaOperatiu);
    }

	@Override
	public List<ProgramariSistemaOperatiu> cercarProgramariSistemaOperatiuPerCodProgramari(Integer codProgramari) {
		return programariSistemaOperatiuRepository.findByCodProgramari(codProgramari);
	}

	@Override
	public List<ProgramariSistemaOperatiu> cercarProgramariSistemaOperatiuPerCodSistemaOperatiuCurs(
			Integer codSistemaOperatiuCurs) {
		return programariSistemaOperatiuRepository.findByCodSistemaOperatiuCurs(codSistemaOperatiuCurs);
	}

	@Override
	public Integer countPerCodSistemaOperatiuCurs(Integer codSistemaOperatiuCurs) {
		return programariSistemaOperatiuRepository.countByCodSistemaOperatiuCurs(codSistemaOperatiuCurs);
	}
    
}