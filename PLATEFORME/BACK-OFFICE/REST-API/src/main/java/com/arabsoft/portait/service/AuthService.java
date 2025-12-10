package com.arabsoft.portait.service;

import com.arabsoft.portait.config.JwtUtil;
import com.arabsoft.portait.dto.AuthRequest;
import com.arabsoft.portait.dto.AuthResponse;
import com.arabsoft.portait.model.User;
import com.arabsoft.portait.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Transactional
    public AuthResponse authenticate(AuthRequest request) {
        User user = userRepository.findByNumId(request.getNumId()).orElse(null);
        
        if (user == null) {
            if (userRepository.existsByNumId(request.getNumId())) {
                throw new RuntimeException("National ID already registered");
            }
            
            user = new User();
            user.setNumId(request.getNumId());
            user.setMdp(passwordEncoder.encode(request.getMdp()));
            
            String token = jwtUtil.generateToken(user.getNumId());
            user.setToken(token);
            user.setTokenExpiration(LocalDateTime.now().plusHours(1));
            userRepository.save(user);
            
            return new AuthResponse(token, user.getNumId());
        } else {
            
            if (passwordEncoder.matches(request.getMdp(), user.getMdp())) {
                String token = jwtUtil.generateToken(user.getNumId());
                user.setToken(token);
                user.setTokenExpiration(LocalDateTime.now().plusHours(1));
                userRepository.save(user);
                
                return new AuthResponse(token, user.getNumId());
            } else {
                throw new RuntimeException("Invalid credentials");
            }
        }
    }
}
