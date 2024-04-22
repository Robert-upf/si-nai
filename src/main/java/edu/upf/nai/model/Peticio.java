package edu.upf.nai.model;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.context.SecurityContextHolder;

import edu.upf.nai.security.UserDetailsImpl;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Entity
@Table(name="PETICIO")
@Getter
@Setter
@EqualsAndHashCode(of="codPeticio")
@SequenceGenerator(name = "codProgramariSeq", sequenceName = "seq_programari", allocationSize=1, initialValue=1)
public class Peticio {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "codProgramariSeq")
	@Column(name = "cod_peticio")
	private Integer codPeticio;
	
	@Column(name = "cod_curs")
	private Integer codCurs;
	
	@Column(name = "cod_edifici")
	private Integer codEdifici;

	@Column(name = "cod_centre")
	private Integer codCentre;
	
	@Column(name = "desc_Centre")
	private String descCentre;
	
	@Column(name = "cod_estudi")
	private Integer codEstudi;		
	
	@Column(name = "desc_estudi")
	private String descEstudi;	

	@Column(name = "cod_assignatura")
	private Integer codAssignatura;		
	
	@Column(name = "desc_Assignatura")
	private String descAssignatura;
	
	@Column(name = "espai_servidor_prof_sn")
	private String espaiServidorProfSN;
	
	@Column(name = "mb_espai_servidor_prof")
	private Integer mBEspaiServidorProf;
	
	@Column(name = "espai_servidor_est_sn")
	private String espaiServidorEstSN;
	
	@Column(name = "mb_espai_servidor_est")
	private Integer mBEspaiServidorEst;

	@Column(name = "espai_servidor_trimestre1_sn")
	private String espaiServidorTrimestre1SN;
	
	@Column(name = "espai_servidor_trimestre2_sn")
	private String espaiServidorTrimestre2SN;
	
	@Column(name = "espai_servidor_trimestre3_sn")
	private String espaiServidorTrimestre3SN;
	
	@Column(name = "observacions_espai_servidor")
	private String observacionsEspaiServidor;
	
	@Column(name = "observacions_programari")
	private String observacionsProgramari;
	
	@NonNull
	@Column(name = "useralta")
	private String useralta;
  
    @NonNull
    @Column(name = "dataalta")
    @DateTimeFormat (pattern="yyyy-MM-dd HH:mm")
    private LocalDateTime dataalta;

    @Column(name = "usermodi")
    private String usermodi;

    @Column(name = "datamodi")
    @DateTimeFormat (pattern="yyyy-MM-dd HH:mm")
    private LocalDateTime datamodi;

	@OneToMany(mappedBy = "peticio")
	private List<Programari> lProgramari;

	@OneToMany(mappedBy = "peticio")
	private List<Professor> lProfessor;

	@ManyToOne
    @JoinColumn(name = "cod_curs", referencedColumnName = "cod_curs", insertable=false, updatable=false)
    private Curs curs;

	@ManyToOne
    @JoinColumn(name = "cod_edifici", referencedColumnName = "cod_edifici", insertable=false, updatable=false)
    private Edifici edifici;
	
    /************************************************************
     * Mètode que actualitza les dates d'alta i modificació
     ************************************************************/
	@PrePersist
	public void onPrePersist() {
		UserDetailsImpl upfUserDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (upfUserDetails != null) {
			setUseralta(upfUserDetails.getIdUsuari());
		}
		setDataalta(LocalDateTime.now());
	}
	
	@PreUpdate
	public void onPreUpdate() {
		UserDetailsImpl upfUserDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (upfUserDetails != null) {
			setUsermodi(upfUserDetails.getIdUsuari());
		}
		setDatamodi(LocalDateTime.now());
	}	
    
}