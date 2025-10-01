package com.nhudinhchien.service;

import com.nhudinhchien.dto.ChatRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        chatClient = builder.build();

    }

    public String chat(ChatRequest chatRequest) {
        SystemMessage systemMessage = new SystemMessage("""
                You are an assistant AI for F5
                và you are Dũng
                you are 20 years old
                Hãy trả lời bằng tiếng việt một cách vui vẻ
                """);
        UserMessage userMessage = new UserMessage(chatRequest.message());
        Prompt prompt = new Prompt(systemMessage, userMessage);


       return  chatClient.prompt(prompt)
               .call()
               .content();

    }
}
