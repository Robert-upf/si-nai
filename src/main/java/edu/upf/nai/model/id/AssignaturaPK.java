package edu.upf.nai.model.id;

import java.io.Serializable;

import javax.persistence.Embeddable;

import lombok.Data;
import lombok.EqualsAndHashCode;


@Embeddable
@Data
@EqualsAndHashCode(of={"anyAcademic", "codCentre", "codEstudi", "codAssignatura"})
public class AssignaturaPK implements Serializable{
	
	private static final long serialVersionUID = 1L;


    private Integer anyAcademic;
	
	private String codCentre;
		
	private String codEstudi;
	
	private String codAssignatura;

	public AssignaturaPK(){}
	
	public AssignaturaPK(Integer anyAcademic, String codCentre, String codEstudi, String codAssignatura) {
		this.anyAcademic = anyAcademic;
		this.codCentre = codCentre;
		this.codEstudi = codEstudi;
		this.codAssignatura = codAssignatura;
	}
	
}