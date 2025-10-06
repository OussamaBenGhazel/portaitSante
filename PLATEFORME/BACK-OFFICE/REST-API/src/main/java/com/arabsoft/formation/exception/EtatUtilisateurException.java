package com.arabsoft.specifique.digimeh.exception;

import org.springframework.security.core.AuthenticationException;

public class EtatUtilisateurException extends AuthenticationException{

    public EtatUtilisateurException(String msg) {
        super(msg);
     }
  
     public EtatUtilisateurException(String msg, Throwable cause) {
        super(msg, cause);
     }

     

     
    
}
