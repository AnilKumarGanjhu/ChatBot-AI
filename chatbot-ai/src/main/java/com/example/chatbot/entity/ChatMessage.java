package com.example.chatbot.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userMessage;

    @Column(columnDefinition = "TEXT")
    private String botResponse;

    private LocalDateTime timestamp;

	public ChatMessage(Long id, String userMessage, String botResponse, LocalDateTime timestamp) {
		super();
		this.id = id;
		this.userMessage = userMessage;
		this.botResponse = botResponse;
		this.timestamp = timestamp;
	}
}