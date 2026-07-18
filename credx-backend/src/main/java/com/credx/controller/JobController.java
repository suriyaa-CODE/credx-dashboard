package com.credx.controller;

import com.credx.dto.JobDTO;
import com.credx.model.JobPosting;
import com.credx.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:4200")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public ResponseEntity<?> getAllJobs(
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String workMode,
            @RequestParam(required = false) Boolean visaSponsorship) {
        try {
            List<JobPosting> jobs = jobService.getAllJobs();

            // Simple filtering based on query params
            if (role != null) {
                jobs = jobs.stream().filter(j -> j.getTitle() != null && j.getTitle().toLowerCase().contains(role.toLowerCase())).collect(Collectors.toList());
            }
            if (location != null) {
                jobs = jobs.stream().filter(j -> j.getLocation() != null && j.getLocation().toLowerCase().contains(location.toLowerCase())).collect(Collectors.toList());
            }
            if (workMode != null) {
                jobs = jobs.stream().filter(j -> j.getWorkMode() != null && j.getWorkMode().equalsIgnoreCase(workMode)).collect(Collectors.toList());
            }
            if (visaSponsorship != null) {
                jobs = jobs.stream().filter(j -> j.isVisaSponsorshipAvailable() == visaSponsorship).collect(Collectors.toList());
            }

            List<JobDTO> dtos = jobs.stream().map(this::convertToDTO).collect(Collectors.toList());
            return ResponseEntity.ok(dtos);
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.internalServerError().body("Error retrieving jobs: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getJobById(@PathVariable String id) {
        try {
            JobPosting job = jobService.getJobById(id);
            if (job != null) {
                return ResponseEntity.ok(convertToDTO(job));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.internalServerError().body("Error retrieving job: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> createJob(@RequestBody JobDTO jobDTO) {
        try {
            JobPosting job = new JobPosting(
                    jobDTO.getId(),
                    jobDTO.getTitle(),
                    jobDTO.getCompany(),
                    jobDTO.getDescription(),
                    jobDTO.getRequiredSkills(),
                    jobDTO.getLocation(),
                    jobDTO.getWorkMode(),
                    jobDTO.getMinGpa(),
                    jobDTO.isVisaSponsorshipAvailable(),
                    jobDTO.getSalary(),
                    jobDTO.getPostedDate()
            );
            JobPosting createdJob = jobService.createJob(job);
            return ResponseEntity.ok(convertToDTO(createdJob));
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.internalServerError().body("Error creating job: " + e.getMessage());
        }
    }

    @PostMapping("/seed")
    public ResponseEntity<?> seedJobs() {
        try {
            List<JobPosting> seeded = jobService.seedJobs();
            List<JobDTO> dtos = seeded.stream().map(this::convertToDTO).collect(Collectors.toList());
            return ResponseEntity.ok(dtos);
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.internalServerError().body("Error seeding jobs: " + e.getMessage());
        }
    }

    private JobDTO convertToDTO(JobPosting job) {
        return new JobDTO(
                job.getId(),
                job.getTitle(),
                job.getCompany(),
                job.getDescription(),
                job.getRequiredSkills(),
                job.getLocation(),
                job.getWorkMode(),
                job.getMinGpa(),
                job.isVisaSponsorshipAvailable(),
                job.getSalary(),
                job.getPostedDate()
        );
    }
}
