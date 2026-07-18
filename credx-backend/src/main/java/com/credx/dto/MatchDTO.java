package com.credx.dto;

import java.util.Map;

public class MatchDTO {
    private String jobId;
    private String studentId;
    private int matchScore;
    private Map<String, Integer> matchBreakdown;
    private JobDTO job;

    public MatchDTO() {}

    public MatchDTO(String jobId, String studentId, int matchScore, Map<String, Integer> matchBreakdown, JobDTO job) {
        this.jobId = jobId;
        this.studentId = studentId;
        this.matchScore = matchScore;
        this.matchBreakdown = matchBreakdown;
        this.job = job;
    }

    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public int getMatchScore() { return matchScore; }
    public void setMatchScore(int matchScore) { this.matchScore = matchScore; }
    public Map<String, Integer> getMatchBreakdown() { return matchBreakdown; }
    public void setMatchBreakdown(Map<String, Integer> matchBreakdown) { this.matchBreakdown = matchBreakdown; }
    public JobDTO getJob() { return job; }
    public void setJob(JobDTO job) { this.job = job; }
}
