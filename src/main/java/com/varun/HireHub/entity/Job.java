package com.varun.HireHub.entity;

import com.varun.HireHub.entity.BaseEntity;
import com.varun.HireHub.entity.Company;
import com.varun.HireHub.entity.RecruiterProfile;
import com.varun.HireHub.enums.EmploymentType;
import com.varun.HireHub.enums.ExperienceLevel;
import com.varun.HireHub.enums.JobStatus;
import com.varun.HireHub.enums.WorkMode;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name = "jobs",
        indexes = {
                @Index(name = "idx_job_title", columnList = "title"),
                @Index(name = "idx_job_status", columnList = "status"),
                @Index(name = "idx_job_company", columnList = "company_id")
        }
)
public class Job extends BaseEntity {

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false, length = 5000)
    private String description;

    @Column(length = 1000)
    private String responsibilities;

    @Column(length = 1000)
    private String requirements;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "job_skills",
            joinColumns = @JoinColumn(name = "job_id")
    )
    @Column(name = "skill", nullable = false, length = 100)
    @Builder.Default
    private Set<String> skills = new HashSet<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "employment_type", nullable = false)
    private EmploymentType employmentType;

    @Enumerated(EnumType.STRING)
    @Column(name = "experience_level", nullable = false)
    private ExperienceLevel experienceLevel;

    @Enumerated(EnumType.STRING)
    @Column(name = "work_mode", nullable = false)
    private WorkMode workMode;

    @Column(name = "min_salary", precision = 12, scale = 2)
    private BigDecimal minSalary;

    @Column(name = "max_salary", precision = 12, scale = 2)
    private BigDecimal maxSalary;

    @Column(length = 100)
    private String location;

    @Builder.Default
    @Column(nullable = false)
    private Integer vacancies = 1;

    @Column(name = "application_deadline")
    private LocalDate applicationDeadline;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobStatus status = JobStatus.OPEN;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruiter_id", nullable = false)
    private RecruiterProfile recruiter;
}