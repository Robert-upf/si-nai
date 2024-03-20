package edu.upf.nai.model;
 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
 
@Entity
@Table(name="rol")
@Getter
@Setter
@EqualsAndHashCode(of = "id")
public class Rol {
	
    @Id
    @Column(name = "id_rol")
    private String id;
    
    @Column(name = "descripcio")
    private String descripcio;
      
}