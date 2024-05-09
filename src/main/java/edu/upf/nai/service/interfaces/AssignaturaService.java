package edu.upf.nai.service.interfaces;
 
 
import java.util.List;

import edu.upf.nai.model.Assignatura;
 
public interface AssignaturaService {
     
	public Assignatura cercarAssignatura(Integer anyAcademic, String codCentre, String codEstudi, String codAssignatura);
    public List<Assignatura> cercarAssignaturesPerCodAssignatura(Integer anyAcademic, String codAssignatura);
    public List<Assignatura> cercarAssignaturesPerCodiODescripcio(Integer anyAcademic, String codAssignatura, String descAssignatura);

}