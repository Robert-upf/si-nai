package edu.upf.nai.service.interfaces;
 
 
import java.util.List;

import edu.upf.nai.model.Curs;
import edu.upf.nai.model.SistemaOperatiuCurs;
 
public interface SistemaOperatiuCursService {
     
    public SistemaOperatiuCurs cercarSistemaOperatiuCursPerCodSistemaOperatiuCurs(Integer codSistemaOperatiuCurs);
    
    public List<SistemaOperatiuCurs> cercarSistemaOperatiuCursPerCodCurs(Integer codSistemaOperatiuCurs);
    
    public List<Integer> cercarCodSistemaOperatiuPerCodCurs(Integer codSistemaOperatiuCurs);
    
    public SistemaOperatiuCurs cercarSistemaOperatiuCursPerCodSistemaOperatiuICodCurs(Integer codSistemaOperatiuCurs, Integer codCurs);
    
    public SistemaOperatiuCurs guardar(SistemaOperatiuCurs sistemaOperatiuCurs);
    
    public void eliminar(SistemaOperatiuCurs sistemaOperatiuCurs);

}