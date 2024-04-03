package edu.upf.nai.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Entity
@Table(name="ASSIGNATURA")
@Getter
@Setter

public class Assignatura {
/*	
	@Embeddable
	public static class PkAssignatura implements Serializable{
		
		private static final long serialVersionUID = 1L;

		@Column(name = "cod_assignatura")
		private Integer codAssignatura; 
		
		@Column(name = "desc_centre")
		private String descCentre;
	}
	
	
	@Id
	private PkAssignatura pkAssignatura; 
*/	
	@Id
	@Column(name = "cod_assignatura")
	private Integer codAssignatura;
	
	@Column(name = "anyacade")
    private Integer anyAcademic;
	
	@Column(name = "cod_centre")
	private Integer codCentre;
	
	@Column(name = "desc_centre")
	private String descCentre;
	
	@Column(name = "cod_estudi")
	private Integer codEstudi;
	
	@Column(name = "desc_estudi")
	private String descEstudi;
	
	@Column(name = "desc_assignatura")
	private String descAssignatura;
	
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