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

	@OneToMany(mappedBy = "sistemaOperatiuCurs")
	private List<ProgramariSistemaOperatiu> lProgramariSistemaOperatiu;    
    
	@ManyToOne
    @JoinColumn(name = "cod_curs", referencedColumnName = "cod_curs", insertable=false, updatable=false)
    private Curs curs;
    
    @ManyToOne
    @JoinColumn(name = "cod_sistema_operatiu", referencedColumnName = "cod_sistema_operatiu", insertable=false, updatable=false)
    private SistemaOperatiu sistemaOperatiu;
    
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