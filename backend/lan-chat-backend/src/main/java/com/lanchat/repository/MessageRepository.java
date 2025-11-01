package com.lanchat.repository;

import com.lanchat.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findByReceiverId(Long receiverId);
    List<ChatMessage> findByGroupId(Long groupId);
}
