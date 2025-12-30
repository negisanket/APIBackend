
# Project Title

A brief description of what this project does and who it's for

API Automation Framework – Rest Assured (Petstore)
1. Why This Framework Exists

This framework is built to address real-world API automation problems, not to demonstrate basic Rest Assured usage.

Common failures in typical API frameworks:

Tests tightly coupled to Rest Assured

Cleanup logic scattered across tests

Authentication logic duplicated everywhere

Flaky pipelines due to token calls per test

No contract validation

Framework collapses when APIs grow

This framework is designed to survive scale, failures, refactoring, and team growth.

2. Core Principles and Design goals
Principle	Meaning
Separation of Concerns	Tests don’t know how APIs are called
Deterministic Cleanup	No test data leaks, ever
Contract Awareness	Schema failures break builds
Auth Abstraction	Tests don’t handle tokens
Maintainability	Changes affect one place
CI Stability	No flakiness due to infra

##  Design Goals
| Goal | Why it matters |
|---|---|
| Maintainability | Easy to update when APIs change |
| Scalability | Add new APIs without refactoring |
| Reliability | No test data leakage |
| Clarity | Tests express intent, not mechanics |
| Extensibility | Easy to add auth, logging, retries |
| CI readiness | Stable, repeatable execution |

---

3. High-Level Architecture
Test Layer
   ↓
Adapter Layer
   ↓
Spec / Auth Layer
   ↓
Rest Assured
   ↓
Actual API


Cleanup is orthogonal and guaranteed.

4. Complete Folder Structure (Intent-Based)

## Folder Structure

```
src/main/java/com/company/petstore
│
├── adapters
│   ├── BaseAdapter.java
│   ├── PetAdapter.java
│   ├── StoreAdapter.java
│   └── AuthAdapter.java
│
├── pojos
│   ├── DTO
│   │   ├── CreatePetRequest.java
│   │   └── TokenRequest.java
│   │
│   ├── VO
│   │   ├── PetResponse.java
│   │   ├── TokenResponse.java
│   │   └── ErrorResponse.java
│   │
│   └── factory
│       ├── PetPayloadFactory.java
│       └── AuthPayloadFactory.java
│
├── specs
│   ├── SpecFactory.java
│   ├── SpecConstants.java
│   ├── AuthHelper.java
│   └── TokenCache.java
│
├── cleanup
│   ├── ResourceTracker.java
│   ├── CleanupManager.java
│   └── CleanupAdapter.java
│
├── utils
│   ├── AppUtils.java
│   └── RandomUtils.java
│
├── base
│   ├── BaseApiTest.java
│   └── WiremockServerManager.java
│
src/test/java
│
├── pet
│   └── PetTest.java
│
src/test/resources
│
├── schemas
│   └── pet-schema.json
│
├── json
│   └── create-pet.json
│
└── wiremock
    ├── mappings
    └── __files
```



## 5. Adapter Layer (Most Important)

### Purpose
Adapters abstract **how APIs are called**.

Tests:
- Do not know endpoints
- Do not know auth logic
- Do not manage cleanup
- Only express business intent

### Why Adapter Pattern
| Problem | Adapter solves |
|---|---|
| Duplication of request code | Centralized |
| Auth logic everywhere | Hidden |
| Fragile tests | Stable |
| Refactoring pain | Localized |

Adapters return `Response`, not POJOs:
- Keeps adapters generic
- Allows flexible assertions in tests
- Avoids premature deserialization

---

## 6. BaseAdapter – Why It Exists

`BaseAdapter` provides:
- Common GET / POST / DELETE helpers
- Central spec + auth application
- Consistent request behavior

Without it:
- Each adapter reimplements Rest Assured logic
- Inconsistent behavior across APIs

With it:
- One place to fix auth, logging, retries

---

## 7. DTO vs VO Design

### DTO (Request Objects)
- Immutable
- Builder pattern
- No setters
- Represents **intent**, not transport

Why:
- Prevents accidental mutation
- Cleaner test data construction
- Safer parallel execution

### VO (Response Objects)
- Jackson-deserializable
- Mirrors API response
- Used only when assertions require structured access

---

## 8. Payload Factory

### Purpose
Centralizes **valid default request creation**.

Why this matters:
- Avoids copy-paste payloads
- Makes test intent clear
- Allows partial overrides

Factories allow:
- Defaults for mandatory fields
- Explicit overrides per test

---

## 9. SpecFactory & Authentication

### SpecFactory Responsibilities
- Base URI
- Headers
- Timeouts
- Logging
- HTTPS handling
- Correlation IDs

### AuthHelper Responsibilities
Supports:
- OAuth2 (client credentials / password)
- Basic auth
- API key
- Bearer token

Auth selection happens **once**, not in every test.

---

## 10. TokenCache (Singleton)

### Why TokenCache Exists
Calling auth API per test:
- Slows execution
- Causes flakiness
- Breaks rate limits

### What TokenCache Does
- Fetches token once per suite
- Reuses token
- Refreshes only if expired

This is **industry-standard practice**.

---

## 11. Cleanup Strategy (Critical Design)

### The Real Problem
Cleanup inside tests:
- Missed IDs
- Leaks on failures
- Order dependency bugs

### Framework Solution
1. Resource IDs tracked at **creation time**
2. Stored centrally
3. Deleted **after suite**, always

If a resource is created, it **will be cleaned**.

---

## 12. ResourceTracker

- Stores created resource IDs
- Groups by resource type
- Thread-safe
- Independent of tests

This guarantees deterministic teardown.

---

## 13. CleanupManager

- Executes after suite (`alwaysRun = true`)
- Deletes resources in dependency-safe order
- Runs even if tests fail midway

This is production-grade hygiene.

---

## 14. WireMock Integration

### Purpose
- Stub dependent services
- Test in isolation
- Simulate failures

### Structure
- `mappings/` → request matchers
- `__files/` → stubbed responses

WireMock lifecycle is controlled from base layer.

---

## 15. JSON Schema Validation

### Why Schema Validation
- Detect breaking API changes
- Validate optional vs mandatory fields
- Enforce contracts

### How Used
- Stored in `schemas/`
- Asserted explicitly in tests

This separates **structure validation** from **business assertions**.

---

## 16. BaseApiTest

Provides:
- One-time setup
- WireMock startup/shutdown
- Cleanup trigger
- Shared initialization

All test classes extend this.

---

## 17. Patterns Used (Summary)

| Pattern | Where Used |
|---|---|
| Adapter | API interaction |
| Builder | POJOs |
| Factory | Payload creation |
| Singleton | TokenCache |
| Template Method | Base test lifecycle |
| Separation of Concerns | Entire architecture |

---

## 18. Why This Framework Scales

- Adding a new API = new adapter + DTO/VO
- Auth changes affect only specs/auth helper
- Cleanup never touches test code
- Contract changes detected automatically
- CI execution is deterministic

This avoids framework rot.

---

## 19. What Interviewers Look For (And This Framework Shows)

- Clean architecture thinking
- Real-world cleanup handling
- Auth abstraction
- Contract testing awareness
- Test stability mindset
- Leadership-level design

---

## 20. Future Enhancements

- OpenAPI-driven schema generation
- Retry utilities with backoff
- Async API handling utilities
- Pact-based consumer contracts
- Central assertion helpers
- Observability hooks (metrics, tracing)
- Allure Reports
- Custom loggin filter with token masking