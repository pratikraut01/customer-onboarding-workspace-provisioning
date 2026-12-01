# Customer Onboarding and Workspace Provisioning

Controlled onboarding workflow that creates organization + initial admin + external workspace reliably.

## States

| State          | Meaning                                      |
|----------------|----------------------------------------------|
| PENDING        | Request accepted, outbox work created        |
| PROVISIONING   | Worker claimed the job                       |
| COMPLETED      | Workspace ready, admin linked                |
| NEEDS_REVIEW   | Max attempts exceeded or unknown outcome     |
| FAILED         | Permanent failure                            |

**Ready** = organization exists + membership with ADMIN role + workspace_link with external ID.

## Key Design

- Idempotent `POST /onboarding-requests` (caller-scoped key)
- Single local transaction creates org + membership + pending outbox
- Worker claims with lease, calls provider **outside** long DB transaction
- Recovery for abandoned claims and unknown remote outcomes
- No automatic remote resource deletion

## APIs

- `POST /onboarding-requests` (idempotency-key header)
- `GET /onboarding-requests/{id}`
- `GET /organizations/{id}/workspace`
- `POST /admin/onboarding/{id}/retry` (operator)

## Run in IntelliJ

1. Open project (pom.xml folder)
2. JDK 17+
3. Run `OnboardingApplication`
4. H2 console: http://localhost:8080/h2-console → `jdbc:h2:mem:onboarding`

## Sample

```bash
curl -X POST http://localhost:8080/onboarding-requests \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: req-001" \
  -d '{"organizationName":"Acme Corp","adminEmail":"admin@acme.com"}'
```
