import React from 'react';
import { Link } from 'react-router-dom';

export default function App() {
  return (
    <div className="page center">
      <h1>PollPulse</h1>
      <p className="subtitle">Create a live poll. Share a code. Watch results update in real time.</p>
      <div className="actions">
        <Link to="/create" className="btn primary">Create a poll</Link>
        <Link to="/join" className="btn secondary">Join with a code</Link>
      </div>
    </div>
  );
}
