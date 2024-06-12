package edu.upf.nai.service.interfaces;
 
import java.util.List;

import edu.upf.nai.model.Usuari;
 
public interface UsuariService {
     
    public Usuari cercarUsuariPerPk(Integer integer);
    
    public List<Usuari> cercaTots();
    
    public Usuari guardarUsuari(Usuari usuari);
    
    public void eliminarUsuari(Usuari usuari);
    
}