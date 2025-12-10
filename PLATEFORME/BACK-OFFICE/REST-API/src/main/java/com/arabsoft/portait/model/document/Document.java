package com.arabsoft.portait.model.document;

import com.arabsoft.portait.model.framework.ObjetPersistant;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "document")
@Data
public class Document extends ObjetPersistant {
    private String code;
    private String libelle;
}
