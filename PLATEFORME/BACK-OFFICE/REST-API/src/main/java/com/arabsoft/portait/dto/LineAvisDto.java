package com.arabsoft.portait.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LineAvisDto {
    
    private String numAvis;
    private Integer ordreAvis;
    private String filiaire;
    private String rang;
    private Integer annee;
    private java.time.LocalDate dateDebut;
    private java.time.LocalDate dateCloture;
}
