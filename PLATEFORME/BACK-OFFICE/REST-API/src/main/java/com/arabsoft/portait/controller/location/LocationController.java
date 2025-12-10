package com.arabsoft.portait.controller.location;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arabsoft.portait.model.framework.ObjetRetour;
import com.arabsoft.portait.repository.location.WilayaRepository;
import com.arabsoft.portait.repository.location.DelegationRepository;
import com.arabsoft.portait.repository.location.PostalCodeRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/location")
@RequiredArgsConstructor
public class LocationController {

    private final WilayaRepository wilayaRepository;
    private final DelegationRepository delegationRepository;
    private final PostalCodeRepository postalCodeRepository;

    @GetMapping("/wilayas")
    public ResponseEntity<ObjetRetour> wilayas() {
        return new ResponseEntity<>(new ObjetRetour(wilayaRepository.listProjection()), HttpStatus.OK);
    }

    @GetMapping("/delegations/{wilayaCode}")
    public ResponseEntity<ObjetRetour> delegations(@PathVariable String wilayaCode) {
        return new ResponseEntity<>(new ObjetRetour(delegationRepository.listByWilaya(wilayaCode)), HttpStatus.OK);
    }

    @GetMapping("/postal-codes/{delegationCode}")
    public ResponseEntity<ObjetRetour> postalCodes(@PathVariable String delegationCode) {
        return new ResponseEntity<>(new ObjetRetour(postalCodeRepository.listByDelegation(delegationCode)), HttpStatus.OK);
    }
}
