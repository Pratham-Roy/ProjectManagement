package com.example.demo.Repository;

import com.example.demo.Models.Task;
import com.example.demo.Models.TaskStatus;
import com.example.demo.Models.TaskDomain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // ===================== BASIC SEARCH METHODS =====================

    List<Task> findByNameContainingIgnoreCase(String name);

    List<Task> findByDescriptionContainingIgnoreCase(String description);

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByDomain(TaskDomain domain);

    List<Task> findByProjectId(Long projectId);

    List<Task> findByEmployeeId(Long employeeId);

    // ===================== DATE RELATED QUERIES =====================

    List<Task> findByDueDateBetween(LocalDate from, LocalDate to);

    List<Task> findByStartDateBetween(LocalDate from, LocalDate to);

    List<Task> findByEndDateBetween(LocalDate from, LocalDate to);

    // Find overdue tasks
    @Query("SELECT t FROM Task t WHERE t.dueDate < CURRENT_DATE AND t.status != 'COMPLETED'")
    List<Task> findOverdueTasks();

    // ===================== COMBINED / KEYWORD SEARCH =====================

    @Query("SELECT t FROM Task t WHERE " +
           "LOWER(t.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Task> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(@Param("keyword") String keyword);

    // ===================== ADVANCED SEARCH =====================
    @Query("SELECT t FROM Task t WHERE " +
           "(:name IS NULL OR LOWER(t.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:description IS NULL OR LOWER(t.description) LIKE LOWER(CONCAT('%', :description, '%'))) AND " +
           "(:status IS NULL OR t.status = :status) AND " +
           "(:domain IS NULL OR t.domain = :domain) AND " +
           "(:projectId IS NULL OR t.project.id = :projectId) AND " +
           "(:employeeId IS NULL OR t.employee.id = :employeeId)")
    List<Task> advancedTaskSearch(
            @Param("name") String name,
            @Param("description") String description,
            @Param("status") TaskStatus status,
            @Param("domain") TaskDomain domain,
            @Param("projectId") Long projectId,
            @Param("employeeId") Long employeeId);

    // ===================== STATUS + OTHER FILTERS =====================

    List<Task> findByStatusAndProjectId(TaskStatus status, Long projectId);

    List<Task> findByStatusAndEmployeeId(TaskStatus status, Long employeeId);

    List<Task> findByDomainAndProjectId(TaskDomain domain, Long projectId);

    // ===================== EXISTENCE CHECKS =====================
    boolean existsByName(String name);

    // Count tasks by status (useful for dashboard)
    @Query("SELECT COUNT(t) FROM Task t WHERE t.status = :status")
    long countByStatus(@Param("status") TaskStatus status);

    @Query("SELECT COUNT(t) FROM Task t WHERE t.project.id = :projectId")
    long countByProjectId(@Param("projectId") Long projectId);
}