package com.example.demo.Models;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne; 
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employees") 
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;
    
    
    private String name;
    
    @Column(name = "email")
    private String email;
    
    private Float rating;
    
    @Enumerated(EnumType.STRING)
    private EmployeeStatus status; 
    
    @Enumerated(EnumType.STRING)
    private EmployeeDesignation designation;
    
    private LocalDateTime joinDate;
    
    @OneToOne(mappedBy = "employee")
    private User user;

    @ManyToOne
    @JoinColumn(name = "project_id") 
    private Project project; 
    
    @OneToMany(mappedBy = "employee")
    private List<Task> tasks;
    
    @ElementCollection 
    @CollectionTable(name = "employee_skills", joinColumns = @JoinColumn(name = "employee_id"))
    @Column(name = "skill")
    private List<String> skills; 
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false, name = "create_time")
    private LocalDateTime createTime; 
    
    @UpdateTimestamp 
    @Column(name = "update_time")
    private LocalDateTime updateTime; 

}