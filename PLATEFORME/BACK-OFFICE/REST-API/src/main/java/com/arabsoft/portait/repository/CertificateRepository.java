package com.arabsoft.portait.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arabsoft.portait.model.certificate.Certificate;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
    boolean existsByCode(String code);
    Certificate findByCode(String code);
}
