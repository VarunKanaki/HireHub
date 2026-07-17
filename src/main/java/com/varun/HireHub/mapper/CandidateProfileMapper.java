package com.varun.HireHub.mapper;

import com.varun.HireHub.dto.request.CandidateProfileRequest;
import com.varun.HireHub.dto.response.CandidateProfileResponse;
import com.varun.HireHub.entity.CandidateProfile;
import com.varun.HireHub.entity.User;
import org.springframework.stereotype.Component;

@Component
public class CandidateProfileMapper {

    public CandidateProfile toEntity(CandidateProfileRequest request, User user) {

        return CandidateProfile.builder()
                .user(user)
                .headline(request.getHeadline())
                .summary(request.getSummary())
                .experienceYears(request.getExperienceYears())
                .currentCompany(request.getCurrentCompany())
                .currentCTC(request.getCurrentCTC())
                .expectedCTC(request.getExpectedCTC())
                .noticePeriodDays(request.getNoticePeriodDays())
                .currentLocation(request.getCurrentLocation())
                .preferredLocation(request.getPreferredLocation())
                .githubUrl(request.getGithubUrl())
                .linkedinUrl(request.getLinkedinUrl())
                .portfolioUrl(request.getPortfolioUrl())
                .build();
    }

    public CandidateProfileResponse toResponse(CandidateProfile profile) {

        User user = profile.getUser();

        return CandidateProfileResponse.builder()
                .userId(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .profileImageUrl(user.getProfileImageUrl())

                .headline(profile.getHeadline())
                .summary(profile.getSummary())
                .experienceYears(profile.getExperienceYears())
                .currentCompany(profile.getCurrentCompany())
                .currentCTC(profile.getCurrentCTC())
                .expectedCTC(profile.getExpectedCTC())
                .noticePeriodDays(profile.getNoticePeriodDays())
                .currentLocation(profile.getCurrentLocation())
                .preferredLocation(profile.getPreferredLocation())
                .githubUrl(profile.getGithubUrl())
                .linkedinUrl(profile.getLinkedinUrl())
                .portfolioUrl(profile.getPortfolioUrl())
                .resumeUrl(profile.getResumeUrl())
                .build();
    }

    public void updateEntity(
            CandidateProfile profile,
            CandidateProfileRequest request) {

        profile.setHeadline(request.getHeadline());
        profile.setSummary(request.getSummary());
        profile.setExperienceYears(request.getExperienceYears());
        profile.setCurrentCompany(request.getCurrentCompany());
        profile.setCurrentCTC(request.getCurrentCTC());
        profile.setExpectedCTC(request.getExpectedCTC());
        profile.setNoticePeriodDays(request.getNoticePeriodDays());
        profile.setCurrentLocation(request.getCurrentLocation());
        profile.setPreferredLocation(request.getPreferredLocation());
        profile.setGithubUrl(request.getGithubUrl());
        profile.setLinkedinUrl(request.getLinkedinUrl());
        profile.setPortfolioUrl(request.getPortfolioUrl());
    }
}
