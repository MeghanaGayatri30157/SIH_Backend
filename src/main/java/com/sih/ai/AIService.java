package com.sih.ai;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final ChatClient chatClient;

    public AIService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String askGemini(String message) {

        return chatClient
                .prompt()
                .user(message)
                .call()
                .content();
    }
}