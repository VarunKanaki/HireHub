package com.varun.HireHub.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RecruiterRegistrationRequest {

    @NotBlank(message = "First name is required")
    @Size(min = 2,max = 50)
    private String firstName;


    @NotBlank(message = "Last name is required")
    @Size(min =2,max=50)
    private String lastName;


    @NotBlank(message = "Email is required")
    @Size(max = 100)
    @Email(message = "Invalid email Format !!")
    private String email;


    @NotBlank(message = "Password is require")
    @Size(min = 8)
    private String password;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Invalid Phone Number Format!!"
    )
    private String phone;

    @NotNull(message = "Company is required")
    private Long companyId;

    @NotBlank(message = "Department is required")
    private String department;

    @NotBlank(message = "Designation is required")
    private String designation;

}
