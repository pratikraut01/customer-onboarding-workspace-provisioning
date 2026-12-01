package com.onboarding.repository;

import com.onboarding.model.OnboardingRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OnboardingRequestRepository extends JpaRepository<OnboardingRequest, Long> {
    Optional<OnboardingRequest> findByIdempotencyKey(String key);
}
