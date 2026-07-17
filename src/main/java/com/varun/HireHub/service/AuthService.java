package com.varun.HireHub.service;

import com.varun.HireHub.dto.request.CandidateRegistrationRequest;
import com.varun.HireHub.dto.request.LoginRequest;
import com.varun.HireHub.dto.request.RecruiterRegistrationRequest;
import com.varun.HireHub.dto.response.AuthenticationResponse;
import com.varun.HireHub.dto.response.RegistrationResponse;
import com.varun.HireHub.entity.CandidateProfile;
import com.varun.HireHub.entity.Company;
import com.varun.HireHub.entity.RecruiterProfile;
import com.varun.HireHub.entity.User;
import com.varun.HireHub.enums.Role;
import com.varun.HireHub.exception.DuplicateResourceException;
import com.varun.HireHub.exception.ResourceNotfoundException;
import com.varun.HireHub.repository.CandidateProfileRepository;
import com.varun.HireHub.repository.CompanyRepository;
import com.varun.HireHub.repository.RecruiterProfileRepository;
import com.varun.HireHub.repository.UserRepository;
import com.varun.HireHub.security.jwt.JwtService;
import com.varun.HireHub.security.user.CustomUserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final CandidateProfileRepository candidateProfileRepository;
    private final RecruiterProfileRepository recruiterProfileRepository;
    private final CompanyRepository companyRepository;


    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;


    public RegistrationResponse registerCandidate(CandidateRegistrationRequest request) {

        if (userRepository.existsByEmail(request.getEmail()))
            throw new DuplicateResourceException("Email already registered");


        if (userRepository.existsByPhone(request.getPhone()))
            throw new DuplicateResourceException("Phone number is already registered");

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(Role.CANDIDATE)
                .active(true)
                .emailVerified(true)
                .build();

        user = userRepository.save(user);


        CandidateProfile candidateProfile =
                CandidateProfile.builder()
                .user(user)
                .build();

        candidateProfileRepository.save(candidateProfile);


        return RegistrationResponse.builder()
                .userId(user.getId())
                .role(user.getRole())
                .message("Candidate has Successfully Registered!!")
                .build();

    }

    public RegistrationResponse registerRecruiter(RecruiterRegistrationRequest request) {


        if (userRepository.existsByEmail(request.getEmail()))
            throw new DuplicateResourceException("Email is already registered");

        if(userRepository.existsByPhone(request.getPhone()))
            throw new DuplicateResourceException("Phone number already registered");

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(()->
                        new ResourceNotfoundException("Company not found with id: "+request.getCompanyId())
                );


        User recruiter = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(Role.RECRUITER)
                .active(false)
                .emailVerified(true)
                .build();

        recruiter = userRepository.save(recruiter);

        RecruiterProfile recruiterProfile =RecruiterProfile.builder()
                .user(recruiter)
                .company(company)
                .designation(request.getDesignation())
                .department(request.getDepartment())
                .build();

        recruiterProfileRepository.save(recruiterProfile);

        return RegistrationResponse.builder()
                .userId(recruiter.getId())
                .role(recruiter.getRole())
                .message("Recruiter has Successfully Registered." +
                        "Your account is awaiting admin approval.")
                .build();
    }

    @Transactional(readOnly = true)
    public AuthenticationResponse login(LoginRequest request) {

        Authentication authentication=
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword()));

        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(
                ()->
                        new ResourceNotfoundException("User not found with email: "+request.getEmail())
        );

        CustomUserDetails userDetails = new CustomUserDetails(user);

        String accessToken = jwtService.generateToken(userDetails);

        return AuthenticationResponse.builder()
                .accessToken(accessToken)
                .expiresAt(jwtService.extractExpiration(accessToken).toInstant())
                .userId(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .role(user.getRole())
                .profileImageUrl(user.getProfileImageUrl())
                .build();

    }
}
