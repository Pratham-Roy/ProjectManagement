package com.example.demo.Service;

import com.example.demo.Models.Project;
import com.example.demo.Models.ProjectStatus;
import com.example.demo.Repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SearchProjectService {

    private final ProjectRepository projectRepository;

    public SearchProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<Project> searchProjects(String keyword, ProjectStatus status, Long clientId,
                                        LocalDate startDateFrom, LocalDate startDateTo,
                                        LocalDate endDateFrom, LocalDate endDateTo,
                                        String githubRepo, int page, int size,
                                        String sortBy, String sortDir) {
        // TODO: Implement using Specification or custom query for complex search
        return projectRepository.findAll(); // Placeholder
    }

    public List<Project> findByNameContaining(String name) {
        return projectRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Project> findByGithubRepoContaining(String githubRepo) {
        return projectRepository.findByGithubRepoContainingIgnoreCase(githubRepo);
    }

    public List<Project> findByStatus(ProjectStatus status) {
        return projectRepository.findByStatus(status);
    }

    public List<Project> findByClientId(Long clientId) {
        return projectRepository.findByClientId(clientId);
    }

    public List<Project> findByStartDateBetween(LocalDate from, LocalDate to) {
        return projectRepository.findByStartDateBetween(from, to);
    }

    public List<Project> advancedSearch(String name, String description, ProjectStatus status,
                                        Long clientId, LocalDate startAfter, LocalDate startBefore,
                                        LocalDate endAfter, LocalDate endBefore) {
        // TODO: Complex query
        return projectRepository.findAll();
    }

    public List<Project> findAll(int page, int size, String sortBy, String sortDir) {
        return projectRepository.findAll();
    }
}