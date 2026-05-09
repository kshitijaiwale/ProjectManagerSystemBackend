package com.jira_sys.app.dto;

import com.jira_sys.app.config.Priority;
import com.jira_sys.app.config.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {
    private Long taskId;
    private String title;
    private String description;
    private TaskStatus status;
    private Priority priority;
    private Long projectId;
    private Long creatorId;
    private List<Long> assigneeIds;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
}
