package com.arabsoft.portait.model.location;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "delegation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Delegation {
    private String wilayaCode;
    @Id
    private String code;
    private String name;
}
