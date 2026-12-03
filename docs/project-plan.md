# ResolveX - Project Plan

## Phase 0 - Repository Audit (Completed)
- Inspect existing workspace (MedTwin_AI project found).
- Create a clean `resolvex` directory to preserve existing files.
- Scaffold repository structure (frontend, backend, ai-service, etc.).
- Create documentation stubs.

## Phase 1 - Project Foundation (Next)
- Initialize React frontend (Vite + TypeScript).
- Initialize Spring Boot backend.
- Initialize Python FastAPI service.
- Setup PostgreSQL in Docker.
- Create Docker Compose and environment configurations.

## Phase 2 - Database
- Define core entities.
- Setup Flyway migrations.
- Seed demo data.

## Phase 3 - Authentication
- Setup JWT, RBAC, User APIs.

## Phase 4 - Case Management
- CRUD operations for cases, status workflows.

## Phase 5 - Business Data
- Integration of orders, invoices, payments, shipments.

## Phase 6 - Evidence
- File uploads, MinIO integration, document extraction.

## Phase 7 - Rule Engine
- Versioned rules, deterministic logic.

## Phase 8 - Investigation Engine
- Evidence analysis, financial calculation, recommendation logic.

## Phase 9 - AI Service
- Fast API for summarization, classification, unstructured extraction.

## Phase 10 - Human Approval
- UI and logic for approving/rejecting recommendations.

## Phase 11 - Action Management
- Kanban for actions, SLA tracking.

## Phase 12 - Outcome Measurement
- Baseline, after-action metric, impact tracking.

## Phase 13 - Audit
- Append-only hash-chain audit log.

## Phase 14 - Decision Replay
- Snapshotting and what-if policy replay.

## Phase 15 - Analytics
- KPIs, dashboards.

## Phase 16 - Testing
- Unit, Integration, E2E tests.

## Phase 17 - Security & Hardening
- Auth review, CORS, rate limits, secrets.

## Phase 18 - DevOps
- GitHub actions, CI/CD pipelines.

## Phase 19 - Cloud
- Cloud deployment guidelines (AWS/Azure).

## Phase 20 - Observability
- Spring actuator, OpenTelemetry, Grafana/Prometheus.
