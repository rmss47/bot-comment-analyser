package com.botanalyser.dto;

public class AnalyzeRequestDto {
    private String url;

    public AnalyzeRequestDto() {}

    public AnalyzeRequestDto(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
