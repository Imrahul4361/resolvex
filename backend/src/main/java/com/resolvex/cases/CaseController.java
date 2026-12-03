package com.resolvex.cases;

import com.resolvex.cases.dto.CaseCreateRequest;
import com.resolvex.cases.dto.CaseResponse;
import com.resolvex.cases.dto.CaseStatusUpdateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cases")
public class CaseController {

    @Autowired
    private CaseService caseService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'MANAGER', 'REVIEWER')")
    public List<CaseResponse> getAllCases() {
        return caseService.getAllCases();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'MANAGER', 'REVIEWER')")
    public CaseResponse getCase(@PathVariable UUID id) {
        return caseService.getCaseById(id);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public CaseResponse createCase(@Valid @RequestBody CaseCreateRequest request) {
        return caseService.createCase(request);
    }
    
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public CaseResponse updateStatus(@PathVariable UUID id, @Valid @RequestBody CaseStatusUpdateRequest request) {
        return caseService.updateCaseStatus(id, request);
    }
}
