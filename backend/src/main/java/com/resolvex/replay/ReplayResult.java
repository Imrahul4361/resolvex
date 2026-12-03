package com.resolvex.replay;

import java.util.Map;

public class ReplayResult {
    private Map<String, Object> historicalSnapshot;
    private String newDecision;
    
    public void setHistoricalSnapshot(Map<String, Object> map) { this.historicalSnapshot = map; }
    public void setNewDecision(String newDecision) { this.newDecision = newDecision; }
}
