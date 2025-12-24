package com.example.chatbot.controller;

import com.example.chatbot.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin
public class ChatController {

    private final ChatService chatService;

    // ✅ Explicit constructor (NO Lombok)
    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public String chat(@RequestBody String message) throws Exception {
        return chatService.chat(message);
    }
}
