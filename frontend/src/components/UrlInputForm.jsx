import React, { useState } from 'react';
import './UrlInputForm.css';

function UrlInputForm({ onAnalyse }) {
  const [url, setUrl] = useState('');
  const [error, setError] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');

    if (!url.trim()) {
      setError('Please enter a YouTube URL');
      return;
    }

    // Basic client-side validation
    const isValid = url.includes('youtube.com') || url.includes('youtu.be') || url.match(/^[a-zA-Z0-9_-]{11}$/);

    if (!isValid) {
      setError('Please enter a valid YouTube URL or video ID');
      return;
    }

    await onAnalyse(url);
  };

  return (
    <div className="url-input-form">
      <form onSubmit={handleSubmit}>
        <input
          type="text"
          value={url}
          onChange={(e) => setUrl(e.target.value)}
          placeholder="Paste YouTube URL here..."
          className="url-input"
        />
        <button type="submit" className="analyze-button">
          Analyse Comments
        </button>
      </form>
      {error && <div className="error-message">{error}</div>}
    </div>
  );
}

export default UrlInputForm;
