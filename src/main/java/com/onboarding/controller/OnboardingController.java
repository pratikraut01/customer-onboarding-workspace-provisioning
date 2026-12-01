package com.onboarding.controller;

import com.onboarding.model.OnboardingRequest;
import com.onboarding.service.OnboardingService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class OnboardingController {

    private final OnboardingService onboardingService;

    @PostMapping("/onboarding-requests")
    public ResponseEntity<?> create(@RequestHeader("Idempotency-Key") String key,
                                    @RequestBody CreateRequest body) {
        OnboardingRequest req = onboardingService.createRequest(key, body.getOrganizationName(), body.getAdminEmail());
        return ResponseEntity.accepted().body(Map.of(
                "id", req.getId(),
                "status", req.getStatus(),
                "idempotencyKey", req.getIdempotencyKey()
        ));
    }

    @GetMapping("/onboarding-requests/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return onboardingService.getRequest(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/organizations/{id}/workspace")
    public Map<String, Object> workspace(@PathVariable Long id) {
        return Map.of("organizationId", id, "status", "PENDING", "note", "Check workspace_link table");
    }

    @PostMapping("/admin/onboarding/{id}/retry")
    public Map<String, String> retry(@PathVariable Long id) {
        return Map.of("message", "Retry scheduled for request " + id);
    }

    @Data
    public static class CreateRequest {
        private String organizationName;
        private String adminEmail;
    }
}
