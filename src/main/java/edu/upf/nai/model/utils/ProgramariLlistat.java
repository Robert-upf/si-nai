package edu.upf.nai.model.utils;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProgramariLlistat {

	private Integer codProgramari;
	private Integer trimestre;
	private String descProgramari;
	private String descSistemaOperatiu;
	private String descEdifici;
	private Integer codPeticio;
	private String observacionsPeticio;

	public ProgramariLlistat(Integer codProgramari, Integer trimestre, String descProgramari, String descSistemaOperatiu, String descEdifici, Integer codPeticio, String observacionsPeticio) {
		super();		
		this.codProgramari = codProgramari;
		this.trimestre = trimestre;
		this.descProgramari = descProgramari;
		this.descSistemaOperatiu = descSistemaOperatiu;
		this.descEdifici = descEdifici;
		this.codPeticio = codPeticio;
		this.observacionsPeticio = observacionsPeticio;
	}

}
