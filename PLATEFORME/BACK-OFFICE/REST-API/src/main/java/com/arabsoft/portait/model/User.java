package com.arabsoft.portait.model;

import com.arabsoft.portait.model.framework.ObjetPersistant;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class User extends ObjetPersistant {
    
    @Column(name = "num_id", unique = true, nullable = false, length = 8)
    private String numId;
    
    @Column(name = "mdp", nullable = false)
    private String mdp;
    
    @Column(name = "token", length = 500)
    private String token;
    
    @Column(name = "token_expiration")
    private LocalDateTime tokenExpiration;
}
