package com.botanalyser.strategy;

import com.botanalyser.service.CommentData;
import org.springframework.stereotype.Component;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class TimingClusterStrategy implements BotDetectionStrategy {
    private static final String REASON_CODE = "timing_cluster";

    @Override
    public double evaluate(CommentData comment, List<CommentData> allComments) {
        if (comment.getPublishedAt() == null) {
            return 0.0;
        }

        // Group comments by minute
        Map<Long, List<CommentData>> commentsByMinute = allComments.stream()
            .filter(c -> c.getPublishedAt() != null)
            .collect(Collectors.groupingBy(
                c -> c.getPublishedAt().truncatedTo(ChronoUnit.MINUTES).toEpochSecond(java.time.ZoneOffset.UTC)
            ));

        long commentMinute = comment.getPublishedAt().truncatedTo(ChronoUnit.MINUTES).toEpochSecond(java.time.ZoneOffset.UTC);
        List<CommentData> sameMinuteComments = commentsByMinute.getOrDefault(commentMinute, List.of());

        // Need at least 5 comments in the same minute
        if (sameMinuteComments.size() < 5) {
            return 0.0;
        }

        // Check for low text diversity (many similar comments)
        long uniqueTextCount = sameMinuteComments.stream()
            .filter(c -> c.getText() != null)
            .map(c -> c.getText().toLowerCase().trim())
            .distinct()
            .count();

        // If text diversity is low (less than 30% unique), flag as cluster
        if (uniqueTextCount < sameMinuteComments.size() * 0.3) {
            return 0.6;
        }

        return 0.0;
    }

    @Override
    public String getReasonCode() {
        return REASON_CODE;
    }
}
