package com.lanchat.controller;

import com.lanchat.model.ChatMessage;
import com.lanchat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/public")
    public ChatMessage sendPublicMessage(@Payload ChatMessage message) {
        chatService.sendPublicMessage(message);
        return message;
    }


    @MessageMapping("/sendGroupMessage")
    public void sendGroupMessage(@Payload ChatMessage message) {
        chatService.sendGroupMessage(message);
    }

    @MessageMapping("/sendPrivateMessage")
    public void sendPrivateMessage(@Payload ChatMessage message) {
        chatService.sendPrivateMessage(message);
    }
}
