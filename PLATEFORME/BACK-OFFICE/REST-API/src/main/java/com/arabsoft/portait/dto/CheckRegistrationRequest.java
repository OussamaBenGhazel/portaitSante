package com.arabsoft.portait.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckRegistrationRequest {
    private String nationalId;
    private String numAvis;
}
