package edu.upf.nai.form;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorForm {
	
	private Exception excepcio;
	
	private String missatge;

}
