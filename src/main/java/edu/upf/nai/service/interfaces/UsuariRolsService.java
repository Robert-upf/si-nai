package edu.upf.nai.service.interfaces;

import java.util.List;

import edu.upf.nai.model.UsuariRol;
 
public interface UsuariRolsService {
     
    public List<UsuariRol> cercarRolsPerUsuari(String nis);
    
 
}