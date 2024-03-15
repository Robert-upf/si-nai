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

import edu.upf.nai.model.Rol;
import edu.upf.nai.model.Usuari;
import edu.upf.nai.repository.UsuariRepository;

import edu.upf.nai.service.interfaces.UsuariService;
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
public class UsuariServiceImpl implements UsuariService {
     
    @Autowired
    private UsuariRepository usuariRepository; 
   
    @Autowired 
	private MessageSource messageSource; 
    
    public Usuari cercarUsuariPerPk(Integer nis) {   

    	return usuariRepository.getUsuariAmbRols(nis);
    }
    
     
}