package com.example.demo.Controllers;

import com.example.demo.Models.Task;
import com.example.demo.Models.TaskStatus;
import com.example.demo.Models.TaskDomain;
import com.example.demo.Service.SearchTaskService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin("*")
public class SearchTaskController {

    private final SearchTaskService searchTaskService;

    public SearchTaskController(SearchTaskService searchTaskService) {
        this.searchTaskService = searchTaskService;
    }

    /**
     * Main Search Endpoint - Most Flexible
     * Supports keyword search + multiple filters
     */
    @GetMapping("/search")
    public ResponseEntity<List<Task>> searchTasks(
            @RequestParam(required = false) String keyword,           // searches name, description
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) TaskDomain domain,
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDateTo,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDateTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createTime") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        List<Task> tasks = searchTaskService.searchTasks(
                keyword, status, domain, projectId, employeeId,
                dueDateFrom, dueDateTo, startDateFrom, startDateTo,
                page, size, sortBy, sortDir);

        return ResponseEntity.ok(tasks);
    }

    // ===================== Specific Search Endpoints =====================

    @GetMapping("/search/name")
    public ResponseEntity<List<Task>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(searchTaskService.findByNameContaining(name));
    }

    @GetMapping("/search/by-project")
    public ResponseEntity<List<Task>> searchByProject(@RequestParam Long projectId) {
        return ResponseEntity.ok(searchTaskService.findByProjectId(projectId));
    }

    @GetMapping("/search/by-employee")
    public ResponseEntity<List<Task>> searchByEmployee(@RequestParam Long employeeId) {
        return ResponseEntity.ok(searchTaskService.findByEmployeeId(employeeId));
    }

    @GetMapping("/search/by-status")
    public ResponseEntity<List<Task>> searchByStatus(@RequestParam TaskStatus status) {
        return ResponseEntity.ok(searchTaskService.findByStatus(status));
    }

    @GetMapping("/search/by-domain")
    public ResponseEntity<List<Task>> searchByDomain(@RequestParam TaskDomain domain) {
        return ResponseEntity.ok(searchTaskService.findByDomain(domain));
    }

    @GetMapping("/search/due-date-range")
    public ResponseEntity<List<Task>> searchByDueDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        
        return ResponseEntity.ok(searchTaskService.findByDueDateBetween(from, to));
    }

    /**
     * Advanced Search
     */
    @GetMapping("/search/advanced")
    public ResponseEntity<List<Task>> advancedSearch(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) TaskDomain domain,
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false) Long employeeId) {

        List<Task> tasks = searchTaskService.advancedSearch(
                name, description, status, domain, projectId, employeeId);

        return ResponseEntity.ok(tasks);
    }

    // Get all tasks with pagination
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createTime") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        return ResponseEntity.ok(searchTaskService.findAll(page, size, sortBy, sortDir));
    }
}