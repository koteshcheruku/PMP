package com.project.PmpManagement1.controller;

import com.project.PmpManagement1.model.MessageChatModel;
import com.project.PmpManagement1.service.MessageService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.security.Principal;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class MessageController {

    @Autowired
    private MessageService service;
    private final SimpMessagingTemplate messagingTemplate;

    public MessageController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @GetMapping("/messages")
    public String messagesPage(Model model, HttpSession session) {
        service.sendUsernames(model);
        model.addAttribute("activePage", "messages");
        model.addAttribute("pageTitle", "Messages");
        return "messages";
    }

    @GetMapping("/chat/history")
    @ResponseBody
    public List<MessageChatModel> getChatHistory(
            @RequestParam("user1") String user1,
            @RequestParam("user2") String user2) {
        return service.getChatHistoryService(user1, user2);
    }

    @MessageMapping("/sendMessage")
    public MessageChatModel sentPrivateMessages(MessageChatModel message, Principal principal) {
        // Set sender from authenticated principal FIRST (before saving)
        String sender = principal.getName();
        message.setSender(sender);
        message.setTime(LocalTime.now()
                .format(DateTimeFormatter.ofPattern("HH:mm")));

        // Save with correct sender
        service.SaveMessages(message);

        // Send to receiver
        messagingTemplate.convertAndSendToUser(
                message.getReceiver(),
                "/queue/messages",
                message);
        // Echo back to sender
        messagingTemplate.convertAndSendToUser(
                sender,
                "/queue/messages",
                message);
        return message;
    }
}
