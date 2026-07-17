package com.varun.HireHub.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CandidateProfileRequest {

    @Size(max = 100, message = "Headline cannot exceed 100 characters")
    private String headline;

    @Size(max = 2000, message = "Summary cannot exceed 2000 characters")
    private String summary;

    @Min(value = 0, message = "Experience cannot be negative")
    private Integer experienceYears;

    @Size(max = 100, message = "Current company cannot exceed 100 characters")
    private String currentCompany;

    @DecimalMin(value = "0.0", inclusive = true,
            message = "Current CTC cannot be negative")
    private BigDecimal currentCTC;

    @DecimalMin(value = "0.0", inclusive = true,
            message = "Expected CTC cannot be negative")
    private BigDecimal expectedCTC;

    @Min(value = 0, message = "Notice period cannot be negative")
    private Integer noticePeriodDays;

    @Size(max = 100)
    private String currentLocation;

    @Size(max = 100)
    private String preferredLocation;

    @Size(max = 255)
    private String githubUrl;

    @Size(max = 255)
    private String linkedinUrl;

    @Size(max = 255)
    private String portfolioUrl;


}
