package com.arabsoft.portait.controller.request;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arabsoft.portait.dto.LineAvisDto;
import com.arabsoft.portait.model.framework.ObjetRetour;
import com.arabsoft.portait.model.request.LineAvis;
import com.arabsoft.portait.repository.LineAvisRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/line-avis")
@RequiredArgsConstructor
public class LineAvisController {

    private final LineAvisRepository repository;

    @GetMapping
    @PreAuthorize("permitAll()")
    public ResponseEntity<ObjetRetour> getAll() {
        List<LineAvis> entities = repository.findAllByOrderByDateClotureDesc();
        
        List<LineAvisDto> dtos = entities.stream().map(entity -> {
            LineAvisDto dto = new LineAvisDto();
            dto.setNumAvis(entity.getNumAvis());
            dto.setOrdreAvis(entity.getOrdreAvis());
            dto.setFiliaire(entity.getFiliaire());
            dto.setRang(entity.getRang());
            dto.setAnnee(entity.getAnnee());
            dto.setDateDebut(entity.getDateDebut());
            dto.setDateCloture(entity.getDateCloture());
            return dto;
        }).collect(Collectors.toList());
        
        ObjetRetour response = new ObjetRetour();
        response.setData(dtos);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
