package com.arabsoft.portait.dto;

import java.util.List;

import lombok.Data;

@Data
public class FinalizeDto {
    private RequestDto request;
    private List<UploadCertificateDto> certificates;
    private List<UploadDocumentDto> documents;
}
