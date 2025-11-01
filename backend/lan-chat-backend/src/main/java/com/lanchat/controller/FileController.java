package com.lanchat.controller;

import com.lanchat.model.FileRecord;
import com.lanchat.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    public FileRecord uploadFile(@RequestParam("file") MultipartFile file,
                                 @RequestParam Long senderId,
                                 @RequestParam(required = false) Long receiverId,
                                 @RequestParam(required = false) Long groupId) throws Exception {
        return fileService.uploadFile(file, senderId, receiverId, groupId);
    }
}
