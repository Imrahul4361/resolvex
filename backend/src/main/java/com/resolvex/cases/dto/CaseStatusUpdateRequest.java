package com.resolvex.cases.dto;

import com.resolvex.cases.CaseStatus;
import jakarta.validation.constraints.NotNull;

public class CaseStatusUpdateRequest {
    @NotNull
    private CaseStatus status;
    
    public CaseStatus getStatus() { return status; }
    public void setStatus(CaseStatus status) { this.status = status; }
}
