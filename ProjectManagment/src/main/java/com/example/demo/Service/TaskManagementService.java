package com.example.demo.Service;

import com.example.demo.Models.Task;
import com.example.demo.Models.TaskStatus;
import com.example.demo.Models.TaskDomain;
import com.example.demo.Repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskManagementService {

    private final TaskRepository taskRepository;

    public TaskManagementService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public List<Task> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    public List<Task> getTasksByEmployee(Long employeeId) {
        return taskRepository.findByEmployeeId(employeeId);
    }

    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    public List<Task> getTasksByDomain(TaskDomain domain) {
        return taskRepository.findByDomain(domain);
    }

    public Task updateTask(Long id, Task taskDetails) {
        return taskRepository.findById(id)
                .map(existing -> {
                    existing.setName(taskDetails.getName());
                    existing.setDescription(taskDetails.getDescription());
                    existing.setDueDate(taskDetails.getDueDate());
                    existing.setStartDate(taskDetails.getStartDate());
                    existing.setEndDate(taskDetails.getEndDate());
                    existing.setStatus(taskDetails.getStatus());
                    existing.setDomain(taskDetails.getDomain());
                    return taskRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    public Task updateTaskStatus(Long id, TaskStatus status) {
        return taskRepository.findById(id)
                .map(task -> {
                    task.setStatus(status);
                    return taskRepository.save(task);
                })
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}