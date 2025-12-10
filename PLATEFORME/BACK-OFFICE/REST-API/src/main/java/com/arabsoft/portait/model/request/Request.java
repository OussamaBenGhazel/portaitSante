package com.arabsoft.portait.model.request;

import java.time.LocalDate;

import com.arabsoft.portait.model.framework.ObjetPersistant;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Entity
@Table(name = "condidature", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"national_id", "num_avis"}, name = "uk_national_id_num_avis"),
    @UniqueConstraint(columnNames = "phone", name = "uk_phone"),
    @UniqueConstraint(columnNames = "email", name = "uk_email")
})
@Data
public class Request extends ObjetPersistant {

    private String requestNumber;
    private String requestStatus;

    private String firstName;
    private String firstNameFr;
    private String lastName;
    private String lastNameFr;

    private LocalDate birthDate;
    private String placeOfBirth;

    @Column(name = "national_id")
    private String nationalId;
    private LocalDate idIssueDate;
    private String idIssuePlace;

    private String phone;
    private String email;
    private String address;
    private String addressFr;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private MaritalStatus maritalStatus;

    private String stateCode;
    private String stateName;
    private String delegationCode;
    private String delegationName;
    private String postalCode;
    private String postalName;


    private String filiaire;
    private String rang;
    private Integer annee;
    @Column(name = "num_avis")
    private String numAvis;
}

