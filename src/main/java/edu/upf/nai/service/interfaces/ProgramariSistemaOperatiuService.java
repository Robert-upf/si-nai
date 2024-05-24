package edu.upf.nai.service.interfaces;
 
 
import java.util.List;

import edu.upf.nai.model.ProgramariSistemaOperatiu;
 
public interface ProgramariSistemaOperatiuService {
     
    public ProgramariSistemaOperatiu cercarProgramariSistemaOperatiuPerCodProgramariSistemaOperatiu(Integer codProgramariSistemaOperatiu);
    
    public List<ProgramariSistemaOperatiu> cercarProgramariSistemaOperatiuPerCodProgramari(Integer codProgramari);
    
    public List<ProgramariSistemaOperatiu> cercarProgramariSistemaOperatiuPerCodSistemaOperatiuCurs(Integer codSistemaOperatiuCurs);
    
    public Integer countPerCodSistemaOperatiuCurs(Integer codSistemaOperatiuCurs);

}