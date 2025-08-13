package dev.rezwan.output;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("vacation")
public class VacationPlanner {

    @Autowired
    private ChatClient chatClient;

    @GetMapping("/itinerary")
    public Itinerary getItinerary(){
        return chatClient.prompt().user("I am planning a trip to Hawaii. Give me list of things to do")
                .call()
                .entity(Itinerary.class);
    }
}
