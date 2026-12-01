package com.onboarding.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;

@Entity
@Table(name = "onboarding_request")
@Data
@NoArgsConstructor
public class OnboardingRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String idempotencyKey;

    private String organizationName;
    private String adminEmail;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    private Long organizationId;
    private int attemptCount = 0;
    private Instant nextAttemptAt;
    private Instant claimedAt;
    private String lastError;

    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    public enum Status { PENDING, PROVISIONING, COMPLETED, NEEDS_REVIEW, FAILED }
}
