package edu.upf.nai.service.interfaces;
 
import java.util.List;

import edu.upf.nai.model.Rol;
 
public interface RolsService {
     
    public Rol cercarRolPerPk(String idrol);
    public List<Rol> cercarRolsPerAdmSN(String AdmSN);

}