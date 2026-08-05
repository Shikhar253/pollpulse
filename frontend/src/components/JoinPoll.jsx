import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getPollByCode } from '../api.js';

export default function JoinPoll() {
  const [code, setCode] = useState('');
  const [error, setError] = useState('');
  const navigate = useNavigate();

  const submit = async (e) => {
    e.preventDefault();
    setError('');
    try {
      const poll = await getPollByCode(code.trim());
      navigate(`/poll/${poll.id}`);
    } catch (err) {
      setError(err.message);
    }
  };

  return (
    <div className="page center">
      <h2>Join a poll</h2>
      <form onSubmit={submit} className="form">
        <input
          value={code}
          onChange={(e) => setCode(e.target.value.toUpperCase())}
          placeholder="Enter 5-character code"
          maxLength={5}
          className="code-input"
        />
        {error && <p className="error">{error}</p>}
        <button type="submit" className="btn primary">Join</button>
      </form>
    </div>
  );
}
