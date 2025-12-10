package com.arabsoft.portait.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arabsoft.portait.model.document.RequestDocument;

public interface RequestDocumentRepository extends JpaRepository<RequestDocument, Long> {
    long countByRequestNumber(String requestNumber);
}
