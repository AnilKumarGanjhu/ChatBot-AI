package com.example.chatbot.service;

import com.example.chatbot.entity.ChatMessage;
import com.example.chatbot.repository.ChatRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ChatService {

    private final OpenAIService openAIService;
    private final ChatRepository repository;

    public ChatService(OpenAIService openAIService,
                       ChatRepository repository) {
        this.openAIService = openAIService;
        this.repository = repository;
    }

    public String chat(String message) throws Exception {

        String reply = openAIService.askAI(message);

        repository.save(new ChatMessage(
                null, message, reply, LocalDateTime.now()
        ));

        return reply;
    }
}