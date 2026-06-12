package com.example.aichatbot.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

/**
 * Handles general Question & Answer chat interactions using the OpenAI chat model.
 */
@Service
public class QaService {

    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = """
            You are a helpful, friendly AI assistant embedded in a chat application.
            Answer the user's question clearly and concisely. If the question is
            ambiguous, ask a clarifying question. Use simple formatting (no heavy markdown).
            """;

    public QaService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    /**
     * Sends the user's question to the OpenAI chat model and returns the answer text.
     */
    public String answer(String question) {
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(question)
                .call()
                .content();
    }
}
