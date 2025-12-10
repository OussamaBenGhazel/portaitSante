package com.arabsoft.portait.repository.location;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.arabsoft.portait.model.location.PostalCode;
import com.arabsoft.portait.repository.location.projection.PostalCodeProjection;

public interface PostalCodeRepository extends JpaRepository<PostalCode, String> {
    @Query("select p.code as code, p.name as name, p.delegationCode as delegationCode from PostalCode p where p.delegationCode = ?1")
    List<PostalCodeProjection> listByDelegation(String delegationCode);
}

