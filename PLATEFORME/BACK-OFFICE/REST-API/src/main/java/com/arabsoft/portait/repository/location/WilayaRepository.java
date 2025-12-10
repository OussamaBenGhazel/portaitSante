package com.arabsoft.portait.repository.location;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.arabsoft.portait.model.location.Wilaya;
import com.arabsoft.portait.repository.location.projection.WilayaProjection;

public interface WilayaRepository extends JpaRepository<Wilaya, String> {
    @Query("select w.code as code, w.name as name from Wilaya w")
    List<WilayaProjection> listProjection();
}

