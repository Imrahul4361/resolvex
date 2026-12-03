import React, { useEffect, useState } from 'react';

const Cases = () => {
  const [cases, setCases] = useState<any[]>([]);

  useEffect(() => {
    // Mocking API call
    setCases([
      { id: '1', caseNumber: 'EXAMPLE-001', exceptionType: 'SHORT_SHIPMENT', status: 'NEW', financialAmount: 0, priority: 'HIGH' }
    ]);
  }, []);

  return (
    <div className="cases">
      <h2>Cases</h2>
      <table style={{ width: '100%', borderCollapse: 'collapse' }}>
        <thead>
          <tr>
            <th style={{ borderBottom: '1px solid #ccc', textAlign: 'left', padding: '8px' }}>Case Number</th>
            <th style={{ borderBottom: '1px solid #ccc', textAlign: 'left', padding: '8px' }}>Type</th>
            <th style={{ borderBottom: '1px solid #ccc', textAlign: 'left', padding: '8px' }}>Status</th>
            <th style={{ borderBottom: '1px solid #ccc', textAlign: 'left', padding: '8px' }}>Amount (INR)</th>
            <th style={{ borderBottom: '1px solid #ccc', textAlign: 'left', padding: '8px' }}>Priority</th>
            <th style={{ borderBottom: '1px solid #ccc', textAlign: 'left', padding: '8px' }}>Action</th>
          </tr>
        </thead>
        <tbody>
          {cases.map(c => (
            <tr key={c.id}>
              <td style={{ padding: '8px', borderBottom: '1px solid #eee' }}>{c.caseNumber}</td>
              <td style={{ padding: '8px', borderBottom: '1px solid #eee' }}>{c.exceptionType}</td>
              <td style={{ padding: '8px', borderBottom: '1px solid #eee' }}>{c.status}</td>
              <td style={{ padding: '8px', borderBottom: '1px solid #eee' }}>{c.financialAmount}</td>
              <td style={{ padding: '8px', borderBottom: '1px solid #eee' }}>{c.priority}</td>
              <td style={{ padding: '8px', borderBottom: '1px solid #eee' }}>
                <button>View</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default Cases;
