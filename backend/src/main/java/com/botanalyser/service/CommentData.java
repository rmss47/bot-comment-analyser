package com.botanalyser.service;

import java.time.LocalDateTime;

public class CommentData {
    private String authorName;
    private String authorChannelId;
    private String text;
    private LocalDateTime publishedAt;
    private int likeCount;

    public CommentData() {}

    public CommentData(String authorName, String authorChannelId, String text, 
                       LocalDateTime publishedAt, int likeCount) {
        this.authorName = authorName;
        this.authorChannelId = authorChannelId;
        this.text = text;
        this.publishedAt = publishedAt;
        this.likeCount = likeCount;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorChannelId() {
        return authorChannelId;
    }

    public void setAuthorChannelId(String authorChannelId) {
        this.authorChannelId = authorChannelId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(LocalDateTime publishedAt) {
        this.publishedAt = publishedAt;
    }

    public int getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(int likeCount) {
        this.likeCount = likeCount;
    }
}
