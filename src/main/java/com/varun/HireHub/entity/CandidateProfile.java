package com.varun.HireHub.entity;

import com.varun.HireHub.entity.BaseEntity;
import com.varun.HireHub.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "candidate_profiles")
public class CandidateProfile extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(length = 100)
    private String headline;

    @Column(length = 2000)
    private String summary;

    @Column(name = "experience_years")
    private Integer experienceYears;

    @Column(name = "current_company", length = 100)
    private String currentCompany;

    @Column(name = "current_ctc", precision = 12, scale = 2)
    private BigDecimal currentCTC;

    @Column(name = "expected_ctc", precision = 12, scale = 2)
    private BigDecimal expectedCTC;

    @Column(name = "notice_period_days")
    private Integer noticePeriodDays;

    @Column(name = "highest_qualification", length = 100)
    private String highestQualification;

    @Column(name = "current_location", length = 100)
    private String currentLocation;

    @Column(name = "preferred_location", length = 100)
    private String preferredLocation;

    @Column(name = "github_url", length = 255)
    private String githubUrl;

    @Column(name = "linkedin_url", length = 255)
    private String linkedinUrl;

    @Column(name = "portfolio_url", length = 255)
    private String portfolioUrl;

    @Column(name = "resume_url", length = 500)
    private String resumeUrl;
}