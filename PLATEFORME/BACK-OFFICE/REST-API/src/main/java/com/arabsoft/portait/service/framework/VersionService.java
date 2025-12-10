package com.arabsoft.portait.service.framework;

import java.io.IOException;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.arabsoft.portait.iservice.framework.IVersionService;
import com.arabsoft.portait.model.framework.Version;

@Service
public class VersionService implements IVersionService{

public List<Version> listVersion() throws IOException {
        // Create ObjectMapper instance
        ObjectMapper objectMapper = new ObjectMapper();

        // Load the JSON file from the classpath
        ClassPathResource resource = new ClassPathResource("version.json");

        // Read data from JSON file and map it to a List<Person>
        return objectMapper.readValue(resource.getInputStream(), new TypeReference<List<Version>>() {});
    }
}
