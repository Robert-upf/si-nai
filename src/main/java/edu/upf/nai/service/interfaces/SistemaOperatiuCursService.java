package edu.upf.nai.service.interfaces;
 
 
import java.util.List;

import edu.upf.nai.model.SistemaOperatiuCurs;
 
public interface SistemaOperatiuCursService {
     
    public SistemaOperatiuCurs cercarSistemaOperatiuCursPerCodSistemaOperatiuCurs(Integer codSistemaOperatiuCurs);
    
    public List<SistemaOperatiuCurs> cercarSistemaOperatiuCursPerCodCurs(Integer codSistemaOperatiuCurs);

}