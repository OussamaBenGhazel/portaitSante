package com.arabsoft.portait.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arabsoft.portait.model.certificate.RequestCertificate;

public interface RequestCertificateRepository extends JpaRepository<RequestCertificate, Long> {
    long countByRequestNumber(String requestNumber);
}
