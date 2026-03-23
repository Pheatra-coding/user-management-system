package com.usermanagement.domain.user.entity;

import com.usermanagement.common.audit.Auditable;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    private String password;

    private String firstName;
    private String lastName;
    private String phoneNumber;

    private Integer loginAttempts = 0;

    private Boolean isEnabled = true;
    private Boolean isDeleted = false;

    private Boolean isAccountNonLocked = true;

    private Boolean isPasswordChangeRequired = true;

    private java.time.LocalDateTime lastLoginAt;

    private java.time.LocalDateTime passwordChangedAt;
}