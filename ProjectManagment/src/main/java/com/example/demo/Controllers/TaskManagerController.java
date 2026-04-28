package com.example.demo.Controllers;

import com.example.demo.Models.Task;
import com.example.demo.Models.TaskStatus;
import com.example.demo.Models.TaskDomain;
import com.example.demo.Service.TaskManagementService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/task-management")
@CrossOrigin("*")
public class TaskManagerController {

    private final TaskManagementService taskManagementService;

    public TaskManagerController(TaskManagementService taskManagementService) {
        this.taskManagementService = taskManagementService;
    }

    // ===================== CREATE =====================
    @PostMapping("/create")
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task createdTask = taskManagementService.createTask(task);
        return ResponseEntity.ok(createdTask);
    }

    // ===================== READ =====================

    @GetMapping("/all")
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskManagementService.getAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return taskManagementService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Task>> getTasksByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(taskManagementService.getTasksByProject(projectId));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Task>> getTasksByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(taskManagementService.getTasksByEmployee(employeeId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable TaskStatus status) {
        return ResponseEntity.ok(taskManagementService.getTasksByStatus(status));
    }

    @GetMapping("/domain/{domain}")
    public ResponseEntity<List<Task>> getTasksByDomain(@PathVariable TaskDomain domain) {
        return ResponseEntity.ok(taskManagementService.getTasksByDomain(domain));
    }

    // ===================== UPDATE =====================

    @PutMapping("/update/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @RequestBody Task taskDetails) {
        
        Task updatedTask = taskManagementService.updateTask(id, taskDetails);
        return ResponseEntity.ok(updatedTask);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(
            @PathVariable Long id,
            @RequestParam TaskStatus status) {
        
        Task updatedTask = taskManagementService.updateTaskStatus(id, status);
        return ResponseEntity.ok(updatedTask);
    }

    // ===================== DELETE =====================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskManagementService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== ADDITIONAL USEFUL ENDPOINTS =====================

    @GetMapping("/{id}/details")
    public ResponseEntity<Task> getTaskDetails(@PathVariable Long id) {
        return taskManagementService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}