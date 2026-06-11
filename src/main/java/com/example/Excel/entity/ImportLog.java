package com.example.Excel.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ImportLog {

   @Id
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "import_log_seq")
@SequenceGenerator(
    name = "import_log_seq",
    sequenceName = "IMPORT_LOG_SEQ",
    allocationSize = 1
)
private Long id;

    private String fileName;

    private int lineNumber;

    private String status;

    private String message;

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}