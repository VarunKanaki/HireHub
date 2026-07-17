package com.varun.HireHub.dto.response;

import com.varun.HireHub.enums.Role;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthenticationResponse {

    private String accessToken;

    @Builder.Default
    private String tokenType = "Bearer";

    private Instant expiresAt;

    private Long userId;

    private String firstName;

    private String lastName;

    private String email;

    private String profileImageUrl;

    private Role role;
}