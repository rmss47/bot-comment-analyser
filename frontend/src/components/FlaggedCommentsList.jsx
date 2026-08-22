import React, { useState } from 'react';
import './FlaggedCommentsList.css';

function FlaggedCommentsList({ flaggedComments }) {
  const [isExpanded, setIsExpanded] = useState(true);

  if (!flaggedComments || flaggedComments.length === 0) {
    return null;
  }

  const getReasonLabel = (reason) => {
    const labels = {
      'duplicate_text': 'Duplicate Text',
      'spam_pattern': 'Spam Pattern',
      'suspicious_username': 'Suspicious Username',
      'timing_cluster': 'Timing Cluster'
    };
    return labels[reason] || reason;
  };

  return (
    <div className="flagged-comments-list">
      <div className="list-header" onClick={() => setIsExpanded(!isExpanded)}>
        <h3>Flagged Comments ({flaggedComments.length})</h3>
        <button className="toggle-button">
          {isExpanded ? '▼' : '▶'}
        </button>
      </div>
      
      {isExpanded && (
        <div className="comments-container">
          {flaggedComments.map((comment, index) => (
            <div key={index} className="comment-card">
              <div className="comment-header">
                <span className="author-name">{comment.authorName}</span>
                <span className="bot-score">{(comment.botScore * 100).toFixed(0)}% Bot Score</span>
              </div>
              <p className="comment-text">{comment.commentText}</p>
              <div className="reasons">
                {comment.reasons.map((reason, idx) => (
                  <span key={idx} className="reason-badge">
                    {getReasonLabel(reason)}
                  </span>
                ))}
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

export default FlaggedCommentsList;
