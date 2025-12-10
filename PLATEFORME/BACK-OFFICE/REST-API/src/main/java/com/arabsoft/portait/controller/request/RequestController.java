package com.arabsoft.portait.controller.request;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arabsoft.portait.dto.RequestDto;
import com.arabsoft.portait.dto.FinalizeDto;
import com.arabsoft.portait.dto.UploadCertificateDto;
import com.arabsoft.portait.dto.UploadDocumentDto;
import com.arabsoft.portait.dto.CheckRegistrationRequest;
import com.arabsoft.portait.dto.CheckFieldRequest;
import com.arabsoft.portait.model.framework.ObjetRetour;
import com.arabsoft.portait.model.request.Request;
import com.arabsoft.portait.repository.RequestRepository;
import com.arabsoft.portait.repository.RequestCertificateRepository;
import com.arabsoft.portait.repository.RequestDocumentRepository;
import com.arabsoft.portait.model.certificate.RequestCertificate;
import com.arabsoft.portait.model.document.RequestDocument;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/v1/condidature")
@RequiredArgsConstructor
public class RequestController {

    private final RequestRepository repository;
    private final RequestCertificateRepository certificateRepo;
    private final RequestDocumentRepository documentRepo;

    @PostMapping("/check/cin")
    public ResponseEntity<Boolean> checkCin(@RequestBody CheckFieldRequest request) {
        return ResponseEntity.ok(repository.existsByNationalId(request.getValue()));
    }

    @PostMapping("/check/email")
    public ResponseEntity<Boolean> checkEmail(@RequestBody CheckFieldRequest request) {
        return ResponseEntity.ok(repository.existsByEmail(request.getValue()));
    }

    @PostMapping("/check/phone")
    @PreAuthorize("permitAll()")
    public ResponseEntity<Boolean> checkPhone(@RequestBody CheckFieldRequest request) {
        return ResponseEntity.ok(repository.existsByPhone(request.getValue()));
    }

    @PostMapping("/check-registration")
    @PreAuthorize("permitAll()")
    public ResponseEntity<Boolean> checkRegistration(@RequestBody CheckRegistrationRequest request) {
        // Normalize the nationalId by converting to integer and back to string to handle leading zeros
        try {
            String normalizedId = String.valueOf(Integer.parseInt(request.getNationalId()));
            return ResponseEntity.ok(repository.existsByNationalIdAndNumAvis(normalizedId, request.getNumAvis()));
        } catch (NumberFormatException e) {
            // If parsing fails, use the original value
            return ResponseEntity.ok(repository.existsByNationalIdAndNumAvis(request.getNationalId(), request.getNumAvis()));
        }
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ObjetRetour> create(@Valid @RequestBody RequestDto dto) {
        Request r = new Request();
        r.setRequestNumber(dto.getRequestNumber());
        r.setRequestStatus(dto.getRequestStatus());
        r.setFirstName(dto.getFirstName());
        r.setFirstNameFr(dto.getFirstNameFr());
        r.setLastName(dto.getLastName());
        r.setLastNameFr(dto.getLastNameFr());
        r.setBirthDate(dto.getBirthDate());
        r.setPlaceOfBirth(dto.getPlaceOfBirth());
        r.setNationalId(dto.getNationalId() != null ? String.valueOf(dto.getNationalId()) : null);
        r.setIdIssueDate(dto.getIdIssueDate());
        r.setIdIssuePlace(dto.getIdIssuePlace());
        r.setPhone(dto.getPhone() != null ? String.valueOf(dto.getPhone()) : null);
        r.setEmail(dto.getEmail());
        r.setAddress(dto.getAddress());
        r.setAddressFr(dto.getAddressFr());
        r.setGender(dto.getGender());
        r.setMaritalStatus(dto.getMaritalStatus());
        r.setStateCode(dto.getStateCode());
        r.setStateName(dto.getStateName());
        r.setDelegationCode(dto.getDelegationCode());
        r.setDelegationName(dto.getDelegationName());
        r.setPostalCode(dto.getPostalCode());
        r.setPostalName(dto.getPostalName());
        r.setFiliaire(dto.getFiliaire());
        r.setRang(dto.getRang());
        r.setAnnee(dto.getAnnee());
        r.setNumAvis(dto.getNumAvis());
        repository.save(r);
        return new ResponseEntity<>(new ObjetRetour("تم الحفظ"), HttpStatus.CREATED);
    }

    @PostMapping("/finalize")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ObjetRetour> finalize(@RequestBody FinalizeDto dto) {
        RequestDto rq = dto.getRequest();
        Request r = new Request();
        r.setRequestNumber(rq.getRequestNumber());
        r.setRequestStatus(rq.getRequestStatus());
        r.setFirstName(rq.getFirstName());
        r.setFirstNameFr(rq.getFirstNameFr());
        r.setLastName(rq.getLastName());
        r.setLastNameFr(rq.getLastNameFr());
        r.setBirthDate(rq.getBirthDate());
        r.setPlaceOfBirth(rq.getPlaceOfBirth());
        r.setNationalId(rq.getNationalId() != null ? String.valueOf(rq.getNationalId()) : null);
        r.setIdIssueDate(rq.getIdIssueDate());
        r.setIdIssuePlace(rq.getIdIssuePlace());
        r.setPhone(rq.getPhone() != null ? String.valueOf(rq.getPhone()) : null);
        r.setEmail(rq.getEmail());
        r.setAddress(rq.getAddress());
        r.setAddressFr(rq.getAddressFr());
        r.setGender(rq.getGender());
        r.setMaritalStatus(rq.getMaritalStatus());
        r.setStateCode(rq.getStateCode());
        r.setStateName(rq.getStateName());
        r.setDelegationCode(rq.getDelegationCode());
        r.setDelegationName(rq.getDelegationName());
        r.setPostalCode(rq.getPostalCode());
        r.setPostalName(rq.getPostalName());
        r.setFiliaire(rq.getFiliaire());
        r.setRang(rq.getRang());
        r.setAnnee(rq.getAnnee());
        r.setNumAvis(rq.getNumAvis());
        repository.save(r);

        if (dto.getCertificates() != null) {
            for (UploadCertificateDto c : dto.getCertificates()) {
                RequestCertificate rc = new RequestCertificate();
                rc.setRequestNumber(rq.getRequestNumber());
                rc.setCode(c.getCode());
                rc.setLibelle(c.getLibelle());
                rc.setContentBase64(c.getContentBase64());
                certificateRepo.save(rc);
            }
        }
        if (dto.getDocuments() != null) {
            for (UploadDocumentDto d : dto.getDocuments()) {
                RequestDocument rd = new RequestDocument();
                rd.setRequestNumber(rq.getRequestNumber());
                rd.setCode(d.getCode());
                rd.setLibelle(d.getLibelle());
                rd.setContentBase64(d.getContentBase64());
                documentRepo.save(rd);
            }
        }
        return new ResponseEntity<>(new ObjetRetour("تم حفظ البيانات بنجاح"), HttpStatus.OK);
    }
}
