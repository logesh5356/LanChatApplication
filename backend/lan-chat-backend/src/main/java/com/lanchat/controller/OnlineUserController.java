package com.lanchat.controller;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.annotation.SubscribeMapping;
import org.springframework.stereotype.Controller;

import com.lanchat.service.OnlineUserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class OnlineUserController {

    private final OnlineUserService onlineUserService;
    private final SimpMessagingTemplate messagingTemplate;

    // SubscribeMapping sends current online users when a client subscribes
    @SubscribeMapping("/topic/online-users")
    public Object getOnlineUsers() {
        return onlineUserService.getOnlineUsers();
    }

    // Optional: broadcast whenever someone connects or disconnects
    public void broadcastOnlineUsers() {
        messagingTemplate.convertAndSend("/topic/online-users", onlineUserService.getOnlineUsers());
    }
}
