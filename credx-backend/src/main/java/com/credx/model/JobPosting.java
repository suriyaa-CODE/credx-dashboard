package com.credx.model;

import java.util.List;

public class JobPosting {
    private String id;
    private String title;
    private String company;
    private String description;
    private List<String> requiredSkills;
    private String location;
    private String workMode; // REMOTE, ONSITE, HYBRID
    private double minGpa;
    private boolean visaSponsorshipAvailable;
    private String salary;
    private String postedDate;

    public JobPosting() {
    }

    public JobPosting(String id, String title, String company, String description, List<String> requiredSkills, String location, String workMode, double minGpa, boolean visaSponsorshipAvailable, String salary, String postedDate) {
        this.id = id;
        this.title = title;
        this.company = company;
        this.description = description;
        this.requiredSkills = requiredSkills;
        this.location = location;
        this.workMode = workMode;
        this.minGpa = minGpa;
        this.visaSponsorshipAvailable = visaSponsorshipAvailable;
        this.salary = salary;
        this.postedDate = postedDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(List<String> requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getWorkMode() {
        return workMode;
    }

    public void setWorkMode(String workMode) {
        this.workMode = workMode;
    }

    public double getMinGpa() {
        return minGpa;
    }

    public void setMinGpa(double minGpa) {
        this.minGpa = minGpa;
    }

    public boolean isVisaSponsorshipAvailable() {
        return visaSponsorshipAvailable;
    }

    public void setVisaSponsorshipAvailable(boolean visaSponsorshipAvailable) {
        this.visaSponsorshipAvailable = visaSponsorshipAvailable;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getPostedDate() {
        return postedDate;
    }

    public void setPostedDate(String postedDate) {
        this.postedDate = postedDate;
    }
}
