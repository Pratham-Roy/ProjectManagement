package com.example.demo.Controllers;

import com.example.demo.Models.ProjectStatus;
import com.example.demo.Service.StatusManagementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/status-management")
@CrossOrigin("*")
public class StatusManagementController {

    private final StatusManagementService statusManagementService;

    public StatusManagementController(StatusManagementService statusManagementService) {
        this.statusManagementService = statusManagementService;
    }

    // ===================== PROJECT STATUS MANAGEMENT =====================

    /**
     * Get all available project statuses
     */
    @GetMapping("/project-statuses")
    public ResponseEntity<List<ProjectStatus>> getAllProjectStatuses() {
        return ResponseEntity.ok(statusManagementService.getAllProjectStatuses());
    }

    /**
     * Get information about a specific project status
     */
    @GetMapping("/project-status/{status}")
    public ResponseEntity<String> getProjectStatusInfo(@PathVariable ProjectStatus status) {
        String info = statusManagementService.getProjectStatusInfo(status);
        return ResponseEntity.ok(info);
    }

    /**
     * Update status of a specific project
     */
    @PutMapping("/project/{projectId}/status")
    public ResponseEntity<String> updateProjectStatus(
            @PathVariable Long projectId,
            @RequestParam ProjectStatus status) {
        
        String message = statusManagementService.updateProjectStatus(projectId, status);
        return ResponseEntity.ok(message);
    }

    /**
     * Bulk update status for multiple projects
     */
    @PutMapping("/project/bulk-status")
    public ResponseEntity<String> bulkUpdateProjectStatus(
            @RequestBody List<Long> projectIds,
            @RequestParam ProjectStatus status) {
        
        String message = statusManagementService.bulkUpdateProjectStatus(projectIds, status);
        return ResponseEntity.ok(message);
    }
}