package com.credx.model;

import java.util.List;

public class StudentProfile {
    private String uid;
    private String name;
    private String email;
    private List<String> skills;
    private double gpa;
    private String workAuthorization; // CITIZEN, PERMANENT_RESIDENT, VISA_REQUIRED
    private String resumeUrl;
    private List<String> preferredLocations;
    private String preferredWorkMode; // REMOTE, ONSITE, HYBRID

    public StudentProfile() {
    }

    public StudentProfile(String uid, String name, String email, List<String> skills, double gpa, String workAuthorization, String resumeUrl, List<String> preferredLocations, String preferredWorkMode) {
        this.uid = uid;
        this.name = name;
        this.email = email;
        this.skills = skills;
        this.gpa = gpa;
        this.workAuthorization = workAuthorization;
        this.resumeUrl = resumeUrl;
        this.preferredLocations = preferredLocations;
        this.preferredWorkMode = preferredWorkMode;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getWorkAuthorization() {
        return workAuthorization;
    }

    public void setWorkAuthorization(String workAuthorization) {
        this.workAuthorization = workAuthorization;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public List<String> getPreferredLocations() {
        return preferredLocations;
    }

    public void setPreferredLocations(List<String> preferredLocations) {
        this.preferredLocations = preferredLocations;
    }

    public String getPreferredWorkMode() {
        return preferredWorkMode;
    }

    public void setPreferredWorkMode(String preferredWorkMode) {
        this.preferredWorkMode = preferredWorkMode;
    }
}
