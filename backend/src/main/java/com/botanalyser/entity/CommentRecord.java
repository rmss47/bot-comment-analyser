package com.botanalyser.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class CommentRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "analysis_result_id")
    private AnalysisResult analysisResult;

    private String authorName;

    @Lob
    @Column(name = "comment_text", columnDefinition = "TEXT") // or CLOB depending on DB
    private String commentText;

    private double botScore;
    private boolean isBot;
    private String reasonsJson;
    private LocalDateTime publishedAt;

    public CommentRecord() {}

    public CommentRecord(AnalysisResult analysisResult, String authorName, String commentText, 
                         double botScore, boolean isBot, String reasonsJson, LocalDateTime publishedAt) {
        this.analysisResult = analysisResult;
        this.authorName = authorName;
        this.commentText = commentText;
        this.botScore = botScore;
        this.isBot = isBot;
        this.reasonsJson = reasonsJson;
        this.publishedAt = publishedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AnalysisResult getAnalysisResult() {
        return analysisResult;
    }

    public void setAnalysisResult(AnalysisResult analysisResult) {
        this.analysisResult = analysisResult;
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

    public boolean isBot() {
        return isBot;
    }

    public void setBot(boolean bot) {
        isBot = bot;
    }

    public String getReasonsJson() {
        return reasonsJson;
    }

    public void setReasonsJson(String reasonsJson) {
        this.reasonsJson = reasonsJson;
    }

    public LocalDateTime getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(LocalDateTime publishedAt) {
        this.publishedAt = publishedAt;
    }
}
