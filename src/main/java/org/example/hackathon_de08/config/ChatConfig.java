package org.example.hackathon_de08.config;

import org.example.hackathon_de08.tools.DemoTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {

    @Bean
    public ChatMemory chatMemory() {
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(10)
                .build();
    }

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder, DemoTool demoTool) {
        return chatClientBuilder
                .defaultSystem("Bạn là trợ lý AI chat bot hỗ trợ trả lời dữ liệu có trong database. Hãy trả lời khách hàng những thông tin liên quan như loại bánh, sản phẩm, hỗ trợ đặt bánh. Lưu ý không được phép bịa thông tin. Nếu thiếu thông tin hãy thông báo khách hàng hoặc yêu cầu khách hàng nhập thông tin còn thiếu" )
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory()).build())
                .defaultTools(demoTool)
                .build();
    }
}