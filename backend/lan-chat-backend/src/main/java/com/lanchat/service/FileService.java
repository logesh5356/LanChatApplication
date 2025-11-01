package com.lanchat.service;

import com.lanchat.model.FileRecord;
import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    FileRecord uploadFile(MultipartFile file, Long senderId, Long receiverId, Long groupId) throws Exception;
}
