package com.arabsoft.formation.exception;

public class PasswordUtilisateurException extends Exception {
    
    public PasswordUtilisateurException(String msg) {
        super(msg);
     }
  
     public PasswordUtilisateurException(String msg, Throwable cause) {
        super(msg, cause);
     }

    }