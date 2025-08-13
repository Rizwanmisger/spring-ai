package dev.rezwan.memory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MemoryController {

    private final ChatClient client;

    public MemoryController(ChatClient.Builder builder, ChatMemory chatMemory){
        this.client = builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }

    @RequestMapping("/memory")
    public String memory(@RequestParam String message){
        return client.prompt()
                .user(message).call().content();
    }
}
