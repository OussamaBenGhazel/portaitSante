package com.arabsoft.specifique.digimeh.model.framework;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class VersionChangeLog {
    private String operation;
    private String field;
    private String value;
}
