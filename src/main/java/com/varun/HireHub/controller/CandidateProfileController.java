package com.varun.HireHub.controller;


import com.varun.HireHub.dto.request.CandidateProfileRequest;
import com.varun.HireHub.dto.response.CandidateProfileResponse;
import com.varun.HireHub.enums.Role;
import com.varun.HireHub.service.CandidateProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/candidate")
@RequiredArgsConstructor
public class CandidateProfileController {

    private final CandidateProfileService candidateProfileService;

    @PostMapping("/profile")
    @PreAuthorize("hasRole('CANDIDATE')")
    public ResponseEntity<CandidateProfileResponse> createProfile(
            @Valid @RequestBody CandidateProfileRequest request) {

        CandidateProfileResponse response =
                candidateProfileService.createProfile(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/profile")
    @PreAuthorize("hasRole('CANDIDATE')")
    public ResponseEntity<CandidateProfileResponse> getMyProfile() {

        CandidateProfileResponse response =
                candidateProfileService.getMyProfile();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/profile")
    @PreAuthorize("hasRole('CANDIDATE')")
    public ResponseEntity<CandidateProfileResponse> updateProfile(
            @Valid @RequestBody CandidateProfileRequest request) {

        CandidateProfileResponse response =
                candidateProfileService.updateProfile(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/profile/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECRUITER')")
    public ResponseEntity<CandidateProfileResponse> getCandidateProfile(
            @PathVariable Long userId) {

        CandidateProfileResponse response =
                candidateProfileService.getCandidateProfile(userId);

        return ResponseEntity.ok(response);
    }
}