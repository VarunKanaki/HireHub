package com.varun.HireHub.dto.response;


import com.varun.HireHub.enums.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistrationResponse {

    private Long userId;

    private String message;

    private Role role;
}
