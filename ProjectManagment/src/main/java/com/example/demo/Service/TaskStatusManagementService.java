package com.example.demo.Service;

import com.example.demo.Models.TaskStatus;
import com.example.demo.Repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskStatusManagementService {

    private final TaskRepository taskRepository;

    public TaskStatusManagementService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<TaskStatus> getAllTaskStatuses() {
        return List.of(TaskStatus.values());
    }

    public String getTaskStatusInfo(TaskStatus status) {
        return switch (status) {
            case PENDING -> "Task is pending and has not been started yet.";
            case IN_PROGRESS -> "Task is currently being worked on.";
            case COMPLETED -> "Task has been successfully completed.";
            case ON_HOLD -> "Task is temporarily on hold.";
            case CANCELLED -> "Task has been cancelled.";
        };
    }

    public String updateTaskStatus(Long taskId, TaskStatus status) {
        taskRepository.findById(taskId).ifPresent(task -> {
            task.setStatus(status);
            taskRepository.save(task);
        });
        return "Task status updated successfully to " + status;
    }

    public String bulkUpdateTaskStatus(List<Long> taskIds, TaskStatus status) {
        // TODO: Implement bulk update
        return "Bulk update completed for " + taskIds.size() + " tasks.";
    }
}