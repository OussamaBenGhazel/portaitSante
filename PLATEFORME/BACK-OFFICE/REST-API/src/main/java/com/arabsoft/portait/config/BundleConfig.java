package com.arabsoft.portait.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

import jakarta.annotation.PostConstruct;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

@Configuration
public class BundleConfig {
    
    private Map<String, String> bundleProperties = new HashMap<>();
    
    @PostConstruct
    public void loadProperties() {
        try {
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream("./bundle.properties");
            InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
            props.load(isr);
            
            // Convert Properties to Map
            for (String key : props.stringPropertyNames()) {
                bundleProperties.put(key, props.getProperty(key));
            }
            
            isr.close();
            fis.close();
            
            System.out.println("Bundle properties loaded successfully with UTF-8 encoding");
        } catch (Exception e) {
            System.err.println("Failed to load bundle.properties: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public String getProperty(String key) {
        return bundleProperties.getOrDefault(key, "");
    }
    
    public Map<String, String> getAllProperties() {
        return bundleProperties;
    }
}
