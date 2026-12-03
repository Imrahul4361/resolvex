package com.resolvex.rules;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.HashMap;
import java.util.Map;

public class RuleEngineServiceTest {
    
    @Test
    public void testShortShipmentRule() {
        RuleEngineService engine = new RuleEngineService();
        
        Map<String, Object> data = new HashMap<>();
        data.put("ordered_quantity", 10000);
        data.put("shipped_quantity", 9400);
        
        String result = engine.evaluate(data, "{}");
        assertEquals("CREATE_DISPUTE", result, "Rule should trigger dispute for short shipments.");
    }
}
