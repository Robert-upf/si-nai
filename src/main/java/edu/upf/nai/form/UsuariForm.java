package edu.upf.nai.form;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuariForm implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Integer nis;
	private String  nom;
	private String  rol;
	
}