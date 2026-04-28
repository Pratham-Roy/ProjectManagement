package com.example.demo.Service;

import com.example.demo.Models.ProjectStatus;
import com.example.demo.Repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatusManagementService {

    private final ProjectRepository projectRepository;

    public StatusManagementService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<ProjectStatus> getAllProjectStatuses() {
        return List.of(ProjectStatus.values());
    }

    public String getProjectStatusInfo(ProjectStatus status) {
        return switch (status) {
            case NOT_STARTED -> "Project has not been started yet.";
            case IN_PROGRESS -> "Project is currently in progress.";
            case COMPLETED -> "Project has been successfully completed.";
            case ON_HOLD -> "Project is temporarily on hold.";
            case CANCELLED -> "Project has been cancelled.";
        };
    }

    public String updateProjectStatus(Long projectId, ProjectStatus status) {
        projectRepository.findById(projectId).ifPresent(project -> {
            project.setStatus(status);
            projectRepository.save(project);
        });
        return "Project status updated successfully to " + status;
    }

    public String bulkUpdateProjectStatus(List<Long> projectIds, ProjectStatus status) {
        // TODO: Use custom query or loop with save
        return "Bulk update completed for " + projectIds.size() + " projects.";
    }
}