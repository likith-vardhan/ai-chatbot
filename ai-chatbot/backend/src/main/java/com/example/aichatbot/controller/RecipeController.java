package com.example.aichatbot.controller;

import com.example.aichatbot.dto.ChatResponse;
import com.example.aichatbot.dto.RecipeRequest;
import com.example.aichatbot.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Dedicated endpoint for recipe recommendations.
 * Useful when the frontend explicitly wants to invoke the recipe feature
 * without relying on automatic intent detection.
 */
@RestController
@RequestMapping("/api/recipe")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    /**
     * POST /api/recipe
     * Body: { "ingredients": "chicken, spinach, garlic, gluten-free" }
     */
    @PostMapping
    public ResponseEntity<ChatResponse> recommendRecipe(@Valid @RequestBody RecipeRequest request) {
        String recipe = recipeService.recommend(request.getIngredients());
        return ResponseEntity.ok(ChatResponse.text("recipe", recipe));
    }
}
