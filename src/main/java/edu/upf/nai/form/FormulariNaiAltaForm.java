package edu.upf.nai.form;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FormulariNaiAltaForm {
	
	private Integer codPeticio;
	private Integer codCurs;
	private String codAssignatura;
	private String descAssignatura;
	private String codCentre;
	private String descCentre;
	private String codEstudi;
	private String descEstudi;
	private Integer codEdificiAssig;
	private List<String> lNomProfessor;
	private List<String> lNisProfessor;
	private List<String> lTelefonProfessor;
	private List<String> lDespatxProfessor;
	private List<String> lEmailProfessor;
	private List<String> lProgramari;
	private List<String> lTrim;
	private List<String> lSOs;
	private String observacionsProgr;
	private String espaiServidorProfSN;
	private String espaiServidorEstSN;
	private Integer mBEspaiServidorProf;
	private Integer mBEspaiServidorEst;
	private String trimEspaiDisc1SN;
	private String trimEspaiDisc2SN;
	private String trimEspaiDisc3SN;
	private String observacionsEspai;
}
