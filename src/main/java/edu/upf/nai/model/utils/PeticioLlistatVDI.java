package edu.upf.nai.model.utils;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PeticioLlistatVDI {
	
	private Integer codPeticio;
	private Integer trimestre;
	private String codAssignatura;
	private String descAssignatura;
	private String descEdifici;
	private Integer numAlumnesVDI;


	public PeticioLlistatVDI(Integer codPeticio, Integer trimestre, String codAssignatura, String descAssignatura,
			String descEdifici, Integer numAlumnesVDI) {
		super();
		this.codPeticio = codPeticio;
		this.trimestre = trimestre;
		this.codAssignatura = codAssignatura;
		this.descAssignatura = descAssignatura;
		this.descEdifici = descEdifici;
		this.numAlumnesVDI = numAlumnesVDI;
	}
}