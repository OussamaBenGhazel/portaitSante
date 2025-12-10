package com.arabsoft.portait.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.arabsoft.portait.model.request.LineAvis;

@Repository
public interface LineAvisRepository extends JpaRepository<LineAvis, String> {
    
    List<LineAvis> findAllByOrderByDateClotureDesc();
}
