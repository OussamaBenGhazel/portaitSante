package com.arabsoft.specifique.digimeh.model.framework;

import java.util.Date;
import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Version {
    private String versionNum;
    private String versionName;
    private String versionDescription;
    private VersionType versionType;
    private VersionStatus versionStatus;
    private String patchVersionOrigin;
    private Date versionDate;
    private String versionAuthor;
    private String versionEmail;
    private String versionSoftware;
    private String softwareVersion;
    private String databaseVersion;
    private String mobileVersion;
    private Boolean isCurrent;
    private List<VersionFeature> versionFeatures;
    private List<VersionChangeLog> versionChangesLog;
    private List<VersionCustomer> versionCustomers;
}
