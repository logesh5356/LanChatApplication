package com.lanchat.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "messages")
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long senderId;

    private Long receiverId; // for private messages

    private Long groupId; // for group messages

    @Column(columnDefinition = "TEXT")
    private String content;

    private String type; // PUBLIC, PRIVATE, GROUP, FILE

    private LocalDateTime timestamp = LocalDateTime.now();
}
