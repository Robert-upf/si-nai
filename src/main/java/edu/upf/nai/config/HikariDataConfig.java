package edu.upf.nai.config;
 
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
 
import com.zaxxer.hikari.HikariDataSource;
 
import lombok.extern.slf4j.Slf4j;
  
/**
 * Classe de configuració de l'aplicació.
 * <p>
 * Una de les dues implementacions de la interfície DataConfig.
 * <p>
 * Aquesta classe configura un datasource Hikari.
 *
 */
@Configuration
@Profile("!TEST")
@Slf4j
public class HikariDataConfig implements DataConfig {
  
    @Bean
    @ConfigurationProperties("spring.datasource.hikari")
    public HikariDataSource dataSource() {
        log.info("Creant Hikari datasource");  
         
        return DataSourceBuilder.create().type(HikariDataSource.class).build();
    }
     
}