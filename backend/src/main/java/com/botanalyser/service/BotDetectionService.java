package com.botanalyser.service;

import com.botanalyser.strategy.BotDetectionStrategy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class BotDetectionService {
    private final List<BotDetectionStrategy> strategies;
    private final Map<String, Double> weights = Map.of(
        "duplicate_text", 0.35,
        "spam_pattern", 0.30,
        "suspicious_username", 0.15,
        "timing_cluster", 0.20
    );

    public BotDetectionService(List<BotDetectionStrategy> strategies) {
        this.strategies = strategies;
    }

    public AnalyzedComment analyze(CommentData comment, List<CommentData> allComments) {
        double totalScore = 0;
        List<String> reasons = new ArrayList<>();

        for (BotDetectionStrategy strategy : strategies) {
            double score = strategy.evaluate(comment, allComments);
            if (score > 0.3) {
                reasons.add(strategy.getReasonCode());
            }
            totalScore += score * weights.getOrDefault(strategy.getReasonCode(), 0.25);
        }

        boolean isBot = totalScore >= 0.5;
        return new AnalyzedComment(comment, totalScore, isBot, reasons);
    }
}
