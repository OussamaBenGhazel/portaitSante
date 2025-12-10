package com.arabsoft.portait.model.request;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "line_avis")
@Data
@NoArgsConstructor
public class LineAvis {

    @Id
    private String numAvis;

    private Integer ordreAvis;

    private String filiaire;
    
    private String rang;
    
    private Integer annee;
    
    private java.time.LocalDate dateDebut;
    
    private java.time.LocalDate dateCloture;
}
