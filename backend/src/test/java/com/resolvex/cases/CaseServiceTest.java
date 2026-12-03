package com.resolvex.cases;

import com.resolvex.cases.dto.CaseCreateRequest;
import com.resolvex.cases.dto.CaseStatusUpdateRequest;
import com.resolvex.cases.dto.CaseResponse;
import com.resolvex.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class CaseServiceTest {

    @Mock
    private CaseRepository caseRepository;

    @InjectMocks
    private CaseService caseService;

    @Test
    public void testCaseCreation() {
        CaseCreateRequest req = new CaseCreateRequest();
        req.setCaseNumber("DX-1000");
        req.setExceptionType("LATE_DELIVERY");
        req.setPriority("HIGH");
        req.setFinancialAmount(new BigDecimal("500.00"));
        
        when(caseRepository.save(any(CaseEntity.class))).thenAnswer(i -> i.getArguments()[0]);
        
        CaseResponse res = caseService.createCase(req);
        assertEquals(CaseStatus.NEW, res.getStatus());
        assertEquals("DX-1000", res.getCaseNumber());
    }

    @Test
    public void testCaseNotFound() {
        UUID id = UUID.randomUUID();
        when(caseRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> caseService.getCaseById(id));
    }

    @Test
    public void testValidStatusTransition() {
        UUID caseId = UUID.randomUUID();
        CaseEntity caseEntity = new CaseEntity();
        caseEntity.setId(caseId);
        caseEntity.setStatus(CaseStatus.NEW);

        when(caseRepository.findById(caseId)).thenReturn(Optional.of(caseEntity));
        when(caseRepository.save(any(CaseEntity.class))).thenAnswer(i -> i.getArguments()[0]);

        CaseStatusUpdateRequest request = new CaseStatusUpdateRequest();
        request.setStatus(CaseStatus.INVESTIGATING);
        
        CaseResponse res = caseService.updateCaseStatus(caseId, request);
        assertEquals(CaseStatus.INVESTIGATING, res.getStatus());
    }

    @Test
    public void testInvalidWorkflowTransition() {
        UUID caseId = UUID.randomUUID();
        CaseEntity caseEntity = new CaseEntity();
        caseEntity.setId(caseId);
        caseEntity.setStatus(CaseStatus.CLOSED);

        when(caseRepository.findById(caseId)).thenReturn(Optional.of(caseEntity));

        CaseStatusUpdateRequest request = new CaseStatusUpdateRequest();
        request.setStatus(CaseStatus.NEW);

        assertThrows(IllegalArgumentException.class, () -> {
            caseService.updateCaseStatus(caseId, request);
        });
    }
}
