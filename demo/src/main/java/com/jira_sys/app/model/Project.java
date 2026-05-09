package com.jira_sys.app.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectId;

    @Column(nullable = false)
    @NotBlank
    private String name;

    @Column(nullable = false, updatable = false)
    private Long ownerId;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectMember> members = new ArrayList<>();

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Task> tasks = new ArrayList<>();

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectFile> files = new ArrayList<>();

    protected Project() {
    }

    public Project(String name, Long ownerId, String description) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Project name cannot be empty");
        }
        if (ownerId == null) {
            throw new IllegalArgumentException("Owner is required");
        }

        this.name = name;
        this.ownerId = ownerId;
        this.description = description;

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

    public Long getProjectId() {
        return projectId;
    }

    public String getName() {
        return name;
    }

    public void changeName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Project name cannot be empty");
        }
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void changeDescription(String description) {
        this.description = description;
    }

    public List<ProjectMember> getMembers() {
        return List.copyOf(members);
    }

    public List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    public void addMember(ProjectMember pm) {
        if (pm == null)
            return;
        members.add(pm);
    }

    public void removeMember(ProjectMember pm) {
        members.remove(pm);
    }

    public void addTask(Task task) {
        if (task == null)
            return;
        tasks.add(task);
        task.assignProject(this);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public List<ProjectFile> getFiles() {
        return List.copyOf(files);
    }

    public void addFile(ProjectFile file) {
        if (file == null)
            return;
        files.add(file);
    }

    public void removeFile(ProjectFile file) {
        files.remove(file);
    }

}