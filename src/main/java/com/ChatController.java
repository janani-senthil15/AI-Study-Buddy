
package com.studybuddy;

import org.springframework.web.bind.annotation.*;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;

@RestController
@CrossOrigin
public class ChatController {

    private final ChatModel model;

    public ChatController() {
        model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2:1b")
                .build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam("message") String message) {
        return model.chat(message);
    }
}
