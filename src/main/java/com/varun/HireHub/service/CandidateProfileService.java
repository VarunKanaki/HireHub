package com.varun.HireHub.service;

import com.varun.HireHub.dto.request.CandidateProfileRequest;
import com.varun.HireHub.dto.response.CandidateProfileResponse;
import com.varun.HireHub.entity.CandidateProfile;
import com.varun.HireHub.entity.User;
import com.varun.HireHub.exception.DuplicateResourceException;
import com.varun.HireHub.exception.ResourceNotfoundException;
import com.varun.HireHub.mapper.CandidateProfileMapper;
import com.varun.HireHub.repository.CandidateProfileRepository;
import com.varun.HireHub.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CandidateProfileService {

    private final CandidateProfileRepository candidateProfileRepository;
    private final UserRepository userRepository;
    private final CandidateProfileMapper candidateProfileMapper;


    @Transactional(readOnly = true)
    public CandidateProfileResponse createProfile(CandidateProfileRequest request) {

        User user =getLoggedInUser();

        if(candidateProfileRepository.existsByUser(user))
        {
            throw new DuplicateResourceException("Candidate Profile Already Exists");
        }

        CandidateProfile candidateProfile = candidateProfileMapper.toEntity(request,user);


        candidateProfile=candidateProfileRepository.save(candidateProfile);
        return candidateProfileMapper.toResponse(candidateProfile);

    }

    @Transactional(readOnly = true)
    public CandidateProfileResponse getMyProfile() {

        User user = getLoggedInUser();

        CandidateProfile candidateProfile = candidateProfileRepository.findByUser(user).orElseThrow(()->
                new ResourceNotfoundException("User not found with id: "+user.getId()));

        return candidateProfileMapper.toResponse(candidateProfile);
    }
    @Transactional(readOnly = true)
    public CandidateProfileResponse updateProfile(CandidateProfileRequest request) {

        User user=getLoggedInUser();

        CandidateProfile candidateProfile = candidateProfileRepository.findByUser(user).orElseThrow(
                ()->
                        new ResourceNotfoundException("User not found with id:"+user.getId())
        );


        candidateProfileMapper.updateEntity(candidateProfile,request);

        candidateProfile = candidateProfileRepository.save(candidateProfile);

        return candidateProfileMapper.toResponse(candidateProfile);


    }

    @Transactional(readOnly = true)
    public CandidateProfileResponse getCandidateProfile(Long userId) {
        CandidateProfile candidateProfile =candidateProfileRepository.findByUserId(userId).orElseThrow(
                ()->
                        new ResourceNotfoundException("Candidate not found")
        );

        return candidateProfileMapper.toResponse(candidateProfile);
    }

    @Transactional(readOnly = true)
    private User getLoggedInUser()
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email).orElseThrow(()->
                        new ResourceNotfoundException("User not found with email: "+email)
        );
    }
}
