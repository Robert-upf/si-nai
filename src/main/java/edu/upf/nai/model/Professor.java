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
@Table(name="PROFESSOR")
@Getter
@Setter
@EqualsAndHashCode(of="codProfessor")
@SequenceGenerator(name = "codProfessorSeq", sequenceName = "seq_professor", allocationSize=1, initialValue=1)
public class Professor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "codProfessorSeq")
	@Column(name = "cod_professor")
	private Integer codProfessor;

	@Column(name = "cod_peticio")
	private Integer codPeticio;

	@Column(name = "nis")
	private Integer nis;	
	
	@Column(name = "nomcomplet")
	private String nomComplet;
	
	@Column(name = "telefon")
	private String telefon;
	
	@Column(name = "despatx")
	private String despatx;
	
	@Column(name = "correu")
	private String correu;
	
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