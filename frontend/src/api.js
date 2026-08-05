export const API_BASE = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080';

export async function createPoll(question, options) {
  const res = await fetch(`${API_BASE}/api/polls`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ question, options }),
  });
  if (!res.ok) throw new Error((await res.json()).error || 'Failed to create poll');
  return res.json();
}

export async function getPollByCode(code) {
  const res = await fetch(`${API_BASE}/api/polls/join/${code}`);
  if (!res.ok) throw new Error((await res.json()).error || 'Poll not found');
  return res.json();
}

export async function getPollById(id) {
  const res = await fetch(`${API_BASE}/api/polls/${id}`);
  if (!res.ok) throw new Error((await res.json()).error || 'Poll not found');
  return res.json();
}

export async function castVote(pollId, optionId, voterFingerprint) {
  const res = await fetch(`${API_BASE}/api/polls/${pollId}/vote`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ optionId, voterFingerprint }),
  });
  if (!res.ok) throw new Error((await res.json()).error || 'Failed to vote');
  return res.json();
}

export function getVoterFingerprint() {
  let fp = localStorage.getItem('pollpulse_voter_fp');
  if (!fp) {
    fp = crypto.randomUUID();
    localStorage.setItem('pollpulse_voter_fp', fp);
  }
  return fp;
}
