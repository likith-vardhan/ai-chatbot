package com.example.aichatbot.service;

import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.stereotype.Service;

/**
 * Handles AI image generation requests using the OpenAI image model (DALL-E).
 */
@Service
public class ImageGenerationService {

    private final OpenAiImageModel imageModel;

    public ImageGenerationService(OpenAiImageModel imageModel) {
        this.imageModel = imageModel;
    }

    /**
     * Generates an image from a text prompt and returns the resulting image URL.
     *
     * @param prompt natural-language description of the desired image
     * @return URL of the generated image
     */
    public String generateImage(String prompt) {
        OpenAiImageOptions options = OpenAiImageOptions.builder()
                .withModel("dall-e-3")
                .withWidth(1024)
                .withHeight(1024)
                .withQuality("standard")
                .withN(1)
                .build();

        ImagePrompt imagePrompt = new ImagePrompt(prompt, options);
        ImageResponse response = imageModel.call(imagePrompt);

        return response.getResult().getOutput().getUrl();
    }
}
