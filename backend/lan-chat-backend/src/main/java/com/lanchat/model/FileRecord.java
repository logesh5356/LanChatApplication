package com.lanchat.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "files")
public class FileRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String filePath;

    private Long senderId;

    private Long receiverId; // private file receiver

    private Long groupId; // group file

    private LocalDateTime timestamp = LocalDateTime.now();
}
