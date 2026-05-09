package com.jira_sys.app.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "project_files")
public class ProjectFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectFileId;

    @Column(nullable = false)
    @NotBlank
    private String fileName;

    @Column(nullable = false)
    @NotBlank
    private String fileUrl;

    @Column(nullable = false)
    @NotBlank
    private String fileType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false, updatable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "uploaded_by", nullable = false, updatable = false)
    private User uploadedBy;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected ProjectFile() {}

    public ProjectFile(String fileName, String fileUrl, String fileType, Project project, User uploadedBy) {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("File name cannot be empty");
        }
        if (fileUrl == null || fileUrl.isBlank()) {
            throw new IllegalArgumentException("File URL cannot be empty");
        }
        if (fileType == null || fileType.isBlank()) {
            throw new IllegalArgumentException("File type cannot be empty");
        }
        if (project == null || uploadedBy == null) {
            throw new IllegalArgumentException("Project and uploader are required");
        }

        this.fileName = fileName;
        this.fileUrl = fileUrl;
        this.fileType = fileType;
        this.project = project;
        this.uploadedBy = uploadedBy;
    }

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getProjectFileId() {
        return projectFileId;
    }

    public String getFileName() {
        return fileName;
    }

    public void renameFile(String fileName) {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("File name cannot be empty");
        }
        this.fileName = fileName;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void updateFileUrl(String fileUrl) {
        if (fileUrl == null || fileUrl.isBlank()) {
            throw new IllegalArgumentException("File URL cannot be empty");
        }
        this.fileUrl = fileUrl;
    }

    public String getFileType() {
        return fileType;
    }

    public Project getProject() {
        return project;
    }

    public User getUploadedBy() {
        return uploadedBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}