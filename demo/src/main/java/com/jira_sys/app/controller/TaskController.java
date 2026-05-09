package com.jira_sys.app.controller;

import com.jira_sys.app.config.TaskStatus;
import com.jira_sys.app.dto.TaskDTO;
import com.jira_sys.app.service.TaskService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@RequestBody TaskRequest request) {
        return ResponseEntity.ok(taskService.createTask(request.getTitle(), request.getDescription(), request.getProjectId(), request.getCreatorId()));
    }

    @PatchMapping("/{taskId}/status")
    public ResponseEntity<TaskDTO> updateStatus(@PathVariable Long taskId, @RequestParam TaskStatus status) {
        return ResponseEntity.ok(taskService.updateTaskStatus(taskId, status));
    }

    @PostMapping("/{taskId}/assign/{userId}")
    public ResponseEntity<TaskDTO> assignUser(@PathVariable Long taskId, @PathVariable Long userId) {
        return ResponseEntity.ok(taskService.assignUserToTask(taskId, userId));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<TaskDTO>> getByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(taskService.getTasksByProject(projectId));
    }

    @Data
    public static class TaskRequest {
        private String title;
        private String description;
        private Long projectId;
        private Long creatorId;
    }
}
