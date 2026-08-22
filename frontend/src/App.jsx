import React, { useState } from 'react';
import UrlInputForm from './components/UrlInputForm';
import ResultsSummary from './components/ResultsSummary';
import BotPieChart from './components/BotPieChart';
import FlaggedCommentsList from './components/FlaggedCommentsList';
import LoadingSpinner from './components/LoadingSpinner';
import { analyseVideo } from './api/analysisApi';
import './App.css';

function App() {
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const handleAnalyse = async (url) => {
    setLoading(true);
    setError(null);
    setResult(null);

    try {
      const data = await analyseVideo(url);
      setResult(data);
    } catch (err) {
      setError(err.response?.data?.error || err.message || 'Failed to analyse comments');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="app">
      <div className="container">
        <header className="header">
          <h1>🤖 Bot Comment Analyser</h1>
          <p className="subtitle">Analyse YouTube comments for bot and spam activity</p>
        </header>

        <UrlInputForm onAnalyse={handleAnalyse} />

        {loading && <LoadingSpinner />}

        {error && (
          <div className="error-banner">
            <p>{error}</p>
          </div>
        )}

        {result && !loading && (
          <div className="results">
            <ResultsSummary data={result} />
            <BotPieChart data={result} />
            <FlaggedCommentsList flaggedComments={result.flaggedComments} />
          </div>
        )}
      </div>
    </div>
  );
}

export default App;
