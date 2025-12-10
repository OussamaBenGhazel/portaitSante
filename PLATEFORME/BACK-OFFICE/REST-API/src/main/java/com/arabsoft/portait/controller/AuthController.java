package com.arabsoft.portait.controller;

import com.arabsoft.portait.dto.AuthRequest;
import com.arabsoft.portait.dto.AuthResponse;
import com.arabsoft.portait.dto.TokenInfo;
import com.arabsoft.portait.model.User;
import com.arabsoft.portait.repository.UserRepository;
import com.arabsoft.portait.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    @Autowired
    private AuthService authService;
    
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        try {
            AuthResponse response = authService.authenticate(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }
    
    @GetMapping("/token-info")
    public ResponseEntity<TokenInfo> getTokenInfo(@RequestParam String numId) {
        User user = userRepository.findByNumId(numId).orElse(null);
        
        if (user == null || user.getToken() == null) {
            return ResponseEntity.ok(new TokenInfo(null, null, false));
        }
        
        // Check if token is expired
        boolean isValid = user.getTokenExpiration() != null && 
                         user.getTokenExpiration().isAfter(LocalDateTime.now());
        
        String expirationStr = user.getTokenExpiration() != null ? 
                              user.getTokenExpiration().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) : null;
        
        return ResponseEntity.ok(new TokenInfo(
            isValid ? user.getToken() : null,
            expirationStr,
            isValid
        ));
    }
    
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestParam String numId) {
        User user = userRepository.findByNumId(numId).orElse(null);
        if (user != null) {
            user.setToken(null);
            user.setTokenExpiration(null);
            userRepository.save(user);
        }
        return ResponseEntity.ok().build();
    }

    // Inner class for error responses
    private static class ErrorResponse {
        private String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
