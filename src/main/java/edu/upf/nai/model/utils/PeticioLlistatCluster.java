package edu.upf.nai.model.utils;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PeticioLlistatCluster {
	
	private Integer codPeticio;
	private Integer trimestre;
	private String codAssignatura;
	private String descAssignatura;
	private String descEdifici;
	private Integer numAlumnesCluster;
	@DateTimeFormat (pattern="yyyy-MM-dd")
	private LocalDate dataIniCluster;
	@DateTimeFormat (pattern="yyyy-MM-dd")
	private LocalDate dataFiCluster;
	@DateTimeFormat (pattern="yyyy-MM-dd")
	private LocalDate dataFiServeiCluster;


	public PeticioLlistatCluster(Integer codPeticio, Integer trimestre, String codAssignatura, String descAssignatura,
			String descEdifici, Integer numAlumnesCluster, LocalDate dataIniCluster, LocalDate dataFiCluster, LocalDate dataFiServeiCluster) {
		super();
		this.codPeticio = codPeticio;
		this.trimestre = trimestre;
		this.codAssignatura = codAssignatura;
		this.descAssignatura = descAssignatura;
		this.descEdifici = descEdifici;
		this.numAlumnesCluster = numAlumnesCluster;
		this.dataIniCluster = dataIniCluster;
		this.dataFiCluster = dataFiCluster;
		this.dataFiServeiCluster = dataFiServeiCluster;
	}
}