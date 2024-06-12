package edu.upf.nai.service.interfaces;
 
 
import java.util.List;

import edu.upf.nai.model.Programari;
 
public interface ProgramariService {
     
    public Programari cercarProgramariPerCodProgramari(Integer codProgramari);
    
    public List<Programari> cercarProgramariPerCodPeticio(Integer codPeticio);
    
    public List<Programari> cercarProgramariPerCodCurs(Integer codCurs);
    
    public List<Programari> filtrarPerCursEdificiTrimestres(Integer codCurs, Integer codEdifici, String trim1, String trim2, String trim3);
    
}