package com.credx.controller;

import com.credx.dto.ProfileDTO;
import com.credx.model.StudentProfile;
import com.credx.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/profiles")
@CrossOrigin(origins = "http://localhost:4200")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @PostMapping
    public ResponseEntity<String> saveProfile(@RequestBody ProfileDTO profileDTO) {
        try {
            StudentProfile profile = new StudentProfile(
                    profileDTO.getUid(),
                    profileDTO.getName(),
                    profileDTO.getEmail(),
                    profileDTO.getSkills(),
                    profileDTO.getGpa(),
                    profileDTO.getWorkAuthorization(),
                    profileDTO.getResumeUrl(),
                    profileDTO.getPreferredLocations(),
                    profileDTO.getPreferredWorkMode()
            );
            
            String updateTime = profileService.saveProfile(profile);
            return ResponseEntity.ok("Profile saved successfully at " + updateTime);
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.internalServerError().body("Error saving profile: " + e.getMessage());
        }
    }

    @GetMapping("/{uid}")
    public ResponseEntity<?> getProfile(@PathVariable String uid) {
        try {
            StudentProfile profile = profileService.getProfile(uid);
            if (profile != null) {
                ProfileDTO dto = new ProfileDTO(
                        profile.getUid(),
                        profile.getName(),
                        profile.getEmail(),
                        profile.getSkills(),
                        profile.getGpa(),
                        profile.getWorkAuthorization(),
                        profile.getResumeUrl(),
                        profile.getPreferredLocations(),
                        profile.getPreferredWorkMode()
                );
                return ResponseEntity.ok(dto);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (ExecutionException | InterruptedException e) {
            return ResponseEntity.internalServerError().body("Error retrieving profile: " + e.getMessage());
        }
    }
}
