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
public class EdificiForm implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Integer codEdifici;
	private String  desc_edifici;
	private String  correu;
	private String  visibleSN;
	@DateTimeFormat (pattern="yyyy-MM-dd") 
	private LocalDate dataInici;
	@DateTimeFormat (pattern="yyyy-MM-dd") 
	private LocalDate dataFi;
	private List<Edifici> llistaEdificis;
}