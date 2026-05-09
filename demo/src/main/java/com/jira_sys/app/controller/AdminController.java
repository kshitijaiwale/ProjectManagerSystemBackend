package com.jira_sys.app.controller;

import com.jira_sys.app.model.Project;
import com.jira_sys.app.repository.ProjectRepository;
import com.jira_sys.app.repository.UserRepository;
import com.jira_sys.app.security.ApiSecurityLogger;
import com.jira_sys.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Queue;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final ApiSecurityLogger apiSecurityLogger;

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> listUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> removeSuspiciousUser(@PathVariable Long id) {
        if (!userRepository.existsById(id)) {
            return ResponseEntity.badRequest().body("User not found");
        }
        // Note: Hard delete. In a real system you might want to soft delete.
        userRepository.deleteById(id);
        return ResponseEntity.ok("User removed successfully");
    }

    @GetMapping("/projects")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Project>> listProjects() {
        return ResponseEntity.ok(projectRepository.findAll());
    }

    @GetMapping("/security/blocked-requests")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Queue<ApiSecurityLogger.BlockedRequest>> getBlockedRequests() {
        return ResponseEntity.ok(apiSecurityLogger.getRecentBlockedRequests());
    }
}
