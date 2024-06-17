package edu.upf.nai.config;
 
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.MessageFormat;

import org.jasig.cas.client.validation.Cas20ServiceTicketValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.cas.ServiceProperties;
import org.springframework.security.cas.authentication.CasAuthenticationProvider;
import org.springframework.security.cas.web.CasAuthenticationEntryPoint;
import org.springframework.security.cas.web.CasAuthenticationFilter;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import edu.upf.nai.properties.CasProperties;
import edu.upf.nai.security.CasUserDetailsService;
 
/**
 * Classe de configuració de l'aplicació.
 *
 */
@Configuration
@EnableWebSecurity
public class ApplicationSecurity extends WebSecurityConfigurerAdapter {
 
    @Autowired
    private CasProperties casProperties;
 
    @Autowired
    private CasUserDetailsService casUserDetailsService;
 
    @Bean
    public ServiceProperties serviceProperties() throws UnknownHostException {
        ServiceProperties serviceProperties = new ServiceProperties();
        serviceProperties.setService(getUrlWithHostName(casProperties.getValidateUrl()));
        serviceProperties.setSendRenew(false);
        return serviceProperties;
    }
 
    @Bean
    public CasAuthenticationProvider casAuthenticationProvider() throws UnknownHostException {
        CasAuthenticationProvider casAuthenticationProvider = new CasAuthenticationProvider();
        casAuthenticationProvider.setAuthenticationUserDetailsService(casUserDetailsService);
        casAuthenticationProvider.setServiceProperties(serviceProperties());
        casAuthenticationProvider.setTicketValidator(cas20ServiceTicketValidator());
        casAuthenticationProvider.setKey("an_id_for_this_auth_provider_only");
        return casAuthenticationProvider;
    }
 
 
    @Bean
    public Cas20ServiceTicketValidator cas20ServiceTicketValidator()  {
        return new Cas20ServiceTicketValidator(casProperties.getReturnUrl());
    }
 
    @Bean
    public CasAuthenticationFilter casAuthenticationFilter() throws Exception {
        CasAuthenticationFilter casAuthenticationFilter = new CasAuthenticationFilter();
        casAuthenticationFilter.setAuthenticationManager(authenticationManager());
        return casAuthenticationFilter;
    }
 
    @Bean
    public CasAuthenticationEntryPoint casAuthenticationEntryPoint() throws UnknownHostException  {
        CasAuthenticationEntryPoint casAuthenticationEntryPoint = new CasAuthenticationEntryPoint();
        casAuthenticationEntryPoint.setLoginUrl(casProperties.getLoginUrl());
        casAuthenticationEntryPoint.setServiceProperties(serviceProperties());
        return casAuthenticationEntryPoint;
    }
 
    
    @Bean
    public CsrfTokenRepository csrfTokenRepository() {
        HttpSessionCsrfTokenRepository repository = new HttpSessionCsrfTokenRepository();
        repository.setHeaderName("X-XSRF-TOKEN");
        return repository;
    }
 
    @Override
    protected void configure(AuthenticationManagerBuilder auth)
            throws Exception {
 
        auth.authenticationProvider(casAuthenticationProvider());
    }
 
 
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.addFilter(casAuthenticationFilter());
  
        http.authorizeRequests()
                .antMatchers("/img/**", "/css/**", "/font/**", "/js/**", "/error/**", "/logout", "/actuator/health")
                .permitAll()
                .and()
            .authorizeRequests()  
                .antMatchers("/llistat/**")
                .hasAnyAuthority("FO","ADMIN") 
                .and()         
            .authorizeRequests()  
                .antMatchers("/mantCursos/**")
                .hasAnyAuthority("FO","ADMIN") 
                .and()
            .authorizeRequests() 
                .antMatchers("/mantEdificis/**")
                .hasAnyAuthority("FO","ADMIN") 
                .and()
            .authorizeRequests() 
                .antMatchers("/mantSistemesOperatius/**")
                .hasAnyAuthority("FO","ADMIN") 
                .and()
            .authorizeRequests() 
                .antMatchers("/mantUsuaris/**")
                .hasAnyAuthority("ADMIN") 
                .and()  
            .authorizeRequests()
                .antMatchers("/**")
                .authenticated();
 
        http.logout()
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl(getUrlWithHostName(casProperties.getLogoutUrl()));;
  
        http.exceptionHandling()
                .authenticationEntryPoint(casAuthenticationEntryPoint());
        
/*        
        http.authorizeRequests()
	            .antMatchers("/formNai").permitAll()
	            .anyRequest().authenticated()
	            .and()
	        .formLogin()
	            .and()
	        .csrf()
	            .csrfTokenRepository(csrfTokenRepository());
*/	            
    }
 
 
    private String getUrlWithHostName(String urlToFormat) throws UnknownHostException {
        String url = MessageFormat.format(urlToFormat, InetAddress.getLocalHost().getCanonicalHostName());
        return url;
    }
 
}