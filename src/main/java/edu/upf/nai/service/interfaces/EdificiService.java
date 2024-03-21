package edu.upf.nai.service.interfaces;
 
import java.util.List;

import edu.upf.nai.model.Edifici;
 
public interface EdificiService {
     
    public Edifici cercarEdificiPerCod(Integer codEdifici);
    
    public List<Edifici> getEdificisVisibles(String visibleSN);
 
}