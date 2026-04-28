package com.example.demo.Controllers;

import com.example.demo.Models.Project;
import com.example.demo.Models.ProjectStatus;
import com.example.demo.Service.SearchProjectService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin("*")
public class SearchProjectController {

    private final SearchProjectService searchProjectService;

    public SearchProjectController(SearchProjectService searchProjectService) {
        this.searchProjectService = searchProjectService;
    }

    /**
     * Main Search Endpoint - Most flexible and recommended
     * Supports keyword search across name, description, githubRepo + multiple filters
     */
    @GetMapping("/search")
    public ResponseEntity<List<Project>> searchProjects(
            @RequestParam(required = false) String keyword,           // searches in name, description, githubRepo
            @RequestParam(required = false) ProjectStatus status,
            @RequestParam(required = false) Long clientId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDateTo,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDateTo,
            @RequestParam(required = false) String githubRepo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createTime") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        List<Project> projects = searchProjectService.searchProjects(
                keyword, status, clientId, startDateFrom, startDateTo,
                endDateFrom, endDateTo, githubRepo, page, size, sortBy, sortDir);

        return ResponseEntity.ok(projects);
    }

    // ===================== Specific Search Endpoints =====================

    @GetMapping("/search/name")
    public ResponseEntity<List<Project>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(searchProjectService.findByNameContaining(name));
    }

    @GetMapping("/search/github")
    public ResponseEntity<List<Project>> searchByGithubRepo(@RequestParam String githubRepo) {
        return ResponseEntity.ok(searchProjectService.findByGithubRepoContaining(githubRepo));
    }

    @GetMapping("/search/status")
    public ResponseEntity<List<Project>> searchByStatus(@RequestParam ProjectStatus status) {
        return ResponseEntity.ok(searchProjectService.findByStatus(status));
    }

    @GetMapping("/search/client")
    public ResponseEntity<List<Project>> searchByClient(@RequestParam Long clientId) {
        return ResponseEntity.ok(searchProjectService.findByClientId(clientId));
    }

    @GetMapping("/search/date-range")
    public ResponseEntity<List<Project>> searchByStartDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        
        return ResponseEntity.ok(searchProjectService.findByStartDateBetween(from, to));
    }

    /**
     * Advanced Search - More granular control
     */
    @GetMapping("/search/advanced")
    public ResponseEntity<List<Project>> advancedSearch(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) ProjectStatus status,
            @RequestParam(required = false) Long clientId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startAfter,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startBefore,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endAfter,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endBefore) {

        List<Project> projects = searchProjectService.advancedSearch(
                name, description, status, clientId, startAfter, startBefore, endAfter, endBefore);

        return ResponseEntity.ok(projects);
    }

    // Get all projects with pagination & sorting
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createTime") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        return ResponseEntity.ok(searchProjectService.findAll(page, size, sortBy, sortDir));
    }
}