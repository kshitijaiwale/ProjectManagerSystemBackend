package com.jira_sys.app.model;

import java.time.LocalDateTime;

import com.jira_sys.app.config.ProjectRole;

import jakarta.persistence.*;

@Entity
@Table(name = "project_members",
       uniqueConstraints = {
           @UniqueConstraint(columnNames = {"user_id", "project_id"})
       })
public class ProjectMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false, updatable = false)
    private Project project;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectRole role;

    @Column(nullable = false, updatable = false)
    private LocalDateTime joinedAt;

    protected ProjectMember() {}

    public ProjectMember(User user, Project project, ProjectRole role) {
        if (user == null || project == null) {
            throw new IllegalArgumentException("User and Project are required");
        }
        if (role == null) {
            throw new IllegalArgumentException("Role is required");
        }

        this.user = user;
        this.project = project;
        this.role = role;

        user.addMembership(this);
        project.addMember(this);
    }

    @PrePersist
    public void onCreate() {
        this.joinedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Project getProject() {
        return project;
    }

    public ProjectRole getRole() {
        return role;
    }

    public void changeRole(ProjectRole role) {
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }
        this.role = role;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }
}