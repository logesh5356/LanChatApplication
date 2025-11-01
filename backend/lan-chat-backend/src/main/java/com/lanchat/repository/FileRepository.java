package com.lanchat.repository;

import com.lanchat.model.FileRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FileRepository extends JpaRepository<FileRecord, Long> {
    List<FileRecord> findByReceiverId(Long receiverId);
    List<FileRecord> findByGroupId(Long groupId);
}
