package com.arabsoft.portait.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TokenInfo {
    private String token;
    private String tokenExpiration;
    private boolean valid;
}
