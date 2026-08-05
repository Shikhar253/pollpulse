import React, { useState } from 'react';
import { useParams } from 'react-router-dom';
import { castVote, getVoterFingerprint } from '../api.js';
import { useLivePoll } from '../useLivePoll.js';

export default function PollView() {
  const { id } = useParams();
  const poll = useLivePoll(id);
  const [voting, setVoting] = useState(false);
  const [error, setError] = useState('');
  const [hasVoted, setHasVoted] = useState(false);

  if (!poll) return <div className="page center"><p>Loading poll…</p></div>;

  const totalVotes = poll.options.reduce((sum, o) => sum + o.voteCount, 0);

  const vote = async (optionId) => {
    setError('');
    setVoting(true);
    try {
      await castVote(poll.id, optionId, getVoterFingerprint());
      setHasVoted(true);
    } catch (err) {
      setError(err.message);
      if (err.message.toLowerCase().includes('already voted')) setHasVoted(true);
    } finally {
      setVoting(false);
    }
  };

  return (
    <div className="page">
      <div className="poll-header">
        <h2>{poll.question}</h2>
        <span className="join-code">Code: {poll.joinCode}</span>
      </div>

      <div className="results">
        {poll.options.map((opt) => {
          const pct = totalVotes > 0 ? Math.round((opt.voteCount / totalVotes) * 100) : 0;
          return (
            <div key={opt.id} className="result-row">
              <div className="result-label">
                <span>{opt.text}</span>
                <span>{pct}% ({opt.voteCount})</span>
              </div>
              <div className="bar-track">
                <div className="bar-fill" style={{ width: `${pct}%` }} />
              </div>
              {!hasVoted && !poll.closed && (
                <button className="btn secondary small" disabled={voting} onClick={() => vote(opt.id)}>
                  Vote
                </button>
              )}
            </div>
          );
        })}
      </div>

      {hasVoted && <p className="hint">Thanks for voting — results update live.</p>}
      {poll.closed && <p className="hint">This poll is closed.</p>}
      {error && !hasVoted && <p className="error">{error}</p>}

      <p className="total">{totalVotes} total vote{totalVotes !== 1 ? 's' : ''}</p>
    </div>
  );
}
