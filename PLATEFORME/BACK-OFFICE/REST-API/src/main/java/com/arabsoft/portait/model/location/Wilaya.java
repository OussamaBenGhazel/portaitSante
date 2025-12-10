package com.arabsoft.portait.model.location;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "wilaya")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Wilaya {
    @Id
    private String code;
    private String name;
}
