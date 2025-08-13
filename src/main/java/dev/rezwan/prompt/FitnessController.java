package dev.rezwan.prompt;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fit")
public class FitnessController {

    private ChatClient chatClient;

    public FitnessController(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }
    @GetMapping("/chat")
    public String getAdvice(@RequestParam String message){
        var system = "You are a chat assistant for fitness company. You can answer question only about fitness" +
                "1. Diet" +
                "2. Workout" +
                "If anyone asks you questions outside this domain you should respond: I can only help with fitness related questions";
        return chatClient.prompt()
                .user(message)
                .system(system)
                .call()
                .content();
    }
}
