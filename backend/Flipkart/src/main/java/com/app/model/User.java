package com.app.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity representing an application user.
 * Supports both local (JWT) and OAuth2 (SSO) login.
 */
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    // Profile fields
    private String fullName;
    private String phone;
    private String address;

    /**
     * Flag to distinguish OAuth2 users from local users.
     * OAuth2 users do not have a usable local password.
     */
    @Column(nullable = false)
    @Builder.Default
    private boolean oauthUser = false;
}
