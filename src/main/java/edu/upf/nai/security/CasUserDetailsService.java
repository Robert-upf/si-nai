package edu.upf.nai.security;
 
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.cas.authentication.CasAssertionAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.AuthenticationUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import edu.upf.nai.controller.CercadorUsuarisController;
import edu.upf.nai.model.Rol;
import edu.upf.nai.model.Usuari;
import edu.upf.nai.model.utils.DadesUsuari;
import edu.upf.nai.security.pojo.AtributsCAS;
import edu.upf.nai.service.interfaces.RolsService;
import edu.upf.nai.service.interfaces.UsuariService;
import lombok.extern.slf4j.Slf4j;
 
/**
 * Classe que fa l'autenticació CAS per l'aplicació Model.
 *
 */
 
@Service
@Slf4j
public class CasUserDetailsService implements AuthenticationUserDetailsService<CasAssertionAuthenticationToken> {
 
    @Autowired
    private UsuariService usuariService;
 
    @Autowired
    private RolsService rolService;
    
    @Autowired
    CercadorUsuarisController cercadorProfessors;
 
    public CasUserDetailsService() {
        super();
    }
 
    @Override
    public UserDetails loadUserDetails(CasAssertionAuthenticationToken token) throws UsernameNotFoundException {
 
        log.debug("1. getAtributsCAS(token)");
        AtributsCAS atributsCAS = getAtributsCAS(token);
 
        log.debug("2. getUsuariAutenticat(atributsCAS)");
        UserDetailsImpl userDetailsImpl = getUsuariAutenticat(atributsCAS);
 
        log.debug("3. userDetailsImpl == null?");
        if (userDetailsImpl == null) {
            log.error("loadUserDetails - ERROR: L'usuari no te permís per accedir a l'aplicació");
            throw new UsernameNotFoundException("ERROR: L'usuari no te permís per accedir a l'aplicació");
        }
        log.info("3.1 userDetailsImpl: " + userDetailsImpl.toString());
 
        log.debug("4. return userDetailsImpl");
        return userDetailsImpl;
    }
 
 
    /**
     * Obtenim els atributsCAS a partir del que ens retorna el CAS dins del CasAssertionAuthenticationToken quan intentem accedir a l-aplicació
     * Els atributs que rebem del CAS, pactats amb l'equip que el (UGIP) son:
     * <ul>
     * <li>De moment, Fase 1, cap. Només rebem el NIS com principal.
     * </ul>
     *
     * @param token que retorna CAS
     * @return AtributsCAS
     * @see edu.upf.model.security.pojo.AtributsCAS
     */
    private AtributsCAS getAtributsCAS(CasAssertionAuthenticationToken token) {       
        AtributsCAS atributsCAS = new AtributsCAS();
 
        atributsCAS.setUserCAS(token.getPrincipal().toString());
 
        /* Aquí recuperariem els atributs si en tinguessim */

        return(atributsCAS);
 
    }
 
    /**
     * 1. Comprovem que el nis pertany a un usuari
     * 2. Si és que si, li assignem els rols i els permisos que tingui donats
     *    d'alta a la base de dades i retornem l'objecte UserDetailsImpl amb totes les dades
     *
     * @param atributsCAS Atributs que ens ha retornat el CAS a l'intentar accedir a l'aplicació
     * @return UserDetailsImpl
     */
    private UserDetailsImpl getUsuariAutenticat(AtributsCAS atributsCAS) {
 
    	// Validem que l'usuari sigui PDI o PAS fent una cerca a identitat
    	// Si no està a identitat no pot fer servir l'aplicació i retornem un usuari null
    	// Si està recuperem el seu correu electrònic
    	String correu = "";
    	DadesUsuari usuari = cercadorProfessors.getUsuariAIdentitatPerNis(atributsCAS.getNis());
    	if (usuari == null) {
    		log.info("USUARI NULL");    		
    		return null;
    	}else {
    		log.info("USUARI NO NULL: " + usuari.getEMail());
    		// Si està recuperem el seu corr eulectrònic
    		correu = usuari.getEMail();
    	}
    	
        List<GrantedAuthority> grantedAuthorities = new ArrayList<GrantedAuthority>();
        String nomComplet = "";
        Rol rol = null;
        String rolId = "";
        String descRol = "";
        Usuari usuariAutenticat = usuariService.cercarUsuariPerPk(atributsCAS.getNis());

        if(usuariAutenticat != null){
            nomComplet = usuariAutenticat.getNom();
            rol = rolService.cercarRolPerPk(usuariAutenticat.getRol());
            rolId = rol.getId();
            descRol = rol.getDescripcio();
            // Assignem el rol que té a la base de dades
            grantedAuthorities.add(new SimpleGrantedAuthority(usuariAutenticat.getRol().toString()));
        }
 
        // Creem new UserDetailsImpl
        UserDetailsImpl userDetailsImpl = new UserDetailsImpl
        		(atributsCAS.getNis().toString(),
                grantedAuthorities, 
                nomComplet,
                correu,
                rolId,
                descRol, 
                "ca");
        
        return userDetailsImpl;
    }
}