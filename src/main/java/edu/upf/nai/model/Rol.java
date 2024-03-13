package edu.upf.nai.model;
 
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.context.SecurityContextHolder;

import edu.upf.nai.security.UserDetailsImpl;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
 
@Entity
@Table(name="ROLS")
@Getter
@Setter
@EqualsAndHashCode(of="idRol")

public class Rol implements Serializable{
	
	private static final long serialVersionUID = -1799233159953004147L;

	@Id
    @Column(name = "idrol")
    private String idRol;
     
    @Column(name = "memo")
    private String memo;
     
    @Column(name = "useralta")
    private String useralta;
    
    @Column(name = "dataalta")
    @DateTimeFormat (pattern="yyyy-MM-dd HH:mm") 
    private LocalDateTime dataalta;
    
    @Column(name = "usermodi")
    private String usermodi;
    
    @Column(name = "datamodi")
    @DateTimeFormat (pattern="yyyy-MM-dd HH:mm") 
    private LocalDateTime datamodi;
    
    @ManyToMany(mappedBy="rols")
    private List<Usuari> usuaris;
    
    @Column(name = "adm_sn")
    private String admSN;
    
    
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