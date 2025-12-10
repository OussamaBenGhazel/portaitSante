package com.arabsoft.portait.dto;

import lombok.Data;

@Data
public class UploadCertificateDto {
    private String requestNumber;
    private String code;
    private String libelle;
    private String contentBase64;
}
