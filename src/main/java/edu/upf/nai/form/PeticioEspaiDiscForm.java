package edu.upf.nai.form;

import java.io.Serializable;

import javax.validation.constraints.Min;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PeticioEspaiDiscForm implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Integer codPeticio;
	private String codAssignatura;	
	private String descAssignatura;
	private String espaiServidorProfSN;
	private Integer mBEspaiServidorProf;
	private String espaiServidorEstSN;
	private Integer mBEspaiServidorEst;
	private String trimEspaiDisc1SN;
	private String trimEspaiDisc2SN;
	private String trimEspaiDisc3SN;
	private String observacionsEspai;
}