package com.varun.HireHub.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CandidateProfileResponse {
    private Long userId;

    private String firstName;

    private String lastName;

    private String email;

    private String profileImageUrl;

    private String headline;

    private String summary;

    private Integer experienceYears;

    private String currentCompany;

    private BigDecimal currentCTC;

    private BigDecimal expectedCTC;

    private Integer noticePeriodDays;

    private String currentLocation;

    private String preferredLocation;

    private String githubUrl;

    private String linkedinUrl;

    private String portfolioUrl;

    private String resumeUrl;
}
