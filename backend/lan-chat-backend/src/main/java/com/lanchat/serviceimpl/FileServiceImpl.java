package com.lanchat.serviceimpl;

import com.lanchat.model.FileRecord;
import com.lanchat.repository.FileRepository;
import com.lanchat.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final FileRepository fileRepository;
    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public FileRecord uploadFile(MultipartFile file, Long senderId, Long receiverId, Long groupId) throws IOException {
        String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(originalFilename);
        file.transferTo(filePath.toFile());

        FileRecord record = new FileRecord();
        record.setFileName(originalFilename);
        record.setFilePath("/uploads/" + originalFilename);
        record.setSenderId(senderId);
        record.setReceiverId(receiverId);
        record.setGroupId(groupId);

        FileRecord savedRecord = fileRepository.save(record);

        // Send notification via WebSocket
        if (groupId != null) {
            messagingTemplate.convertAndSend("/topic/group." + groupId, savedRecord);
        } else if (receiverId != null) {
            messagingTemplate.convertAndSendToUser(
                    "user-" + receiverId,
                    "/queue/messages",
                    savedRecord
            );
        } else {
            messagingTemplate.convertAndSend("/topic/public", savedRecord);
        }

        return savedRecord;
    }
}
