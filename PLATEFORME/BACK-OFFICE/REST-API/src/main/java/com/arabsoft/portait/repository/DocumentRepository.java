package com.arabsoft.portait.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arabsoft.portait.model.document.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    boolean existsByCode(String code);
    Document findByCode(String code);
}
