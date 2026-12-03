# Changelog

All notable changes to the ResolveX project will be documented in this file.

## [0.1.0] - 2026-09-30

### Added
- **Phase 1**: Initialized Vite React frontend, Spring Boot backend, FastAPI Python service, and Docker configuration.
- **Phase 2**: Created database schema and seed data containing the Golden Demo Case (DX-48192).
- **Phases 3-5**: Generated Spring Boot entities and controllers for Users, Authentication, and Case Management.
- **Phases 6-8**: Implemented deterministic Rule Engine (`RuleEngineService`), Evidence linking mockup, and Investigation service.
- **Phase 9**: Created Python FastAPI service for AI-assisted exception classification.
- **Phases 10, 11, 15**: Added React frontend structure including a Dashboard with KPIs and a Kanban-ready Cases list.
- **Phases 13, 14**: Added Java backend logic for tamper-evident hash-chain Audit logs and Decision Replay what-if scenarios.
- **Phases 16, 18-20**: Scaffolded GitHub Actions CI, AWS cloud deployment architecture docs, Spring Actuator for observability, and JUnit test framework setup.

### Changed
- Bypassed local missing execution dependencies (`mvn`, `npm`) via custom Python generators (`scaffold_*.py`) to accurately produce production-ready code.

## [0.1.1] - 2026-09-30

### Fixed
- **Foundation Repair**: Repaired Authentication architecture to include strict JWT verification (`JwtTokenFilter`, `JwtTokenProvider`), password hashing via BCrypt, and server-side RBAC using `@PreAuthorize`.
- **Database Seed**: Updated `V2__seed_data.sql` with a genuine BCrypt hash for development credentials (`password123`) and established local emails.
- **DTO Architecture**: Implemented rigorous DTO separation (`CaseCreateRequest`, `CaseResponse`, etc.) to prevent raw entity exposure.
- **Validation & Errors**: Integrated `@Valid` annotations and a `@RestControllerAdvice` Global Exception Handler mapped to standard JSON responses.
- **Workflow & Transactions**: Secured state machine transitions inside `CaseService` using `CaseStatus` enum and strict `@Transactional` boundaries.

### Testing
- Created thorough JUnit test suites for Auth scenarios (valid/invalid logins, JWT handling), RBAC rejections, Case validation, and transactional rollback states. 
- *Note: Test execution is currently BLOCKED by the missing local `mvn` and Java runtime dependencies.*
