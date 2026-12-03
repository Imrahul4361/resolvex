
-- V1__init_schema.sql
-- Initial Schema for ResolveX

CREATE TABLE organizations (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    industry VARCHAR(100),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL, -- ADMIN, ANALYST, MANAGER, REVIEWER, OPERATOR
    department VARCHAR(100),
    status VARCHAR(50) DEFAULT 'ACTIVE',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE cases (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    case_number VARCHAR(100) UNIQUE NOT NULL,
    organization_id UUID REFERENCES organizations(id),
    exception_type VARCHAR(100) NOT NULL, -- PAYMENT_DEDUCTION, LATE_DELIVERY, etc.
    status VARCHAR(50) NOT NULL, -- NEW, INVESTIGATING, RECOMMENDATION_READY, PENDING_APPROVAL, APPROVED, REJECTED, ASSIGNED, IN_PROGRESS, RESOLVED, MEASURED, CLOSED
    priority VARCHAR(50), -- LOW, MEDIUM, HIGH, CRITICAL
    financial_amount DECIMAL(15, 2),
    currency VARCHAR(10) DEFAULT 'INR',
    customer_id VARCHAR(100),
    supplier_id VARCHAR(100),
    description TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    created_by UUID REFERENCES users(id),
    assigned_to UUID REFERENCES users(id)
);

CREATE TABLE orders (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    order_number VARCHAR(100) UNIQUE NOT NULL,
    customer_id VARCHAR(100) NOT NULL,
    supplier_id VARCHAR(100) NOT NULL,
    order_date DATE NOT NULL,
    total_amount DECIMAL(15, 2),
    currency VARCHAR(10) DEFAULT 'INR',
    status VARCHAR(50)
);

CREATE TABLE invoices (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    invoice_number VARCHAR(100) UNIQUE NOT NULL,
    order_id UUID REFERENCES orders(id),
    invoice_amount DECIMAL(15, 2) NOT NULL,
    quantity INT,
    invoice_date DATE NOT NULL
);

CREATE TABLE payments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    payment_id VARCHAR(100) UNIQUE NOT NULL,
    invoice_id UUID REFERENCES invoices(id),
    paid_amount DECIMAL(15, 2) NOT NULL,
    payment_date DATE NOT NULL,
    deduction_amount DECIMAL(15, 2) DEFAULT 0,
    currency VARCHAR(10) DEFAULT 'INR'
);

CREATE TABLE shipments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    shipment_id VARCHAR(100) UNIQUE NOT NULL,
    order_id UUID REFERENCES orders(id),
    ordered_quantity INT,
    shipped_quantity INT,
    delivered_quantity INT,
    expected_delivery_date DATE,
    actual_delivery_date DATE
);

CREATE TABLE documents (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    case_id UUID REFERENCES cases(id),
    filename VARCHAR(255) NOT NULL,
    document_type VARCHAR(100),
    storage_path VARCHAR(500) NOT NULL,
    mime_type VARCHAR(100),
    file_hash VARCHAR(255) NOT NULL,
    uploaded_by UUID REFERENCES users(id),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE evidence (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    case_id UUID REFERENCES cases(id),
    document_id UUID REFERENCES documents(id), -- nullable
    source_type VARCHAR(100) NOT NULL, -- SYSTEM_RECORD, DOCUMENT
    source_reference VARCHAR(255), -- e.g., Invoice ID or Document Hash
    evidence_type VARCHAR(100), -- STRUCTURED, UNSTRUCTURED
    extracted_value TEXT,
    confidence DECIMAL(5,4),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE rules (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    description TEXT,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    created_by UUID REFERENCES users(id)
);

CREATE TABLE rule_versions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    rule_id UUID REFERENCES rules(id) ON DELETE CASCADE,
    version VARCHAR(50) NOT NULL,
    definition JSONB NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    created_by UUID REFERENCES users(id),
    is_active BOOLEAN DEFAULT false
);

CREATE TABLE recommendations (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    case_id UUID REFERENCES cases(id),
    recommendation_type VARCHAR(100) NOT NULL,
    reason TEXT,
    confidence DECIMAL(5,4),
    status VARCHAR(50) DEFAULT 'PENDING_APPROVAL',
    generated_by VARCHAR(100) DEFAULT 'SYSTEM',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE actions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    case_id UUID REFERENCES cases(id),
    recommendation_id UUID REFERENCES recommendations(id),
    action_type VARCHAR(100) NOT NULL,
    owner_id UUID REFERENCES users(id),
    due_date TIMESTAMP WITH TIME ZONE,
    status VARCHAR(50) DEFAULT 'NEW',
    started_at TIMESTAMP WITH TIME ZONE,
    completed_at TIMESTAMP WITH TIME ZONE
);

CREATE TABLE action_history (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    action_id UUID REFERENCES actions(id) ON DELETE CASCADE,
    previous_status VARCHAR(50),
    new_status VARCHAR(50) NOT NULL,
    changed_by UUID REFERENCES users(id),
    timestamp TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    comment TEXT
);

CREATE TABLE decisions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    case_id UUID REFERENCES cases(id),
    decision_type VARCHAR(100),
    input_snapshot_id UUID,
    rule_version_id UUID REFERENCES rule_versions(id),
    evidence_version VARCHAR(255),
    model_version VARCHAR(255),
    decision_value VARCHAR(100),
    decision_reason TEXT,
    reviewer_id UUID REFERENCES users(id),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE decision_snapshots (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    case_id UUID REFERENCES cases(id),
    snapshot_hash VARCHAR(255) NOT NULL,
    snapshot_payload JSONB NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

ALTER TABLE decisions ADD CONSTRAINT fk_decision_snapshot FOREIGN KEY (input_snapshot_id) REFERENCES decision_snapshots(id);

CREATE TABLE audit_logs (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    event_id VARCHAR(100) UNIQUE NOT NULL,
    entity_type VARCHAR(100) NOT NULL,
    entity_id UUID NOT NULL,
    event_type VARCHAR(100) NOT NULL,
    actor_id UUID REFERENCES users(id),
    timestamp TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    payload JSONB,
    previous_hash VARCHAR(255),
    current_hash VARCHAR(255) NOT NULL
);

CREATE TABLE outcomes (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    case_id UUID REFERENCES cases(id),
    action_id UUID REFERENCES actions(id),
    measurement_window VARCHAR(50),
    before_metric DECIMAL(15, 2),
    after_metric DECIMAL(15, 2),
    impact_value DECIMAL(15, 2),
    status VARCHAR(50), -- POSITIVE, NEUTRAL, NEGATIVE, INCONCLUSIVE
    measured_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE notifications (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES users(id),
    case_id UUID REFERENCES cases(id),
    type VARCHAR(50) NOT NULL,
    message TEXT NOT NULL,
    status VARCHAR(20) DEFAULT 'UNREAD',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for performance
CREATE INDEX idx_cases_status ON cases(status);
CREATE INDEX idx_cases_priority ON cases(priority);
CREATE INDEX idx_audit_entity ON audit_logs(entity_type, entity_id);
CREATE INDEX idx_evidence_case ON evidence(case_id);
CREATE INDEX idx_actions_status ON actions(status);
