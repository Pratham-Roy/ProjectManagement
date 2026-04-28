package com.example.demo.Controllers;

import com.example.demo.Models.Project;
import com.example.demo.Models.ProjectStatus;
import com.example.demo.Service.ProjectManagementService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/project-management")
@CrossOrigin("*")
public class ProjectManagementController {

    private final ProjectManagementService projectManagementService;

    public ProjectManagementController(ProjectManagementService projectManagementService) {
        this.projectManagementService = projectManagementService;
    }

    // ===================== CREATE =====================
    @PostMapping("/create")
    public ResponseEntity<Project> createProject(@RequestBody Project project) {
        Project createdProject = projectManagementService.createProject(project);
        return ResponseEntity.ok(createdProject);
    }

    // ===================== READ =====================

    @GetMapping("/all")
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(projectManagementService.getAllProjects());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
        return projectManagementService.getProjectById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Project>> getProjectsByStatus(@PathVariable ProjectStatus status) {
        return ResponseEntity.ok(projectManagementService.getProjectsByStatus(status));
    }

    // ===================== UPDATE =====================

    @PutMapping("/update/{id}")
    public ResponseEntity<Project> updateProject(
            @PathVariable Long id,
            @RequestBody Project projectDetails) {
        
        Project updatedProject = projectManagementService.updateProject(id, projectDetails);
        return ResponseEntity.ok(updatedProject);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Project> updateProjectStatus(
            @PathVariable Long id,
            @RequestParam ProjectStatus status) {
        
        Project updatedProject = projectManagementService.updateProjectStatus(id, status);
        return ResponseEntity.ok(updatedProject);
    }

    // ===================== DELETE =====================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        projectManagementService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== ADDITIONAL USEFUL ENDPOINTS =====================

    @GetMapping("/{id}/tasks")
    public ResponseEntity<List<?>> getProjectTasks(@PathVariable Long id) {
        return ResponseEntity.ok(projectManagementService.getProjectTasks(id));
    }

    @GetMapping("/{id}/employees")
    public ResponseEntity<List<?>> getProjectEmployees(@PathVariable Long id) {
        return ResponseEntity.ok(projectManagementService.getProjectEmployees(id));
    }

    @GetMapping("/{id}/deadlines")
    public ResponseEntity<List<?>> getProjectDeadlines(@PathVariable Long id) {
        // You can later replace with actual deadline/meeting logic
        return ResponseEntity.ok(projectManagementService.getProjectDeadlines(id));
    }
}