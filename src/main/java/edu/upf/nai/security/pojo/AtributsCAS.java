package edu.upf.nai.security.pojo;
 
import org.springframework.util.StringUtils;
 
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
 
/**
 * Objecte POJO que encapsula els atributs CAS que necessitem a Model
 *
 */
@Getter
@Setter
@ToString
public class AtributsCAS {
     
    private String userCAS;
    private String nom;
    private String cognom1;
    private String cognom2;
    private String alies;
    private String mailCorporatiu;
    private Boolean esUsuariFinal;
     
    public String getNis() {
        if(StringUtils.hasLength(this.userCAS)) {
            return null;
        }
        try {
            return this.userCAS.substring(1);
        } catch (NumberFormatException e) {
            return null;
        }
    }
 
}
