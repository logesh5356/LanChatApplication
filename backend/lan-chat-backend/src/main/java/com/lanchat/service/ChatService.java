package com.lanchat.service;

import com.lanchat.model.ChatMessage;

public interface ChatService {
    void sendPublicMessage(ChatMessage message);
    void sendGroupMessage(ChatMessage message);
    void sendPrivateMessage(ChatMessage message);
}
