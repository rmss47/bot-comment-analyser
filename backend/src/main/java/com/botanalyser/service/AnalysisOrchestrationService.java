package com.botanalyser.service;

import com.botanalyser.dto.AnalyzeResponseDto;
import com.botanalyser.dto.FlaggedCommentDto;
import com.botanalyser.entity.AnalysisResult;
import com.botanalyser.entity.CommentRecord;
import com.botanalyser.repository.AnalysisResultRepository;
import com.botanalyser.repository.CommentRecordRepository;
import tools.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnalysisOrchestrationService {
    private final YouTubeCommentService youTubeCommentService;
    private final BotDetectionService botDetectionService;
    private final AnalysisResultRepository analysisResultRepository;
    private final CommentRecordRepository commentRecordRepository;
    private final ObjectMapper objectMapper;

    public AnalysisOrchestrationService(YouTubeCommentService youTubeCommentService,
                                        BotDetectionService botDetectionService,
                                        AnalysisResultRepository analysisResultRepository,
                                        CommentRecordRepository commentRecordRepository) {
        this.youTubeCommentService = youTubeCommentService;
        this.botDetectionService = botDetectionService;
        this.analysisResultRepository = analysisResultRepository;
        this.commentRecordRepository = commentRecordRepository;
        this.objectMapper = new ObjectMapper();
    }

    @Transactional
    public AnalyzeResponseDto analyzeVideo(String url) {
        String videoId = extractVideoId(url);
        
        YouTubeCommentService.VideoInfo videoInfo = youTubeCommentService.getVideoInfo(videoId);
        List<CommentData> comments = youTubeCommentService.fetchComments(videoId);
        
        List<AnalyzedComment> analyzedComments = new ArrayList<>();
        int botCount = 0;
        
        for (CommentData comment : comments) {
            AnalyzedComment analyzed = botDetectionService.analyze(comment, comments);
            analyzedComments.add(analyzed);
            if (analyzed.isBot()) {
                botCount++;
            }
        }
        
        double botPercentage = comments.isEmpty() ? 0.0 : (botCount * 100.0 / comments.size());
        
        AnalysisResult analysisResult = new AnalysisResult(
            videoId,
            videoInfo.getTitle(),
            comments.size(),
            botCount,
            botPercentage
        );
        
        analysisResult = analysisResultRepository.save(analysisResult);
        
        for (AnalyzedComment analyzed : analyzedComments) {
            String reasonsJson;
            try {
                reasonsJson = objectMapper.writeValueAsString(analyzed.getReasons());
            } catch (Exception e) {
                reasonsJson = "[]";
            }
            
            CommentRecord record = new CommentRecord(
                analysisResult,
                analyzed.getCommentData().getAuthorName(),
                analyzed.getCommentData().getText(),
                analyzed.getBotScore(),
                analyzed.isBot(),
                reasonsJson,
                analyzed.getCommentData().getPublishedAt()
            );
            
            commentRecordRepository.save(record);
        }
        
        List<FlaggedCommentDto> flaggedComments = analyzedComments.stream()
            .filter(AnalyzedComment::isBot)
            .sorted(Comparator.comparingDouble(AnalyzedComment::getBotScore).reversed())
            .limit(50)
            .map(ac -> new FlaggedCommentDto(
                ac.getCommentData().getAuthorName(),
                ac.getCommentData().getText(),
                ac.getBotScore(),
                ac.getReasons()
            ))
            .collect(Collectors.toList());
        
        return new AnalyzeResponseDto(
            videoId,
            videoInfo.getTitle(),
            comments.size(),
            botCount,
            botPercentage,
            flaggedComments
        );
    }
    
    private String extractVideoId(String url) {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("URL cannot be empty");
        }
        
        url = url.trim();
        
        // Pattern for youtube.com/watch?v=VIDEOID
        if (url.contains("youtube.com/watch")) {
            int vIndex = url.indexOf("v=");
            if (vIndex != -1) {
                String videoId = url.substring(vIndex + 2);
                int ampIndex = videoId.indexOf('&');
                if (ampIndex != -1) {
                    videoId = videoId.substring(0, ampIndex);
                }
                if (!videoId.isEmpty()) {
                    return videoId;
                }
            }
        }
        
        // Pattern for youtu.be/VIDEOID
        if (url.contains("youtu.be/")) {
            int beIndex = url.indexOf("youtu.be/");
            String videoId = url.substring(beIndex + 9);
            int questionIndex = videoId.indexOf('?');
            if (questionIndex != -1) {
                videoId = videoId.substring(0, questionIndex);
            }
            if (!videoId.isEmpty()) {
                return videoId;
            }
        }
        
        // Assume it's a raw video ID if it looks like one (11 characters, alphanumeric)
        if (url.matches("^[a-zA-Z0-9_-]{11}$")) {
            return url;
        }
        
        throw new IllegalArgumentException("Invalid YouTube URL or video ID");
    }
}
