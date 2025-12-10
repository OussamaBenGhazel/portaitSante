package com.arabsoft.portait.controller.document;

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

import com.arabsoft.portait.dto.UploadDocumentDto;
import com.arabsoft.portait.model.framework.ObjetRetour;
import com.arabsoft.portait.model.document.Document;
import com.arabsoft.portait.model.document.RequestDocument;
import com.arabsoft.portait.repository.DocumentRepository;
import com.arabsoft.portait.repository.RequestDocumentRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentRepository documentRepository;
    private final RequestDocumentRepository requestDocumentRepository;

    @GetMapping("/types")
    public List<Document> listTypes() {
        return documentRepository.findAll();
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ObjetRetour> upload(@RequestBody UploadDocumentDto dto) {
        Document d = documentRepository.findByCode(dto.getCode());
        if (d == null) {
            return new ResponseEntity<>(new ObjetRetour("DOC001", "رمز المستند غير موجود"), HttpStatus.BAD_REQUEST);
        }
        RequestDocument rd = new RequestDocument();
        rd.setRequestNumber(dto.getRequestNumber());
        rd.setCode(dto.getCode());
        rd.setLibelle(d.getLibelle());
        rd.setContentBase64(dto.getContentBase64());
        requestDocumentRepository.save(rd);
        return new ResponseEntity<>(new ObjetRetour("تم التحميل"), HttpStatus.CREATED);
    }
}
