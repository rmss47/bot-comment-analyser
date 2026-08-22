package com.botanalyser.service;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class YouTubeCommentService {
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    private final String apiKey;

    private static final int MAX_COMMENTS = 1000;
    private static final String COMMENT_THREADS_URL = "https://www.googleapis.com/youtube/v3/commentThreads";
    private static final String VIDEOS_URL = "https://www.googleapis.com/youtube/v3/videos";

    public YouTubeCommentService(@Value("${youtube.api.key}") String apiKey) {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
        this.apiKey = apiKey;
    }

    public VideoInfo getVideoInfo(String videoId) {
        String url = VIDEOS_URL + "?part=snippet&id=" + videoId + "&key=" + apiKey;
        String response = restTemplate.getForObject(url, String.class);
        
        try {
            JsonNode root = objectMapper.readTree(response);
            JsonNode items = root.get("items");
            if (items != null && items.size() > 0) {
                JsonNode snippet = items.get(0).get("snippet");
                String title = snippet.get("title").asText();
                return new VideoInfo(videoId, title);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse video info", e);
        }
        
        throw new RuntimeException("Video not found");
    }

    public List<CommentData> fetchComments(String videoId) {
        List<CommentData> comments = new ArrayList<>();
        String pageToken = null;
        int totalFetched = 0;

        do {
            String url = buildCommentThreadsUrl(videoId, pageToken);
            String response = restTemplate.getForObject(url, String.class);

            try {
                JsonNode root = objectMapper.readTree(response);
                JsonNode items = root.get("items");

                if (items != null && items.size() > 0) {
                    for (JsonNode item : items) {
                        if (totalFetched >= MAX_COMMENTS) break;

                        CommentData comment = parseComment(item);
                        if (comment != null) {
                            comments.add(comment);
                            totalFetched++;
                        }
                    }
                }

                pageToken = root.has("nextPageToken") ? root.get("nextPageToken").asText() : null;

            } catch (Exception e) {
                throw new RuntimeException("Failed to parse comments", e);
            }

        } while (pageToken != null && totalFetched < MAX_COMMENTS);

        return comments;
    }

    private String buildCommentThreadsUrl(String videoId, String pageToken) {
        StringBuilder url = new StringBuilder(COMMENT_THREADS_URL);
        url.append("?part=snippet");
        url.append("&videoId=").append(videoId);
        url.append("&maxResults=100");
        url.append("&key=").append(apiKey);
        if (pageToken != null) {
            url.append("&pageToken=").append(pageToken);
        }
        return url.toString();
    }

    private CommentData parseComment(JsonNode item) {
        try {
            JsonNode snippet = item.get("snippet").get("topLevelComment").get("snippet");
            
            String authorName = snippet.get("authorDisplayName").asText();
            String authorChannelId = snippet.get("authorChannelId").get("value").asText();
            String text = snippet.get("textDisplay").asText();
            String publishedAt = snippet.get("publishedAt").asText();
            int likeCount = snippet.get("likeCount").asInt();

            LocalDateTime publishedDateTime = LocalDateTime.parse(
                publishedAt, 
                java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME
            );

            return new CommentData(authorName, authorChannelId, text, publishedDateTime, likeCount);

        } catch (Exception e) {
            return null;
        }
    }

    public static class VideoInfo {
        private final String videoId;
        private final String title;

        public VideoInfo(String videoId, String title) {
            this.videoId = videoId;
            this.title = title;
        }

        public String getVideoId() {
            return videoId;
        }

        public String getTitle() {
            return title;
        }
    }
}
