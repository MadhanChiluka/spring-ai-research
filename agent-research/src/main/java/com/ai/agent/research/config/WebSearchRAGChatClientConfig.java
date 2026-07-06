package com.ai.agent.research.config;

import com.ai.agent.research.advisors.TokenUsageAuditAdvisor;
import com.ai.agent.research.rag.WebSearchDocumentRetriever;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import java.util.List;

@Configuration
public class WebSearchRAGChatClientConfig {

    @Bean("webSearchRAGChatClient")
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder, ChatMemory chatMemory,
                                 RestClient.Builder restClientBuilder) {
        Advisor loggingAdvisor = new SimpleLoggerAdvisor();
        Advisor tokenUsageAdvisor = new TokenUsageAuditAdvisor();
        Advisor memoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();
        WebSearchDocumentRetriever webSearchDocumentRetriever = WebSearchDocumentRetriever.builder()
                .restClientBuilder(restClientBuilder).maxResults(5).build();
        Advisor webSearchRAGAdvisor = RetrievalAugmentationAdvisor.builder()
                        .documentRetriever(webSearchDocumentRetriever).build();
        return chatClientBuilder
                .defaultAdvisors(List.of(loggingAdvisor, tokenUsageAdvisor, memoryAdvisor, webSearchRAGAdvisor))
                .build();
    }
}
