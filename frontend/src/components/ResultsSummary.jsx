import React from 'react';
import './ResultsSummary.css';

function ResultsSummary({ data }) {
  if (!data) return null;

  return (
    <div className="results-summary">
      <h2 className="video-title">{data.videoTitle}</h2>
      <div className="stats-grid">
        <div className="stat-card">
          <div className="stat-label">Total Comments</div>
          <div className="stat-value">{data.totalCommentsAnalyzed}</div>
        </div>
        <div className="stat-card">
          <div className="stat-label">Bot Comments</div>
          <div className="stat-value bot-count">{data.botCommentCount}</div>
        </div>
        <div className="stat-card">
          <div className="stat-label">Bot Percentage</div>
          <div className="stat-value bot-percentage">{data.botPercentage.toFixed(1)}%</div>
        </div>
      </div>
    </div>
  );
}

export default ResultsSummary;
