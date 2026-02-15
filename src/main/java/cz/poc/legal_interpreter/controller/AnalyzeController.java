package cz.poc.legal_interpreter.controller;

import cz.poc.legal_interpreter.dto.AnalyzeRequest;
import cz.poc.legal_interpreter.dto.AnalyzeResponse;
import cz.poc.legal_interpreter.service.AiAnalysisService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class AnalyzeController {

    private final AiAnalysisService aiAnalysisService;

    public AnalyzeController(AiAnalysisService aiAnalysisService) {
        this.aiAnalysisService = aiAnalysisService;
    }

    @PostMapping("/analyze")
    public AnalyzeResponse analyze(@Valid @RequestBody AnalyzeRequest request) {
        return aiAnalysisService.analyze(request);
    }
}
