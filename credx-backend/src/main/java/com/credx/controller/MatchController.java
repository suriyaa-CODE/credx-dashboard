package com.credx.controller;

import com.credx.dto.JobDTO;
import com.credx.dto.MatchDTO;
import com.credx.model.MatchResult;
import com.credx.service.MatchingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/matches")
@CrossOrigin(origins = "http://localhost:4200")
public class MatchController {

    private final MatchingService matchingService;

    public MatchController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    @GetMapping("/{uid}")
    public ResponseEntity<?> getMatchesForStudent(@PathVariable String uid) {
        try {
            List<MatchResult> matches = matchingService.getMatchesForStudent(uid);
            List<MatchDTO> dtos = matches.stream().map(match -> {
                JobDTO jobDTO = new JobDTO(
                        match.getJob().getId(),
                        match.getJob().getTitle(),
                        match.getJob().getCompany(),
                        match.getJob().getDescription(),
                        match.getJob().getRequiredSkills(),
                        match.getJob().getLocation(),
                        match.getJob().getWorkMode(),
                        match.getJob().getMinGpa(),
                        match.getJob().isVisaSponsorshipAvailable(),
                        match.getJob().getSalary(),
                        match.getJob().getPostedDate()
                );
                return new MatchDTO(
                        match.getJobId(),
                        match.getStudentId(),
                        match.getMatchScore(),
                        match.getMatchBreakdown(),
                        jobDTO
                );
            }).collect(Collectors.toList());

            return ResponseEntity.ok(dtos);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.internalServerError().body("Error calculating matches: " + e.getMessage());
        }
    }
}
