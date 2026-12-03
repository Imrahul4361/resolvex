package com.resolvex.investigation;

import java.util.UUID;

public class InvestigationResult {
    private UUID caseId;
    private String recommendedAction;
    private double confidence;
    private String reasoning;

    // Getters and Setters
    public void setCaseId(UUID caseId) { this.caseId = caseId; }
    public void setRecommendedAction(String action) { this.recommendedAction = action; }
    public void setConfidence(double confidence) { this.confidence = confidence; }
    public void setReasoning(String reasoning) { this.reasoning = reasoning; }
}
