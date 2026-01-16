package com.example.rag.service;

import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.client.ChatClient;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(OllamaChatModel chatModel) {
        this.chatClient = ChatClient.create(chatModel);
    }

    public String ask(String prompt) {
        return chatClient.prompt(prompt).call().content();
    }
}
