package com.arabsoft.portait.dto;

import java.time.LocalDate;
import com.arabsoft.portait.model.request.Gender;
import com.arabsoft.portait.model.request.MaritalStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class RequestDto {
    private String requestNumber;
    private String requestStatus;

    @NotBlank
    private String firstName;

    @NotBlank
    @Pattern(regexp = "^[A-Za-zÀ-ÿ\\s',.-]+$")
    private String firstNameFr;

    @NotBlank
    private String lastName;

    @NotBlank
    @Pattern(regexp = "^[A-Za-zÀ-ÿ\\s',.-]+$")
    private String lastNameFr;

    private LocalDate birthDate;

    @NotBlank
    private String placeOfBirth;

    @NotNull
    @Min(10000000)
    @Max(99999999)
    private Integer nationalId;

    @NotNull
    private LocalDate idIssueDate;

    @NotBlank
    private String idIssuePlace;

    @NotNull
    @Min(10000000)
    @Max(99999999)
    private Integer phone;

    @Email
    private String email;

    @NotBlank
    private String address;

    @NotBlank
    @Pattern(regexp = "^[A-Za-z0-9À-ÿ\\s',.-]+$")
    private String addressFr;

    @NotNull
    private Gender gender;
    @NotNull
    private MaritalStatus maritalStatus;
    @NotBlank
    private String stateCode;
    @NotBlank
    private String stateName;
    @NotBlank
    private String delegationCode;
    @NotBlank
    private String delegationName;
    @NotBlank
    private String postalCode;
    @NotBlank
    private String postalName;

    // Concour information
    private String filiaire;
    private String rang;
    private Integer annee;
    private String numAvis;
}

