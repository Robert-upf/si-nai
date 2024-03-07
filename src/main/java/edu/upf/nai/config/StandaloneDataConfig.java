package edu.upf.nai.config;
 
import javax.sql.DataSource;
 
import lombok.extern.slf4j.Slf4j;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import edu.upf.nai.properties.PostgresSQLProperties;
 
/**
 * Classe de configuració de l'aplicació.
 * <p>
 * Una de les tres implementacions de la interfície DataConfig.
 * <p>
 * Aquesta classe configura una connexió directa a la base de dades que fariem servir en Tomcat.
 * <p>
 * Abans això ho configuravem a l'applicationContext-dataSource.xml, veure exemple a GAP
 *
 */
@Configuration
@Profile({"DES"})
@Slf4j
public class StandaloneDataConfig implements DataConfig {
     
    @Autowired
    private PostgresSQLProperties postgresSQLProperties;
	
    @Bean
    public DataSource dataSource() {
        log.info("Creant connexió directa a bdd");
         
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUrl(postgresSQLProperties.getDatabaseUrl());
        dataSource.setUsername(postgresSQLProperties.getUsername());
        dataSource.setPassword(postgresSQLProperties.getPassword());
        dataSource.setDriverClassName(postgresSQLProperties.getDriverClassName());
 
        return dataSource;
    }
 
}