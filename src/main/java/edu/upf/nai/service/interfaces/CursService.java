package edu.upf.nai.service.interfaces;
 
 
import edu.upf.nai.model.Curs;
 
public interface CursService {
     
    public Curs cercarCursPerCodCurs(Integer codCurs);
 
    public Curs getCursDefecteSn(String cursDefecte);
}