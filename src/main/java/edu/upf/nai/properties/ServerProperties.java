package edu.upf.nai.properties;
 
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
 
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
 
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "server")
public class ServerProperties {
 
    @NonNull
    private String port;
 
    @NonNull
    private String servletContextPath;
 
}