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
@Table(name="PROGRAMARI")
@Getter
@Setter
@EqualsAndHashCode(of="codProgramari")
@SequenceGenerator(name = "codProgramariSeq", sequenceName = "seq_programari", allocationSize=1, initialValue=1)
public class Programari {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "codProgramariSeq")
	@Column(name = "cod_programari")
	private Integer codProgramari;
	
	@Column(name = "cod_curs")
	private Integer codCurs;

	@Column(name = "cod_peticio")
	private Integer codPeticio;
	
	@Column(name = "desc_programari")
	private String descProgramari;	
	
	@Column(name = "trimestre1_sn")
	private String trimestre1SN;
	
	@Column(name = "trimestre2_sn")
	private String trimestre2SN;
	
	@Column(name = "trimestre3_sn")
	private String trimestre3SN;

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
	
	@OneToMany(mappedBy = "programari")
	private List<ProgramariSistemaOperatiu> lProgramariSistemaOperatiu;	
	
	@ManyToOne
    @JoinColumn(name = "cod_curs", referencedColumnName = "cod_curs", insertable=false, updatable=false)
    private Curs curs;

	@ManyToOne
	@JoinColumn(name = "cod_peticio", referencedColumnName = "cod_peticio", insertable=false, updatable=false)
	private Peticio peticio;
	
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