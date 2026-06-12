package com.example.aichatbot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Generic response payload returned by all chat-related endpoints.
 *
 * - type: indicates which feature handled the request ("qa", "image", "recipe")
 * - content: the textual response (answer, recipe text, or image caption)
 * - imageUrl: populated only when type == "image"
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatResponse {

    private String type;
    private String content;
    private String imageUrl;

    public static ChatResponse text(String type, String content) {
        return new ChatResponse(type, content, null);
    }

    public static ChatResponse image(String content, String imageUrl) {
        return new ChatResponse("image", content, imageUrl);
    }
}
