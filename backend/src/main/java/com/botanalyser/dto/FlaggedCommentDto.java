package com.botanalyser.dto;

import java.util.List;

public class FlaggedCommentDto {
    private String authorName;
    private String commentText;
    private double botScore;
    private List<String> reasons;

    public FlaggedCommentDto() {}

    public FlaggedCommentDto(String authorName, String commentText, double botScore, List<String> reasons) {
        this.authorName = authorName;
        this.commentText = commentText;
        this.botScore = botScore;
        this.reasons = reasons;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getCommentText() {
        return commentText;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public double getBotScore() {
        return botScore;
    }

    public void setBotScore(double botScore) {
        this.botScore = botScore;
    }

    public List<String> getReasons() {
        return reasons;
    }

    public void setReasons(List<String> reasons) {
        this.reasons = reasons;
    }
}
