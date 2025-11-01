package com.lanchat.serviceimpl;

import com.lanchat.model.ChatMessage;
import com.lanchat.repository.MessageRepository;
import com.lanchat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final SimpMessagingTemplate messagingTemplate;
    private final MessageRepository messageRepository;

    @Override
    public void sendPublicMessage(ChatMessage message) {
        message.setType("PUBLIC");
        messageRepository.save(message);
        messagingTemplate.convertAndSend("/topic/public", message);
    }

    @Override
    public void sendGroupMessage(ChatMessage message) {
        message.setType("GROUP");
        messageRepository.save(message);
        messagingTemplate.convertAndSend("/topic/group." + message.getGroupId(), message);
    }

    @Override
    public void sendPrivateMessage(ChatMessage message) {
        message.setType("PRIVATE");
        messageRepository.save(message);
        messagingTemplate.convertAndSendToUser(
                "user-" + message.getReceiverId(),
                "/queue/messages",
                message
        );
    }
}
