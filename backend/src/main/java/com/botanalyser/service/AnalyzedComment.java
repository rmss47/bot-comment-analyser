package com.botanalyser.service;

import java.util.List;

public class AnalyzedComment {
    private CommentData commentData;
    private double botScore;
    private boolean isBot;
    private List<String> reasons;

    public AnalyzedComment(CommentData commentData, double botScore, boolean isBot, List<String> reasons) {
        this.commentData = commentData;
        this.botScore = botScore;
        this.isBot = isBot;
        this.reasons = reasons;
    }

    public CommentData getCommentData() {
        return commentData;
    }

    public double getBotScore() {
        return botScore;
    }

    public boolean isBot() {
        return isBot;
    }

    public List<String> getReasons() {
        return reasons;
    }
}
