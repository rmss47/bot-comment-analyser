package com.botanalyser.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class AnalysisResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String videoId;
    private String videoTitle;
    private int totalComments;
    private int botComments;
    private double botPercentage;
    private LocalDateTime analyzedAt;

    @OneToMany(mappedBy = "analysisResult", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CommentRecord> commentRecords;

    public AnalysisResult() {}

    public AnalysisResult(String videoId, String videoTitle, int totalComments, int botComments, double botPercentage) {
        this.videoId = videoId;
        this.videoTitle = videoTitle;
        this.totalComments = totalComments;
        this.botComments = botComments;
        this.botPercentage = botPercentage;
        this.analyzedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public String getVideoTitle() {
        return videoTitle;
    }

    public void setVideoTitle(String videoTitle) {
        this.videoTitle = videoTitle;
    }

    public int getTotalComments() {
        return totalComments;
    }

    public void setTotalComments(int totalComments) {
        this.totalComments = totalComments;
    }

    public int getBotComments() {
        return botComments;
    }

    public void setBotComments(int botComments) {
        this.botComments = botComments;
    }

    public double getBotPercentage() {
        return botPercentage;
    }

    public void setBotPercentage(double botPercentage) {
        this.botPercentage = botPercentage;
    }

    public LocalDateTime getAnalyzedAt() {
        return analyzedAt;
    }

    public void setAnalyzedAt(LocalDateTime analyzedAt) {
        this.analyzedAt = analyzedAt;
    }

    public List<CommentRecord> getCommentRecords() {
        return commentRecords;
    }

    public void setCommentRecords(List<CommentRecord> commentRecords) {
        this.commentRecords = commentRecords;
    }
}
