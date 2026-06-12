package com.example.aichatbot.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Builds a reusable {@link ChatClient} from the auto-configured {@link ChatModel}.
 * Spring AI's OpenAI starter auto-configures the ChatModel and ImageModel beans
 * based on the properties defined in application.yml.
 */
@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClient(ChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }
}
