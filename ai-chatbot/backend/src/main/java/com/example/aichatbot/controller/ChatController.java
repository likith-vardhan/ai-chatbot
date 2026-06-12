package com.example.aichatbot.controller;

import com.example.aichatbot.dto.ChatRequest;
import com.example.aichatbot.dto.ChatResponse;
import com.example.aichatbot.service.PromptRoutingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Unified chat endpoint. The frontend sends every user message here;
 * the {@link PromptRoutingService} determines whether the message should
 * be handled as a Q&A query, an image generation request, or a recipe
 * recommendation request.
 */
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final PromptRoutingService promptRoutingService;

    public ChatController(PromptRoutingService promptRoutingService) {
        this.promptRoutingService = promptRoutingService;
    }

    /**
     * POST /api/chat
     * Body: { "message": "...", "mode": "auto|qa|image|recipe" }
     */
    @PostMapping
    public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request) {
        ChatResponse response = promptRoutingService.route(request.getMessage(), request.getMode());
        return ResponseEntity.ok(response);
    }
}
