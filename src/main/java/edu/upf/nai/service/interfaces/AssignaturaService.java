package edu.upf.nai.service.interfaces;
 
 
import java.util.List;

import edu.upf.nai.model.Assignatura;
 
public interface AssignaturaService {
     
	public Assignatura cercarAssignatura(Integer anyAcademic, Integer codCentre, Integer codEstudi, Integer codAssignatura);
    public List<Assignatura> cercarAssignaturesPerCodAssignatura(Integer codAssignatura);
    public List<Assignatura> cercarAssignaturesPerCodiODescripcio(Integer codAssignatura, String descAssignatura);

}