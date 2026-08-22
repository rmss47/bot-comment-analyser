package com.botanalyser.controller;

import com.botanalyser.dto.AnalyzeRequestDto;
import com.botanalyser.dto.AnalyzeResponseDto;
import com.botanalyser.entity.AnalysisResult;
import com.botanalyser.exception.InvalidUrlException;
import com.botanalyser.repository.AnalysisResultRepository;
import com.botanalyser.service.AnalysisOrchestrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class AnalysisController {
    private final AnalysisOrchestrationService analysisOrchestrationService;
    private final AnalysisResultRepository analysisResultRepository;

    public AnalysisController(AnalysisOrchestrationService analysisOrchestrationService,
                              AnalysisResultRepository analysisResultRepository) {
        this.analysisOrchestrationService = analysisOrchestrationService;
        this.analysisResultRepository = analysisResultRepository;
    }

    @PostMapping("/analyse")
    public ResponseEntity<AnalyzeResponseDto> analyze(@RequestBody AnalyzeRequestDto request) {
        try {
            AnalyzeResponseDto response = analysisOrchestrationService.analyzeVideo(request.getUrl());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            throw new InvalidUrlException(e.getMessage());
        }
    }

    @GetMapping("/history")
    public ResponseEntity<List<AnalysisResult>> getHistory() {
        List<AnalysisResult> history = analysisResultRepository.findAllByOrderByAnalyzedAtDesc();
        return ResponseEntity.ok(history);
    }
}
