package com.arabsoft.specifique.digimeh.controller.framework;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.arabsoft.specifique.digimeh.iservice.framework.IVersionService;
import com.arabsoft.specifique.digimeh.model.framework.ObjetRetour;
import com.arabsoft.specifique.digimeh.model.framework.Version;
@RestController
@RequestMapping(value = "/api/v1/version")
public class VersionController {
    
    @Autowired
    private IVersionService versionService;

     @GetMapping(value = "/listversion")
    public ResponseEntity<ObjetRetour> listVersion() {
        try {
            List<Version> list = versionService.listVersion();
            return new ResponseEntity<>(new ObjetRetour(list), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ObjetRetour("VRS001", e.getMessage()), HttpStatus.OK);
        }
    }
}
