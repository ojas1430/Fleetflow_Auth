package com.ojasx.Fleetflow_Auth.entity;

import com.ojasx.Fleetflow_Auth.AuthProvider;
import com.ojasx.Fleetflow_Auth.UserRole;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    private AuthProvider provider;

    private boolean emailVerified;

    private boolean enabled;

    private Long customerId;

    private LocalDateTime createdAt;
}

