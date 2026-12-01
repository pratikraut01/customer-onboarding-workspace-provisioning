package com.onboarding.service;

import com.onboarding.model.OnboardingRequest;
import com.onboarding.repository.OnboardingRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OnboardingService {

    private final OnboardingRequestRepository requestRepository;

    @Transactional
    public OnboardingRequest createRequest(String idempotencyKey, String orgName, String adminEmail) {
        Optional<OnboardingRequest> existing = requestRepository.findByIdempotencyKey(idempotencyKey);
        if (existing.isPresent()) {
            return existing.get(); // idempotent
        }

        OnboardingRequest req = new OnboardingRequest();
        req.setIdempotencyKey(idempotencyKey);
        req.setOrganizationName(orgName);
        req.setAdminEmail(adminEmail);
        req.setStatus(OnboardingRequest.Status.PENDING);
        req.setNextAttemptAt(Instant.now());
        return requestRepository.save(req);
    }

    public Optional<OnboardingRequest> getRequest(Long id) {
        return requestRepository.findById(id);
    }
}
