package com.jira_sys.app.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.jira_sys.app.config.SystemRole;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Email
    @NotBlank
    @Column(nullable = false, unique = true, updatable = false)
    private String email;

    @Column(nullable = false)
    @NotBlank
    private String password;

    @Column(nullable = false)
    @NotBlank
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SystemRole role;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "owner", fetch = FetchType.LAZY)
    private List<Project> projectsOwned = new ArrayList<>();

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<ProjectMember> projectMemberships = new ArrayList<>();

    @OneToMany(mappedBy = "createdBy", fetch = FetchType.LAZY)
    private List<Task> createdTasks = new ArrayList<>();

    @ManyToMany(mappedBy = "assignees")
    private List<Task> assignedTasks = new ArrayList<>();

    protected User() {}

    public User(String email, String password, String name) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email required");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password required");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name required");
        }

        this.email = email;
        this.password = password;
        this.name = name;
        this.role = SystemRole.USER;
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

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public void changeName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void changePassword(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        this.password = password;
    }

    public SystemRole getRole() {
        return role;
    }

    public void changeRole(SystemRole role) {
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }
        this.role = role;
    }

    public List<Project> getProjectsOwned() {
        return List.copyOf(projectsOwned);
    }

    public List<ProjectMember> getProjectMemberships() {
        return List.copyOf(projectMemberships);
    }

    public List<Task> getCreatedTasks() {
        return List.copyOf(createdTasks);
    }

    public List<Task> getAssignedTasks() {
        return List.copyOf(assignedTasks);
    }

    public void addProjectOwned(Project project) {
        this.projectsOwned.add(project);
    }

    public void addMembership(ProjectMember pm) {
        this.projectMemberships.add(pm);
    }

    public void addCreatedTask(Task task) {
        this.createdTasks.add(task);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}