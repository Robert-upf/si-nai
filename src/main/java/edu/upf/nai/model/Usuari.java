package edu.upf.nai.model;
 
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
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
@Table(name="USUARIS")
@Getter
@Setter
@EqualsAndHashCode(of="nis")
public class Usuari  implements Serializable{
   
	private static final long serialVersionUID = -9202559648888309889L;

	@Id
    @Column(name = "nis")
    private String nis;
     
    @Column(name = "nomcomplet")
    private String nomComplet;
    
    @ManyToOne(fetch = FetchType.LAZY)
	@JoinColumns({
		@JoinColumn(name="default_rol", referencedColumnName="idrol")
	})
	private Rol defaultRol;
     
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
    
    @ManyToMany
    @JoinTable(name="usuaris_rols",
    			joinColumns=@JoinColumn(name="nis"),
    			inverseJoinColumns=@JoinColumn(name="idrol"))
    private List<Rol> rols; 
    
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