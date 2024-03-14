package edu.upf.nai.service;
 
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

/*import edu.upf.agendes.constants.Constants;
import edu.upf.agendes.exception.AgendesException;
import edu.upf.agendes.form.GestUsuCercaForm;
import edu.upf.agendes.model.Agenda;
import edu.upf.agendes.model.Autoritzacio;
*/
import edu.upf.nai.model.Rol;
import edu.upf.nai.model.Usuari;
import edu.upf.nai.repository.UsuarisRepository;
/*
import edu.upf.agendes.service.interfaces.AutoritzService;
import edu.upf.agendes.service.interfaces.MailService;
import edu.upf.agendes.service.interfaces.OperacionsService;
*/
import edu.upf.nai.service.interfaces.UsuarisService;
/*import edu.upf.agendes.service.interfaces.WSSAUService;
import edu.upf.identitat.wsid.Perfil;
import edu.upf.identitat.wsid.PersonaBasica;*/
import lombok.extern.slf4j.Slf4j;
 
/**
 * Implementació de la interfície UsuariService.
 * Conté la lògica de negoci relacionada amb l'objecte Usuari.
 *
 * @see edu.upf.agendes.model.Usuari
 * @see edu.upf.agendes.repository.UsuariRepository
 *
 */

@Slf4j
@Service
public class UsuariServiceImpl implements UsuarisService {
     
    @Autowired
    private UsuarisRepository usuariRepository; 
   
    @Autowired 
	private MessageSource messageSource; 
    
    /*
    @Autowired
	private MailService mailService;
    
    @Autowired
    private WSSAUService WSSAUService;
    
    @Autowired
    private OperacionsService operacionsService;
    
    @Autowired
    private AutoritzService autoritzService;
    
    private enum tExcepcio {
    	PDI,
    	PAS,
    	CONTRACTE
    }
    
    private tExcepcio excepcio;
    */
   
    public Usuari cercarUsuariPerPk(Integer nis) {   

    	return usuariRepository.getUsuariAmbRols(nis);
    }
    
