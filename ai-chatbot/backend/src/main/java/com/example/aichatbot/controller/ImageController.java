package com.example.aichatbot.controller;

import com.example.aichatbot.dto.ChatResponse;
import com.example.aichatbot.dto.ImageRequest;
import com.example.aichatbot.service.ImageGenerationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Dedicated endpoint for AI image generation.
 * Useful when the frontend explicitly wants to invoke the image generation
 * feature without relying on automatic intent detection.
 */
@RestController
@RequestMapping("/api/image")
public class ImageController {

    private final ImageGenerationService imageGenerationService;

    public ImageController(ImageGenerationService imageGenerationService) {
        this.imageGenerationService = imageGenerationService;
    }

    /**
     * POST /api/image
     * Body: { "prompt": "a futuristic city skyline at sunset" }
     */
    @PostMapping
    public ResponseEntity<ChatResponse> generateImage(@Valid @RequestBody ImageRequest request) {
        String imageUrl = imageGenerationService.generateImage(request.getPrompt());
        return ResponseEntity.ok(ChatResponse.image("Image generated successfully.", imageUrl));
    }
}
