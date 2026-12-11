
package com.studybuddy;

import java.util.Scanner;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.TokenStream;

public class App {

    interface StudyAssistant {
        @SystemMessage("You are AI Study Buddy. Explain concepts in simple words with examples. Help students learn.")
        String chat(String message);
    }

    public static void main(String[] args) {

        ChatModel model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2:1b")
                .build();

        StudyAssistant assistant = AiServices.builder(StudyAssistant.class)
        .chatModel(model)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .build();

        Scanner sc = new Scanner(System.in);

        System.out.println("===== AI STUDY BUDDY =====");
        System.out.println("I can help you study!");
        System.out.println("Type exit to stop.");

        while (true) {

            System.out.print("\nYou: ");
            String question = sc.nextLine();

            if (question.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            String answer = assistant.chat(question);

            System.out.println("\nAI Study Buddy: " + answer);
        }

        sc.close();
    }
}
