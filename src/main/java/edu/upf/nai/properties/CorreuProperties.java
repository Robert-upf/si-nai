package edu.upf.nai.properties;
 
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
 
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
 
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "correu")
public class CorreuProperties {
     
    @NonNull
    private String source;
     
    @NonNull
    private String detailType;
    
    @NonNull
    private String sender;
    
    @NonNull
    private String toAddress;
    
    @NonNull
    private String templateConfirmacioPeticio;

}