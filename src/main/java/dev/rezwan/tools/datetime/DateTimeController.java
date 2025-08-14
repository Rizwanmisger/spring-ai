package dev.rezwan.tools.datetime;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DateTimeController {

    @Autowired
    private ChatClient chatClient;
    @Autowired
    private DateTimeTools dateTimeTools;

    @GetMapping("tools/datetime")
    public String getDateTime(){
        return chatClient.prompt().user("Get tomorrow's date").tools(dateTimeTools).call().content();
    }
}
