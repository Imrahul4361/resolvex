package com.resolvex.rules;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Map;

@Service
public class RuleEngineService {
    
    // A deterministic engine matching conditions against data maps
    public String evaluate(Map<String, Object> caseData, String ruleDefinitionJson) {
        // Simplified deterministic evaluation
        // E.g., parse ruleDefinitionJson, check if shipped_quantity < ordered_quantity
        if (caseData.containsKey("shipped_quantity") && caseData.containsKey("ordered_quantity")) {
            int shipped = (Integer) caseData.get("shipped_quantity");
            int ordered = (Integer) caseData.get("ordered_quantity");
            if (shipped < ordered) {
                return "CREATE_DISPUTE";
            }
        }
        return "NO_ACTION";
    }
}
