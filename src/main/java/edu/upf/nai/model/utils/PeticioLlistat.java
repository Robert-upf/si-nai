package edu.upf.nai.model.utils;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PeticioLlistat {
	
	private Integer codPeticio;
	private Integer trimestre;
	private Integer codAssignatura;
	private String descAssignatura;
	private String descEdifici;
	private Integer mBProf;
	private Integer mBEst;
	private String observacionsEspai;


	public PeticioLlistat(Integer codPeticio, Integer trimestre, Integer codAssignatura, String descAssignatura,
			String descEdifici, Integer mBProf, Integer mBEst, String observacionsEspai) {
		super();
		this.codPeticio = codPeticio;
		this.trimestre = trimestre;
		this.codAssignatura = codAssignatura;
		this.descAssignatura = descAssignatura;
		this.descEdifici = descEdifici;
		this.mBProf = mBProf;
		this.mBEst = mBEst;
		this.observacionsEspai = observacionsEspai;
	}
}