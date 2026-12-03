package com.resolvex.evidence;

import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class EvidenceService {
    
    // Simulate connecting to MinIO for file storage
    public String uploadDocument(UUID caseId, String filename, byte[] fileData) {
        String storagePath = "s3://resolvex-evidence/" + caseId + "/" + filename;
        // Mock save logic
        return storagePath;
    }
    
    public String linkEvidenceToCase(UUID caseId, UUID documentId, String type, String extractedValue) {
        // Saves to Evidence repository
        return "Linked";
    }
}
