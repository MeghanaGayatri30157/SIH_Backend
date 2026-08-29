package com.sih.controller;

import com.sih.ai.AIService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final AIService geminiService;

    public AiController(AIService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping("/test")
    public String testGemini(
            @RequestParam String message) {

        return geminiService.askGemini(message);
    }
}