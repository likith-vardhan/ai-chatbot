package com.example.aichatbot.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

/**
 * Generates recipe recommendations based on ingredients and/or dietary
 * preferences supplied by the user, using a specialized system prompt.
 */
@Service
public class RecipeService {

    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = """
            You are an expert chef and nutritionist. Given a list of available
            ingredients and/or dietary preferences, suggest ONE detailed recipe.
            Structure your response with:
            1. Recipe Name
            2. Ingredients (with approximate quantities)
            3. Step-by-step Instructions
            4. Estimated Cooking Time
            Keep the response well organized and easy to follow.
            """;

    public RecipeService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    /**
     * Returns a recipe recommendation as plain text.
     *
     * @param ingredients comma-separated ingredients and/or preferences
     */
    public String recommend(String ingredients) {
        String userPrompt = "Available ingredients / preferences: " + ingredients;

        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(userPrompt)
                .call()
                .content();
    }
}
