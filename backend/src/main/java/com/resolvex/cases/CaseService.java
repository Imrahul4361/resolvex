package com.resolvex.cases;

import com.resolvex.cases.dto.CaseCreateRequest;
import com.resolvex.cases.dto.CaseResponse;
import com.resolvex.cases.dto.CaseStatusUpdateRequest;
import com.resolvex.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CaseService {

    @Autowired
    private CaseRepository caseRepository;

    @Transactional(readOnly = true)
    public List<CaseResponse> getAllCases() {
        return caseRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CaseResponse getCaseById(UUID id) {
        CaseEntity caseEntity = caseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Case not found with id " + id));
        return mapToResponse(caseEntity);
    }

    @Transactional
    public CaseResponse createCase(CaseCreateRequest request) {
        CaseEntity entity = new CaseEntity();
        entity.setCaseNumber(request.getCaseNumber());
        entity.setOrganizationId(request.getOrganizationId());
        entity.setExceptionType(request.getExceptionType());
        entity.setPriority(request.getPriority());
        entity.setFinancialAmount(request.getFinancialAmount());
        entity.setCurrency(request.getCurrency());
        entity.setDescription(request.getDescription());
        entity.setStatus(CaseStatus.NEW); // State machine initial
        
        caseRepository.save(entity);
        return mapToResponse(entity);
    }

    @Transactional
    public CaseResponse updateCaseStatus(UUID id, CaseStatusUpdateRequest request) {
        CaseEntity caseEntity = caseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Case not found with id " + id));
        
        // Example simple state machine validation logic
        if (caseEntity.getStatus() == CaseStatus.CLOSED) {
            throw new IllegalArgumentException("Cannot update status of a CLOSED case");
        }
        
        caseEntity.setStatus(request.getStatus());
        caseRepository.save(caseEntity);
        return mapToResponse(caseEntity);
    }

    private CaseResponse mapToResponse(CaseEntity entity) {
        return new CaseResponse(
                entity.getId(),
                entity.getCaseNumber(),
                entity.getExceptionType(),
                entity.getStatus(),
                entity.getPriority(),
                entity.getFinancialAmount(),
                entity.getCurrency()
        );
    }
}
