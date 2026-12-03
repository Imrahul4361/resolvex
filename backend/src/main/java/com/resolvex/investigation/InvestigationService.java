package com.resolvex.investigation;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.resolvex.rules.RuleEngineService;
import java.util.UUID;
import java.util.Map;

@Service
public class InvestigationService {

    @Autowired
    private RuleEngineService ruleEngineService;

    public InvestigationResult runInvestigation(UUID caseId, Map<String, Object> dataSnapshot) {
        // 1. Check deterministic rules
        String recommendedAction = ruleEngineService.evaluate(dataSnapshot, "{}");
        
        // 2. Mock calling Python AI Service via RestTemplate (omitted for brevity)
        // RestTemplate restTemplate = new RestTemplate();
        // AIResponse aiResponse = restTemplate.postForObject("http://ai-service:8000/api/v1/investigate", request, AIResponse.class);

        InvestigationResult result = new InvestigationResult();
        result.setCaseId(caseId);
        result.setRecommendedAction(recommendedAction);
        result.setConfidence(0.93); // from AI
        result.setReasoning("Discrepancy confirmed by both deterministic rules and AI.");
        
        return result;
    }
}
