import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import Dashboard from './pages/Dashboard';
import Cases from './pages/Cases';

function App() {
  return (
    <Router>
      <div className="app-layout" style={{ display: 'flex', minHeight: '100vh' }}>
        <nav style={{ width: '250px', background: '#1f2937', color: 'white', padding: '20px' }}>
          <h2>ResolveX</h2>
          <ul style={{ listStyle: 'none', padding: 0 }}>
            <li style={{ margin: '15px 0' }}><Link to="/" style={{ color: 'white', textDecoration: 'none' }}>Dashboard</Link></li>
            <li style={{ margin: '15px 0' }}><Link to="/cases" style={{ color: 'white', textDecoration: 'none' }}>Cases</Link></li>
          </ul>
        </nav>
        <main style={{ flex: 1, padding: '30px', background: '#f3f4f6' }}>
          <Routes>
            <Route path="/" element={<Dashboard />} />
            <Route path="/cases" element={<Cases />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;
