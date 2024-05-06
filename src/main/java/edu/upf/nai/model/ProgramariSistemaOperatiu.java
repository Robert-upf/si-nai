package edu.upf.nai.model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name="PROGRAMARI_SISTEMA_OPERATIU")
@Getter
@Setter
@EqualsAndHashCode(of="codProgramariSistemaOperatiu")
@SequenceGenerator(name = "codProgramariSistemaOperatiuSeq", sequenceName = "seq_programari_sistema_operatiu", allocationSize=1, initialValue=1)
public class ProgramariSistemaOperatiu {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "codProgramariSistemaOperatiuSeq")
	@Column(name = "cod_programari_sistema_operatiu")
	private Integer codProgramariSistemaOperatiu;

	@Column(name = "cod_programari")
	private Integer codProgramari;
	
	@Column(name = "cod_sistema_operatiu_curs")
	private Integer codSistemaOperatiuCurs;
	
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
    
	@ManyToOne
	@JoinColumn(name = "cod_programari", referencedColumnName = "cod_programari", insertable=false, updatable=false)
	private Programari programari;

	@ManyToOne
	@JoinColumn(name = "cod_sistema_operatiu_curs", referencedColumnName = "cod_sistema_operatiu_curs", insertable=false, updatable=false)
	private SistemaOperatiuCurs sistemaOperatiuCurs;    
	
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