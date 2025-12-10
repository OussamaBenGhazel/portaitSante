package com.arabsoft.portait.repository.location;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.arabsoft.portait.model.location.Delegation;
import com.arabsoft.portait.repository.location.projection.DelegationProjection;

public interface DelegationRepository extends JpaRepository<Delegation, String> {
    @Query("select d.code as code, d.name as name, d.wilayaCode as wilayaCode from Delegation d where d.wilayaCode = ?1")
    List<DelegationProjection> listByWilaya(String wilayaCode);
}

