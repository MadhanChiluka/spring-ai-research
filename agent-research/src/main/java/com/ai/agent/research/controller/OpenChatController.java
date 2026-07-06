package com.ai.agent.research.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class OpenChatController {

    private final ChatClient chatClient;

    public OpenChatController(@Qualifier("openChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/open-chat")
    public ResponseEntity<String> openChat(@RequestParam("message") String message) {
        String response = chatClient.prompt()
                .user(message)
                .call().content();
        return ResponseEntity.ok(response);
    }
}
