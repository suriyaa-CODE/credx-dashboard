package com.credx.service;

import com.credx.model.JobPosting;
import com.credx.model.MatchResult;
import com.credx.model.StudentProfile;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ExecutionException;

@Service
public class MatchingService {

    private final ProfileService profileService;
    private final JobService jobService;

    public MatchingService(ProfileService profileService, JobService jobService) {
        this.profileService = profileService;
        this.jobService = jobService;
    }

    /**
     * Calculates matches for a student against all available jobs.
     * @param uid The student UID
     * @return A sorted list of MatchResult descending by match score
     */
    public List<MatchResult> getMatchesForStudent(String uid) throws ExecutionException, InterruptedException {
        StudentProfile student = profileService.getProfile(uid);
        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        List<JobPosting> allJobs = jobService.getAllJobs();
        List<MatchResult> matchResults = new ArrayList<>();

        for (JobPosting job : allJobs) {
            Map<String, Integer> breakdown = new HashMap<>();

            // 1. Skills Overlap (40%)
            double skillsScore = 0;
            if (job.getRequiredSkills() != null && !job.getRequiredSkills().isEmpty() && student.getSkills() != null) {
                long matchCount = student.getSkills().stream()
                        .map(String::toLowerCase)
                        .filter(skill -> job.getRequiredSkills().stream()
                                .map(String::toLowerCase)
                                .anyMatch(req -> req.contains(skill) || skill.contains(req)))
                        .count();
                skillsScore = ((double) matchCount / job.getRequiredSkills().size()) * 100;
            } else if (job.getRequiredSkills() == null || job.getRequiredSkills().isEmpty()) {
                skillsScore = 100; // if no skills required, full match
            }
            breakdown.put("skills", (int) Math.min(skillsScore, 100));

            // 2. GPA (15%)
            double gpaScore = 0;
            if (student.getGpa() >= job.getMinGpa()) {
                gpaScore = 100;
            } else if (job.getMinGpa() > 0) {
                gpaScore = (student.getGpa() / job.getMinGpa()) * 100;
            } else {
                gpaScore = 100;
            }
            breakdown.put("gpa", (int) Math.min(gpaScore, 100));

            // 3. Location (15%)
            double locationScore = 0;
            boolean isRemoteJob = "Remote".equalsIgnoreCase(job.getLocation()) || "REMOTE".equalsIgnoreCase(job.getWorkMode());
            if (student.getPreferredLocations() != null && student.getPreferredLocations().stream().anyMatch(loc -> loc.equalsIgnoreCase(job.getLocation()))) {
                locationScore = 100;
            } else if (isRemoteJob) {
                locationScore = 50;
            }
            breakdown.put("location", (int) locationScore);

            // 4. Work Mode (15%)
            double workModeScore = 0;
            if (job.getWorkMode() != null && student.getPreferredWorkMode() != null && job.getWorkMode().equalsIgnoreCase(student.getPreferredWorkMode())) {
                workModeScore = 100;
            } else if ("HYBRID".equalsIgnoreCase(job.getWorkMode())) {
                workModeScore = 50;
            }
            breakdown.put("workMode", (int) workModeScore);

            // 5. Visa (15%)
            double visaScore = 0;
            boolean needsVisa = "VISA_REQUIRED".equalsIgnoreCase(student.getWorkAuthorization());
            if (!needsVisa || job.isVisaSponsorshipAvailable()) {
                visaScore = 100;
            }
            breakdown.put("visa", (int) visaScore);

            // Calculate final weighted score
            double totalScore = (skillsScore * 0.40) + (gpaScore * 0.15) + (locationScore * 0.15) + (workModeScore * 0.15) + (visaScore * 0.15);
            int finalScore = (int) Math.min(Math.round(totalScore), 100);

            MatchResult result = new MatchResult(
                    job.getId(),
                    student.getUid(),
                    finalScore,
                    breakdown,
                    job
            );
            matchResults.add(result);
        }

        // Sort descending by score
        matchResults.sort((a, b) -> Integer.compare(b.getMatchScore(), a.getMatchScore()));

        return matchResults;
    }
}
