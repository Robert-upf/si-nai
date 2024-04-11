package edu.upf.nai.form;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FormulariNaiAltaForm {

	private Integer codCurs;
	private Integer codCentre;
	private String descCentre;
	private Integer codEstudi;
	private String descEstudi;
	private Integer codAssignatura;
	private String descAssignatura;
	private Integer codEdificiAssig;
	private List<Integer> lProfessors;
}
