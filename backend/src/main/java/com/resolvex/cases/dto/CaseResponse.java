package com.resolvex.cases.dto;

import com.resolvex.cases.CaseStatus;
import java.math.BigDecimal;
import java.util.UUID;

public class CaseResponse {
    private UUID id;
    private String caseNumber;
    private String exceptionType;
    private CaseStatus status;
    private String priority;
    private BigDecimal financialAmount;
    private String currency;
    
    public CaseResponse(UUID id, String caseNumber, String exceptionType, CaseStatus status, String priority, BigDecimal financialAmount, String currency) {
        this.id = id;
        this.caseNumber = caseNumber;
        this.exceptionType = exceptionType;
        this.status = status;
        this.priority = priority;
        this.financialAmount = financialAmount;
        this.currency = currency;
    }
    
    // getters...
    public UUID getId() { return id; }
    public String getCaseNumber() { return caseNumber; }
    public String getExceptionType() { return exceptionType; }
    public CaseStatus getStatus() { return status; }
    public String getPriority() { return priority; }
    public BigDecimal getFinancialAmount() { return financialAmount; }
    public String getCurrency() { return currency; }
}
