package com.varun.HireHub.entity;

import com.varun.HireHub.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User extends BaseEntity{

    @Column(name = "first_name",nullable = false,length = 50)
    private String firstName;

    @Column(name="last_name",nullable = false,length = 50)
    private String lastName;

    @Email
    @Column(name = "email", unique = true,nullable = false,length = 100)
    private String email;

    @Column(nullable = false,length = 255)
    private String password;

    @Column(nullable = false, unique = true,length = 15)
    private String phone;

    @Column(name = "profile_image_url",length = 500)
    private String profileImageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private Role role;

    @Builder.Default
    @Column(name = "is_active",nullable = false)
    private boolean active=true;

    @Builder.Default
    @Column(name = "email_verified",nullable = false)
    private boolean emailVerified=false;
}
