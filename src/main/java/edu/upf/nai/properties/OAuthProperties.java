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
@ConfigurationProperties(prefix = "o-auth")
public class OAuthProperties {
     
    @NonNull
    private String clientID;
     
    @NonNull
    private String secretID;
    
    @NonNull
    private String clientRegistrationId;
    
    @NonNull
    private String scopeDirectori;
    
    @NonNull
    private String scopeIdentitat;
    
    @NonNull
    private String scopeNotifications;
    
    @NonNull
    private String tokenUri;
     
}