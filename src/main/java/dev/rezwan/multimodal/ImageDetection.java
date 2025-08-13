package dev.rezwan.multimodal;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/multimodal")
public class ImageDetection {

    @Value("classpath:/images/12-Hours-in-Goa-Beach.jpg")
    Resource sampleImage;

    @Autowired
    private ChatClient chatClient;

    @GetMapping("/image")
    public String imageToText(){
        return chatClient.prompt()
                .user(promptUserSpec -> {
                    promptUserSpec.text("Can you please tell me about this image");
                    promptUserSpec.media(MimeTypeUtils.IMAGE_JPEG, sampleImage);
                }).call().content();
    }
}
