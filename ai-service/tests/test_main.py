import pytest
from fastapi.testclient import TestClient
from app.main import app

client = TestClient(app)

def test_health_check():
    response = client.get("/health")
    assert response.status_code == 200
    assert response.json() == {"status": "ok", "service": "ai-service"}

def test_investigate_short_shipment():
    payload = {
        "case_number": "DX-100",
        "exception_type": "SHORT_SHIPMENT",
        "financial_amount": 5000.0,
        "evidence_text": "Invoice says 100, received 90."
    }
    response = client.post("/api/v1/investigate", json=payload)
    assert response.status_code == 200
    data = response.json()
    assert data["classification"] == "SHORT_SHIPMENT"
    assert data["recommended_action"] == "OPEN_DISPUTE"

def test_extract_document():
    payload = {"file_path": "dummy.pdf"}
    response = client.post("/api/v1/extract", json=payload)
    assert response.status_code == 200
    assert "extracted_text" in response.json()
