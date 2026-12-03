from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
from typing import List, Optional
import random

app = FastAPI(title="ResolveX AI Service", description="AI layer for ResolveX Exception Management")

class InvestigationRequest(BaseModel):
    case_number: str
    exception_type: str
    financial_amount: float
    evidence_text: str

class InvestigationResponse(BaseModel):
    classification: str
    confidence: float
    reasoning_summary: str
    recommended_action: str

@app.get("/health")
def health_check():
    return {"status": "ok", "service": "ai-service"}

@app.post("/api/v1/investigate", response_model=InvestigationResponse)
def investigate_case(req: InvestigationRequest):
    # Mocking a deterministic fallback model logic
    # In a real scenario, this would call an LLM with strict JSON guardrails
    
    classification = req.exception_type
    confidence = round(random.uniform(0.85, 0.99), 2)
    
    if req.exception_type == "SHORT_SHIPMENT":
        reason = f"Based on the evidence, there is a discrepancy for case {req.case_number}. Recommended to open dispute."
        action = "OPEN_DISPUTE"
    elif req.exception_type == "LATE_DELIVERY":
        reason = f"Delivery timestamp in evidence shows a breach of SLA."
        action = "ESCALATE_CARRIER"
    else:
        reason = "Unable to deterministically reason based on evidence."
        action = "MANUAL_REVIEW"
        confidence = 0.50

    return InvestigationResponse(
        classification=classification,
        confidence=confidence,
        reasoning_summary=reason,
        recommended_action=action
    )

class DocumentExtractRequest(BaseModel):
    file_path: str

@app.post("/api/v1/extract")
def extract_document(req: DocumentExtractRequest):
    # This would use PyMuPDF in reality
    # For now, we simulate extraction
    return {
        "status": "success",
        "extracted_text": "INVOICE #INV-2008\\nTOTAL: 1000000\\nQTY: 10000"
    }

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)