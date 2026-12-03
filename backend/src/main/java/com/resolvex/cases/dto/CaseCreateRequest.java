package com.resolvex.cases.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.UUID;

public class CaseCreateRequest {
    @NotBlank
    private String caseNumber;
    private UUID organizationId;
    @NotBlank
    private String exceptionType;
    @NotBlank
    private String priority;
    @NotNull
    @Positive
    private BigDecimal financialAmount;
    private String currency = "INR";
    private String description;
    
    // getters
    public String getCaseNumber() { return caseNumber; }
    public UUID getOrganizationId() { return organizationId; }
    public String getExceptionType() { return exceptionType; }
    public String getPriority() { return priority; }
    public BigDecimal getFinancialAmount() { return financialAmount; }
    public String getCurrency() { return currency; }
    public String getDescription() { return description; }
}
