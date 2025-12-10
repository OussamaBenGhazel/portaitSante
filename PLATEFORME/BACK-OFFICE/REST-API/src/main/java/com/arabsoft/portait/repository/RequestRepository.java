package com.arabsoft.portait.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arabsoft.portait.model.request.Request;

public interface RequestRepository extends JpaRepository<Request, Long> {
    boolean existsByNationalId(String nationalId);
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    boolean existsByNationalIdAndNumAvis(String nationalId, String numAvis);
}

