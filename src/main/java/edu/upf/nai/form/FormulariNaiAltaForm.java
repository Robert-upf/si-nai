package edu.upf.nai.form;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FormulariNaiAltaForm {

	private Integer codAssignatura;
	private Integer codEdificiAssig;
	private List<Integer> lProfessors;
}