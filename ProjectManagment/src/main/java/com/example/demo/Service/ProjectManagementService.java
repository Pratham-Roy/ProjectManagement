package com.example.demo.Service;

import com.example.demo.Models.Project;
import com.example.demo.Models.ProjectStatus;
import com.example.demo.Models.Task;
import com.example.demo.Models.Employee;
import com.example.demo.Models.Meeting;
import com.example.demo.Repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectManagementService {

    private final ProjectRepository projectRepository;

    public ProjectManagementService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    // ===================== CREATE =====================
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    // ===================== READ =====================
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    public List<Project> getProjectsByStatus(ProjectStatus status) {
        return projectRepository.findByStatus(status);
    }

    // ===================== PROJECT RELATIONSHIPS =====================
    public List<Task> getProjectTasks(Long projectId) {
        return projectRepository.findById(projectId)
                .map(Project::getTasks)
                .orElse(List.of());
    }

    public List<Employee> getProjectEmployees(Long projectId) {
        return projectRepository.findById(projectId)
                .map(Project::getEmployees)
                .orElse(List.of());
    }

    public List<Meeting> getProjectDeadlines(Long projectId) {
        return projectRepository.findById(projectId)
                .map(Project::getMeetings)
                .orElse(List.of());
    }

    // ===================== UPDATE =====================
    public Project updateProject(Long id, Project projectDetails) {
        return projectRepository.findById(id)
                .map(existing -> {
                    existing.setName(projectDetails.getName());
                    existing.setDescription(projectDetails.getDescription());
                    existing.setGithubRepo(projectDetails.getGithubRepo());
                    existing.setStartDate(projectDetails.getStartDate());
                    existing.setEndDate(projectDetails.getEndDate());
                    existing.setStatus(projectDetails.getStatus());
                    // Add more fields as needed
                    return projectRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }

    public Project updateProjectStatus(Long id, ProjectStatus status) {
        return projectRepository.findById(id)
                .map(project -> {
                    project.setStatus(status);
                    return projectRepository.save(project);
                })
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }

    // ===================== DELETE =====================
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }
}