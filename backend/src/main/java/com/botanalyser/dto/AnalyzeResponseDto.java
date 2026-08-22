package com.botanalyser.dto;

import java.util.List;

public class AnalyzeResponseDto {
    private String videoId;
    private String videoTitle;
    private int totalCommentsAnalyzed;
    private int botCommentCount;
    private double botPercentage;
    private List<FlaggedCommentDto> flaggedComments;

    public AnalyzeResponseDto() {}

    public AnalyzeResponseDto(String videoId, String videoTitle, int totalCommentsAnalyzed, 
                              int botCommentCount, double botPercentage, List<FlaggedCommentDto> flaggedComments) {
        this.videoId = videoId;
        this.videoTitle = videoTitle;
        this.totalCommentsAnalyzed = totalCommentsAnalyzed;
        this.botCommentCount = botCommentCount;
        this.botPercentage = botPercentage;
        this.flaggedComments = flaggedComments;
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

    public int getTotalCommentsAnalyzed() {
        return totalCommentsAnalyzed;
    }

    public void setTotalCommentsAnalyzed(int totalCommentsAnalyzed) {
        this.totalCommentsAnalyzed = totalCommentsAnalyzed;
    }

    public int getBotCommentCount() {
        return botCommentCount;
    }

    public void setBotCommentCount(int botCommentCount) {
        this.botCommentCount = botCommentCount;
    }

    public double getBotPercentage() {
        return botPercentage;
    }

    public void setBotPercentage(double botPercentage) {
        this.botPercentage = botPercentage;
    }

    public List<FlaggedCommentDto> getFlaggedComments() {
        return flaggedComments;
    }

    public void setFlaggedComments(List<FlaggedCommentDto> flaggedComments) {
        this.flaggedComments = flaggedComments;
    }
}