    /*
     public boolean isUserAdmin(String nis) {
     
    	return checkRols(Constants.ADM, nis);
    }
    
    
    public boolean usuariAutoritzat(Agenda agenda, Locale locale, String nis, String mail) throws Exception	 {
		List<Perfil> perfils = WSSAUService.consultaDadesPerfils(nis);
    	int numPerfils = 0;
    	if (perfils!=null) numPerfils=perfils.size();
    	if (numPerfils==0)
    		throw new AgendesException(messageSource.getMessage("error.autoritzacioDenegada1", null, locale)+" "+nis+" "+messageSource.getMessage("error.autoritzacioDenegada2", null, locale));
    	Perfil perfil = null;
    	int i = 0;
    	boolean autoritzat = false;
    	excepcio = null;
    	
    	String nomAgenda = agenda.getNomAgenda(locale.getLanguage());
    	if(mail != null && !mail.isEmpty()) { 
    	    
    	    if(checkRols(Constants.ADM, nis) || checkRols(agenda.getCodAgenda().toString(), nis)) return true;
    		
    		//cerca les autoritzacions de l'agenda
    		List<Autoritzacio> lstAutoritz = autoritzService.cercarAutoritzPerCodAgenda(agenda.getCodAgenda());
    		
    		while (i < numPerfils && !autoritzat) {
    			perfil = perfils.get(i);
    			autoritzat = autoritzacioUsuariAgenda(perfil, agenda, nis, lstAutoritz);
    			i++;
    		}
    		if(!autoritzat && excepcio != null) {    			
    			switch (excepcio) {
	    			case CONTRACTE:
	    				mailService.enviaCorreuAvisUsuariNoAutoritzat(agenda.getCorreu(), nomAgenda, nis, locale);
    					throw new AgendesException(messageSource.getMessage("error.contracteNoFormalitzat", null, locale));
					case PAS:
		    			mailService.enviaCorreuAvisUsuariNoAutoritzatPAS(agenda.getCorreu(), nomAgenda, nis, locale);
			        	throw new AgendesException(messageSource.getMessage("error.contractePASDataFiOrigen", null, locale));
					case PDI:
		    			mailService.enviaCorreuAvisUsuariNoAutoritzatPDI(agenda.getCorreu(), nomAgenda, nis, locale);
			        	throw new AgendesException(messageSource.getMessage("error.contractePDIDataPropostaFi", null, locale));
					default:
		    			break;
    			}
    		}
    	} else {
    		mailService.enviaCorreuAvisUsuariSenseMail(agenda.getCorreu(), nomAgenda, nis, locale);
    		throw new AgendesException(messageSource.getMessage("error.usuariSenseCorreu", null, locale));
    	}
		return autoritzat;
	}
    
    private boolean checkRols(String rol, String nis) {
    	Usuari user = cercarUsuariPerPk(nis.toString());
    	if(user == null) return false;
		List<Rol> rols = user.getRols();
		if(rols == null) return false;
		boolean found = false;
		int i = 0;
		while (i < rols.size() && !found) {
			if(rols.get(i).getIdRol().equals(rol)) found = true;
			i++;
		}
		
		return found;
    }
	
	private boolean autoritzacioUsuariAgenda(Perfil pPerfil, Agenda agenda, String nis, List<Autoritzacio> lstAutoritz) throws AgendesException, ParseException, InstantiationException, IllegalAccessException {
		
		log.debug("***** AdmUSUController.autoritzacioUsuariAgenda ****");
		
		boolean aut = false;
		
		LocalDate dataFiOrigen = null, dataPropostaFi = null;
	    
        if (pPerfil.getDataFiOrigen()!=null) {
            dataFiOrigen = pPerfil.getDataFiOrigen().toGregorianCalendar().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }
        if (pPerfil.getDataPropostaFi()!=null) {
            dataPropostaFi = pPerfil.getDataPropostaFi().toGregorianCalendar().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }
		
		//si l'agenda te l'autorització informada
		if(lstAutoritz != null && lstAutoritz.size()>0) {
		    //tracta cada una de les autoritzacions
		    Iterator<Autoritzacio> it = lstAutoritz.iterator();
            Autoritzacio autoritz;
            while (it.hasNext() && !aut ) {
                autoritz = it.next();
                
                boolean organitzacio = true;
                if(autoritz.getOrganitzacio() != null) {
                    organitzacio = pPerfil.getOrganitzacio().equalsIgnoreCase(autoritz.getOrganitzacio());
                    if(autoritz.isOrganitzacioNegacio()) {
                        organitzacio = !organitzacio;
                    }       
                }
                
                boolean cnomen = true;
                if(autoritz.getCnomen() != null) {
                    cnomen = pPerfil.getCnomen().equalsIgnoreCase(autoritz.getCnomen());
                    if(autoritz.isCnomenNegacio()) {
                        cnomen = !cnomen;
                    }       
                }
                
                boolean tipuspers = true;
                if(autoritz.getTipuspers() != null) {
                    tipuspers = pPerfil.getTipuspers().equalsIgnoreCase(autoritz.getTipuspers());
                    if(autoritz.isTipuspersNegacio()) {
                        tipuspers = !tipuspers;
                    }       
                }
                
                boolean fontActual = true;
                if(autoritz.getFontActual() != null) {
                    fontActual = pPerfil.getFontActual().equalsIgnoreCase(autoritz.getFontActual());
                    if(autoritz.isFontActualNegacio()) {
                        fontActual = !fontActual;
                    }       
                }
                
                boolean BDataFiOrigen = true;
                if(autoritz.getDataFiOrigen() != null) {
                    //N = Valor NULL
                    if(autoritz.getDataFiOrigen().equalsIgnoreCase("N")) {
                        BDataFiOrigen = (dataFiOrigen == null);
                    //A = Abans Data Actual    
                    } else if (autoritz.getDataFiOrigen().equalsIgnoreCase("A")) {
                        BDataFiOrigen = ( dataFiOrigen != null  && dataFiOrigen.isBefore(LocalDate.now()) );
                    }
                }
                
                boolean BDataPropostaFi = true;
                if(autoritz.getDataPropostaFi() != null) {
                    //N = Valor NULL
                    if(autoritz.getDataPropostaFi().equalsIgnoreCase("N")) {
                        BDataPropostaFi = (dataPropostaFi == null);
                    //A = Abans Data Actual    
                    } else if (autoritz.getDataPropostaFi().equalsIgnoreCase("A")) {
                        BDataPropostaFi = ( dataPropostaFi != null  && dataPropostaFi.isBefore(LocalDate.now()) );
                    }
                }

                //verifica totes les condicions
                if (organitzacio && cnomen && tipuspers && fontActual && BDataFiOrigen && BDataPropostaFi) {
                    if(autoritz.getExcepcio() != null) {
                        excepcio = tExcepcio.valueOf(autoritz.getExcepcio());
                        
                    } else {
                        aut = true;
                    }
                }
            }

		} else {
		    
    		switch(agenda.getNomIntern().toUpperCase()) {
    	    	case Constants.AGENDA_SAP :
    	    	case Constants.AGENDA_NEE :
    	    		if (pPerfil.getOrganitzacio().equals(Constants.ORGANITZACIO_UPF) 
    	    				&& (pPerfil.getTipuspers().equals(Constants.PERFIL_ESTUDIANT) && pPerfil.getFontActual().equals(Constants.FONT_SIGMA)) 
    	    				&& (pPerfil.getDataFiOrigen()==null || dataFiOrigen != null  && dataFiOrigen.isAfter(LocalDate.now())) ) {
    	    			aut=true;
    	    		}
    	    		break;
    	    	case Constants.AGENDA_CARNET :
    	    		if (pPerfil.getOrganitzacio().equals(Constants.ORGANITZACIO_UPF)
    	    				&& !pPerfil.getCnomen().equals(Constants.PERFIL_UPF_SENIOR)
    	    				&& ((pPerfil.getTipuspers().equals(Constants.PERFIL_PDI) && pPerfil.getFontActual().equals(Constants.FONT_HOMINIS)) 
    	    						|| (pPerfil.getTipuspers().equals(Constants.PERFIL_PAS) && pPerfil.getFontActual().equals(Constants.FONT_HOMINIS))
    	    						|| (pPerfil.getTipuspers().equals(Constants.PERFIL_ESTUDIANT) && pPerfil.getFontActual().equals(Constants.FONT_SIGMA) && !pPerfil.getCnomen().equals(Constants.ESTUDI_HISPANIC))) ) {
    	    			
    	    			if ( pPerfil.getTipuspers().equals(Constants.PERFIL_PDI) && dataPropostaFi != null &&  dataPropostaFi.isBefore(LocalDate.now()) ) {
    	    				excepcio = tExcepcio.PDI;
    		    		}
    		    		if ( !pPerfil.getTipuspers().equals(Constants.PERFIL_PDI) && dataFiOrigen != null &&  dataFiOrigen.isBefore(LocalDate.now()) ) {
    		    			excepcio = tExcepcio.PAS;
    		    		}
    	    			
    	    			aut=true;
    	    		} else {
    	    			if ( ( pPerfil.getTipuspers().equals(Constants.PERFIL_PDI) && !pPerfil.getFontActual().equals(Constants.FONT_HOMINIS) )
    						|| 
    						 ( pPerfil.getTipuspers().equals(Constants.PERFIL_PAS) && !pPerfil.getFontActual().equals(Constants.FONT_HOMINIS) ) ){
    	    				excepcio = tExcepcio.CONTRACTE;
    	    			}
    	    		}
    	    		break;
    	    	case Constants.AGENDA_EXAMENS :
    	    	case Constants.AGENDA_OMA :
    	    	    if ( (pPerfil.getOrganitzacio().equals(Constants.ORGANITZACIO_UPF)) && (pPerfil.getTipuspers().equals(Constants.PERFIL_ESTUDIANT)) ){
    	    	        aut=true;
    	    	    }
    	    	    break;
    	    	case Constants.AGENDA_OPD :
    	    	    if ( (pPerfil.getOrganitzacio().equals(Constants.ORGANITZACIO_UPF)) && (pPerfil.getTipuspers().equals(Constants.PERFIL_ESTUDIANT)) ){
                        aut=true;
                    }
    	    	    break;
    	    	default :
    	    		// no existeix l'agenda  		
    	    		break;
    		}
		}
		return aut;
	}

    @Override
    public List<Usuari> cercaUsuariPerNisAndRol(GestUsuCercaForm gestUsuCercaForm) {
        
        return usuariRepository.findByNisAndIdRols(gestUsuCercaForm.getNis(), gestUsuCercaForm.getRolAdm(), gestUsuCercaForm.getRolAgenda());
    }

    @Override
    public Usuari alta(Usuari pUsuari) {
        return usuariRepository.save(pUsuari);
    }

    @Override
    public List<Usuari> cercarUsuarisSau(GestUsuCercaForm gestUsuCercaForm) {
        
        List<Usuari> llistatUsuaris = new ArrayList<Usuari>();// TODO Auto-generated method stub
        List<PersonaBasica> llistatPb = new ArrayList<PersonaBasica>();
        
        if(gestUsuCercaForm.getNis() != null && !gestUsuCercaForm.getNis().isEmpty()) {
            try {
                PersonaBasica persona_ws =WSSAUService.cercaPersonesUniversalPerCodi("1",gestUsuCercaForm.getNis());
                if(persona_ws != null) {
                    llistatPb.add(persona_ws);
                }
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            String nom = "";
            String cognom1= "";
            String cognom2="";
            
            if(gestUsuCercaForm.getNom() != null) {
                nom = gestUsuCercaForm.getNom();
            }
            if(gestUsuCercaForm.getCognom1() != null) {
                cognom1 = gestUsuCercaForm.getCognom1();
            }
            if(gestUsuCercaForm.getCognom2() != null) {
                cognom2 = gestUsuCercaForm.getCognom2();
            }
            
            try {
                llistatPb = WSSAUService.cercaPersonesUniversal(nom, cognom1, cognom2);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        for (PersonaBasica per : llistatPb) {
            Usuari usu = new Usuari();
            usu.setNis(per.getNis());
            usu.setNomComplet(operacionsService.getNomComplertSAU(per));
            
            llistatUsuaris.add(usu);
            
        }
        
        
        return llistatUsuaris;
    }

    @Override
    public void baixa(String nis) {
        usuariRepository.deleteById(nis);
    }
*/   
}