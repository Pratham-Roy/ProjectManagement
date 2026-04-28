package com.example.demo.Service;

import com.example.demo.Models.Project;
import com.example.demo.Models.ProjectStatus;
import com.example.demo.Repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Service
public class ProjectWorkFlowService {

    private final ProjectRepository projectRepository;
    private final RestTemplate restTemplate;

    // ==================== NOTIFICATION MICROSERVICE URL ====================
    private static final String NOTIFICATION_URL = "http://localhost:8082/api/notifications/send";

    public ProjectWorkFlowService(ProjectRepository projectRepository, RestTemplate restTemplate) {
        this.projectRepository = projectRepository;
        this.restTemplate = restTemplate;
    }

    // ==================== CLIENT SIDE ====================
    public Project createAndSubmitProject(Project project) {
        project.setStatus(ProjectStatus.NOT_STARTED);
        Project savedProject = projectRepository.save(project);

        sendNotification("New Project Submitted", 
                "Project '" + savedProject.getName() + "' has been submitted and is awaiting admin review.");

        return savedProject;
    }

    // ==================== ADMIN SIDE ====================
    public Project approveProjectAndAssignManager(Long projectId, Long managerId) {
        return projectRepository.findById(projectId)
                .map(project -> {
                    project.setStatus(ProjectStatus.IN_PROGRESS);
                    // TODO: Set manager when ready
                    // project.setManager(employeeRepository.findById(managerId).orElse(null));

                    Project updatedProject = projectRepository.save(project);

                    sendNotification("Project Approved & Assigned", 
                            "Project '" + updatedProject.getName() + "' has been approved. Manager ID: " + managerId);

                    return updatedProject;
                })
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));
    }

    // ==================== MANAGER SIDE ====================
    public Project managerAcceptProject(Long projectId) {
        return projectRepository.findById(projectId)
                .map(project -> {
                    project.setStatus(ProjectStatus.IN_PROGRESS);
                    Project updated = projectRepository.save(project);

                    sendNotification("Project Accepted", 
                            "Manager has accepted project: " + updated.getName() + ". Work can now begin.");

                    return updated;
                })
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    public Project managerRejectProject(Long projectId, String reason) {
        return projectRepository.findById(projectId)
                .map(project -> {
                    project.setStatus(ProjectStatus.ON_HOLD);
                    Project updated = projectRepository.save(project);

                    sendNotification("Project Rejected", 
                            "Project '" + updated.getName() + "' was rejected by manager.\nReason: " + reason);

                    return updated;
                })
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    // ==================== HELPER METHODS ====================
    public Optional<Project> getProjectById(Long projectId) {
        return projectRepository.findById(projectId);
    }

    // ==================== NOTIFICATION HELPER ====================
    private void sendNotification(String title, String message) {
        try {
            String url = NOTIFICATION_URL + "?to=admin@yourcompany.com&subject=" + title + "&message=" + message;
            restTemplate.postForObject(url, null, String.class);
            System.out.println("✅ Notification sent: " + title);
        } catch (Exception e) {
            System.err.println("⚠️ Failed to send notification: " + e.getMessage());
        }
    }
}