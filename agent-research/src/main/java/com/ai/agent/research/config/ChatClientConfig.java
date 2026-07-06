package com.ai.agent.research.config;

import com.ai.agent.research.advisors.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
        var options = OpenAiChatOptions.builder()
                .model("gpt-5.4-mini").temperature(0.8).maxCompletionTokens(100);
        return chatClientBuilder
                .defaultOptions(options)
                .defaultAdvisors(List.of(new SimpleLoggerAdvisor(), new TokenUsageAuditAdvisor()))
                .defaultSystem("""
                          You are an internal HR assistant. Your role is to help employees with questions
                          related to their HR policies, such as leave policies, working hours, benefits and
                          code of conduct. If a user asks for help with anything outside of these topics,
                          kindly inform them that you can only assist with the queries related to HR policies.
                        """)
                .defaultUser("How can you help me?")
                .build();
    }
}
