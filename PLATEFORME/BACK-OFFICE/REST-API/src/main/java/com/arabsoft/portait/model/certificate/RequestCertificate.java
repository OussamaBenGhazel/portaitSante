package com.arabsoft.portait.model.certificate;

import com.arabsoft.portait.model.framework.ObjetPersistant;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.Data;

@Entity
@Table(name = "request_certificate")
@Data
public class RequestCertificate extends ObjetPersistant {
    private String requestNumber;
    private String code;
    private String libelle;
    @Column(columnDefinition = "TEXT")
    private String contentBase64;
}
