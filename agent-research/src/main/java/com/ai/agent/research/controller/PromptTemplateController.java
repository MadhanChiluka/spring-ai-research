package com.ai.agent.research.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PromptTemplateController {

    private final ChatClient chatClient;

    @Value("classpath:promptTemplates/userPromptTemplate.st")
    private Resource promptTemplate;

    public PromptTemplateController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/email")
    public String chat(@RequestParam("customerName") String customerName,
                       @RequestParam("customerMessage") String customerMessage) {
        return chatClient
                .prompt()
                .system("""
                        You are an internal email assistant. Your role is to help employees draft professional and concise email responses to customer inquiries.
                        When a user provides you with a customer's name and their message, you will generate a well-crafted email response that addresses the customer's concerns in a polite and helpful manner. 
                        Always ensure that your responses are clear, empathetic, and maintain a professional tone.
                        """)
                .user(promptUserSpec ->
                        promptUserSpec.text(promptTemplate)
                                .param("customerName", customerName)
                                .param("customerMessage", customerMessage)
                )
                .call().content();
    }
}
