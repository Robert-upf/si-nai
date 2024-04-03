package edu.upf.nai.model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;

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
	private String trimestre1Sn;
	
	@Column(name = "trimestre2_sn")
	private String trimestre2Sn;
	
	@Column(name = "trimestre3_sn")
	private String trimestre3Sn;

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
}