package edu.upf.nai.properties;
 
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
 
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
 
/**
 * Classe que s'utilitza per accedir a les properties d'Hibernate del fitxer application-?entorn?.yml que correspongui segons l'entorn
 *
 */
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "api-urls")
public class ApiUrlsProperties {
     
    @NonNull
    private String uriDirectori;
     
    @NonNull
    private String uriCercaPerNom;
    
    @NonNull
    private String uriCercaPerNis;

    @NonNull
    private String uriNotification;
    
}