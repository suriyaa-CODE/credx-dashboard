package com.credx.model;

import java.util.Map;

public class MatchResult {
    private String jobId;
    private String studentId;
    private int matchScore;
    private Map<String, Integer> matchBreakdown;
    private JobPosting job;

    public MatchResult() {
    }

    public MatchResult(String jobId, String studentId, int matchScore, Map<String, Integer> matchBreakdown, JobPosting job) {
        this.jobId = jobId;
        this.studentId = studentId;
        this.matchScore = matchScore;
        this.matchBreakdown = matchBreakdown;
        this.job = job;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public int getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(int matchScore) {
        this.matchScore = matchScore;
    }

    public Map<String, Integer> getMatchBreakdown() {
        return matchBreakdown;
    }

    public void setMatchBreakdown(Map<String, Integer> matchBreakdown) {
        this.matchBreakdown = matchBreakdown;
    }

    public JobPosting getJob() {
        return job;
    }

    public void setJob(JobPosting job) {
        this.job = job;
    }
}
