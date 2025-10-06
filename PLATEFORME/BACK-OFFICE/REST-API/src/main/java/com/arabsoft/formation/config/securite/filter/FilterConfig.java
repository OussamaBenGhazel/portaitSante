package com.arabsoft.specifique.digimeh.config.securite.filter;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Configuration
public class FilterConfig {

        @Bean
        public FilterRegistrationBean<AuthorizationHttpRequestFilter> myFilter() {
            FilterRegistrationBean<AuthorizationHttpRequestFilter> registrationBean = new FilterRegistrationBean<>();
            registrationBean.setFilter(new AuthorizationHttpRequestFilter());
            registrationBean.addUrlPatterns("/*");
            return registrationBean;
        }
}