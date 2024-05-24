package edu.upf.nai.form;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import edu.upf.nai.model.SistemaOperatiuCurs;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CursForm implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Integer codCurs;
	
	@NotNull(message = "{error.curs.anyacademic.null}")
	@Min(value = 1995, message ="{error.curs.anyacademic.min}")
	@Max(value = 4000, message ="{error.curs.anyacademic.max}")
	private Integer anyAcademic;
	
	@NotBlank(message = "{error.curs.cursacademic.null}")
	private String cursAcademic;
	
	private String cursDefecteSN;
	private String visibleSN;
	
	@NotNull(message = "{error.curs.sistemes.operatius.null}")
	private List<Integer> lCodSistemaOperatiu;
	
}