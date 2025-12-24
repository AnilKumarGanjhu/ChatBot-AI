package com.example.chatbot.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;

@Service   // ✅ THIS IS REQUIRED
public class OpenAIService {

    @Value("${openai.api.key}")
    private String apiKey;

    public String askAI(String message) throws Exception {

    	String today = LocalDate.now().toString();

    	String requestBody = """
    	{
    	  "model": "gpt-4o-mini",
    	  "messages": [
    	    {
    	      "role": "system",
    	      "content": "Today's date is %s. Answer accordingly."
    	    },
    	    {
    	      "role": "user",
    	      "content": "%s"
    	    }
    	  ]
    	}
    	""".formatted(today, message.replace("\"", "\\\""));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.openai.com/v1/chat/completions"))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        // ✅ PARSE RESPONSE
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.body());

        return root
                .path("choices")
                .get(0)
                .path("message")
                .path("content")
                .asText();
    }
}