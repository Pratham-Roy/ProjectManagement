package com.example.demo.Repository;

import com.example.demo.Models.Project;
import com.example.demo.Models.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    // ===================== BASIC SEARCH METHODS =====================

    List<Project> findByNameContainingIgnoreCase(String name);

    List<Project> findByGithubRepoContainingIgnoreCase(String githubRepo);

    List<Project> findByStatus(ProjectStatus status);

    List<Project> findByClientId(Long clientId);

    List<Project> findByStartDateBetween(LocalDate from, LocalDate to);

    List<Project> findByEndDateBetween(LocalDate from, LocalDate to);

    // ===================== COMBINED SEARCH =====================

    List<Project> findByNameContainingIgnoreCaseAndStatus(String name, ProjectStatus status);

    // ===================== KEYWORD SEARCH =====================
    @Query("SELECT p FROM Project p WHERE " +
           "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.githubRepo) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Project> searchByKeyword(@Param("keyword") String keyword);

    // ===================== DATE RANGE =====================
    @Query("SELECT p FROM Project p WHERE p.startDate >= :startFrom AND p.startDate <= :startTo")
    List<Project> findByStartDateRange(@Param("startFrom") LocalDate startFrom, 
                                       @Param("startTo") LocalDate startTo);

    // ===================== ADVANCED SEARCH =====================
    @Query("SELECT p FROM Project p WHERE " +
           "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:description IS NULL OR LOWER(p.description) LIKE LOWER(CONCAT('%', :description, '%'))) AND " +
           "(:status IS NULL OR p.status = :status) AND " +
           "(:clientId IS NULL OR p.client.id = :clientId) AND " +
           "(:startAfter IS NULL OR p.startDate >= :startAfter) AND " +
           "(:startBefore IS NULL OR p.startDate <= :startBefore)")
    List<Project> advancedProjectSearch(
            @Param("name") String name,
            @Param("description") String description,
            @Param("status") ProjectStatus status,
            @Param("clientId") Long clientId,
            @Param("startAfter") LocalDate startAfter,
            @Param("startBefore") LocalDate startBefore);

    // ===================== EXISTENCE CHECKS =====================
    boolean existsByName(String name);

    boolean existsByGithubRepo(String githubRepo);
}