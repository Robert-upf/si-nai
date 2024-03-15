package edu.upf.nai.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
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

/*@Data*/
@Entity
/*@IdClass(UsuariRolPK.class)*/
@Table(name="USUARI_ROL")
@EqualsAndHashCode(of={"codUsuariRol"})
public class UsuariRol implements Serializable {
	
	private static final long serialVersionUID = -8107483974560904731L;

	@Id
	@Column(name="cod_usuari_rol")
	private Usuari codUsuariRol;
	
	@Column(name = "nis")
    private Integer nis;
	
	@Column(name = "id_rol")
    private String idRol;
	
	@Column(name="useralta", updatable = false)
	private String userAlta;
	
	@Column(name="dataalta", updatable = false)
	@DateTimeFormat (pattern="yyyy-MM-dd HH:mm") 	
	private LocalDateTime dataAlta;

	@Column(name="usermodi", insertable = false)
	private String userModi;

	@Column(name="datamodi", insertable = false)
	@DateTimeFormat (pattern="yyyy-MM-dd HH:mm") 
	private LocalDateTime dataModi;	
	

	/************************************************************
     * Mètode que actualitza les dates d'alta i modificació
     ************************************************************/
	/*@PrePersist
    public void onPrePersist() {
        UserDetailsImpl upfUserDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (upfUserDetails != null) {
            setUserAlta(upfUserDetails.getIdUsuari());
        }
        setDataAlta(LocalDateTime.now());
    }
    
    @PreUpdate
    public void onPreUpdate() {
        UserDetailsImpl upfUserDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (upfUserDetails != null) {
            setUserModi(upfUserDetails.getIdUsuari());
        }
        setDataModi(LocalDateTime.now());
    } 
    */		
}