import React from 'react';
import { PieChart, Pie, Cell, ResponsiveContainer, Legend, Tooltip } from 'recharts';
import './BotPieChart.css';

function BotPieChart({ data }) {
  if (!data) return null;

  const chartData = [
    { name: 'Bot Comments', value: data.botCommentCount, color: '#e74c3c' },
    { name: 'Human Comments', value: data.totalCommentsAnalyzed - data.botCommentCount, color: '#27ae60' }
  ];

  return (
    <div className="bot-pie-chart">
      <h3 className="chart-title">Comment Distribution</h3>
      <ResponsiveContainer width="100%" height={300}>
        <PieChart>
          <Pie
            data={chartData}
            cx="50%"
            cy="50%"
            labelLine={false}
            label={({ name, percent }) => `${name}: ${(percent * 100).toFixed(0)}%`}
            outerRadius={80}
            fill="#8884d8"
            dataKey="value"
          >
            {chartData.map((entry, index) => (
              <Cell key={`cell-${index}`} fill={entry.color} />
            ))}
          </Pie>
          <Tooltip />
          <Legend />
        </PieChart>
      </ResponsiveContainer>
    </div>
  );
}

export default BotPieChart;
