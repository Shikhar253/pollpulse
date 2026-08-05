import React from 'react';
import ReactDOM from 'react-dom/client';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import App from './App.jsx';
import CreatePoll from './components/CreatePoll.jsx';
import PollView from './components/PollView.jsx';
import JoinPoll from './components/JoinPoll.jsx';
import './styles.css';

ReactDOM.createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<App />} />
        <Route path="/create" element={<CreatePoll />} />
        <Route path="/join" element={<JoinPoll />} />
        <Route path="/poll/:id" element={<PollView />} />
      </Routes>
    </BrowserRouter>
  </React.StrictMode>
);
