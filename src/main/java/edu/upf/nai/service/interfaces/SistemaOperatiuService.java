package edu.upf.nai.service.interfaces;
 
 
import java.util.List;

import edu.upf.nai.model.SistemaOperatiu;
 
public interface SistemaOperatiuService {
     
    public SistemaOperatiu cercarSistemaOperatiuPerCodSistemaOperatiu(Integer codSistemaOperatiu);
    
    public List<SistemaOperatiu> cercaTots();

}