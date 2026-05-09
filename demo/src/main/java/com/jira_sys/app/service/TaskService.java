package com.jira_sys.app.service;

import com.jira_sys.app.config.Priority;
import com.jira_sys.app.config.TaskStatus;
import com.jira_sys.app.dto.TaskDTO;
import com.jira_sys.app.model.Project;
import com.jira_sys.app.model.Task;
import com.jira_sys.app.model.User;
import com.jira_sys.app.repository.ProjectRepository;
import com.jira_sys.app.repository.TaskRepository;
import com.jira_sys.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    @Transactional
    public TaskDTO createTask(String title, String description, Long projectId, Long creatorId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        User creator = userRepository.findById(creatorId)
                .orElseThrow(() -> new RuntimeException("Creator not found"));

        Task task = new Task(title, description, project, creator);
        Task savedTask = taskRepository.save(task);
        return mapToDTO(savedTask);
    }

    @Transactional
    public TaskDTO updateTaskStatus(Long taskId, TaskStatus status) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        task.changeStatus(status);
        return mapToDTO(taskRepository.save(task));
    }

    @Transactional
    public TaskDTO assignUserToTask(Long taskId, Long userId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        task.addAssignee(user);
        return mapToDTO(taskRepository.save(task));
    }

    public List<TaskDTO> getTasksByProject(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        return taskRepository.findByProject(project).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private TaskDTO mapToDTO(Task task) {
        return TaskDTO.builder()
                .taskId(task.getTaskId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .projectId(task.getProject().getProjectId())
                .creatorId(task.getCreatedBy().getId())
                .assigneeIds(task.getAssignees().stream().map(User::getId).collect(Collectors.toList()))
                .dueDate(task.getDueDate() != null ? task.getDueDate().atStartOfDay() : null)
                .createdAt(task.getCreatedAt())
                .build();
    }
}
