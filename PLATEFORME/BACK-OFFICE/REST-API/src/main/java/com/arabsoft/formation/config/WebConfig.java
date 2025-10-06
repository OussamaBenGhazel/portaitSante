package com.arabsoft.specifique.digimeh.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.arabsoft.specifique.digimeh.util.ApplicationPropertiesValues;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final ApplicationPropertiesValues applicationPropertiesValues;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedOrigins("*").allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS");
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("forward:/index.html");
        registry.addViewController("/{x:[\\w\\-]+}").setViewName("forward:/index.html");
        registry.addViewController("/{x:[\\w\\-]+}/**/{y:[\\w\\-]+}").setViewName("forward:/index.html");
        registry.addViewController("/{x:^(?!api/v1$).*$}/**/{y:[\\w\\-]+}").setViewName("forward:/index.html");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Serve only i18n folder from external directory
        registry.addResourceHandler("/i18n/**")
                .addResourceLocations("file:"+applicationPropertiesValues.getPathi18n());
                
    }

}
