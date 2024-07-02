package edu.upf.nai.model;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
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
@Table(name="EDIFICI")
@Getter
@Setter
@EqualsAndHashCode(of="codEdifici")
@SequenceGenerator(name = "codEdificiSeq", sequenceName = "seq_edifici", allocationSize=1, initialValue=1)
public class Edifici {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "codEdificiSeq")
	@Column(name = "cod_edifici")
	private Integer codEdifici;
	
	@Column(name = "desc_edifici")
	private String descEdifici;

	@Column(name = "correu")
	private String correu;	
	
	@Column(name = "visible_sn")
	private String visibleSn;

	@Column(name = "mostrar_vdi_i_cluster_sn")
	private String mostrarVDIIClusterSN;
	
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
    
	@OneToMany(mappedBy = "edifici")
	private List<Peticio> lPeticio;	
	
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