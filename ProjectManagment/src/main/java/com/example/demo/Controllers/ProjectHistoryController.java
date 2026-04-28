package com.example.demo.Controllers;

import com.example.demo.Models.Project;
import com.example.demo.Service.ProjectHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-history")
@CrossOrigin("*")
public class ProjectHistoryController {

    private final ProjectHistoryService projectHistoryService;

    public ProjectHistoryController(ProjectHistoryService projectHistoryService) {
        this.projectHistoryService = projectHistoryService;
    }

    /**
     * Get complete history of a specific project
     */
    @GetMapping("/{projectId}")
    public ResponseEntity<List<?>> getProjectHistory(@PathVariable Long projectId) {
        List<?> history = projectHistoryService.getProjectHistory(projectId);
        return ResponseEntity.ok(history);
    }

    /**
     * Get all project histories (with optional filtering)
     */
    @GetMapping
    public ResponseEntity<List<?>> getAllProjectHistories(
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false) String actionType) {
        
        List<?> histories = projectHistoryService.getAllProjectHistories(projectId, actionType);
        return ResponseEntity.ok(histories);
    }

    /**
     * Get recent project activities
     */
    @GetMapping("/recent")
    public ResponseEntity<List<?>> getRecentProjectHistory(
            @RequestParam(defaultValue = "10") int limit) {
        
        List<?> recentHistory = projectHistoryService.getRecentProjectHistory(limit);
        return ResponseEntity.ok(recentHistory);
    }

    /**
     * Get history by date range
     */
    @GetMapping("/date-range")
    public ResponseEntity<List<?>> getProjectHistoryByDateRange(
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) 
            java.time.LocalDate fromDate,
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) 
            java.time.LocalDate toDate) {
        
        List<?> history = projectHistoryService.getProjectHistoryByDateRange(fromDate, toDate);
        return ResponseEntity.ok(history);
    }
}