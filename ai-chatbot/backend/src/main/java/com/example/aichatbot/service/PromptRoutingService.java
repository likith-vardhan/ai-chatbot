package com.example.aichatbot.service;

import com.example.aichatbot.dto.ChatResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

/**
 * Dynamic Prompt Routing Service.
 *
 * This service inspects the incoming user message (or an explicit mode override)
 * and decides which AI capability should handle the request:
 *   - Image generation (e.g. "generate an image of...", "draw a picture of...")
 *   - Recipe recommendation (e.g. "suggest a recipe with...", "what can I cook with...")
 *   - General Q&A (default fallback)
 *
 * This keeps the frontend simple: it can send every message to a single
 * /api/chat endpoint and let the backend decide how to respond.
 */
@Service
public class PromptRoutingService {

    private final QaService qaService;
    private final ImageGenerationService imageGenerationService;
    private final RecipeService recipeService;

    /** Keywords that indicate the user wants an image generated. */
    private static final List<String> IMAGE_KEYWORDS = List.of(
            "generate an image", "generate image", "create an image", "create image",
            "draw", "paint", "picture of", "image of", "illustration of", "photo of"
    );

    /** Keywords that indicate the user wants a recipe recommendation. */
    private static final List<String> RECIPE_KEYWORDS = List.of(
            "recipe", "cook", "ingredients", "meal", "dish", "what should i eat",
            "what can i make", "dinner idea", "lunch idea", "breakfast idea"
    );

    public PromptRoutingService(QaService qaService,
                                 ImageGenerationService imageGenerationService,
                                 RecipeService recipeService) {
        this.qaService = qaService;
        this.imageGenerationService = imageGenerationService;
        this.recipeService = recipeService;
    }

    /**
     * Routes the given message to the appropriate AI service.
     *
     * @param message the raw user message
     * @param mode    explicit mode override: "auto", "qa", "image", or "recipe"
     * @return a {@link ChatResponse} containing the result
     */
    public ChatResponse route(String message, String mode) {
        String resolvedMode = (mode == null || mode.isBlank()) ? "auto" : mode.toLowerCase(Locale.ROOT);

        if ("auto".equals(resolvedMode)) {
            resolvedMode = detectIntent(message);
        }

        switch (resolvedMode) {
            case "image" -> {
                String imageUrl = imageGenerationService.generateImage(message);
                return ChatResponse.image("Here is the image you requested.", imageUrl);
            }
            case "recipe" -> {
                String recipe = recipeService.recommend(message);
                return ChatResponse.text("recipe", recipe);
            }
            default -> {
                String answer = qaService.answer(message);
                return ChatResponse.text("qa", answer);
            }
        }
    }

    /**
     * Performs simple keyword-based intent detection on the user's message.
     * Falls back to "qa" if no specific intent keywords are found.
     */
    private String detectIntent(String message) {
        String lower = message.toLowerCase(Locale.ROOT);

        for (String keyword : IMAGE_KEYWORDS) {
            if (lower.contains(keyword)) {
                return "image";
            }
        }

        for (String keyword : RECIPE_KEYWORDS) {
            if (lower.contains(keyword)) {
                return "recipe";
            }
        }

        return "qa";
    }
}
