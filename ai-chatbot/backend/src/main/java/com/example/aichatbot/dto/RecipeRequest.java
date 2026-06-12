package com.example.aichatbot.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request payload for the dedicated /api/recipe endpoint.
 * 'ingredients' is a free-text description of available ingredients
 * and/or dietary preferences (e.g. "chicken, spinach, gluten-free").
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecipeRequest {

    @NotBlank(message = "Ingredients/preferences must not be empty")
    private String ingredients;
}
