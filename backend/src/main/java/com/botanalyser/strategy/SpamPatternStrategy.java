package com.botanalyser.strategy;

import com.botanalyser.service.CommentData;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.regex.Pattern;

@Component
public class SpamPatternStrategy implements BotDetectionStrategy {
    private static final String REASON_CODE = "spam_pattern";

    private static final Pattern[] SPAM_PATTERNS = {
        Pattern.compile("check out my channel", Pattern.CASE_INSENSITIVE),
        Pattern.compile("subscribe to", Pattern.CASE_INSENSITIVE),
        Pattern.compile("click the link", Pattern.CASE_INSENSITIVE),
        Pattern.compile("free crypto", Pattern.CASE_INSENSITIVE),
        Pattern.compile("make money fast", Pattern.CASE_INSENSITIVE),
        Pattern.compile("DM me", Pattern.CASE_INSENSITIVE),
        Pattern.compile("WhatsApp \\+", Pattern.CASE_INSENSITIVE),
        Pattern.compile("bit\\.ly|tinyurl|goo\\.gl", Pattern.CASE_INSENSITIVE),
        Pattern.compile("^first$", Pattern.CASE_INSENSITIVE),
        Pattern.compile("^nice video$", Pattern.CASE_INSENSITIVE),
        Pattern.compile("^good video$", Pattern.CASE_INSENSITIVE),
        Pattern.compile("^great video$", Pattern.CASE_INSENSITIVE)
    };

    @Override
    public double evaluate(CommentData comment, List<CommentData> allComments) {
        if (comment.getText() == null || comment.getText().trim().isEmpty()) {
            return 0.0;
        }

        String text = comment.getText().trim();
        int matchCount = 0;

        // Check against spam patterns
        for (Pattern pattern : SPAM_PATTERNS) {
            if (pattern.matcher(text).find()) {
                matchCount++;
            }
        }

        // Check if only emojis
        if (text.matches("^[\\p{So}\\p{Sk}\\s]+$")) {
            matchCount++;
        }

        // Check if very short generic praise
        if (text.length() < 15 && (text.contains("nice") || text.contains("good") || text.contains("great"))) {
            matchCount++;
        }

        // Score based on match count
        if (matchCount >= 2) {
            return 0.8;
        } else if (matchCount >= 1) {
            return 0.4;
        }
        return 0.0;
    }

    @Override
    public String getReasonCode() {
        return REASON_CODE;
    }
}
