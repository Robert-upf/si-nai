package edu.upf.nai.form;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import edu.upf.nai.model.Edifici;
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