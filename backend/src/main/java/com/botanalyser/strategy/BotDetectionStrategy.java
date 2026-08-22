package com.botanalyser.strategy;

import com.botanalyser.service.CommentData;
import java.util.List;

public interface BotDetectionStrategy {
    double evaluate(CommentData comment, List<CommentData> allComments);
    String getReasonCode();
}
