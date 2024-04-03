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
@Table(name="SISTEMA_OPERATIU")
@Getter
@Setter
@EqualsAndHashCode(of="codSistemaOperatiu")
@SequenceGenerator(name = "codSistemaOperatiuSeq", sequenceName = "seq_sistema_operatiu", allocationSize=1, initialValue=1)
public class SistemaOperatiu {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "codSistemaOperatiuSeq")
    @Column(name = "cod_sistema_operatiu")
    private Integer codSistemaOperatiu;

	@Column(name = "desc_sistema_operatiu")
	private String descSistemaOperatiu;
	
	@OneToMany(mappedBy = "sistemaOperatiu")
	private List<SistemaOperatiuCurs> lSistemaOperatiuCurs;
	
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