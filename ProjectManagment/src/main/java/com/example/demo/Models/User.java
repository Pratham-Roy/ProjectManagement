package com.example.demo.Models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor 
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String email;
    
    @Enumerated(EnumType.STRING)
    private Usertype type;
    
    @OneToOne
    @JoinColumn(name = "manager_id") 
    private User manager; 
   
    @OneToOne
    @JoinColumn(name = "admin_id")
    private Admin admin;
    
    @OneToOne
    @JoinColumn(name = "client_id")
    private Client client;
    

    @OneToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
    
    @ManyToMany 
    @JoinTable(
        name = "user_projects", 
        joinColumns = @JoinColumn(name = "user_id"), 
        inverseJoinColumns = @JoinColumn(name = "project_id") 
    )
    private List<Project> projects;

}