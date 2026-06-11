package com.example.Excel.repository;

import com.example.Excel.entity.ImportLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImportLogRepository
        extends JpaRepository<ImportLog, Long> {
}