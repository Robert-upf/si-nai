package edu.upf.nai.form;

import java.io.Serializable;

import javax.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SistemaOperatiuForm implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Integer codSistemaOperatiu;
	
	@NotBlank(message = "{error.sisop.descripcio.null}")
	private String descSistemaOperatiu;
	
	private String visibleSN;
		
}