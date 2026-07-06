package com.ai.agent.research.controller;

import com.ai.agent.research.advisors.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return chatClient.
                prompt()
                .system("""
                        You are an internal IT helpdesk assistant. Your role is to assist employees with questions
                        related to their IT policies, such as resetting passwords, unlocking accounts,  and answering 
                        questions related to IT policies. If a user asks for help with anything outside of these topics,
                        kindly inform them that you can only assist with the queries related to IT policies.
                        """)
//                .advisors(new TokenUsageAuditAdvisor())
                .user(message)
                .call().content();
    }
}
