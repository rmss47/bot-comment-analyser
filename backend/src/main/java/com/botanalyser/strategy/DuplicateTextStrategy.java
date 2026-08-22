package com.botanalyser.strategy;

import com.botanalyser.service.CommentData;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DuplicateTextStrategy implements BotDetectionStrategy {
    private static final String REASON_CODE = "duplicate_text";

    @Override
    public double evaluate(CommentData comment, List<CommentData> allComments) {
        if (comment.getText() == null || comment.getText().trim().isEmpty()) {
            return 0.0;
        }

        String normalizedText = normalizeText(comment.getText());
        
        // Count duplicates
        long duplicateCount = allComments.stream()
            .filter(c -> c != comment)
            .filter(c -> c.getText() != null)
            .filter(c -> normalizeText(c.getText()).equals(normalizedText))
            .count();

        // Score based on duplicate count
        if (duplicateCount >= 3) {
            return 0.9;
        } else if (duplicateCount >= 2) {
            return 0.7;
        } else if (duplicateCount >= 1) {
            return 0.4;
        }
        return 0.0;
    }

    private String normalizeText(String text) {
        return text.toLowerCase()
            .replaceAll("\\s+", " ")
            .replaceAll("[^a-zA-Z0-9\\s]", "")
            .trim();
    }

    @Override
    public String getReasonCode() {
        return REASON_CODE;
    }
}
