package com.arabsoft.portait.controller.certificate;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arabsoft.portait.dto.UploadCertificateDto;
import com.arabsoft.portait.model.framework.ObjetRetour;
import com.arabsoft.portait.model.certificate.Certificate;
import com.arabsoft.portait.model.certificate.RequestCertificate;
import com.arabsoft.portait.repository.CertificateRepository;
import com.arabsoft.portait.repository.RequestCertificateRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/certificates")
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateRepository certificateRepository;
    private final RequestCertificateRepository requestCertificateRepository;

    @GetMapping("/types")
    public List<Certificate> listTypes() {
        return certificateRepository.findAll();
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ObjetRetour> upload(@RequestBody UploadCertificateDto dto) {
        Certificate c = certificateRepository.findByCode(dto.getCode());
        if (c == null) {
            return new ResponseEntity<>(new ObjetRetour("CERT001", "رمز المستوى غير موجود"), HttpStatus.BAD_REQUEST);
        }
        RequestCertificate rc = new RequestCertificate();
        rc.setRequestNumber(dto.getRequestNumber());
        rc.setCode(dto.getCode());
        rc.setLibelle(c.getLibelle());
        rc.setContentBase64(dto.getContentBase64());
        requestCertificateRepository.save(rc);
        return new ResponseEntity<>(new ObjetRetour("تم التحميل"), HttpStatus.CREATED);
    }
}
