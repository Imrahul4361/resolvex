package com.resolvex.audit;

import org.springframework.stereotype.Service;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Service
public class AuditService {
    
    private String lastHash = "GENESIS_HASH";

    public synchronized void recordEvent(String eventType, UUID entityId, String payload) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String dataToHash = lastHash + "|" + eventType + "|" + entityId + "|" + payload;
            byte[] encodedhash = digest.digest(dataToHash.getBytes(StandardCharsets.UTF_8));
            
            StringBuilder hexString = new StringBuilder(2 * encodedhash.length);
            for (int i = 0; i < encodedhash.length; i++) {
                String hex = Integer.toHexString(0xff & encodedhash[i]);
                if(hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            String currentHash = hexString.toString();
            
            // Save to DB (mocked)
            // auditRepository.save(new AuditLog(eventType, entityId, payload, lastHash, currentHash));
            
            this.lastHash = currentHash;
        } catch (Exception e) {
            throw new RuntimeException("Error generating audit hash", e);
        }
    }
}
