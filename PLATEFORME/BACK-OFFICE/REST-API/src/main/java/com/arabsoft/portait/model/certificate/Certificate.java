package com.arabsoft.portait.model.certificate;

import com.arabsoft.portait.model.framework.ObjetPersistant;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "certificate")
@Data
public class Certificate extends ObjetPersistant {
    private String code;
    private String libelle;
}
