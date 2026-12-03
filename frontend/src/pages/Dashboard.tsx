import React from 'react';

const Dashboard = () => {
  return (
    <div className="dashboard">
      <h2>ResolveX Dashboard</h2>
      <div className="kpis" style={{ display: 'flex', gap: '20px' }}>
        <div className="card">
          <h3>Open Cases</h3>
          <p>—</p>
        </div>
        <div className="card">
          <h3>At-Risk Value</h3>
          <p>—</p>
        </div>
        <div className="card">
          <h3>Recovery Value</h3>
          <p>—</p>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
