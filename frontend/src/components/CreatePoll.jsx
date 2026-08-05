import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { createPoll } from '../api.js';

export default function CreatePoll() {
  const [question, setQuestion] = useState('');
  const [options, setOptions] = useState(['', '']);
  const [error, setError] = useState('');
  const navigate = useNavigate();

  const updateOption = (i, value) => {
    const next = [...options];
    next[i] = value;
    setOptions(next);
  };

  const addOption = () => options.length < 8 && setOptions([...options, '']);
  const removeOption = (i) => options.length > 2 && setOptions(options.filter((_, idx) => idx !== i));

  const submit = async (e) => {
    e.preventDefault();
    setError('');
    const cleanOptions = options.map((o) => o.trim()).filter(Boolean);
    if (!question.trim() || cleanOptions.length < 2) {
      setError('Add a question and at least 2 options.');
      return;
    }
    try {
      const poll = await createPoll(question.trim(), cleanOptions);
      navigate(`/poll/${poll.id}`);
    } catch (err) {
      setError(err.message);
    }
  };

  return (
    <div className="page">
      <h2>Create a poll</h2>
      <form onSubmit={submit} className="form">
        <label>Question</label>
        <input value={question} onChange={(e) => setQuestion(e.target.value)} placeholder="What should we ship next?" />

        <label>Options</label>
        {options.map((opt, i) => (
          <div className="option-row" key={i}>
            <input value={opt} onChange={(e) => updateOption(i, e.target.value)} placeholder={`Option ${i + 1}`} />
            {options.length > 2 && (
              <button type="button" className="btn-icon" onClick={() => removeOption(i)}>✕</button>
            )}
          </div>
        ))}
        {options.length < 8 && (
          <button type="button" className="btn secondary small" onClick={addOption}>+ Add option</button>
        )}

        {error && <p className="error">{error}</p>}
        <button type="submit" className="btn primary">Create poll</button>
      </form>
    </div>
  );
}
