package com.arabsoft.specifique.digimeh.model.framework;

import java.util.Date;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class VersionCustomer {
    private String customerId;
    private Date deployementDate;
    private String deployementDescription;
}
