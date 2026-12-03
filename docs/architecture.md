# ResolveX - Architecture

## System Context
ResolveX is a modular-monolith enterprise platform designed to process, investigate, and recommend actions for business exceptions (such as payment deductions).

```mermaid
graph TD
    User([User Analyst/Manager]) --> |HTTPS| Frontend
    Frontend[React + TypeScript + Vite] --> |REST API| API[Spring Boot API]
    
    API --> |Manage Cases| CaseModule[Case Module]
    API --> |Manage Evidence| EvidenceModule[Evidence Module]
    API --> |Manage Workflow| WorkflowModule[Workflow Module]
    API --> |Rules Engine| DecisionEngine[Decision Engine]
    
    API --> |Process Documents| AIService[AI Service FastAPI]
    
    API --> Postgres[(PostgreSQL)]
    API --> MinIO[(MinIO Object Storage)]
    API --> Redis[(Redis Cache)]
```

## Tech Stack
- **Frontend**: React, TypeScript, Vite, React Router, TanStack Query, React Hook Form, Zod.
- **Backend**: Java, Spring Boot, Spring Data JPA, Spring Security (JWT), Hibernate.
- **AI Service**: Python, FastAPI, Pandas, PyMuPDF, Sentence Transformers.
- **Database**: PostgreSQL (Relational), MinIO (Object Storage), Redis (Cache).
- **Deployment**: Docker Compose.

## Core Modules
- **Case Management**: Workflow-driven entity handling.
- **Evidence Management**: Linking structured records and documents.
- **Decision Engine**: Deterministic versioned rules + AI evaluation.
- **Audit**: Hash-chain tamper-evident logging.
- **Replay**: Hindsight decision reproduction mechanism.
