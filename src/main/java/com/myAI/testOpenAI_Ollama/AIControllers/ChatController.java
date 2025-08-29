package com.myAI.testOpenAI_Ollama.AIControllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient openAiChatClient;
    private final ChatClient ollamaChatClient;

    public ChatController(
            @Qualifier("openAiChatClient") ChatClient openAiChatClient,
            @Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {
        this.openAiChatClient = openAiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    @GetMapping("/openai")
    public String chatWithOpenAI(@RequestParam String message) {
        return openAiChatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/ollama")
    public String chatWithOllama(@RequestParam String message) {
        return ollamaChatClient.prompt()
                .user(message)
                .call()
                .content();
    }
}



//@RestController
//@RequestMapping("/api")
//public class ChatController {
//
//
//    private final ChatClient chatClient;
//
//    public ChatController(ChatClient.Builder chatClientBuilder) {
//        this.chatClient = chatClientBuilder.build();
//    }
//
//    @GetMapping("/chat")
//    public String chat(@RequestParam("message") String message) {
//        return chatClient.prompt(message).call().content(); // Tab to complete
//
//    }


