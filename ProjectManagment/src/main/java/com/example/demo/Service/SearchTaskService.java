package com.example.demo.Service;

import com.example.demo.Models.Task;
import com.example.demo.Models.TaskStatus;
import com.example.demo.Models.TaskDomain;
import com.example.demo.Repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SearchTaskService {

    private final TaskRepository taskRepository;

    public SearchTaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Main flexible search method
     */
    public List<Task> searchTasks(
            String keyword,
            TaskStatus status,
            TaskDomain domain,
            Long projectId,
            Long employeeId,
            LocalDate dueDateFrom,
            LocalDate dueDateTo,
            LocalDate startDateFrom,
            LocalDate startDateTo,
            int page,
            int size,
            String sortBy,
            String sortDir) {

        // Simple priority-based filtering for now
        if (status != null) {
            return taskRepository.findByStatus(status);
        }
        if (projectId != null) {
            return taskRepository.findByProjectId(projectId);
        }
        if (employeeId != null) {
            return taskRepository.findByEmployeeId(employeeId);
        }
        if (domain != null) {
            return taskRepository.findByDomain(domain);
        }

        // Default: return all tasks
        return taskRepository.findAll();
    }

    /**
     * Search tasks by name (partial match)
     */
    public List<Task> findByNameContaining(String name) {
        return taskRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Task> findByProjectId(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    public List<Task> findByEmployeeId(Long employeeId) {
        return taskRepository.findByEmployeeId(employeeId);
    }

    public List<Task> findByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    public List<Task> findByDomain(TaskDomain domain) {
        return taskRepository.findByDomain(domain);
    }

    public List<Task> findByDueDateBetween(LocalDate from, LocalDate to) {
        return taskRepository.findByDueDateBetween(from, to);
    }

    /**
     * Advanced search with multiple filters
     */
    public List<Task> advancedSearch(
            String name,
            String description,
            TaskStatus status,
            TaskDomain domain,
            Long projectId,
            Long employeeId) {

        return taskRepository.advancedTaskSearch(name, description, status, domain, projectId, employeeId);
    }

    /**
     * Get all tasks
     */
    public List<Task> findAll(int page, int size, String sortBy, String sortDir) {
        return taskRepository.findAll();
    }
}