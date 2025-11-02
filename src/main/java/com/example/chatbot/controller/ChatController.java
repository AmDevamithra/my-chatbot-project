package com.example.chatbot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.chatbot.service.ChatbotService;

@Controller
public class ChatController {

    @Autowired
    private ChatbotService chatBotService;

    // Serves the chat page with available questions
    @GetMapping("/chat")
    public String showChatForm(Model model) {
        List<String> questions = chatBotService.getAllQuestions();
        model.addAttribute("questions", questions);
        return "chat"; // Thymeleaf template
    }

    // Returns only the plain text answer for Ajax requests
    @GetMapping(value = "/getAnswer", produces = "text/plain;charset=UTF-8")
    @ResponseBody
    public String getAnswer(@RequestParam("question") String question) {
        return chatBotService.handleInput(question);
    }
}
