package com.example.demo.Controllers;

import com.example.demo.Models.Project;
import com.example.demo.Service.ProjectWorkFlowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/workflow/projects")
@CrossOrigin("*")
public class ProjectWorkFlowController {

    private final ProjectWorkFlowService projectWorkFlowService;

    public ProjectWorkFlowController(ProjectWorkFlowService projectWorkFlowService) {
        this.projectWorkFlowService = projectWorkFlowService;
    }

    // ==================== CLIENT SIDE ====================
    @PostMapping("/submit")
    public ResponseEntity<Project> submitProject(@RequestBody Project project) {
        Project savedProject = projectWorkFlowService.createAndSubmitProject(project);
        return ResponseEntity.ok(savedProject);
    }

    // ==================== ADMIN SIDE ====================
    @PutMapping("/{projectId}/approve")
    public ResponseEntity<Project> approveProject(
            @PathVariable Long projectId,
            @RequestParam Long managerId) {

        Project approvedProject = projectWorkFlowService.approveProjectAndAssignManager(projectId, managerId);
        return ResponseEntity.ok(approvedProject);
    }

    // ==================== MANAGER SIDE ====================
    @PutMapping("/{projectId}/accept")
    public ResponseEntity<Project> acceptProject(@PathVariable Long projectId) {
        Project project = projectWorkFlowService.managerAcceptProject(projectId);
        return ResponseEntity.ok(project);
    }

    @PutMapping("/{projectId}/reject")
    public ResponseEntity<Project> rejectProject(
            @PathVariable Long projectId,
            @RequestParam String reason) {

        Project project = projectWorkFlowService.managerRejectProject(projectId, reason);
        return ResponseEntity.ok(project);
    }

    // ==================== GET STATUS ====================
    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getProject(@PathVariable Long projectId) {
        return projectWorkFlowService.getProjectById(projectId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}