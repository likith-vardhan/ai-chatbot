package com.example.aichatbot.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request payload for the dedicated /api/image endpoint.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImageRequest {

    @NotBlank(message = "Prompt must not be empty")
    private String prompt;
}
