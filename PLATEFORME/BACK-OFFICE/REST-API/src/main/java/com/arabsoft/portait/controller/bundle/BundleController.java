package com.arabsoft.portait.controller.bundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arabsoft.portait.config.BundleConfig;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/bundle")
@CrossOrigin(origins = "*")
public class BundleController {

    @Autowired
    private BundleConfig bundleConfig;

    @GetMapping(produces = "application/json; charset=UTF-8")
    public ResponseEntity<Map<String, Object>> getBundle() {
        Map<String, Object> bundle = new HashMap<>();
        
        // Form Field Labels
        bundle.put("requestNumber", bundleConfig.getProperty("bundle.requestNumber"));
        bundle.put("firstName", bundleConfig.getProperty("bundle.firstName"));
        bundle.put("lastName", bundleConfig.getProperty("bundle.lastName"));
        bundle.put("birthDate", bundleConfig.getProperty("bundle.birthDate"));
        bundle.put("address", bundleConfig.getProperty("bundle.address"));
        bundle.put("state", bundleConfig.getProperty("bundle.state"));
        bundle.put("nationalId", bundleConfig.getProperty("bundle.nationalId"));
        bundle.put("phone", bundleConfig.getProperty("bundle.phone"));
        bundle.put("requestStatus", bundleConfig.getProperty("bundle.requestStatus"));
        bundle.put("firstNameFr", bundleConfig.getProperty("bundle.firstNameFr"));
        bundle.put("lastNameFr", bundleConfig.getProperty("bundle.lastNameFr"));
        bundle.put("placeOfBirth", bundleConfig.getProperty("bundle.placeOfBirth"));
        bundle.put("email", bundleConfig.getProperty("bundle.email"));
        bundle.put("addressFr", bundleConfig.getProperty("bundle.addressFr"));
        bundle.put("delegation", bundleConfig.getProperty("bundle.delegation"));
        bundle.put("gender", bundleConfig.getProperty("bundle.gender"));
        bundle.put("maritalStatus", bundleConfig.getProperty("bundle.maritalStatus"));
        bundle.put("idIssuePlace", bundleConfig.getProperty("bundle.idIssuePlace"));
        bundle.put("idIssueDate", bundleConfig.getProperty("bundle.idIssueDate"));
        bundle.put("postalCode", bundleConfig.getProperty("bundle.postalCode"));
        
        // Validation Messages
        bundle.put("required", bundleConfig.getProperty("bundle.required"));
        bundle.put("patternFr", bundleConfig.getProperty("bundle.patternFr"));
        bundle.put("nationalId8digits", bundleConfig.getProperty("bundle.nationalId8digits"));
        bundle.put("emailInvalid", bundleConfig.getProperty("bundle.emailInvalid"));
        bundle.put("beforeToday", bundleConfig.getProperty("bundle.beforeToday"));
        bundle.put("uploadCertificateRequired", bundleConfig.getProperty("bundle.uploadCertificateRequired"));
        bundle.put("uploadDocumentRequired", bundleConfig.getProperty("bundle.uploadDocumentRequired"));
        bundle.put("uploadSuccess", bundleConfig.getProperty("bundle.uploadSuccess"));
        bundle.put("finalizeSuccess", bundleConfig.getProperty("bundle.finalizeSuccess"));
        bundle.put("finalizeFailed", bundleConfig.getProperty("bundle.finalizeFailed"));
        bundle.put("selectCertificateTypeRequired", bundleConfig.getProperty("bundle.selectCertificateTypeRequired"));
        bundle.put("selectDocumentTypeRequired", bundleConfig.getProperty("bundle.selectDocumentTypeRequired"));
        bundle.put("arabicOnly", bundleConfig.getProperty("bundle.arabicOnly"));
        bundle.put("ageUnder18", bundleConfig.getProperty("bundle.ageUnder18"));
        bundle.put("idIssue18YearsAfterBirth", bundleConfig.getProperty("bundle.idIssue18YearsAfterBirth"));
        bundle.put("nationalIdExists", bundleConfig.getProperty("bundle.nationalIdExists"));
        bundle.put("emailExists", bundleConfig.getProperty("bundle.emailExists"));
        bundle.put("phoneExists", bundleConfig.getProperty("bundle.phoneExists"));
        
        // UI Elements
        bundle.put("uploadCertificatesTitle", bundleConfig.getProperty("bundle.uploadCertificatesTitle"));
        bundle.put("uploadDocumentsTitle", bundleConfig.getProperty("bundle.uploadDocumentsTitle"));
        bundle.put("selectCertificateType", bundleConfig.getProperty("bundle.selectCertificateType"));
        bundle.put("selectDocumentType", bundleConfig.getProperty("bundle.selectDocumentType"));
        bundle.put("upload", bundleConfig.getProperty("bundle.upload"));
        bundle.put("certificateCodeHeader", bundleConfig.getProperty("bundle.certificateCodeHeader"));
        bundle.put("documentCodeHeader", bundleConfig.getProperty("bundle.documentCodeHeader"));
        bundle.put("labelHeader", bundleConfig.getProperty("bundle.labelHeader"));
        bundle.put("deleteHeader", bundleConfig.getProperty("bundle.deleteHeader"));
        bundle.put("nextButton", bundleConfig.getProperty("bundle.nextButton"));
        bundle.put("finalizeButton", bundleConfig.getProperty("bundle.finalizeButton"));
        bundle.put("errorTitle", bundleConfig.getProperty("bundle.errorTitle"));
        bundle.put("successTitle", bundleConfig.getProperty("bundle.successTitle"));
        bundle.put("warningTitle", bundleConfig.getProperty("bundle.warningTitle"));
        
        // Gender Options
        Map<String, Object> genderOptions = new HashMap<>();
        Map<String, String> maleLabelValue = new HashMap<>();
        maleLabelValue.put("label", bundleConfig.getProperty("bundle.gender.male.label"));
        maleLabelValue.put("value", bundleConfig.getProperty("bundle.gender.male.value"));
        
        Map<String, String> femaleLabelValue = new HashMap<>();
        femaleLabelValue.put("label", bundleConfig.getProperty("bundle.gender.female.label"));
        femaleLabelValue.put("value", bundleConfig.getProperty("bundle.gender.female.value"));
        
        genderOptions.put("male", maleLabelValue);
        genderOptions.put("female", femaleLabelValue);
        bundle.put("genderOptions", genderOptions);
        
        // Marital Status Options
        Map<String, Object> maritalStatusOptions = new HashMap<>();
        Map<String, String> singleLabelValue = new HashMap<>();
        singleLabelValue.put("label", bundleConfig.getProperty("bundle.maritalStatus.single.label"));
        singleLabelValue.put("value", bundleConfig.getProperty("bundle.maritalStatus.single.value"));
        
        Map<String, String> marriedLabelValue = new HashMap<>();
        marriedLabelValue.put("label", bundleConfig.getProperty("bundle.maritalStatus.married.label"));
        marriedLabelValue.put("value", bundleConfig.getProperty("bundle.maritalStatus.married.value"));
        
        Map<String, String> widowedLabelValue = new HashMap<>();
        widowedLabelValue.put("label", bundleConfig.getProperty("bundle.maritalStatus.widowed.label"));
        widowedLabelValue.put("value", bundleConfig.getProperty("bundle.maritalStatus.widowed.value"));
        
        Map<String, String> divorcedLabelValue = new HashMap<>();
        divorcedLabelValue.put("label", bundleConfig.getProperty("bundle.maritalStatus.divorced.label"));
        divorcedLabelValue.put("value", bundleConfig.getProperty("bundle.maritalStatus.divorced.value"));
        
        maritalStatusOptions.put("single", singleLabelValue);
        maritalStatusOptions.put("married", marriedLabelValue);
        maritalStatusOptions.put("widowed", widowedLabelValue);
        maritalStatusOptions.put("divorced", divorcedLabelValue);
        bundle.put("maritalStatusOptions", maritalStatusOptions);
        
        // Prerequisite Messages
        Map<String, String> prereqMessages = new HashMap<>();
        prereqMessages.put("delegationNeedsState", bundleConfig.getProperty("bundle.prereqMessages.delegationNeedsState"));
        prereqMessages.put("postalNeedsDelegation", bundleConfig.getProperty("bundle.prereqMessages.postalNeedsDelegation"));
        bundle.put("prereqMessages", prereqMessages);
        
        // Menu Labels
        Map<String, String> menuLabels = new HashMap<>();
        menuLabels.put("formSection", bundleConfig.getProperty("bundle.menu.formSection"));
        menuLabels.put("requestApplication", bundleConfig.getProperty("bundle.menu.requestApplication"));
        menuLabels.put("insertCertificates", bundleConfig.getProperty("bundle.menu.insertCertificates"));
        menuLabels.put("insertDocuments", bundleConfig.getProperty("bundle.menu.insertDocuments"));
        bundle.put("menu", menuLabels);
        
        // Page Titles
        Map<String, String> pageTitles = new HashMap<>();
        pageTitles.put("mainForm", bundleConfig.getProperty("bundle.pageTitle.mainForm"));
        bundle.put("pageTitle", pageTitles);
        
        // Concours Labels
        bundle.put("concoursListTitle", bundleConfig.getProperty("bundle.concoursListTitle"));
        bundle.put("concoursPageTitle", bundleConfig.getProperty("bundle.concoursPageTitle"));
        bundle.put("formPageTitle", bundleConfig.getProperty("bundle.formPageTitle"));
        bundle.put("concoursListSubtitle", bundleConfig.getProperty("bundle.concoursListSubtitle"));
        bundle.put("noConcoursAvailable", bundleConfig.getProperty("bundle.noConcoursAvailable"));
        bundle.put("concoursPrefix", bundleConfig.getProperty("bundle.concoursPrefix"));
        bundle.put("rankPrefix", bundleConfig.getProperty("bundle.rankPrefix"));
        bundle.put("yearPrefix", bundleConfig.getProperty("bundle.yearPrefix"));
        bundle.put("registrationInstruction", bundleConfig.getProperty("bundle.registrationInstruction"));
        bundle.put("registrationLink", bundleConfig.getProperty("bundle.registrationLink"));
        
        // Concours Deadline Tracking
        bundle.put("statusOpen", bundleConfig.getProperty("bundle.statusOpen"));
        bundle.put("statusClosed", bundleConfig.getProperty("bundle.statusClosed"));
        bundle.put("daysRemainingLabel", bundleConfig.getProperty("bundle.daysRemainingLabel"));
        bundle.put("dayLabel", bundleConfig.getProperty("bundle.dayLabel"));
        bundle.put("checkStatusButton", bundleConfig.getProperty("bundle.checkStatusButton"));
        
        return ResponseEntity.ok(bundle);
    }
}
