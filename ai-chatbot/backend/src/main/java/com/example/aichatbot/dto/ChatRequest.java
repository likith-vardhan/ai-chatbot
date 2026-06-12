package com.example.aichatbot.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Generic request payload used for the unified /api/chat endpoint.
 * The 'message' field holds the user's raw input, which the
 * PromptRoutingService will analyze to decide which AI feature to invoke.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatRequest {

    @NotBlank(message = "Message must not be empty")
    private String message;

    /**
     * Optional explicit mode override sent by the frontend.
     * Accepted values: "auto", "qa", "image", "recipe".
     * If omitted or "auto", the backend will auto-detect intent.
     */
    private String mode = "auto";
}
