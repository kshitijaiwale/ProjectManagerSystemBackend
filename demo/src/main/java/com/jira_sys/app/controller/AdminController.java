package com.jira_sys.app.controller;

import com.jira_sys.app.security.ApiSecurityLogger;
import com.jira_sys.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Queue;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final ApiSecurityLogger apiSecurityLogger;

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> listUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> removeUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User removed successfully");
    }

    @GetMapping("/security/blocked-requests")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Queue<ApiSecurityLogger.BlockedRequest>> getBlockedRequests() {
        return ResponseEntity.ok(apiSecurityLogger.getRecentBlockedRequests());
    }
}