import React from 'react';
import './LoadingSpinner.css';

function LoadingSpinner() {
  return (
    <div className="loading-spinner">
      <div className="spinner"></div>
      <p>Analysing comments...</p>
    </div>
  );
}

export default LoadingSpinner;
