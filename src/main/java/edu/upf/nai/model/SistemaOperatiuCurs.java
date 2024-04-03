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
@Table(name="SISTEMA_OPERATIU_CURS")
@Getter
@Setter
@EqualsAndHashCode(of="codSistemaOperatiuCurs")
@SequenceGenerator(name = "codSistemaOperatiuCursSeq", sequenceName = "seq_sistema_operatiu_curs", allocationSize=1, initialValue=1)
public class SistemaOperatiuCurs {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "codSistemaOperatiuCursSeq")
    @Column(name = "cod_sistema_operatiu_curs")
    private Integer codSistemaOperatiuCurs;

    @Column(name = "cod_curs")
    private Integer codCurs;
    
    @Column(name = "cod_sistema_operatiu")
    private Integer codSistemaOperatiu;

    @Column(name = "ordre")
    private Integer ordre;
    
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