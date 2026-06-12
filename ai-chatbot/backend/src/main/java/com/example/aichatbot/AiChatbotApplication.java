package com.example.aichatbot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the AI-Powered ChatBot Spring Boot application.
 *
 * This application exposes REST endpoints for:
 *  - Q&A chatbot (text generation via OpenAI chat models)
 *  - Image generation (via OpenAI DALL-E)
 *  - Recipe recommendation (specialized prompt-based chat)
 *  - Dynamic prompt routing (auto-detects user intent and routes accordingly)
 */
@SpringBootApplication
public class AiChatbotApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiChatbotApplication.class, args);
    }
}
