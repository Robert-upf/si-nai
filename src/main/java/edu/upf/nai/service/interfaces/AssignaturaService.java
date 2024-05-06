package edu.upf.nai.service.interfaces;
 
 
import java.util.List;

import edu.upf.nai.model.Assignatura;
 
public interface AssignaturaService {
     
	public Assignatura cercarAssignatura(Integer anyAcademic, String codCentre, String codEstudi, String codAssignatura);
    public List<Assignatura> cercarAssignaturesPerCodAssignatura(String codAssignatura);
    public List<Assignatura> cercarAssignaturesPerCodiODescripcio(String codAssignatura, String descAssignatura);

}