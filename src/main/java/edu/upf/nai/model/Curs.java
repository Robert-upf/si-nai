package edu.upf.nai.model;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Entity
@Table(name="CURS")
@Getter
@Setter
@EqualsAndHashCode(of="codCurs")
@SequenceGenerator(name = "codCursSeq", sequenceName = "seq_curs", allocationSize=1, initialValue=1)
public class Curs {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "codCursSeq")
    @Column(name = "cod_curs")
    private Integer codCurs;
	
	@Column(name = "anyacade")
	private Integer anyAcademic;
	
	@Column(name = "cursacad")
	private String cursAcademic;
	
	@Column(name = "curs_defecte_sn")
	private String cursDefecteSn;
	
	@Column(name = "visible_sn")
	private String visibleSn;
	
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
    
	@OneToMany(mappedBy = "curs")
	private List<SistemaOperatiuCurs> lSistemaOperatiuCurs;
	
	@OneToMany(mappedBy = "curs")
	private List<Programari> lProgramari;
	
	@OneToMany(mappedBy = "curs")
	private List<Peticio> lPeticio;
	
}