package edu.upf.nai.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="EDIFICI")
@Getter
@Setter

public class Edifici {
	
	@Id
	@Column(name = "cod_edifici")
	private Integer codEdifici;
	
	@Column(name = "desc_edifici")
	private String descEdifici;
	
	@Column(name = "correu")
	private String correu;
	
	@Column(name = "visible_SN")
	private String visibleSN;
	
}