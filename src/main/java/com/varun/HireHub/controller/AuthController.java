package com.varun.HireHub.controller;

import com.varun.HireHub.dto.request.CandidateRegistrationRequest;
import com.varun.HireHub.dto.request.LoginRequest;
import com.varun.HireHub.dto.request.RecruiterRegistrationRequest;
import com.varun.HireHub.dto.response.AuthenticationResponse;
import com.varun.HireHub.dto.response.RegistrationResponse;
import com.varun.HireHub.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    @PostMapping("/register/candidate")
    public ResponseEntity<RegistrationResponse> registerCandidate(@Valid @RequestBody CandidateRegistrationRequest request)
    {
        RegistrationResponse response = authService.registerCandidate(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/register/recruiter")
    public ResponseEntity<RegistrationResponse> registerRecruiter(@Valid @RequestBody RecruiterRegistrationRequest request)
    {
        RegistrationResponse response = authService.registerRecruiter(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@Valid @RequestBody LoginRequest request)
    {
        AuthenticationResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }


}
