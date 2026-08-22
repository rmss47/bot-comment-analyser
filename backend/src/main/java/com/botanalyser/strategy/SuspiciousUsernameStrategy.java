package com.botanalyser.strategy;

import com.botanalyser.service.CommentData;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.regex.Pattern;

@Component
public class SuspiciousUsernameStrategy implements BotDetectionStrategy {
    private static final String REASON_CODE = "suspicious_username";

    private static final Pattern RANDOM_ALPHANUMERIC = Pattern.compile("^[A-Za-z]+\\d{4,}$");
    private static final Pattern CHANNEL_WITH_NUMBERS = Pattern.compile("^Channel\\d+$");
    private static final Pattern EXCESSIVE_SPECIAL_CHARS = Pattern.compile("[^a-zA-Z0-9\\s]{3,}");

    @Override
    public double evaluate(CommentData comment, List<CommentData> allComments) {
        if (comment.getAuthorName() == null || comment.getAuthorName().trim().isEmpty()) {
            return 0.0;
        }

        String username = comment.getAuthorName();

        if (RANDOM_ALPHANUMERIC.matcher(username).matches()) {
            return 0.7;
        }

        if (CHANNEL_WITH_NUMBERS.matcher(username).matches()) {
            return 0.7;
        }

        if (EXCESSIVE_SPECIAL_CHARS.matcher(username).find()) {
            return 0.7;
        }

        return 0.0;
    }

    @Override
    public String getReasonCode() {
        return REASON_CODE;
    }
}
