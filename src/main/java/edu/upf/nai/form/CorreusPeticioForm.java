package edu.upf.nai.form;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CorreusPeticioForm implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Integer codPeticio;

	@NotNull(message = "{error.peticio.reenviament.correu.null}")
	private List<String> lCorreuElectronic;
	
}