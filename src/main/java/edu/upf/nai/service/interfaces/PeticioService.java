package edu.upf.nai.service.interfaces;
 
 
import java.util.List;

import edu.upf.nai.model.Peticio;
 
public interface PeticioService {
     
    public Peticio cercarPeticioPerCodPeticio(Integer codPeticio);
    
    public List<Peticio> filtrarPerCursEdificiTrimestres(Integer codCurs, Integer codEdifici, String trim1, String trim2, String trim3);

    public List<Peticio> filtrarPerVDICursEdificiTrimestres(Integer codCurs, Integer codEdifici, String trim1, String trim2, String trim3);

    public List<Peticio> filtrarPerClusterCursEdificiTrimestres(Integer codCurs, Integer codEdifici, String trim1, String trim2, String trim3);
    
    public List<Peticio> filtrarPerCursEdifici(Integer codCurs, Integer codEdifici);
    
    public Integer countPerCodCurs(Integer codCurs);
    
    public Peticio guardarPeticio(Peticio peticio);
    
    public void eliminarPeticio(Peticio peticio);
    
    public Integer countPerEdifici(Integer codEdifici);

}