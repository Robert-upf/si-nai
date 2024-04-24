package edu.upf.nai.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Service;

import edu.upf.nai.model.Programari;
import edu.upf.nai.repository.ProgramariRepository;
import edu.upf.nai.service.interfaces.ProgramariService;
 
/**
 * Implementació de la interfície ProgramariService.
 * Conté la lògica de negoci relacionada amb l'objecte Programari.
 *
 * @see upf.edu.nai.model.Programari
 * @see upf.edu.nai.repository.ProgramariRepository
 *
 */

@Service
@Configurable
public class ProgramariServiceImpl implements ProgramariService {
     
    @Autowired
    private ProgramariRepository programariRepository; 
     
    @Override
    public Programari cercarProgramariPerCodProgramari(Integer codProgramari) {   
    	return programariRepository.findOneByCodProgramari(codProgramari);
    }

	@Override
	public List<Programari> cercarProgramariPerCodPeticio(Integer codPeticio) {
		return programariRepository.findByCodPeticio(codPeticio);
	}

	@Override
	public List<Programari> cercarProgramariPerCodCurs(Integer codCurs) {
		return programariRepository.findByCodCurs(codCurs);
	}
    
}