package com.example.demo.Controllers;

import com.example.demo.Models.TaskStatus;
import com.example.demo.Service.TaskStatusManagementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task-status-management")
@CrossOrigin("*")
public class TaskStatusManagementController {

    private final TaskStatusManagementService taskStatusManagementService;

    public TaskStatusManagementController(TaskStatusManagementService taskStatusManagementService) {
        this.taskStatusManagementService = taskStatusManagementService;
    }

    // ===================== TASK STATUS MANAGEMENT =====================

    /**
     * Get all available task statuses
     */
    @GetMapping("/task-statuses")
    public ResponseEntity<List<TaskStatus>> getAllTaskStatuses() {
        return ResponseEntity.ok(taskStatusManagementService.getAllTaskStatuses());
    }

    /**
     * Get information about a specific task status
     */
    @GetMapping("/task-status/{status}")
    public ResponseEntity<String> getTaskStatusInfo(@PathVariable TaskStatus status) {
        String info = taskStatusManagementService.getTaskStatusInfo(status);
        return ResponseEntity.ok(info);
    }

    /**
     * Update status of a specific task
     */
    @PutMapping("/task/{taskId}/status")
    public ResponseEntity<String> updateTaskStatus(
            @PathVariable Long taskId,
            @RequestParam TaskStatus status) {
        
        String message = taskStatusManagementService.updateTaskStatus(taskId, status);
        return ResponseEntity.ok(message);
    }

    /**
     * Bulk update status for multiple tasks
     */
    @PutMapping("/task/bulk-status")
    public ResponseEntity<String> bulkUpdateTaskStatus(
            @RequestBody List<Long> taskIds,
            @RequestParam TaskStatus status) {
        
        String message = taskStatusManagementService.bulkUpdateTaskStatus(taskIds, status);
        return ResponseEntity.ok(message);
    }
}