package com.resolvex.replay;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.resolvex.rules.RuleEngineService;
import java.util.Map;

@Service
public class DecisionReplayService {

    @Autowired
    private RuleEngineService ruleEngineService;

    // A Time Machine feature allowing hindsight execution of policies
    public ReplayResult replayDecision(Map<String, Object> historicalSnapshot, String newRuleDefinition) {
        String newDecision = ruleEngineService.evaluate(historicalSnapshot, newRuleDefinition);
        
        ReplayResult result = new ReplayResult();
        result.setHistoricalSnapshot(historicalSnapshot);
        result.setNewDecision(newDecision);
        return result;
    }
}
