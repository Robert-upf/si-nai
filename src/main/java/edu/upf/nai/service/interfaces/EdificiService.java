package edu.upf.nai.service.interfaces;
 
import java.util.List;

import edu.upf.nai.model.Edifici;
import edu.upf.nai.model.SistemaOperatiu;
 
public interface EdificiService {
 
	public List<Edifici> cercarEdificis();
    public Edifici cercarEdificiPerCod(Integer codEdifici);
    
    public List<Edifici> getEdificisVisibles(String visibleSn);
    
    public Edifici cercarEdificiPerDescricpioIgnoreCase(String descEdifici);
 
    public Edifici guardarEdifici(Edifici edifici);
    
    public void eliminarEdifici(Edifici edifici);
}