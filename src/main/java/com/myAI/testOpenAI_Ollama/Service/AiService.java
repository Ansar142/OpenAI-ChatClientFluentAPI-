package com.myAI.testOpenAI_Ollama.Service;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.client.ChatClient;

@Service
public class AiService {

    private final ChatClient openAiClient;
    private final ChatClient ollamaClient;

    public AiService(ChatClient openAiChatClient, ChatClient ollamaChatClient) {
        this.openAiClient = openAiChatClient;
        this.ollamaClient = ollamaChatClient;
    }

    public String askOpenAi(String prompt) {
        return openAiClient.prompt().user(prompt).call().content();
    }

    public String askOllama(String prompt) {
        return ollamaClient.prompt().user(prompt).call().content();
    }

    public String ask(String model, String prompt) {
        return switch (model.toLowerCase()) {
            case "openai" -> askOpenAi(prompt);
            case "ollama" -> askOllama(prompt);
            default -> throw new IllegalArgumentException("Unknown model: " + model);
        };
    }
}
