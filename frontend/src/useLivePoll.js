import { useEffect, useRef, useState } from 'react';
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';
import { API_BASE, getPollById } from './api.js';

/**
 * Subscribes to /topic/polls/{pollId} over STOMP-over-SockJS and keeps
 * `poll` in sync with live vote updates broadcast by the backend.
 */
export function useLivePoll(pollId, initialPoll) {
  const [poll, setPoll] = useState(initialPoll || null);
  const clientRef = useRef(null);

  useEffect(() => {
    if (!pollId) return;

    if (!poll) {
      getPollById(pollId).then(setPoll).catch(() => {});
    }

    const client = new Client({
      webSocketFactory: () => new SockJS(`${API_BASE}/ws`),
      reconnectDelay: 3000,
      onConnect: () => {
        client.subscribe(`/topic/polls/${pollId}`, (message) => {
          setPoll(JSON.parse(message.body));
        });
      },
    });

    client.activate();
    clientRef.current = client;

    return () => {
      client.deactivate();
    };
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [pollId]);

  return poll;
}
