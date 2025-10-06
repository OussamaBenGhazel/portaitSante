package com.arabsoft.specifique.digimeh.config.securite.filter;

import java.io.IOException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import com.arabsoft.specifique.digimeh.util.StaticValue;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AuthorizationHttpRequestFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        if (!httpRequest.getServletPath().contains("api/v1")) {
            // if (!httpRequest.getServletPath().contains("*")) {

            chain.doFilter(request, response);
            return;
        }

        if (httpRequest.getServletPath().startsWith(StaticValue.WEBSOCKET)) {

            chain.doFilter(request, response);
            return;
        }

        if (httpRequest.getServletPath().contains(StaticValue.urlAuthentification) ||
                httpRequest.getServletPath().contains(StaticValue.urlConnect) ||
                httpRequest.getServletPath().contains(StaticValue.urlCrypt) ||
                httpRequest.getServletPath().contains(StaticValue.requestPasswordReset) ||
                httpRequest.getServletPath().contains(StaticValue.resetPasswordFromToken) ||
                httpRequest.getServletPath().contains(StaticValue.urlVersion) ||
                httpRequest.getServletPath().contains(StaticValue.INITDB)

        ) {
            chain.doFilter(request, response);
        } else {
            String authorizationHeader = httpRequest.getHeader(HttpHeaders.AUTHORIZATION);

            if (authorizationHeader != null && authorizationHeader.startsWith(StaticValue.bearerString)) {
                try {
                    String token = authorizationHeader.substring(StaticValue.bearerString.length());
                    Algorithm algorithm = Algorithm.HMAC256(StaticValue.secretKey.getBytes());
                    JWTVerifier jwtVerifier = JWT.require(algorithm).build();
                    DecodedJWT decodedJWT = jwtVerifier.verify(token);
                    String userName = decodedJWT.getSubject();
                    Long profilId = decodedJWT.getClaim("idProfil").asLong();
                    chain.doFilter(request, response);

                } catch (Exception e) {
                    httpResponse.setHeader("error", e.getMessage());
                    httpResponse.sendError(HttpStatus.FORBIDDEN.value());
                }

            } else {
                httpResponse.sendError(HttpStatus.FORBIDDEN.value());
                // filterChain.doFilter(request, response)
            }

        }
    }

}
