package edu.upf.nai.service.interfaces;
 
import java.util.List;

import edu.upf.nai.model.Usuari;
 
public interface UsuariService {
     
    public Usuari cercarUsuariPerPk(Integer integer);
    /*public boolean usuariAutoritzat(Agenda agenda, Locale locale, String nis, String mail) throws Exception;
    public boolean isUserAdmin(String nis);
    public List<Usuari> cercaUsuariPerNisAndRol(GestUsuCercaForm gestUsuCercaForm);
    public Usuari alta(Usuari usuari);
    public void baixa(String nis);
    
    public List<Usuari> cercarUsuarisSau(GestUsuCercaForm gestUsuCercaForm);
    */
}