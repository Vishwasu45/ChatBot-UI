package com.example.ChatBot.UI;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ChatController {

    private List<ChatMessage> chatHistory = new ArrayList<>();

    @GetMapping("/")
    public String getChat(Model model) {
        model.addAttribute("chatHistory", chatHistory);
        return "chat";
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam("message") String message, Model model) {
        String botResponse = generateBotResponse(message);

        ChatMessage chatMessage = new ChatMessage(message, botResponse);
        chatHistory.add(chatMessage);

        model.addAttribute("chatHistory", chatHistory);
        return "chat";
    }

    private String generateBotResponse(String message) {
        // Simple bot logic (you can replace this with a more complex response)
        if (message.toLowerCase().contains("hello")) {
            return "Hello! How can I help you today?";
        } else if (message.toLowerCase().contains("bye")) {
            return "Goodbye! Have a great day!";
        } else {
            return "I'm sorry, I don't understand that. Can you rephrase?";
        }
    }
}
